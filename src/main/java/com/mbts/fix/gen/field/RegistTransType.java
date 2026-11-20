package com.mbts.fix.gen.field;

import com.mbts.fix.gen.FixTag;
import com.mbts.fix.api.*;
import com.mbts.fix.message.*;

public class RegistTransType extends StringRef {

  public static final String REPLACE = "1";
  public static final String NEW = "0";
  public static final String CANCEL = "2";

  public RegistTransType(Message message) {
    super(message, FixTag.registTransType);
  }

  public static String value(byte[] bytes, int valBeg) {
    return switch(bytes[valBeg]) {
      case 48 -> NEW;
      case 49 -> REPLACE;
      case 50 -> CANCEL;
      default -> throw new RuntimeException("value");
    };
  }
}