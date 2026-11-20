package com.mbts.fix.gen.field;

import com.mbts.fix.gen.FixTag;
import com.mbts.fix.api.*;
import com.mbts.fix.message.*;

public class OrderRestrictions extends StringRef {

  public static final String PROGRAM_TRADE = "1";
  public static final String EXTERNAL_INTER_CONNECTED_MARKET_LINKAGE = "9";
  public static final String NON_INDEX_ARBITRAGE = "3";
  public static final String INDEX_ARBITRAGE = "2";
  public static final String ACTING_AS_MARKET_MAKER_OR_SPECIALIST_IN_THE_UNDERLYING_SECURITY_OF_A_DERIVATIVE_SECURITY = "6";
  public static final String ACTING_AS_MARKET_MAKER_OR_SPECIALIST_IN_THE_SECURITY = "5";
  public static final String EXTERNAL_MARKET_PARTICIPANT = "8";
  public static final String COMPETING_MARKET_MAKER = "4";
  public static final String FOREIGN_ENTITY = "7";
  public static final String RISKLESS_ARBITRAGE = "A";

  public OrderRestrictions(Message message) {
    super(message, FixTag.orderRestrictions);
  }

  public static String value(byte[] bytes, int valBeg) {
    return switch(bytes[valBeg]) {
      case 49 -> PROGRAM_TRADE;
      case 50 -> INDEX_ARBITRAGE;
      case 51 -> NON_INDEX_ARBITRAGE;
      case 52 -> COMPETING_MARKET_MAKER;
      case 53 -> ACTING_AS_MARKET_MAKER_OR_SPECIALIST_IN_THE_SECURITY;
      case 54 -> ACTING_AS_MARKET_MAKER_OR_SPECIALIST_IN_THE_UNDERLYING_SECURITY_OF_A_DERIVATIVE_SECURITY;
      case 55 -> FOREIGN_ENTITY;
      case 56 -> EXTERNAL_MARKET_PARTICIPANT;
      case 57 -> EXTERNAL_INTER_CONNECTED_MARKET_LINKAGE;
      case 65 -> RISKLESS_ARBITRAGE;
      default -> throw new RuntimeException("value");
    };
  }
}