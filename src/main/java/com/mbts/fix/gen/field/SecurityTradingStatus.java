package com.mbts.fix.gen.field;

import com.mbts.fix.gen.FixTag;
import com.mbts.fix.api.*;
import com.mbts.fix.message.*;

public class SecurityTradingStatus extends LongRef {

  public static final long UNKNOWN_OR_INVALID = 20;
  public static final long NEW_PRICE_INDICATION = 15;
  public static final long READY_TO_TRADE = 17;
  public static final long PRICE_INDICATION = 5;
  public static final long ITS_PRE_OPENING = 14;
  public static final long TRADING_HALT = 2;
  public static final long NOT_TRADED_ON_THIS_MARKET = 19;
  public static final long MARKET_IMBALANCE_SELL = 8;
  public static final long MARKET_ON_CLOSE_IMBALANCE_SELL = 10;
  public static final long PRE_OPEN = 21;
  public static final long OPENING_ROTATION = 22;
  public static final long NO_OPEN_NO_RESUME = 4;
  public static final long NO_MARKET_IMBALANCE = 12;
  public static final long NO_MARKET_ON_CLOSE_IMBALANCE = 13;
  public static final long MARKET_ON_CLOSE_IMBALANCE_BUY = 9;
  public static final long MARKET_IMBALANCE_BUY = 7;
  public static final long TRADE_DISSEMINATION_TIME = 16;
  public static final long NOT_AVAILABLE_FOR_TRADING = 18;
  public static final long FAST_MARKET = 23;
  public static final long OPENING_DELAY = 1;
  public static final long TRADING_RANGE_INDICATION = 6;
  public static final long RESUME = 3;

  public SecurityTradingStatus(Message message) {
    super(message, FixTag.securityTradingStatus);
  }

  public static long value(byte[] bytes, int valBeg) {
    return switch(bytes[valBeg]) {
      case 49 -> 
      switch(bytes[valBeg + 1]) {
        case '' -> OPENING_DELAY;
        case 48 -> MARKET_ON_CLOSE_IMBALANCE_SELL;
        case 50 -> NO_MARKET_IMBALANCE;
        case 51 -> NO_MARKET_ON_CLOSE_IMBALANCE;
        case 52 -> ITS_PRE_OPENING;
        case 53 -> NEW_PRICE_INDICATION;
        case 54 -> TRADE_DISSEMINATION_TIME;
        case 55 -> READY_TO_TRADE;
        case 56 -> NOT_AVAILABLE_FOR_TRADING;
        case 57 -> NOT_TRADED_ON_THIS_MARKET;
        default -> throw new RuntimeException("value");
      };
      case 50 -> 
      switch(bytes[valBeg + 1]) {
        case '' -> TRADING_HALT;
        case 48 -> UNKNOWN_OR_INVALID;
        case 49 -> PRE_OPEN;
        case 50 -> OPENING_ROTATION;
        case 51 -> FAST_MARKET;
        default -> throw new RuntimeException("value");
      };
      case 51 -> RESUME;
      case 52 -> NO_OPEN_NO_RESUME;
      case 53 -> PRICE_INDICATION;
      case 54 -> TRADING_RANGE_INDICATION;
      case 55 -> MARKET_IMBALANCE_BUY;
      case 56 -> MARKET_IMBALANCE_SELL;
      case 57 -> MARKET_ON_CLOSE_IMBALANCE_BUY;
      default -> throw new RuntimeException("value");
    };
  }
}