package com.mbts.fix.gen.field;

import com.mbts.fix.gen.FixTag;
import com.mbts.fix.api.*;
import com.mbts.fix.message.*;

public class TradeCondition extends StringRef {

  public static final String SELLER = "L";
  public static final String OPENING = "E";
  public static final String SOLD = "M";
  public static final String CASH_TRADE = "C";
  public static final String IMBALANCE_MORE_SELLERS = "Q";
  public static final String STOPPED_STOCK = "N";
  public static final String CASH = "A";
  public static final String SOLD_LAST = "I";
  public static final String INTRADAY_TRADE_DETAIL = "F";
  public static final String RULE_127_TRADE = "G";
  public static final String NEXT_DAY_TRADE = "J";
  public static final String IMBALANCE_MORE_BUYERS = "P";
  public static final String RULE_155_TRADE = "H";
  public static final String OPENING_PRICE = "R";
  public static final String NEXT_DAY = "D";
  public static final String AVERAGE_PRICE_TRADE = "B";
  public static final String OPENED = "K";

  public TradeCondition(Message message) {
    super(message, FixTag.tradeCondition);
  }

  public static String value(byte[] bytes, int valBeg) {
    return switch(bytes[valBeg]) {
      case 65 -> CASH;
      case 66 -> AVERAGE_PRICE_TRADE;
      case 67 -> CASH_TRADE;
      case 68 -> NEXT_DAY;
      case 69 -> OPENING;
      case 70 -> INTRADAY_TRADE_DETAIL;
      case 71 -> RULE_127_TRADE;
      case 72 -> RULE_155_TRADE;
      case 73 -> SOLD_LAST;
      case 74 -> NEXT_DAY_TRADE;
      case 75 -> OPENED;
      case 76 -> SELLER;
      case 77 -> SOLD;
      case 78 -> STOPPED_STOCK;
      case 80 -> IMBALANCE_MORE_BUYERS;
      case 81 -> IMBALANCE_MORE_SELLERS;
      case 82 -> OPENING_PRICE;
      default -> throw new RuntimeException("value");
    };
  }
}