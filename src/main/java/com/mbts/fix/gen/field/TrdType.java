package com.mbts.fix.gen.field;

import com.mbts.fix.gen.FixTag;
import com.mbts.fix.api.*;
import com.mbts.fix.message.*;

public class TrdType extends LongRef {

  public static final long WEIGHTED_AVERAGE_PRICE_TRADE = 6;
  public static final long AFTER_HOURS_TRADE = 10;
  public static final long BLOCK_TRADE = 1;
  public static final long BUNCHED_TRADE = 7;
  public static final long T_TRADE = 5;
  public static final long PRIOR_REFERENCE_PRICE_TRADE = 9;
  public static final long EFP = 2;
  public static final long LATE_TRADE = 4;
  public static final long LATE_BUNCHED_TRADE = 8;
  public static final long TRANSFER = 3;
  public static final long REGULAR_TRADE = 0;

  public TrdType(Message message) {
    super(message, FixTag.trdType);
  }

  public static long value(byte[] bytes, int valBeg) {
    return switch(bytes[valBeg]) {
      case 48 -> REGULAR_TRADE;
      case 49 -> 
      switch(bytes[valBeg + 1]) {
        case '' -> BLOCK_TRADE;
        case 48 -> AFTER_HOURS_TRADE;
        default -> throw new RuntimeException("value");
      };
      case 50 -> EFP;
      case 51 -> TRANSFER;
      case 52 -> LATE_TRADE;
      case 53 -> T_TRADE;
      case 54 -> WEIGHTED_AVERAGE_PRICE_TRADE;
      case 55 -> BUNCHED_TRADE;
      case 56 -> LATE_BUNCHED_TRADE;
      case 57 -> PRIOR_REFERENCE_PRICE_TRADE;
      default -> throw new RuntimeException("value");
    };
  }
}