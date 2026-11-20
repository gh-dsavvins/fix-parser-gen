package com.mbts.fix.gen.field;

import com.mbts.fix.gen.FixTag;
import com.mbts.fix.api.*;
import com.mbts.fix.message.*;

public class OwnerType extends LongRef {

  public static final long PUBLIC_COMPANY = 2;
  public static final long CUSTODIAN_UNDER_GIFTS_TO_MINORS_ACT = 7;
  public static final long NETWORKING_SUB_ACCOUNT = 10;
  public static final long INDIVIDUAL_INVESTOR = 1;
  public static final long NOMINEE = 13;
  public static final long PENSION_PLAN = 6;
  public static final long NON_PROFIT_ORGANIZATION = 11;
  public static final long TRUSTS = 8;
  public static final long FIDUCIARIES = 9;
  public static final long COMPANY_TRUSTEE = 5;
  public static final long CORPORATE_BODY = 12;
  public static final long PRIVATE_COMPANY = 3;
  public static final long INDIVIDUAL_TRUSTEE = 4;

  public OwnerType(Message message) {
    super(message, FixTag.ownerType);
  }

  public static long value(byte[] bytes, int valBeg) {
    return switch(bytes[valBeg]) {
      case 49 -> 
      switch(bytes[valBeg + 1]) {
        case '' -> INDIVIDUAL_INVESTOR;
        case 48 -> NETWORKING_SUB_ACCOUNT;
        case 49 -> NON_PROFIT_ORGANIZATION;
        case 50 -> CORPORATE_BODY;
        case 51 -> NOMINEE;
        default -> throw new RuntimeException("value");
      };
      case 50 -> PUBLIC_COMPANY;
      case 51 -> PRIVATE_COMPANY;
      case 52 -> INDIVIDUAL_TRUSTEE;
      case 53 -> COMPANY_TRUSTEE;
      case 54 -> PENSION_PLAN;
      case 55 -> CUSTODIAN_UNDER_GIFTS_TO_MINORS_ACT;
      case 56 -> TRUSTS;
      case 57 -> FIDUCIARIES;
      default -> throw new RuntimeException("value");
    };
  }
}