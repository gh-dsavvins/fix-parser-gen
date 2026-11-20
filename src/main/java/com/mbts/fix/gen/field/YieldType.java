package com.mbts.fix.gen.field;

import com.mbts.fix.gen.FixTag;
import com.mbts.fix.api.*;
import com.mbts.fix.message.*;

public class YieldType extends StringRef {

  public static final String CURRENT_YIELD = "CURRENT";
  public static final String MARK_TO_MARKET_YIELD = "MARK";
  public static final String TAX_EQUIVALENT_YIELD = "TAXEQUIV";
  public static final String YIELD_TO_AVERAGE_MATURITY = "AVGMATURITY";
  public static final String YIELD_TO_SHORTEST_AVERAGE_LIFE = "SHORTAVGLIFE";
  public static final String YIELD_TO_NEXT_CALL = "CALL";
  public static final String INVERSE_FLOATER_BOND_YIELD = "INVERSEFLOATER";
  public static final String CLOSING_YIELD_MOST_RECENT_MONTH = "LASTMONTH";
  public static final String AFTER_TAX_YIELD = "AFTERTAX";
  public static final String BOOK_YIELD = "BOOK";
  public static final String TRUE_YIELD = "TRUE";
  public static final String YIELD_WITH_INFLATION_ASSUMPTION = "INFLATION";
  public static final String GOVERNMENT_EQUIVALENT_YIELD = "GOVTEQUIV";
  public static final String YIELD_TO_TENDER_DATE = "TENDER";
  public static final String TRUE_GROSS_YIELD = "GROSS";
  public static final String YIELD_TO_NEXT_PUT = "PUT";
  public static final String PREVIOUS_CLOSE_YIELD = "PREVCLOSE";
  public static final String PROCEEDS_YIELD = "PROCEEDS";
  public static final String YIELD_VALUE_OF_1_32 = "VALUE1/32";
  public static final String MOST_RECENT_CLOSING_YIELD = "LASTCLOSE";
  public static final String YIELD_CHANGE_SINCE_CLOSE = "CHANGE";
  public static final String CLOSING_YIELD_MOST_RECENT_QUARTER = "LASTQUARTER";
  public static final String YIELD_TO_NEXT_REFUND = "NEXTREFUND";
  public static final String YIELD_TO_LONGEST_AVERAGE_LIFE = "LONGAVGLIFE";
  public static final String CLOSING_YIELD_MOST_RECENT_YEAR = "LASTYEAR";
  public static final String OPEN_AVERAGE_YIELD = "OPENAVG";
  public static final String SEMI_ANNUAL_YIELD = "SEMIANNUAL";
  public static final String COMPOUND_YIELD = "COMPOUND";
  public static final String ANNUAL_YIELD = "ANNUAL";
  public static final String YIELD_AT_ISSUE = "ATISSUE";
  public static final String CLOSING_YIELD = "CLOSE";
  public static final String SIMPLE_YIELD = "SIMPLE";
  public static final String YIELD_TO_WORST = "WORST";
  public static final String YIELD_TO_MATURITY = "MATURITY";

  public YieldType(Message message) {
    super(message, FixTag.yieldType);
  }

  public static String value(byte[] bytes, int valBeg) {
    return switch(bytes[valBeg]) {
      case 65 -> 
      switch(bytes[valBeg + 1]) {
        case 70 -> AFTER_TAX_YIELD;
        case 78 -> ANNUAL_YIELD;
        case 84 -> YIELD_AT_ISSUE;
        case 86 -> YIELD_TO_AVERAGE_MATURITY;
        default -> throw new RuntimeException("value");
      };
      case 66 -> BOOK_YIELD;
      case 67 -> 
      switch(bytes[valBeg + 1]) {
        case 65 -> YIELD_TO_NEXT_CALL;
        case 72 -> YIELD_CHANGE_SINCE_CLOSE;
        case 76 -> CLOSING_YIELD;
        case 79 -> COMPOUND_YIELD;
        case 85 -> CURRENT_YIELD;
        default -> throw new RuntimeException("value");
      };
      case 71 -> 
      switch(bytes[valBeg + 1]) {
        case 79 -> GOVERNMENT_EQUIVALENT_YIELD;
        case 82 -> TRUE_GROSS_YIELD;
        default -> throw new RuntimeException("value");
      };
      case 73 -> 
      switch(bytes[valBeg + 1]) {
        case 78 -> 
        switch(bytes[valBeg + 2]) {
          case 70 -> YIELD_WITH_INFLATION_ASSUMPTION;
          case 86 -> INVERSE_FLOATER_BOND_YIELD;
          default -> throw new RuntimeException("value");
        };
        default -> throw new RuntimeException("value");
      };
      case 76 -> 
      switch(bytes[valBeg + 1]) {
        case 65 -> 
        switch(bytes[valBeg + 2]) {
          case 83 -> 
          switch(bytes[valBeg + 3]) {
            case 84 -> 
            switch(bytes[valBeg + 4]) {
              case 67 -> MOST_RECENT_CLOSING_YIELD;
              case 77 -> CLOSING_YIELD_MOST_RECENT_MONTH;
              case 81 -> CLOSING_YIELD_MOST_RECENT_QUARTER;
              case 89 -> CLOSING_YIELD_MOST_RECENT_YEAR;
              default -> throw new RuntimeException("value");
            };
            default -> throw new RuntimeException("value");
          };
          default -> throw new RuntimeException("value");
        };
        case 79 -> YIELD_TO_LONGEST_AVERAGE_LIFE;
        default -> throw new RuntimeException("value");
      };
      case 77 -> 
      switch(bytes[valBeg + 1]) {
        case 65 -> 
        switch(bytes[valBeg + 2]) {
          case 82 -> MARK_TO_MARKET_YIELD;
          case 84 -> YIELD_TO_MATURITY;
          default -> throw new RuntimeException("value");
        };
        default -> throw new RuntimeException("value");
      };
      case 78 -> YIELD_TO_NEXT_REFUND;
      case 79 -> OPEN_AVERAGE_YIELD;
      case 80 -> 
      switch(bytes[valBeg + 1]) {
        case 82 -> 
        switch(bytes[valBeg + 2]) {
          case 69 -> PREVIOUS_CLOSE_YIELD;
          case 79 -> PROCEEDS_YIELD;
          default -> throw new RuntimeException("value");
        };
        case 85 -> YIELD_TO_NEXT_PUT;
        default -> throw new RuntimeException("value");
      };
      case 83 -> 
      switch(bytes[valBeg + 1]) {
        case 69 -> SEMI_ANNUAL_YIELD;
        case 72 -> YIELD_TO_SHORTEST_AVERAGE_LIFE;
        case 73 -> SIMPLE_YIELD;
        default -> throw new RuntimeException("value");
      };
      case 84 -> 
      switch(bytes[valBeg + 1]) {
        case 65 -> TAX_EQUIVALENT_YIELD;
        case 69 -> YIELD_TO_TENDER_DATE;
        case 82 -> TRUE_YIELD;
        default -> throw new RuntimeException("value");
      };
      case 86 -> YIELD_VALUE_OF_1_32;
      case 87 -> YIELD_TO_WORST;
      default -> throw new RuntimeException("value");
    };
  }
}