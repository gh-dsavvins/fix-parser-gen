package com.mbts.fix.message;

import com.mbts.fix.api.Field;
import com.mbts.fix.api.Message;
import com.mbts.fix.api.Tag;
import lombok.Getter;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;
import java.nio.ByteOrder;
import java.util.Arrays;

import static com.mbts.fix.Environment.*;
import static com.mbts.fix.Utils.checksum;
import static com.mbts.fix.Utils.fieldEnd;

@Getter
public abstract class AbstractMessage extends AbstractByteRef implements Message {

  protected abstract void writeUnmapped();
  protected abstract AbstractField msgType();
  protected abstract Tag unknownTag();

  protected long version;
  protected final byte[] bytes;

  private static final VarHandle LONG = MethodHandles.byteArrayViewVarHandle(long[].class, ByteOrder.LITTLE_ENDIAN);
  private static final int PAD = 8;  // the last 8-byte load may read past valLim

  /** positions of every SOH in [valBeg, valLim), filled by indexSoh() */
  final int[] soh = new int[MAX_MSG_LEN];
  private short[] slotOfTag;
  private int maxTag;
  private AbstractField[] slotFields;
  private AbstractGroup[] slotGroups;
  private int groupBase;
  private final StringRef listHead;  // sentinel: map() appends without a first-field branch

  final byte[] checksumBuf;
  final StringRefPool stringRefPool;
  AbstractField head, tail;
  boolean dirty;

  public AbstractMessage() {
    this.bytes = new byte[MAX_MSG_LEN + PAD];
    this.checksumBuf = new byte[3];
    this.stringRefPool = new StringRefPool(this);
    this.listHead = new StringRef(this, unknownTag());
    reset();
  }

  /** Called by the generated constructor: tag -> slot (0 unknown, 1..groupBase-1 fields, groupBase.. groups). */
  protected void tagTable(short[] slotOfTag, int maxTag, AbstractField[] fields, AbstractGroup[] groups, int groupBase) {
    this.slotOfTag = slotOfTag;
    this.maxTag = maxTag;
    this.slotFields = fields;
    this.slotGroups = groups;
    this.groupBase = groupBase;
  }

  /** Builds a generated message class's table from (tag, slot) pairs. */
  protected static short[] slotOfTag(int maxTag, short[] pairs) {
    short[] table = new short[maxTag + 1];
    for(int i = 0; i < pairs.length; i += 2) {
      table[pairs[i]] = pairs[i + 1];
    }
    return table;
  }

  @Override
  @SuppressWarnings("unchecked")
  public <M extends Message> M copy(Message from) {
    AbstractMessage that = (AbstractMessage) from;
    if(that.dirty) {
      that.write();
    }
    map(that.bytes, that.valBeg, that.valLen());
    return (M) this;
  }

  @Override
  public void reset() {
    this.head = this.tail = null;
    version++;
    dirty = true;
    stringRefPool.reset();
    valBeg = 0;
  }

  @Override
  @SuppressWarnings("unchecked")
  public <M extends Message> M write() {
    if(!mapped()) {
      msgType().version = -version;
      writeUnmapped();
    } else {
      writeMapped();
    }
    dirty = false;
    return (M) this;
  }

  protected int writeMapped() {
    AbstractField f = head.next.next;
    int offset = 0;
    do {
      offset = f.write(offset);
    } while((f = f.next).tag.tag() != 10);
    return offset;
  }

  protected void writeUnmapped(LongRef bodyLenField, int bodyLen, StringRef beginString, StringRef checksum) {
    beginString.version = -version;
    bodyLenField.version = -version;
    checksum.version = -version;
    for (int i = 0; i < stringRefPool.size(); i++) {
      int oldValLim = valLim;
      valLim = stringRefPool.at(i).write(oldValLim);
      bodyLen += (valLim - oldValLim);
    }
    bodyLenField.set(bodyLen);
    int bodyLenFieldLength = bodyLenField.tag.bytes().length + bodyLenField.newValueLength + 1;
    bodyLenField.write(valBeg - bodyLenFieldLength);
    valBeg -= bodyLenFieldLength;
    byte[] beginStringStr = beginString.newValue;
    int beginStringFieldLength = beginString.tag.bytes().length + beginStringStr.length + 1;
    beginString.write(valBeg - beginStringFieldLength);
    valBeg -= beginStringFieldLength;
    calcAndWriteCheckSum(checksum);
  }

  protected void calcAndWriteBodyLengthMapped(LongRef bodyLength, StringRef beginString) {
    int checkSumValBeg = valLim - 7;
    int newVal = checkSumValBeg - bodyLength.valLim - 1;
    bodyLength.set(newVal);
    int oldLen = bodyLength.valLen();
    int newLen = bodyLength.newValueLength;
    int offset = oldLen - newLen;
    if(offset != 0) {
      beginString.fldBeg += offset;
      beginString.valBeg += offset;
      beginString.valLim += offset;
      System.arraycopy(bytes, valBeg, bytes, valBeg + offset, bodyLength.valBeg - valBeg);
      valBeg += offset;
    }
    int newValBeg = bodyLength.valBeg + offset;
    bodyLength.valBeg = newValBeg;
    System.arraycopy(bodyLength.newValue, 0, bytes, newValBeg, bodyLength.newValueLength);
  }

  protected void calcAndWriteCheckSum(StringRef checkSum) {
    if(!mapped()) {
      valLim += 7;
    }
    int checksumFldBeg = valLim - 7;
    int checksumValBeg = valLim - 4;
    int checksumVal = checksum(bytes, valBeg, checksumFldBeg);
    int len = NumberRef.stringSize(checksumVal);
    NumberRef.chars(checksumVal, len, checksumBuf);
    byte[] tagBytes = checkSum.tag.bytes();
    System.arraycopy(tagBytes, 0, bytes, checksumFldBeg, tagBytes.length);
    Arrays.fill(bytes, checksumValBeg, checksumValBeg + 3, (byte) '0');
    System.arraycopy(checksumBuf, 0, bytes, checksumValBeg + (3 - len), len);
    bytes[valLim - 1] = (byte) FLD_CHAR;
    checkSum.valBeg = checksumValBeg;
    checkSum.valLim = checksumValBeg + 3;
    checkSum.version = this.version;
  }

  @Override
  public <M extends Message> M map(byte[] bytes, int offset, int length) {
    reset();
    valBeg = 24;
    System.arraycopy(bytes, offset, this.bytes, valBeg, length);
    valLim = valBeg + length;
    return map();
  }

  /** One pass over the message, 8 bytes at a time (SWAR): records the position of every SOH. */
  private int indexSoh() {
    int n = 0;
    for(int i = valBeg; i < valLim; i += 8) {
      long x = (long) LONG.get(bytes, i) ^ 0x0101010101010101L;  // SOH bytes become 0
      long m = ~(((x & 0x7F7F7F7F7F7F7F7FL) + 0x7F7F7F7F7F7F7F7FL) | x) & 0x8080808080808080L;  // exact zero bytes
      int rem = valLim - i;
      if(rem < 8) {
        m &= (1L << (rem << 3)) - 1;
      }
      while(m != 0) {
        soh[n++] = i + (Long.numberOfTrailingZeros(m) >>> 3);
        m &= m - 1;
      }
    }
    return n;
  }

  // No branch on the tag digits: SWAR finds '=' and converts the tag, one table load gives the slot (a field, a
  // group, or 0 for the next unknown-pool entry), plain stores map the field and append it after a sentinel.
  // Input is assumed to be well-formed FIX; tags and framing are not validated.
  @SuppressWarnings("unchecked")
  private <M extends Message> M map() {
    final int n = indexSoh();
    final byte[] b = bytes;
    final StringRefPool pool = stringRefPool;
    AbstractField tail = listHead;
    int fldBeg = valBeg;
    for(int k = 0; k < n; k++) {
      final int valLim = soh[k];
      final long w = (long) LONG.get(b, fldBeg);
      final long x = w ^ 0x3D3D3D3D3D3D3D3DL;  // '=' bytes become 0
      final long z = (x - 0x0101010101010101L) & ~x & 0x8080808080808080L;
      AbstractField f;
      if(z == 0) {
        f = unknownField(fldBeg, valLim);  // tag longer than 7 characters
      } else {
        final int len = Long.numberOfTrailingZeros(z) >>> 3;
        // digits to the top bytes, leading zeros below; borrows from bytes after '=' are shifted out
        long d = ((w - 0x3030303030303030L) << ((8 - len) * 8 - 1)) << 1;
        d = (d * 10 + (d >>> 8)) & 0x00FF00FF00FF00FFL;
        d = (d * 100 + (d >>> 16)) & 0x0000FFFF0000FFFFL;
        d = (d * 10000 + (d >>> 32)) & 0xFFFFFFFFL;
        final int tag = d <= maxTag ? (int) d : 0;
        final int slot = slotOfTag[tag];
        if(slot >= groupBase) {
          f = (AbstractField) slotGroups[slot - groupBase].map(tag, fldBeg);
        } else {
          if(slot != 0) {  // measured: C2 compiles this faster than a ternary select
            f = slotFields[slot];
          } else {
            f = pool.at(pool.pointer++);
          }
          f.fldBeg = fldBeg;
          f.valBeg = fldBeg + len + 1;
          f.valLim = valLim;
          f.version = version;
          f.hash = 0;
          f.unset = false;
          f.parsed = false;
        }
      }
      tail.next = f;
      f.prev = tail;
      tail = f;
      fldBeg = valLim + 1;
    }
    tail.next = null;
    if(n > 0) {
      head = listHead.next;
      head.prev = null;
      this.tail = tail;
    }
    dirty = false;
    return (M) this;
  }

  @Override
  public boolean mapped() {
    return head != null;
  }

  public StringRef unknownField(int ix) {
    int eq = ix;
    while (bytes[eq] != '=') {
      eq++;
    }
    return unknownField(ix, fieldEnd(bytes, eq));
  }

  StringRef unknownField(int ix, int valLim) {
    StringRef aField = stringRefPool.next();
    aField.tag = unknownTag();
    aField.fldBeg = ix;
    int eq = ix;
    while (bytes[eq] != '=') {
      eq++;
    }
    aField.valBeg = eq + 1;
    aField.valLim = valLim;
    aField.version = version;
    return aField;
  }

  @Override
  public String toString() {
    return "N/A";
  }

  @Override
  public String toDebugFixString() {
    if(dirty) {
      write();
    }
    if(valLen() < 1) {
      return "";
    }
    return new String(bytes, valBeg, valLen()).replaceAll(FLD_STR, "|");
  }
}
