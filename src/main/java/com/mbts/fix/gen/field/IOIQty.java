package com.mbts.fix.gen.field;

import com.mbts.fix.gen.FixTag;
import com.mbts.fix.api.*;
import com.mbts.fix.message.*;

public class IOIQty extends StringRef {

  public static final String LARGE = "L";
  public static final String SMALL = "S";
  public static final String MEDIUM = "M";

  public IOIQty(Message message) {
    super(message, FixTag.iOIQty);
  }

  public static String value(byte[] bytes, int valBeg) {
    return switch(bytes[valBeg]) {
      case 76 -> LARGE;
      case 77 -> MEDIUM;
      case 83 -> SMALL;
      default -> throw new RuntimeException("value");
    };
  }
}