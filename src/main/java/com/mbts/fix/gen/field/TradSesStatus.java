package com.mbts.fix.gen.field;

import com.mbts.fix.gen.FixTag;
import com.mbts.fix.api.*;
import com.mbts.fix.message.*;

public class TradSesStatus extends LongRef {

  public static final long PRE_CLOSE = 5;
  public static final long REQUEST_REJECTED = 6;
  public static final long UNKNOWN = 0;
  public static final long HALTED = 1;
  public static final long OPEN = 2;
  public static final long CLOSED = 3;
  public static final long PRE_OPEN = 4;

  public TradSesStatus(Message message) {
    super(message, FixTag.tradSesStatus);
  }

  public static long value(byte[] bytes, int valBeg) {
    return switch(bytes[valBeg]) {
      case 48 -> UNKNOWN;
      case 49 -> HALTED;
      case 50 -> OPEN;
      case 51 -> CLOSED;
      case 52 -> PRE_OPEN;
      case 53 -> PRE_CLOSE;
      case 54 -> REQUEST_REJECTED;
      default -> throw new RuntimeException("value");
    };
  }
}