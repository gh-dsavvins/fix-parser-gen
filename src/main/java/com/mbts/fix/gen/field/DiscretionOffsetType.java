package com.mbts.fix.gen.field;

import com.mbts.fix.gen.FixTag;
import com.mbts.fix.api.*;
import com.mbts.fix.message.*;

public class DiscretionOffsetType extends LongRef {

  public static final long TICKS = 2;
  public static final long BASIS_POINTS = 1;
  public static final long PRICE_TIER = 3;
  public static final long PRICE = 0;

  public DiscretionOffsetType(Message message) {
    super(message, FixTag.discretionOffsetType);
  }

  public static long value(byte[] bytes, int valBeg) {
    return switch(bytes[valBeg]) {
      case 48 -> PRICE;
      case 49 -> BASIS_POINTS;
      case 50 -> TICKS;
      case 51 -> PRICE_TIER;
      default -> throw new RuntimeException("value");
    };
  }
}