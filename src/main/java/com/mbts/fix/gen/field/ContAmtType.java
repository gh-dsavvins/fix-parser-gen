package com.mbts.fix.gen.field;

import com.mbts.fix.gen.FixTag;
import com.mbts.fix.api.*;
import com.mbts.fix.message.*;

public class ContAmtType extends LongRef {

  public static final long DISCOUNT_AMOUNT = 5;
  public static final long DILUTION_LEVY_AMOUNT = 7;
  public static final long COMMISSION_AMOUNT = 1;
  public static final long INITIAL_CHARGE_AMOUNT = 3;
  public static final long DISCOUNT = 6;
  public static final long FUND_BASED_RENEWAL_COMMISSION = 11;
  public static final long INITIAL_CHARGE = 4;
  public static final long EXIT_CHARGE = 10;
  public static final long DILUTION_LEVY = 8;
  public static final long EXIT_CHARGE_AMOUNT = 9;
  public static final long PROJECTED_FUND_VALUE = 12;
  public static final long FUND_BASED_RENEWAL_COMMISSION_AMOUNT_14 = 14;
  public static final long NET_SETTLEMENT_AMOUNT = 15;
  public static final long FUND_BASED_RENEWAL_COMMISSION_AMOUNT_13 = 13;
  public static final long COMMISSION = 2;

  public ContAmtType(Message message) {
    super(message, FixTag.contAmtType);
  }

  public static long value(byte[] bytes, int valBeg) {
    return switch(bytes[valBeg]) {
      case 49 -> 
      switch(bytes[valBeg + 1]) {
        case '' -> COMMISSION_AMOUNT;
        case 48 -> EXIT_CHARGE;
        case 49 -> FUND_BASED_RENEWAL_COMMISSION;
        case 50 -> PROJECTED_FUND_VALUE;
        case 51 -> FUND_BASED_RENEWAL_COMMISSION_AMOUNT_13;
        case 52 -> FUND_BASED_RENEWAL_COMMISSION_AMOUNT_14;
        case 53 -> NET_SETTLEMENT_AMOUNT;
        default -> throw new RuntimeException("value");
      };
      case 50 -> COMMISSION;
      case 51 -> INITIAL_CHARGE_AMOUNT;
      case 52 -> INITIAL_CHARGE;
      case 53 -> DISCOUNT_AMOUNT;
      case 54 -> DISCOUNT;
      case 55 -> DILUTION_LEVY_AMOUNT;
      case 56 -> DILUTION_LEVY;
      case 57 -> EXIT_CHARGE_AMOUNT;
      default -> throw new RuntimeException("value");
    };
  }
}