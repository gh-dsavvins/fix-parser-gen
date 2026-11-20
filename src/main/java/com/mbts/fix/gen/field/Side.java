package com.mbts.fix.gen.field;

import com.mbts.fix.gen.FixTag;
import com.mbts.fix.api.*;
import com.mbts.fix.message.*;

public class Side extends StringRef {

  public static final String AS_DEFINED = "B";
  public static final String UNDISCLOSED = "7";
  public static final String BUY = "1";
  public static final String SELL = "2";
  public static final String SELL_PLUS = "4";
  public static final String REDEEM = "E";
  public static final String BORROW = "G";
  public static final String CROSS_SHORT = "9";
  public static final String LEND = "F";
  public static final String CROSS = "8";
  public static final String SUBSCRIBE = "D";
  public static final String CROSS_SHORT_EXEMPT = "A";
  public static final String BUY_MINUS = "3";
  public static final String OPPOSITE = "C";
  public static final String SELL_SHORT_EXEMPT = "6";
  public static final String SELL_SHORT = "5";

  public Side(Message message) {
    super(message, FixTag.side);
  }

  public static String value(byte[] bytes, int valBeg) {
    return switch(bytes[valBeg]) {
      case 49 -> BUY;
      case 50 -> SELL;
      case 51 -> BUY_MINUS;
      case 52 -> SELL_PLUS;
      case 53 -> SELL_SHORT;
      case 54 -> SELL_SHORT_EXEMPT;
      case 55 -> UNDISCLOSED;
      case 56 -> CROSS;
      case 57 -> CROSS_SHORT;
      case 65 -> CROSS_SHORT_EXEMPT;
      case 66 -> AS_DEFINED;
      case 67 -> OPPOSITE;
      case 68 -> SUBSCRIBE;
      case 69 -> REDEEM;
      case 70 -> LEND;
      case 71 -> BORROW;
      default -> throw new RuntimeException("value");
    };
  }
}