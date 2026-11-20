package com.mbts.fix.gen.field;

import com.mbts.fix.gen.FixTag;
import com.mbts.fix.api.*;
import com.mbts.fix.message.*;

public class QuoteRequestRejectReason extends LongRef {

  public static final long TOO_LATE_TO_ENTER = 4;
  public static final long NO_MATCH_FOR_INQUIRY = 7;
  public static final long UNKNOWN_SYMBOL = 1;
  public static final long QUOTE_REQUEST_EXCEEDS_LIMIT = 3;
  public static final long INVALID_PRICE = 5;
  public static final long PASS = 10;
  public static final long OTHER = 99;
  public static final long EXCHANGE = 2;
  public static final long NOT_AUTHORIZED_TO_REQUEST_QUOTE = 6;
  public static final long NO_INVENTORY = 9;
  public static final long NO_MARKET_FOR_INSTRUMENT = 8;

  public QuoteRequestRejectReason(Message message) {
    super(message, FixTag.quoteRequestRejectReason);
  }

  public static long value(byte[] bytes, int valBeg) {
    return switch(bytes[valBeg]) {
      case 49 -> 
      switch(bytes[valBeg + 1]) {
        case '' -> UNKNOWN_SYMBOL;
        case 48 -> PASS;
        default -> throw new RuntimeException("value");
      };
      case 50 -> EXCHANGE;
      case 51 -> QUOTE_REQUEST_EXCEEDS_LIMIT;
      case 52 -> TOO_LATE_TO_ENTER;
      case 53 -> INVALID_PRICE;
      case 54 -> NOT_AUTHORIZED_TO_REQUEST_QUOTE;
      case 55 -> NO_MATCH_FOR_INQUIRY;
      case 56 -> NO_MARKET_FOR_INSTRUMENT;
      case 57 -> 
      switch(bytes[valBeg + 1]) {
        case '' -> NO_INVENTORY;
        case 57 -> OTHER;
        default -> throw new RuntimeException("value");
      };
      default -> throw new RuntimeException("value");
    };
  }
}