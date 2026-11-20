package com.mbts.fix.gen.field;

import com.mbts.fix.gen.FixTag;
import com.mbts.fix.api.*;
import com.mbts.fix.message.*;

public class CollInquiryResult extends LongRef {

  public static final long INVALID_OR_UNKNOWN_INSTRUMENT = 1;
  public static final long INVALID_OR_UNKNOWN_COLLATERAL_TYPE = 2;
  public static final long NO_COLLATERAL_FOUND_FOR_THE_ORDER_SPECIFIED = 7;
  public static final long UNAUTHORIZED_FOR_COLLATERAL_INQUIRY = 9;
  public static final long INVALID_DESTINATION_REQUESTED = 5;
  public static final long INVALID_PARTIES = 3;
  public static final long NO_COLLATERAL_FOUND_FOR_THE_TRADE_SPECIFIED = 6;
  public static final long OTHER = 99;
  public static final long INVALID_TRANSPORT_TYPE_REQUESTED = 4;
  public static final long SUCCESSFUL = 0;
  public static final long COLLATERAL_INQUIRY_TYPE_NOT_SUPPORTED = 8;

  public CollInquiryResult(Message message) {
    super(message, FixTag.collInquiryResult);
  }

  public static long value(byte[] bytes, int valBeg) {
    return switch(bytes[valBeg]) {
      case 48 -> SUCCESSFUL;
      case 49 -> INVALID_OR_UNKNOWN_INSTRUMENT;
      case 50 -> INVALID_OR_UNKNOWN_COLLATERAL_TYPE;
      case 51 -> INVALID_PARTIES;
      case 52 -> INVALID_TRANSPORT_TYPE_REQUESTED;
      case 53 -> INVALID_DESTINATION_REQUESTED;
      case 54 -> NO_COLLATERAL_FOUND_FOR_THE_TRADE_SPECIFIED;
      case 55 -> NO_COLLATERAL_FOUND_FOR_THE_ORDER_SPECIFIED;
      case 56 -> COLLATERAL_INQUIRY_TYPE_NOT_SUPPORTED;
      case 57 -> 
      switch(bytes[valBeg + 1]) {
        case '' -> UNAUTHORIZED_FOR_COLLATERAL_INQUIRY;
        case 57 -> OTHER;
        default -> throw new RuntimeException("value");
      };
      default -> throw new RuntimeException("value");
    };
  }
}