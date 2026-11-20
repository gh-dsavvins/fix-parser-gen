package com.mbts.fix.gen.field;

import com.mbts.fix.gen.FixTag;
import com.mbts.fix.api.*;
import com.mbts.fix.message.*;

public class IOIQualifier extends StringRef {

  public static final String IN_TOUCH_WITH = "I";
  public static final String PORTFOLIO_SHOWN = "S";
  public static final String TAKING_A_POSITION = "P";
  public static final String THROUGH_THE_DAY = "T";
  public static final String ALL_OR_NONE = "A";
  public static final String MORE_BEHIND = "M";
  public static final String PRE_OPEN = "Z";
  public static final String LIMIT = "L";
  public static final String VERSUS = "V";
  public static final String VWAP = "D";
  public static final String READY_TO_TRADE = "R";
  public static final String CROSSING_OPPORTUNITY = "X";
  public static final String AT_THE_OPEN = "O";
  public static final String AT_THE_MARKET = "Q";
  public static final String AT_THE_CLOSE = "C";
  public static final String INDICATION = "W";
  public static final String MARKET_ON_CLOSE = "B";
  public static final String AT_THE_MIDPOINT = "Y";

  public IOIQualifier(Message message) {
    super(message, FixTag.iOIQualifier);
  }

  public static String value(byte[] bytes, int valBeg) {
    return switch(bytes[valBeg]) {
      case 65 -> ALL_OR_NONE;
      case 66 -> MARKET_ON_CLOSE;
      case 67 -> AT_THE_CLOSE;
      case 68 -> VWAP;
      case 73 -> IN_TOUCH_WITH;
      case 76 -> LIMIT;
      case 77 -> MORE_BEHIND;
      case 79 -> AT_THE_OPEN;
      case 80 -> TAKING_A_POSITION;
      case 81 -> AT_THE_MARKET;
      case 82 -> READY_TO_TRADE;
      case 83 -> PORTFOLIO_SHOWN;
      case 84 -> THROUGH_THE_DAY;
      case 86 -> VERSUS;
      case 87 -> INDICATION;
      case 88 -> CROSSING_OPPORTUNITY;
      case 89 -> AT_THE_MIDPOINT;
      case 90 -> PRE_OPEN;
      default -> throw new RuntimeException("value");
    };
  }
}