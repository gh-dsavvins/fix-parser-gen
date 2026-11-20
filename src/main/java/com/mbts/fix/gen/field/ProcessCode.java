package com.mbts.fix.gen.field;

import com.mbts.fix.gen.FixTag;
import com.mbts.fix.api.*;
import com.mbts.fix.message.*;

public class ProcessCode extends StringRef {

  public static final String SOFT_DOLLAR = "1";
  public static final String PLAN_SPONSOR = "6";
  public static final String REGULAR = "0";
  public static final String SOFT_DOLLAR_STEP_IN = "4";
  public static final String STEP_IN = "2";
  public static final String STEP_OUT = "3";
  public static final String SOFT_DOLLAR_STEP_OUT = "5";

  public ProcessCode(Message message) {
    super(message, FixTag.processCode);
  }

  public static String value(byte[] bytes, int valBeg) {
    return switch(bytes[valBeg]) {
      case 48 -> REGULAR;
      case 49 -> SOFT_DOLLAR;
      case 50 -> STEP_IN;
      case 51 -> STEP_OUT;
      case 52 -> SOFT_DOLLAR_STEP_IN;
      case 53 -> SOFT_DOLLAR_STEP_OUT;
      case 54 -> PLAN_SPONSOR;
      default -> throw new RuntimeException("value");
    };
  }
}