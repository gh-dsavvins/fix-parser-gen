package com.mbts.fix.gen.field;

import com.mbts.fix.gen.FixTag;
import com.mbts.fix.api.*;
import com.mbts.fix.message.*;

public class NotifyBrokerOfCredit extends StringRef {

  public static final String YES = "Y";
  public static final String NO = "N";

  public NotifyBrokerOfCredit(Message message) {
    super(message, FixTag.notifyBrokerOfCredit);
  }

  public static String value(byte[] bytes, int valBeg) {
    return switch(bytes[valBeg]) {
      case 78 -> NO;
      case 89 -> YES;
      default -> throw new RuntimeException("value");
    };
  }
}