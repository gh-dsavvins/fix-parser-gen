package com.mbts.fix.gen.field;

import com.mbts.fix.gen.FixTag;
import com.mbts.fix.api.*;
import com.mbts.fix.message.*;

public class MDReqRejReason extends StringRef {

  public static final String INSUFFICIENT_PERMISSIONS = "3";
  public static final String UNSUPPORTED_MARKETDEPTH = "5";
  public static final String UNSUPPORTED_MDENTRYTYPE = "8";
  public static final String UNSUPPORTED_OPENCLOSESETTLEFLAG = "B";
  public static final String DUPLICATE_MDREQID = "1";
  public static final String UNSUPPORTED_MDIMPLICITDELETE = "C";
  public static final String UNKNOWN_SYMBOL = "0";
  public static final String UNSUPPORTED_TRADINGSESSIONID = "9";
  public static final String UNSUPPORTED_AGGREGATEDBOOK = "7";
  public static final String UNSUPPORTED_MDUPDATETYPE = "6";
  public static final String INSUFFICIENT_BANDWIDTH = "2";
  public static final String UNSUPPORTED_SCOPE = "A";
  public static final String UNSUPPORTED_SUBSCRIPTIONREQUESTTYPE = "4";

  public MDReqRejReason(Message message) {
    super(message, FixTag.mDReqRejReason);
  }

  public static String value(byte[] bytes, int valBeg) {
    return switch(bytes[valBeg]) {
      case 48 -> UNKNOWN_SYMBOL;
      case 49 -> DUPLICATE_MDREQID;
      case 50 -> INSUFFICIENT_BANDWIDTH;
      case 51 -> INSUFFICIENT_PERMISSIONS;
      case 52 -> UNSUPPORTED_SUBSCRIPTIONREQUESTTYPE;
      case 53 -> UNSUPPORTED_MARKETDEPTH;
      case 54 -> UNSUPPORTED_MDUPDATETYPE;
      case 55 -> UNSUPPORTED_AGGREGATEDBOOK;
      case 56 -> UNSUPPORTED_MDENTRYTYPE;
      case 57 -> UNSUPPORTED_TRADINGSESSIONID;
      case 65 -> UNSUPPORTED_SCOPE;
      case 66 -> UNSUPPORTED_OPENCLOSESETTLEFLAG;
      case 67 -> UNSUPPORTED_MDIMPLICITDELETE;
      default -> throw new RuntimeException("value");
    };
  }
}