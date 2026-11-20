package com.mbts.fix.gen.field;

import com.mbts.fix.gen.FixTag;
import com.mbts.fix.api.*;
import com.mbts.fix.message.*;

public class PartySubIDType extends LongRef {

  public static final long LOCATION = 25;
  public static final long POSTAL_ADDRESS = 6;
  public static final long REGISTERED_ADDRESS_18 = 18;
  public static final long SECURITIES_ACCOUNT_NAME = 22;
  public static final long REGISTRATION_NUMBER = 11;
  public static final long FUND_ACCOUNT_NAME = 19;
  public static final long REGULATORY_STATUS = 13;
  public static final long DEPARTMENT = 24;
  public static final long CASH_ACCOUNT_NAME = 23;
  public static final long EMAIL_ADDRESS = 8;
  public static final long CSD_PARTICIPANT_MEMBER_CODE = 17;
  public static final long CONTACT_NAME = 9;
  public static final long POSITION_ACCOUNT_TYPE = 26;
  public static final long BIC = 16;
  public static final long PHONE_NUMBER = 7;
  public static final long REGISTERED_ADDRESS_12 = 12;
  public static final long REGISTRATION_NAME = 14;
  public static final long FULL_LEGAL_NAME_OF_FIRM = 5;
  public static final long PERSON = 2;
  public static final long TELEX_NUMBER = 20;
  public static final long SYSTEM = 3;
  public static final long APPLICATION = 4;
  public static final long CASH_ACCOUNT_NUMBER = 15;
  public static final long SECURITIES_ACCOUNT_NUMBER = 10;
  public static final long FAX_NUMBER = 21;
  public static final long FIRM = 1;

  public PartySubIDType(Message message) {
    super(message, FixTag.partySubIDType);
  }

  public static long value(byte[] bytes, int valBeg) {
    return switch(bytes[valBeg]) {
      case 49 -> 
      switch(bytes[valBeg + 1]) {
        case '' -> FIRM;
        case 48 -> SECURITIES_ACCOUNT_NUMBER;
        case 49 -> REGISTRATION_NUMBER;
        case 50 -> REGISTERED_ADDRESS_12;
        case 51 -> REGULATORY_STATUS;
        case 52 -> REGISTRATION_NAME;
        case 53 -> CASH_ACCOUNT_NUMBER;
        case 54 -> BIC;
        case 55 -> CSD_PARTICIPANT_MEMBER_CODE;
        case 56 -> REGISTERED_ADDRESS_18;
        case 57 -> FUND_ACCOUNT_NAME;
        default -> throw new RuntimeException("value");
      };
      case 50 -> 
      switch(bytes[valBeg + 1]) {
        case '' -> PERSON;
        case 48 -> TELEX_NUMBER;
        case 49 -> FAX_NUMBER;
        case 50 -> SECURITIES_ACCOUNT_NAME;
        case 51 -> CASH_ACCOUNT_NAME;
        case 52 -> DEPARTMENT;
        case 53 -> LOCATION;
        case 54 -> POSITION_ACCOUNT_TYPE;
        default -> throw new RuntimeException("value");
      };
      case 51 -> SYSTEM;
      case 52 -> APPLICATION;
      case 53 -> FULL_LEGAL_NAME_OF_FIRM;
      case 54 -> POSTAL_ADDRESS;
      case 55 -> PHONE_NUMBER;
      case 56 -> EMAIL_ADDRESS;
      case 57 -> CONTACT_NAME;
      default -> throw new RuntimeException("value");
    };
  }
}