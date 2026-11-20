package com.mbts.fix.gen.field;

import com.mbts.fix.gen.FixTag;
import com.mbts.fix.api.*;
import com.mbts.fix.message.*;

public class CommType extends StringRef {

  public static final String _4 = "4";
  public static final String _5 = "5";
  public static final String PER_UNIT = "1";
  public static final String ABSOLUTE = "3";
  public static final String POINTS_PER_BOND_OR_CONTRACT_SUPPLY_CONTRACTMULTIPLIER = "6";
  public static final String PERCENTAGE = "2";

  public CommType(Message message) {
    super(message, FixTag.commType);
  }

  public static String value(byte[] bytes, int valBeg) {
    return switch(bytes[valBeg]) {
      case 49 -> PER_UNIT;
      case 50 -> PERCENTAGE;
      case 51 -> ABSOLUTE;
      case 52 -> _4;
      case 53 -> _5;
      case 54 -> POINTS_PER_BOND_OR_CONTRACT_SUPPLY_CONTRACTMULTIPLIER;
      default -> throw new RuntimeException("value");
    };
  }
}