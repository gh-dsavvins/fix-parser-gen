# fix-parser-gen

A zero-allocation FIX protocol parser for Java, generated from a QuickFIX XML dictionary (FIX 4.4). A C++ port with the same design is at [fix-parser-gen-cpp](https://github.com/gh-dsavvins/fix-parser-gen-cpp).

The generator turns the dictionary into typed Java classes for every field, group and message. Messages are mapped rather than parsed: each field stores the offsets of its value in the raw bytes and decodes it only when read. Message objects are reused, so parsing creates no garbage.

Field separators (SOH) are found in one pass over the message, 8 bytes at a time (SWAR, one `long` read through a `VarHandle`); each field takes its end from that index instead of scanning.

Tags are matched without a branch per tag digit: the first 8 bytes of a field are read as one `long`, the `=` is found and the tag digits are converted with SWAR arithmetic, and one load from a generated per-message table (tag → field) picks the field. Undefined tags take the next entry of an unknown-field pool instead, and keep their position in the message.

Input is assumed to be well-formed FIX; the parser does not validate tags or framing.

## Test messages

`src/test/resources/synthetic_messages.txt`: 5,000 messages, 1.38 MB, built so that the CPU's branch predictor cannot memorize them. They are the same messages as in the C++ version, whose README explains in detail how they were made and why 5,000.

**Why not a small set of real messages.** A latency test loops over its messages millions of times. If the set is small, the branch predictor learns the whole sequence of decisions, and the test measures the CPU's memory of the benchmark instead of the parser. With a set of 42 real messages, the previous version of this parser (a generated nested `switch` over the tag digits) ran at 4.24 clocks per byte. On the 5,000 synthetic messages the same code took 9.2, more than twice as long. Measured with hardware counters on the C++ port, the difference is branch mispredictions: 1.7 per message on the small set, 54 on the synthetic one, at about 25 cycles each.

**How they are built.** Each message starts from a real FIX message (ExecutionReport, NewOrderSingle, OrderCancelRequest, OrderCancelReplaceRequest, Reject), so the message mix and structure are real. Field order, optional fields and value lengths are then randomized, repeating groups are kept as blocks, and BodyLength and CheckSum are recomputed. 4,999 of the 5,000 messages have a distinct tag sequence, and 4.15% of the fields are undefined for their message type in FIX 4.4, so the unknown-field path is exercised too.

**Why 5,000.** The set only has to be longer than the predictor can remember. On the C++ port, the time per message stops rising at about 3,000 messages; 5,000 give 97% of the effect of 100,000.

## Tests

`FieldByFieldTest`: parses each of the 5,000 messages and checks every field, in order, against the raw message (tag and value, including unknown fields). All 5,000 pass.

`LatencyTest`: 10,000,000 messages, cycling through the 5,000, single thread.

## Results

Apple M2 Ultra, JDK 18 (Temurin 18.0.2.1), single thread, clocks per byte assume 3.49 GHz. Average message size 275.30 bytes. 13 runs:

| | Clocks per byte | Time per message |
|---|---|---|
| Median | 5.99 | 473 ns |
| Range | 5.66–6.63 | 447–523 ns |

**About 6.0 clocks per byte, 473 ns per message.** The generated `switch` it replaces took 9.2 clocks per byte (725 ns) on the same messages. The C++ port takes 2.72 clocks per byte (215 ns).

Two measured details:

- Choosing between a known field and the unknown-field pool is a plain `if`/`else`. A ternary select was about 60 ns per message slower: C2 compiled it worse than a branch that almost always goes the same way.
- `-XX:-DontCompileHugeMethods` is no longer needed. The generated `switch` methods were larger than HotSpot's 8,000-byte JIT limit; the table loop is a small method shared by all message types.
