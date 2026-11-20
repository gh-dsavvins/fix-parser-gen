package com.mbts.fix.gen.field;

import com.mbts.fix.gen.FixTag;
import com.mbts.fix.api.*;
import com.mbts.fix.message.*;

public class Urgency extends StringRef {

  public static final String NORMAL = "0";
  public static final String FLASH = "1";
  public static final String BACKGROUND = "2";

  public Urgency(Message message) {
    super(message, FixTag.urgency);
  }

  public static String value(byte[] bytes, int valBeg) {
    return switch(bytes[valBeg]) {
      case 48 -> NORMAL;
      case 49 -> FLASH;
      case 50 -> BACKGROUND;
      default -> throw new RuntimeException("value");
    };
  }
}