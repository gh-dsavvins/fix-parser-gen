package com.mbts.fix.gen.field;

import com.mbts.fix.gen.FixTag;
import com.mbts.fix.api.*;
import com.mbts.fix.message.*;

public class Product extends LongRef {

  public static final long MORTGAGE = 10;
  public static final long COMMODITY = 2;
  public static final long MUNICIPAL = 11;
  public static final long OTHER = 12;
  public static final long GOVERNMENT = 6;
  public static final long LOAN = 8;
  public static final long AGENCY = 1;
  public static final long MONEYMARKET = 9;
  public static final long INDEX = 7;
  public static final long FINANCING = 13;
  public static final long CORPORATE = 3;
  public static final long CURRENCY = 4;
  public static final long EQUITY = 5;

  public Product(Message message) {
    super(message, FixTag.product);
  }

  public static long value(byte[] bytes, int valBeg) {
    return switch(bytes[valBeg]) {
      case 49 -> 
      switch(bytes[valBeg + 1]) {
        case '' -> AGENCY;
        case 48 -> MORTGAGE;
        case 49 -> MUNICIPAL;
        case 50 -> OTHER;
        case 51 -> FINANCING;
        default -> throw new RuntimeException("value");
      };
      case 50 -> COMMODITY;
      case 51 -> CORPORATE;
      case 52 -> CURRENCY;
      case 53 -> EQUITY;
      case 54 -> GOVERNMENT;
      case 55 -> INDEX;
      case 56 -> LOAN;
      case 57 -> MONEYMARKET;
      default -> throw new RuntimeException("value");
    };
  }
}