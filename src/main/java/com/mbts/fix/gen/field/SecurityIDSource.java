package com.mbts.fix.gen.field;

import com.mbts.fix.gen.FixTag;
import com.mbts.fix.api.*;
import com.mbts.fix.message.*;

public class SecurityIDSource extends StringRef {

  public static final String CONSOLIDATED_TAPE_ASSOCIATION = "9";
  public static final String CUSIP = "1";
  public static final String SICOVAM = "E";
  public static final String CLEARING_HOUSE = "H";
  public static final String QUIK = "3";
  public static final String BELGIAN = "F";
  public static final String WERTPAPIER = "B";
  public static final String VALOREN = "D";
  public static final String ISO_CURRENCY_CODE = "6";
  public static final String BLOOMBERG_SYMBOL = "A";
  public static final String ISIN_NUMBER = "4";
  public static final String OPTIONS_PRICE_REPORTING_AUTHORITY = "J";
  public static final String ISO_COUNTRY_CODE = "7";
  public static final String RIC_CODE = "5";
  public static final String EXCHANGE_SYMBOL = "8";
  public static final String SEDOL = "2";
  public static final String ISDA_FPML_PRODUCT_SPECIFICATION = "I";
  public static final String COMMON = "G";
  public static final String DUTCH = "C";

  public SecurityIDSource(Message message) {
    super(message, FixTag.securityIDSource);
  }

  public static String value(byte[] bytes, int valBeg) {
    return switch(bytes[valBeg]) {
      case 49 -> CUSIP;
      case 50 -> SEDOL;
      case 51 -> QUIK;
      case 52 -> ISIN_NUMBER;
      case 53 -> RIC_CODE;
      case 54 -> ISO_CURRENCY_CODE;
      case 55 -> ISO_COUNTRY_CODE;
      case 56 -> EXCHANGE_SYMBOL;
      case 57 -> CONSOLIDATED_TAPE_ASSOCIATION;
      case 65 -> BLOOMBERG_SYMBOL;
      case 66 -> WERTPAPIER;
      case 67 -> DUTCH;
      case 68 -> VALOREN;
      case 69 -> SICOVAM;
      case 70 -> BELGIAN;
      case 71 -> COMMON;
      case 72 -> CLEARING_HOUSE;
      case 73 -> ISDA_FPML_PRODUCT_SPECIFICATION;
      case 74 -> OPTIONS_PRICE_REPORTING_AUTHORITY;
      default -> throw new RuntimeException("value");
    };
  }
}