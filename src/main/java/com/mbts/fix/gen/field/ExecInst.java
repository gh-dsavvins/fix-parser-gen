package com.mbts.fix.gen.field;

import com.mbts.fix.gen.FixTag;
import com.mbts.fix.api.*;
import com.mbts.fix.message.*;

public class ExecInst extends StringRef {

  public static final String SUSPEND = "S";
  public static final String TRY_TO_STOP = "Y";
  public static final String NETTING = "V";
  public static final String NOT_HELD = "1";
  public static final String OPENING_PEG = "O";
  public static final String CANCEL_ON_SYSTEM_FAILURE = "Q";
  public static final String CALL_FIRST = "C";
  public static final String STAY_ON_BIDSIDE = "9";
  public static final String CANCEL_IF_NOT_BEST = "Z";
  public static final String REINSTATE_ON_TRADING_HALT = "J";
  public static final String PEG_TO_LIMIT_PRICE = "d";
  public static final String TRAILING_STOP_PEG = "a";
  public static final String NO_CROSS = "A";
  public static final String LAST_PEG = "L";
  public static final String TRADE_ALONG = "X";
  public static final String PEG_TO_VWAP = "W";
  public static final String PRIMARY_PEG = "R";
  public static final String TRY_TO_SCALE = "8";
  public static final String STAY_ON_OFFERSIDE = "0";
  public static final String HELD = "5";
  public static final String MID_PRICE_PEG = "M";
  public static final String REINSTATE_ON_SYSTEM_FAILURE = "H";
  public static final String CANCEL_ON_TRADING_HALT = "K";
  public static final String WORK_TO_TARGET_STRATEGY = "e";
  public static final String NON_NEGOTIABLE = "N";
  public static final String WORK = "2";
  public static final String GO_ALONG = "3";
  public static final String DO_NOT_REDUCE = "F";
  public static final String STRICT_SCALE = "7";
  public static final String IGNORE_PRICE_VALIDITY_CHECKS = "c";
  public static final String PERCENT_OF_VOLUME = "D";
  public static final String DO_NOT_INCREASE = "E";
  public static final String ALL_OR_NONE = "G";
  public static final String MARKET_PEG = "P";
  public static final String CUSTOMER_DISPLAY_INSTRUCTION = "U";
  public static final String OK_TO_CROSS = "B";
  public static final String PARTICIPATE_DONT_INITIATE = "6";
  public static final String INSTITUTIONS_ONLY = "I";
  public static final String STRICT_LIMIT = "b";
  public static final String OVER_THE_DAY = "4";

  public ExecInst(Message message) {
    super(message, FixTag.execInst);
  }

  public static String value(byte[] bytes, int valBeg) {
    return switch(bytes[valBeg]) {
      case 48 -> STAY_ON_OFFERSIDE;
      case 49 -> NOT_HELD;
      case 50 -> WORK;
      case 51 -> GO_ALONG;
      case 52 -> OVER_THE_DAY;
      case 53 -> HELD;
      case 54 -> PARTICIPATE_DONT_INITIATE;
      case 55 -> STRICT_SCALE;
      case 56 -> TRY_TO_SCALE;
      case 57 -> STAY_ON_BIDSIDE;
      case 65 -> NO_CROSS;
      case 66 -> OK_TO_CROSS;
      case 67 -> CALL_FIRST;
      case 68 -> PERCENT_OF_VOLUME;
      case 69 -> DO_NOT_INCREASE;
      case 70 -> DO_NOT_REDUCE;
      case 71 -> ALL_OR_NONE;
      case 72 -> REINSTATE_ON_SYSTEM_FAILURE;
      case 73 -> INSTITUTIONS_ONLY;
      case 74 -> REINSTATE_ON_TRADING_HALT;
      case 75 -> CANCEL_ON_TRADING_HALT;
      case 76 -> LAST_PEG;
      case 77 -> MID_PRICE_PEG;
      case 78 -> NON_NEGOTIABLE;
      case 79 -> OPENING_PEG;
      case 80 -> MARKET_PEG;
      case 81 -> CANCEL_ON_SYSTEM_FAILURE;
      case 82 -> PRIMARY_PEG;
      case 83 -> SUSPEND;
      case 85 -> CUSTOMER_DISPLAY_INSTRUCTION;
      case 86 -> NETTING;
      case 87 -> PEG_TO_VWAP;
      case 88 -> TRADE_ALONG;
      case 89 -> TRY_TO_STOP;
      case 90 -> CANCEL_IF_NOT_BEST;
      case 97 -> TRAILING_STOP_PEG;
      case 98 -> STRICT_LIMIT;
      case 99 -> IGNORE_PRICE_VALIDITY_CHECKS;
      case 100 -> PEG_TO_LIMIT_PRICE;
      case 101 -> WORK_TO_TARGET_STRATEGY;
      default -> throw new RuntimeException("value");
    };
  }
}