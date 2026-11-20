package com.mbts.fix.gen.field;

import com.mbts.fix.gen.FixTag;
import com.mbts.fix.api.*;
import com.mbts.fix.message.*;

public class DKReason extends StringRef {

  public static final String OTHER = "Z";
  public static final String PRICE_EXCEEDS_LIMIT = "E";
  public static final String CALCULATION_DIFFERENCE = "F";
  public static final String WRONG_SIDE = "B";
  public static final String NO_MATCHING_ORDER = "D";
  public static final String QUANTITY_EXCEEDS_ORDER = "C";
  public static final String UNKNOWN_SYMBOL = "A";

  public DKReason(Message message) {
    super(message, FixTag.dKReason);
  }

  public static String value(byte[] bytes, int valBeg) {
    return switch(bytes[valBeg]) {
      case 65 -> UNKNOWN_SYMBOL;
      case 66 -> WRONG_SIDE;
      case 67 -> QUANTITY_EXCEEDS_ORDER;
      case 68 -> NO_MATCHING_ORDER;
      case 69 -> PRICE_EXCEEDS_LIMIT;
      case 70 -> CALCULATION_DIFFERENCE;
      case 90 -> OTHER;
      default -> throw new RuntimeException("value");
    };
  }
}