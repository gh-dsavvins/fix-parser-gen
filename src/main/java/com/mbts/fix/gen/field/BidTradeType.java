package com.mbts.fix.gen.field;

import com.mbts.fix.gen.FixTag;
import com.mbts.fix.api.*;
import com.mbts.fix.message.*;

public class BidTradeType extends StringRef {

  public static final String VWAP_GUARANTEE = "G";
  public static final String GUARANTEED_CLOSE = "J";
  public static final String RISK_TRADE = "R";
  public static final String AGENCY = "A";

  public BidTradeType(Message message) {
    super(message, FixTag.bidTradeType);
  }

  public static String value(byte[] bytes, int valBeg) {
    return switch(bytes[valBeg]) {
      case 65 -> AGENCY;
      case 71 -> VWAP_GUARANTEE;
      case 74 -> GUARANTEED_CLOSE;
      case 82 -> RISK_TRADE;
      default -> throw new RuntimeException("value");
    };
  }
}