package com.mbts.fix.gen.field;

import com.mbts.fix.gen.FixTag;
import com.mbts.fix.api.*;
import com.mbts.fix.message.*;

public class AssignmentMethod extends StringRef {

  public static final String RANDOM = "R";
  public static final String PRORATA = "P";

  public AssignmentMethod(Message message) {
    super(message, FixTag.assignmentMethod);
  }

  public static String value(byte[] bytes, int valBeg) {
    return switch(bytes[valBeg]) {
      case 80 -> PRORATA;
      case 82 -> RANDOM;
      default -> throw new RuntimeException("value");
    };
  }
}