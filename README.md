# fix-parser-gen

A zero-allocation FIX protocol parser for Java, generated from a QuickFIX XML dictionary (FIX 4.4).

The generator turns the dictionary into typed Java classes for every field, group and message. Messages are mapped rather than parsed: each field stores the offsets of its value in the raw bytes and decodes it only when read. Message objects are reused, so parsing creates no garbage.

## Required JVM flag

Run with:

```
-XX:-DontCompileHugeMethods
```

By default, HotSpot never JIT-compiles a method larger than 8,000 bytes of bytecode. Some of the generated `map(int)` methods are larger than that (`ExecutionReport` is 15,290 bytes), so without this flag they stay interpreted and parsing is about 6× slower.

## Test results

`FieldByFieldTest`: parses each of the 42 test messages and checks every field, in order, against the raw message (tag and value, including unknown fields). All 42 pass.

`LatencyTest`: 10,000,000 messages, cycling through the same 42 real FIX messages (ExecutionReport, NewOrderSingle, OrderCancelRequest, OrderCancelReplaceRequest, Reject), single thread, JDK 18, with `-XX:-DontCompileHugeMethods`, Apple M2 Ultra (clock per byte assumes 3.49 GHz).

```
time:                 2846233000 nanos
avg message size:          234.02 bytes
time per byte               1.22 nanos
clock per byte              4.24
time per message          284.62 nanos
```

**About 285 ns per message, or 1.2 ns per byte.**

Earlier results (264 ns per message, 3.93 clocks per byte) came from a version that mis-parsed fields after unknown tags and dropped them, so it did less work.
