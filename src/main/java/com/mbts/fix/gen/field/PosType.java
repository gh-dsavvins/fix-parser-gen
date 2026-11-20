package com.mbts.fix.gen.field;

import com.mbts.fix.gen.FixTag;
import com.mbts.fix.api.*;
import com.mbts.fix.message.*;

public class PosType extends StringRef {

  public static final String START_OF_DAY_QTY = "SOD";
  public static final String PIT_TRADE_QTY = "PIT";
  public static final String INTER_SPREAD_QTY = "IES";
  public static final String DELIVERY_QTY = "DLV";
  public static final String END_OF_DAY_QTY = "FIN";
  public static final String TOTAL_TRANSACTION_QTY = "TOT";
  public static final String CROSS_MARGIN_QTY = "XM";
  public static final String AS_OF_TRADE_QTY = "ASF";
  public static final String OPTION_EXERCISE_QTY = "EX";
  public static final String ELECTRONIC_TRADE_QTY = "ETR";
  public static final String ADJUSTMENT_QTY = "PA";
  public static final String TRANSACTION_QUANTITY = "TQ";
  public static final String INTRA_SPREAD_QTY = "IAS";
  public static final String OPTION_ASSIGNMENT = "AS";
  public static final String TRANSACTION_FROM_ASSIGNMENT = "TA";
  public static final String TRANSACTION_FROM_EXERCISE = "TX";
  public static final String TRANSFER_TRADE_QTY = "TRF";
  public static final String ALLOCATION_TRADE_QTY = "ALC";
  public static final String INTEGRAL_SPLIT = "SPL";

  public PosType(Message message) {
    super(message, FixTag.posType);
  }

  public static String value(byte[] bytes, int valBeg) {
    return switch(bytes[valBeg]) {
      case 65 -> 
      switch(bytes[valBeg + 1]) {
        case 76 -> ALLOCATION_TRADE_QTY;
        case 83 -> 
        switch(bytes[valBeg + 2]) {
          case '' -> OPTION_ASSIGNMENT;
          case 70 -> AS_OF_TRADE_QTY;
          default -> throw new RuntimeException("value");
        };
        default -> throw new RuntimeException("value");
      };
      case 68 -> DELIVERY_QTY;
      case 69 -> 
      switch(bytes[valBeg + 1]) {
        case 84 -> ELECTRONIC_TRADE_QTY;
        case 88 -> OPTION_EXERCISE_QTY;
        default -> throw new RuntimeException("value");
      };
      case 70 -> END_OF_DAY_QTY;
      case 73 -> 
      switch(bytes[valBeg + 1]) {
        case 65 -> INTRA_SPREAD_QTY;
        case 69 -> INTER_SPREAD_QTY;
        default -> throw new RuntimeException("value");
      };
      case 80 -> 
      switch(bytes[valBeg + 1]) {
        case 65 -> ADJUSTMENT_QTY;
        case 73 -> PIT_TRADE_QTY;
        default -> throw new RuntimeException("value");
      };
      case 83 -> 
      switch(bytes[valBeg + 1]) {
        case 79 -> START_OF_DAY_QTY;
        case 80 -> INTEGRAL_SPLIT;
        default -> throw new RuntimeException("value");
      };
      case 84 -> 
      switch(bytes[valBeg + 1]) {
        case 65 -> TRANSACTION_FROM_ASSIGNMENT;
        case 79 -> TOTAL_TRANSACTION_QTY;
        case 81 -> TRANSACTION_QUANTITY;
        case 82 -> TRANSFER_TRADE_QTY;
        case 88 -> TRANSACTION_FROM_EXERCISE;
        default -> throw new RuntimeException("value");
      };
      case 88 -> CROSS_MARGIN_QTY;
      default -> throw new RuntimeException("value");
    };
  }
}