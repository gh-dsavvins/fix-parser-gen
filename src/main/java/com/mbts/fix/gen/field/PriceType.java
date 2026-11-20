package com.mbts.fix.gen.field;

import com.mbts.fix.gen.FixTag;
import com.mbts.fix.api.*;
import com.mbts.fix.message.*;

public class PriceType extends LongRef {

  public static final long FIXED_CABINET_TRADE_PRICE = 10;
  public static final long PER_UNIT = 2;
  public static final long FIXED_AMOUNT = 3;
  public static final long PERCENTAGE = 1;
  public static final long TED_PRICE = 7;
  public static final long YIELD = 9;
  public static final long PREMIUM_PERCENTAGE_POINTS_OVER_PAR = 5;
  public static final long SPREAD = 6;
  public static final long VARIABLE_CABINET_TRADE_PRICE = 11;
  public static final long TED_YIELD = 8;
  public static final long DISCOUNT_PERCENTAGE_POINTS_BELOW_PAR = 4;

  public PriceType(Message message) {
    super(message, FixTag.priceType);
  }

  public static long value(byte[] bytes, int valBeg) {
    return switch(bytes[valBeg]) {
      case 49 -> 
      switch(bytes[valBeg + 1]) {
        case '' -> PERCENTAGE;
        case 48 -> FIXED_CABINET_TRADE_PRICE;
        case 49 -> VARIABLE_CABINET_TRADE_PRICE;
        default -> throw new RuntimeException("value");
      };
      case 50 -> PER_UNIT;
      case 51 -> FIXED_AMOUNT;
      case 52 -> DISCOUNT_PERCENTAGE_POINTS_BELOW_PAR;
      case 53 -> PREMIUM_PERCENTAGE_POINTS_OVER_PAR;
      case 54 -> SPREAD;
      case 55 -> TED_PRICE;
      case 56 -> TED_YIELD;
      case 57 -> YIELD;
      default -> throw new RuntimeException("value");
    };
  }
}