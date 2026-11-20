package com.mbts.fix.gen.field;

import com.mbts.fix.gen.FixTag;
import com.mbts.fix.api.*;
import com.mbts.fix.message.*;

public class CxlRejReason extends LongRef {

  public static final long ORIGORDMODTIME = 5;
  public static final long UNKNOWN_ORDER = 1;
  public static final long BROKER = 2;
  public static final long TOO_LATE_TO_CANCEL = 0;
  public static final long UNABLE_TO_PROCESS_ORDER_MASS_CANCEL_REQUEST = 4;
  public static final long ORDER_ALREADY_IN_PENDING_CANCEL_OR_PENDING_REPLACE_STATUS = 3;
  public static final long OTHER = 99;
  public static final long DUPLICATE_CLORDID = 6;

  public CxlRejReason(Message message) {
    super(message, FixTag.cxlRejReason);
  }

  public static long value(byte[] bytes, int valBeg) {
    return switch(bytes[valBeg]) {
      case 48 -> TOO_LATE_TO_CANCEL;
      case 49 -> UNKNOWN_ORDER;
      case 50 -> BROKER;
      case 51 -> ORDER_ALREADY_IN_PENDING_CANCEL_OR_PENDING_REPLACE_STATUS;
      case 52 -> UNABLE_TO_PROCESS_ORDER_MASS_CANCEL_REQUEST;
      case 53 -> ORIGORDMODTIME;
      case 54 -> DUPLICATE_CLORDID;
      case 57 -> OTHER;
      default -> throw new RuntimeException("value");
    };
  }
}