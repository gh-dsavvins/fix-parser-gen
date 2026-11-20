package com.mbts.fix.gen.field;

import com.mbts.fix.gen.FixTag;
import com.mbts.fix.api.*;
import com.mbts.fix.message.*;

public class StipulationType extends StringRef {

  public static final String NUMBER_OF_PIECES = "PIECES";
  public static final String SUBSTITUTIONS_FREQUENCY = "SUBSFREQ";
  public static final String GEOGRAPHICS_AND_RANGE = "GEOG";
  public static final String ISSUE_SIZE_RANGE = "ISSUESIZE";
  public static final String STRUCTURE = "STRUCT";
  public static final String BARGAIN_CONDITIONS_SEE = "BGNCON";
  public static final String MARKET_SECTOR = "SECTOR";
  public static final String CUSTOM_START_END_DATE = "CUSTOMDATE";
  public static final String ISO_CURRENCY_CODE = "CURRENCY";
  public static final String YEAR_OR_YEAR_MONTH_OF_ISSUE = "ISSUE";
  public static final String PURPOSE = "PURPOSE";
  public static final String MINIMUM_QUANTITY = "MINQTY";
  public static final String WEIGHTED_AVERAGE_LIFE_COUPON_VALUE_IN_PERCENT = "WAL";
  public static final String MATURITY_YEAR_AND_MONTH = "MAT";
  public static final String MINIMUM_DENOMINATION = "MINDNOM";
  public static final String RESTRICTED = "RESTRICTED";
  public static final String SECURITYTYPE_INCLUDED_OR_EXCLUDED = "SECTYPE";
  public static final String MAXIMUM_SUBSTITUTIONS = "MAXSUBS";
  public static final String INSURED = "INSURED";
  public static final String LOOKBACK_DAYS = "LOOKBACK";
  public static final String PAYMENT_FREQUENCY_CALENDAR = "PAYFREQ";
  public static final String MATURITY_RANGE = "MATURITY";
  public static final String PRICE_RANGE = "PRICE";
  public static final String ISSUERS_TICKER = "ISSUER";
  public static final String WEIGHTED_AVERAGE_COUPONVALUE_IN_PERCENT = "WAC";
  public static final String COUPON_RANGE = "COUPON";
  public static final String WEIGHTED_AVERAGE_LOAN_AGE_VALUE_IN_MONTHS = "WALA";
  public static final String CALL_PROTECTION = "PROTECT";
  public static final String RATING_SOURCE_AND_RANGE = "RATING";
  public static final String TRADE_VARIANCE = "TRDVAR";
  public static final String AMT = "AMT";
  public static final String BENCHMARK_PRICE_SOURCE = "PXSOURCE";
  public static final String BANK_QUALIFIED = "BANKQUAL";
  public static final String POOLS_PER_LOT = "PPL";
  public static final String MINIMUM_INCREMENT = "MININCR";
  public static final String FREEFORM_TEXT = "TEXT";
  public static final String EXPLICIT_LOT_IDENTIFIER = "LOT";
  public static final String TYPE_OF_REDEMPTION_VALUES_ARE_NONCALLABLE_CALLABLE_PREFUNDED_ESCROWEDTOMATURITY_PUTABLE_CONVERTIBLE = "REDEMPTION";
  public static final String WHOLE_POOL = "WHOLE";
  public static final String WEIGHTED_AVERAGE_MATURITY_VALUE_IN_MONTHS = "WAM";
  public static final String VALUATION_DISCOUNT = "HAIRCUT";
  public static final String POOLS_PER_TRADE = "PPT";
  public static final String SUBSTITUTIONS_LEFT = "SUBSLEFT";
  public static final String POOLS_MAXIMUM = "PMAX";
  public static final String POOLS_PER_MILLION = "PPM";
  public static final String PRODUCTION_YEAR = "PROD";
  public static final String YIELD_RANGE = "YIELD";
  public static final String LOT_VARIANCE = "LOTVAR";
  public static final String AUTO_REINVESTMENT_AT_RATE_OR_BETTER = "AUTOREINV";
  public static final String PRICING_FREQUENCY = "PRICEFREQ";

  public StipulationType(Message message) {
    super(message, FixTag.stipulationType);
  }

  public static String value(byte[] bytes, int valBeg) {
    return switch(bytes[valBeg]) {
      case 65 -> 
      switch(bytes[valBeg + 1]) {
        case 77 -> AMT;
        case 85 -> AUTO_REINVESTMENT_AT_RATE_OR_BETTER;
        default -> throw new RuntimeException("value");
      };
      case 66 -> 
      switch(bytes[valBeg + 1]) {
        case 65 -> BANK_QUALIFIED;
        case 71 -> BARGAIN_CONDITIONS_SEE;
        default -> throw new RuntimeException("value");
      };
      case 67 -> 
      switch(bytes[valBeg + 1]) {
        case 79 -> COUPON_RANGE;
        case 85 -> 
        switch(bytes[valBeg + 2]) {
          case 82 -> ISO_CURRENCY_CODE;
          case 83 -> CUSTOM_START_END_DATE;
          default -> throw new RuntimeException("value");
        };
        default -> throw new RuntimeException("value");
      };
      case 71 -> GEOGRAPHICS_AND_RANGE;
      case 72 -> VALUATION_DISCOUNT;
      case 73 -> 
      switch(bytes[valBeg + 1]) {
        case 78 -> INSURED;
        case 83 -> 
        switch(bytes[valBeg + 2]) {
          case 83 -> 
          switch(bytes[valBeg + 3]) {
            case 85 -> 
            switch(bytes[valBeg + 4]) {
              case 69 -> 
              switch(bytes[valBeg + 5]) {
                case '' -> YEAR_OR_YEAR_MONTH_OF_ISSUE;
                case 82 -> ISSUERS_TICKER;
                case 83 -> ISSUE_SIZE_RANGE;
                default -> throw new RuntimeException("value");
              };
              default -> throw new RuntimeException("value");
            };
            default -> throw new RuntimeException("value");
          };
          default -> throw new RuntimeException("value");
        };
        default -> throw new RuntimeException("value");
      };
      case 76 -> 
      switch(bytes[valBeg + 1]) {
        case 79 -> 
        switch(bytes[valBeg + 2]) {
          case 79 -> LOOKBACK_DAYS;
          case 84 -> 
          switch(bytes[valBeg + 3]) {
            case '' -> EXPLICIT_LOT_IDENTIFIER;
            case 86 -> LOT_VARIANCE;
            default -> throw new RuntimeException("value");
          };
          default -> throw new RuntimeException("value");
        };
        default -> throw new RuntimeException("value");
      };
      case 77 -> 
      switch(bytes[valBeg + 1]) {
        case 65 -> 
        switch(bytes[valBeg + 2]) {
          case 84 -> 
          switch(bytes[valBeg + 3]) {
            case '' -> MATURITY_YEAR_AND_MONTH;
            case 85 -> MATURITY_RANGE;
            default -> throw new RuntimeException("value");
          };
          case 88 -> MAXIMUM_SUBSTITUTIONS;
          default -> throw new RuntimeException("value");
        };
        case 73 -> 
        switch(bytes[valBeg + 2]) {
          case 78 -> 
          switch(bytes[valBeg + 3]) {
            case 68 -> MINIMUM_DENOMINATION;
            case 73 -> MINIMUM_INCREMENT;
            case 81 -> MINIMUM_QUANTITY;
            default -> throw new RuntimeException("value");
          };
          default -> throw new RuntimeException("value");
        };
        default -> throw new RuntimeException("value");
      };
      case 80 -> 
      switch(bytes[valBeg + 1]) {
        case 65 -> PAYMENT_FREQUENCY_CALENDAR;
        case 73 -> NUMBER_OF_PIECES;
        case 77 -> POOLS_MAXIMUM;
        case 80 -> 
        switch(bytes[valBeg + 2]) {
          case 76 -> POOLS_PER_LOT;
          case 77 -> POOLS_PER_MILLION;
          case 84 -> POOLS_PER_TRADE;
          default -> throw new RuntimeException("value");
        };
        case 82 -> 
        switch(bytes[valBeg + 2]) {
          case 73 -> 
          switch(bytes[valBeg + 3]) {
            case 67 -> 
            switch(bytes[valBeg + 4]) {
              case 69 -> 
              switch(bytes[valBeg + 5]) {
                case '' -> PRICE_RANGE;
                case 70 -> PRICING_FREQUENCY;
                default -> throw new RuntimeException("value");
              };
              default -> throw new RuntimeException("value");
            };
            default -> throw new RuntimeException("value");
          };
          case 79 -> 
          switch(bytes[valBeg + 3]) {
            case 68 -> PRODUCTION_YEAR;
            case 84 -> CALL_PROTECTION;
            default -> throw new RuntimeException("value");
          };
          default -> throw new RuntimeException("value");
        };
        case 85 -> PURPOSE;
        case 88 -> BENCHMARK_PRICE_SOURCE;
        default -> throw new RuntimeException("value");
      };
      case 82 -> 
      switch(bytes[valBeg + 1]) {
        case 65 -> RATING_SOURCE_AND_RANGE;
        case 69 -> 
        switch(bytes[valBeg + 2]) {
          case 68 -> TYPE_OF_REDEMPTION_VALUES_ARE_NONCALLABLE_CALLABLE_PREFUNDED_ESCROWEDTOMATURITY_PUTABLE_CONVERTIBLE;
          case 83 -> RESTRICTED;
          default -> throw new RuntimeException("value");
        };
        default -> throw new RuntimeException("value");
      };
      case 83 -> 
      switch(bytes[valBeg + 1]) {
        case 69 -> 
        switch(bytes[valBeg + 2]) {
          case 67 -> 
          switch(bytes[valBeg + 3]) {
            case 84 -> 
            switch(bytes[valBeg + 4]) {
              case 79 -> MARKET_SECTOR;
              case 89 -> SECURITYTYPE_INCLUDED_OR_EXCLUDED;
              default -> throw new RuntimeException("value");
            };
            default -> throw new RuntimeException("value");
          };
          default -> throw new RuntimeException("value");
        };
        case 84 -> STRUCTURE;
        case 85 -> 
        switch(bytes[valBeg + 2]) {
          case 66 -> 
          switch(bytes[valBeg + 3]) {
            case 83 -> 
            switch(bytes[valBeg + 4]) {
              case 70 -> SUBSTITUTIONS_FREQUENCY;
              case 76 -> SUBSTITUTIONS_LEFT;
              default -> throw new RuntimeException("value");
            };
            default -> throw new RuntimeException("value");
          };
          default -> throw new RuntimeException("value");
        };
        default -> throw new RuntimeException("value");
      };
      case 84 -> 
      switch(bytes[valBeg + 1]) {
        case 69 -> FREEFORM_TEXT;
        case 82 -> TRADE_VARIANCE;
        default -> throw new RuntimeException("value");
      };
      case 87 -> 
      switch(bytes[valBeg + 1]) {
        case 65 -> 
        switch(bytes[valBeg + 2]) {
          case 67 -> WEIGHTED_AVERAGE_COUPONVALUE_IN_PERCENT;
          case 76 -> 
          switch(bytes[valBeg + 3]) {
            case '' -> WEIGHTED_AVERAGE_LIFE_COUPON_VALUE_IN_PERCENT;
            case 65 -> WEIGHTED_AVERAGE_LOAN_AGE_VALUE_IN_MONTHS;
            default -> throw new RuntimeException("value");
          };
          case 77 -> WEIGHTED_AVERAGE_MATURITY_VALUE_IN_MONTHS;
          default -> throw new RuntimeException("value");
        };
        case 72 -> WHOLE_POOL;
        default -> throw new RuntimeException("value");
      };
      case 89 -> YIELD_RANGE;
      default -> throw new RuntimeException("value");
    };
  }
}