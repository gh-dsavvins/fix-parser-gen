package com.mbts.fix.gen.field;

import com.mbts.fix.gen.FixTag;
import com.mbts.fix.api.*;
import com.mbts.fix.message.*;

public class SecurityType extends StringRef {

  public static final String FEDERAL_AGENCY_COUPON = "FAC";
  public static final String CORPORATE_BOND = "CORP";
  public static final String RETIRED = "RETIRED";
  public static final String SWING_LINE_FACILITY = "SWING";
  public static final String MORTGAGE_BACKED_SECURITIES = "MBS";
  public static final String REVOLVER_LOAN = "RVLV";
  public static final String INTEREST_STRIP_FROM_ANY_BOND_OR_NOTE = "TINT";
  public static final String US_TREASURY_BILL_USTB = "USTB";
  public static final String MORTGAGE_INTEREST_ONLY = "MIO";
  public static final String CONVERTIBLE_BOND = "CB";
  public static final String LIQUIDITY_NOTE = "LQN";
  public static final String TAX_EXEMPT_COMMERCIAL_PAPER = "TECP";
  public static final String NO_SECURITY_TYPE = "NONE";
  public static final String PREFERRED_STOCK = "PS";
  public static final String MANDATORY_TENDER = "MT";
  public static final String USD_SUPRANATIONAL_COUPONS = "SUPRA";
  public static final String US_TREASURY_NOTE_UST = "UST";
  public static final String WITHDRAWN = "WITHDRN";
  public static final String US_TREASURY_NOTE_TNOTE = "TNOTE";
  public static final String AMENDED_RESTATED = "AMENDED";
  public static final String TERM_LOAN = "TERM";
  public static final String CERTIFICATE_OF_OBLIGATION = "COFO";
  public static final String BRADY_BOND = "BRADY";
  public static final String YANKEE_CORPORATE_BOND = "YANK";
  public static final String DEFAULTED = "DEFLTED";
  public static final String VARIABLE_RATE_DEMAND_NOTE = "VRDN";
  public static final String ASSET_BACKED_SECURITIES = "ABS";
  public static final String OTHER_ANTICIPATION_NOTES_BAN_GAN_ETC = "AN";
  public static final String LETTER_OF_CREDIT = "LOFC";
  public static final String EURO_COMMERCIAL_PAPER = "EUCP";
  public static final String FUTURE = "FUT";
  public static final String INDEXED_LINKED = "XLINKD";
  public static final String BILL_OF_EXCHANGES = "BOX";
  public static final String MORTGAGE_PRINCIPAL_ONLY = "MPO";
  public static final String CORPORATE_PRIVATE_PLACEMENT = "CPP";
  public static final String REVENUE_BONDS = "REV";
  public static final String OPTION = "OPT";
  public static final String COMMON_STOCK = "CS";
  public static final String MISCELLANEOUS_PASS_THROUGH = "MPT";
  public static final String MUTUAL_FUND = "MF";
  public static final String MORTGAGE_PRIVATE_PLACEMENT = "MPP";
  public static final String PROMISSORY_NOTE = "PN";
  public static final String EURO_CORPORATE_BOND = "EUCORP";
  public static final String PFANDBRIEFE = "PFAND";
  public static final String EURO_SOVEREIGNS = "EUSOV";
  public static final String BRIDGE_LOAN = "BRIDGE";
  public static final String REVOLVER_TERM_LOAN = "RVLVTRM";
  public static final String GENERAL_OBLIGATION_BONDS = "GO";
  public static final String SECURITIES_LOAN = "SECLOAN";
  public static final String BANK_NOTES = "BN";
  public static final String MEDIUM_TERM_NOTES = "MTN";
  public static final String OVERNIGHT = "ONITE";
  public static final String COLLATERALIZED_MORTGAGE_OBLIGATION = "CMO";
  public static final String TREASURY_INFLATION_PROTECTED_SECURITIES = "TIPS";
  public static final String CORP_MORTGAGE_BACKED_SECURITIES = "CMBS";
  public static final String REVENUE_ANTICIPATION_NOTE = "RAN";
  public static final String SPECIAL_ASSESSMENT = "SPCLA";
  public static final String FOREIGN_EXCHANGE_CONTRACT = "FOR";
  public static final String DEBTOR_IN_POSSESSION = "DINP";
  public static final String SPECIAL_OBLIGATION = "SPCLO";
  public static final String PRINCIPAL_STRIP_OF_A_CALLABLE_BOND_OR_NOTE = "TCAL";
  public static final String BANKERS_ACCEPTANCE = "BA";
  public static final String TIME_DEPOSIT = "TD";
  public static final String REPURCHASE = "REPO";
  public static final String US_TREASURY_BILL_TBILL = "TBILL";
  public static final String DUAL_CURRENCY = "DUAL";
  public static final String MULTI_LEG_INSTRUMENT = "MLEG";
  public static final String FORWARD = "FORWARD";
  public static final String YANKEE_CERTIFICATE_OF_DEPOSIT = "YCD";
  public static final String BUY_SELLBACK = "BUYSELL";
  public static final String EURO_CERTIFICATE_OF_DEPOSIT = "EUCD";
  public static final String PLAZOS_FIJOS = "PZFJ";
  public static final String TO_BE_ANNOUNCED = "TBA";
  public static final String COMMERCIAL_PAPER = "CP";
  public static final String SPECIAL_TAX = "SPCLT";
  public static final String TAX_ANTICIPATION_NOTE = "TAN";
  public static final String TAX_ALLOCATION = "TAXA";
  public static final String MATURED = "MATURED";
  public static final String SHORT_TERM_LOAN_NOTE = "STN";
  public static final String FEDERAL_AGENCY_DISCOUNT_NOTE = "FADN";
  public static final String EURO_SUPRANATIONAL_COUPONS = "EUSUPRA";
  public static final String CERTIFICATE_OF_DEPOSIT = "CD";
  public static final String IOETTE_MORTGAGE = "IET";
  public static final String TAX_REVENUE_ANTICIPATION_NOTE = "TRAN";
  public static final String CALL_LOANS = "CL";
  public static final String REPLACED = "REPLACD";
  public static final String SECURITIES_PLEDGE = "SECPLEDGE";
  public static final String CERTIFICATE_OF_PARTICIPATION = "COFP";
  public static final String PRINCIPAL_STRIP_FROM_A_NON_CALLABLE_BOND_OR_NOTE = "TPRN";
  public static final String STRUCTURED_NOTES = "STRUCT";
  public static final String DEPOSIT_NOTES = "DN";
  public static final String WARRANT = "WAR";
  public static final String PRIVATE_EXPORT_FUNDING = "PEF";
  public static final String US_TREASURY_BOND = "TBOND";
  public static final String EXTENDED_COMM_NOTE = "XCN";

  public SecurityType(Message message) {
    super(message, FixTag.securityType);
  }

  public static String value(byte[] bytes, int valBeg) {
    return switch(bytes[valBeg]) {
      case 65 -> 
      switch(bytes[valBeg + 1]) {
        case 66 -> ASSET_BACKED_SECURITIES;
        case 77 -> AMENDED_RESTATED;
        case 78 -> OTHER_ANTICIPATION_NOTES_BAN_GAN_ETC;
        default -> throw new RuntimeException("value");
      };
      case 66 -> 
      switch(bytes[valBeg + 1]) {
        case 65 -> BANKERS_ACCEPTANCE;
        case 78 -> BANK_NOTES;
        case 79 -> BILL_OF_EXCHANGES;
        case 82 -> 
        switch(bytes[valBeg + 2]) {
          case 65 -> BRADY_BOND;
          case 73 -> BRIDGE_LOAN;
          default -> throw new RuntimeException("value");
        };
        case 85 -> BUY_SELLBACK;
        default -> throw new RuntimeException("value");
      };
      case 67 -> 
      switch(bytes[valBeg + 1]) {
        case 66 -> CONVERTIBLE_BOND;
        case 68 -> CERTIFICATE_OF_DEPOSIT;
        case 76 -> CALL_LOANS;
        case 77 -> 
        switch(bytes[valBeg + 2]) {
          case 66 -> CORP_MORTGAGE_BACKED_SECURITIES;
          case 79 -> COLLATERALIZED_MORTGAGE_OBLIGATION;
          default -> throw new RuntimeException("value");
        };
        case 79 -> 
        switch(bytes[valBeg + 2]) {
          case 70 -> 
          switch(bytes[valBeg + 3]) {
            case 79 -> CERTIFICATE_OF_OBLIGATION;
            case 80 -> CERTIFICATE_OF_PARTICIPATION;
            default -> throw new RuntimeException("value");
          };
          case 82 -> CORPORATE_BOND;
          default -> throw new RuntimeException("value");
        };
        case 80 -> 
        switch(bytes[valBeg + 2]) {
          case '' -> COMMERCIAL_PAPER;
          case 80 -> CORPORATE_PRIVATE_PLACEMENT;
          default -> throw new RuntimeException("value");
        };
        case 83 -> COMMON_STOCK;
        default -> throw new RuntimeException("value");
      };
      case 68 -> 
      switch(bytes[valBeg + 1]) {
        case 69 -> DEFAULTED;
        case 73 -> DEBTOR_IN_POSSESSION;
        case 78 -> DEPOSIT_NOTES;
        case 85 -> DUAL_CURRENCY;
        default -> throw new RuntimeException("value");
      };
      case 69 -> 
      switch(bytes[valBeg + 1]) {
        case 85 -> 
        switch(bytes[valBeg + 2]) {
          case 67 -> 
          switch(bytes[valBeg + 3]) {
            case 68 -> EURO_CERTIFICATE_OF_DEPOSIT;
            case 79 -> EURO_CORPORATE_BOND;
            case 80 -> EURO_COMMERCIAL_PAPER;
            default -> throw new RuntimeException("value");
          };
          case 83 -> 
          switch(bytes[valBeg + 3]) {
            case 79 -> EURO_SOVEREIGNS;
            case 85 -> EURO_SUPRANATIONAL_COUPONS;
            default -> throw new RuntimeException("value");
          };
          default -> throw new RuntimeException("value");
        };
        default -> throw new RuntimeException("value");
      };
      case 70 -> 
      switch(bytes[valBeg + 1]) {
        case 65 -> 
        switch(bytes[valBeg + 2]) {
          case 67 -> FEDERAL_AGENCY_COUPON;
          case 68 -> FEDERAL_AGENCY_DISCOUNT_NOTE;
          default -> throw new RuntimeException("value");
        };
        case 79 -> 
        switch(bytes[valBeg + 2]) {
          case 82 -> 
          switch(bytes[valBeg + 3]) {
            case '' -> FOREIGN_EXCHANGE_CONTRACT;
            case 87 -> FORWARD;
            default -> throw new RuntimeException("value");
          };
          default -> throw new RuntimeException("value");
        };
        case 85 -> FUTURE;
        default -> throw new RuntimeException("value");
      };
      case 71 -> GENERAL_OBLIGATION_BONDS;
      case 73 -> IOETTE_MORTGAGE;
      case 76 -> 
      switch(bytes[valBeg + 1]) {
        case 79 -> LETTER_OF_CREDIT;
        case 81 -> LIQUIDITY_NOTE;
        default -> throw new RuntimeException("value");
      };
      case 77 -> 
      switch(bytes[valBeg + 1]) {
        case 65 -> MATURED;
        case 66 -> MORTGAGE_BACKED_SECURITIES;
        case 70 -> MUTUAL_FUND;
        case 73 -> MORTGAGE_INTEREST_ONLY;
        case 76 -> MULTI_LEG_INSTRUMENT;
        case 80 -> 
        switch(bytes[valBeg + 2]) {
          case 79 -> MORTGAGE_PRINCIPAL_ONLY;
          case 80 -> MORTGAGE_PRIVATE_PLACEMENT;
          case 84 -> MISCELLANEOUS_PASS_THROUGH;
          default -> throw new RuntimeException("value");
        };
        case 84 -> 
        switch(bytes[valBeg + 2]) {
          case '' -> MANDATORY_TENDER;
          case 78 -> MEDIUM_TERM_NOTES;
          default -> throw new RuntimeException("value");
        };
        default -> throw new RuntimeException("value");
      };
      case 78 -> NO_SECURITY_TYPE;
      case 79 -> 
      switch(bytes[valBeg + 1]) {
        case 78 -> OVERNIGHT;
        case 80 -> OPTION;
        default -> throw new RuntimeException("value");
      };
      case 80 -> 
      switch(bytes[valBeg + 1]) {
        case 69 -> PRIVATE_EXPORT_FUNDING;
        case 70 -> PFANDBRIEFE;
        case 78 -> PROMISSORY_NOTE;
        case 83 -> PREFERRED_STOCK;
        case 90 -> PLAZOS_FIJOS;
        default -> throw new RuntimeException("value");
      };
      case 82 -> 
      switch(bytes[valBeg + 1]) {
        case 65 -> REVENUE_ANTICIPATION_NOTE;
        case 69 -> 
        switch(bytes[valBeg + 2]) {
          case 80 -> 
          switch(bytes[valBeg + 3]) {
            case 76 -> REPLACED;
            case 79 -> REPURCHASE;
            default -> throw new RuntimeException("value");
          };
          case 84 -> RETIRED;
          case 86 -> REVENUE_BONDS;
          default -> throw new RuntimeException("value");
        };
        case 86 -> 
        switch(bytes[valBeg + 2]) {
          case 76 -> 
          switch(bytes[valBeg + 3]) {
            case 86 -> 
            switch(bytes[valBeg + 4]) {
              case '' -> REVOLVER_LOAN;
              case 84 -> REVOLVER_TERM_LOAN;
              default -> throw new RuntimeException("value");
            };
            default -> throw new RuntimeException("value");
          };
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
            case 76 -> SECURITIES_LOAN;
            case 80 -> SECURITIES_PLEDGE;
            default -> throw new RuntimeException("value");
          };
          default -> throw new RuntimeException("value");
        };
        case 80 -> 
        switch(bytes[valBeg + 2]) {
          case 67 -> 
          switch(bytes[valBeg + 3]) {
            case 76 -> 
            switch(bytes[valBeg + 4]) {
              case 65 -> SPECIAL_ASSESSMENT;
              case 79 -> SPECIAL_OBLIGATION;
              case 84 -> SPECIAL_TAX;
              default -> throw new RuntimeException("value");
            };
            default -> throw new RuntimeException("value");
          };
          default -> throw new RuntimeException("value");
        };
        case 84 -> 
        switch(bytes[valBeg + 2]) {
          case 78 -> SHORT_TERM_LOAN_NOTE;
          case 82 -> STRUCTURED_NOTES;
          default -> throw new RuntimeException("value");
        };
        case 85 -> USD_SUPRANATIONAL_COUPONS;
        case 87 -> SWING_LINE_FACILITY;
        default -> throw new RuntimeException("value");
      };
      case 84 -> 
      switch(bytes[valBeg + 1]) {
        case 65 -> 
        switch(bytes[valBeg + 2]) {
          case 78 -> TAX_ANTICIPATION_NOTE;
          case 88 -> TAX_ALLOCATION;
          default -> throw new RuntimeException("value");
        };
        case 66 -> 
        switch(bytes[valBeg + 2]) {
          case 65 -> TO_BE_ANNOUNCED;
          case 73 -> US_TREASURY_BILL_TBILL;
          case 79 -> US_TREASURY_BOND;
          default -> throw new RuntimeException("value");
        };
        case 67 -> PRINCIPAL_STRIP_OF_A_CALLABLE_BOND_OR_NOTE;
        case 68 -> TIME_DEPOSIT;
        case 69 -> 
        switch(bytes[valBeg + 2]) {
          case 67 -> TAX_EXEMPT_COMMERCIAL_PAPER;
          case 82 -> TERM_LOAN;
          default -> throw new RuntimeException("value");
        };
        case 73 -> 
        switch(bytes[valBeg + 2]) {
          case 78 -> INTEREST_STRIP_FROM_ANY_BOND_OR_NOTE;
          case 80 -> TREASURY_INFLATION_PROTECTED_SECURITIES;
          default -> throw new RuntimeException("value");
        };
        case 78 -> US_TREASURY_NOTE_TNOTE;
        case 80 -> PRINCIPAL_STRIP_FROM_A_NON_CALLABLE_BOND_OR_NOTE;
        case 82 -> TAX_REVENUE_ANTICIPATION_NOTE;
        default -> throw new RuntimeException("value");
      };
      case 85 -> 
      switch(bytes[valBeg + 1]) {
        case 83 -> 
        switch(bytes[valBeg + 2]) {
          case 84 -> 
          switch(bytes[valBeg + 3]) {
            case '' -> US_TREASURY_NOTE_UST;
            case 66 -> US_TREASURY_BILL_USTB;
            default -> throw new RuntimeException("value");
          };
          default -> throw new RuntimeException("value");
        };
        default -> throw new RuntimeException("value");
      };
      case 86 -> VARIABLE_RATE_DEMAND_NOTE;
      case 87 -> 
      switch(bytes[valBeg + 1]) {
        case 65 -> WARRANT;
        case 73 -> WITHDRAWN;
        default -> throw new RuntimeException("value");
      };
      case 88 -> 
      switch(bytes[valBeg + 1]) {
        case 67 -> EXTENDED_COMM_NOTE;
        case 76 -> INDEXED_LINKED;
        default -> throw new RuntimeException("value");
      };
      case 89 -> 
      switch(bytes[valBeg + 1]) {
        case 65 -> YANKEE_CORPORATE_BOND;
        case 67 -> YANKEE_CERTIFICATE_OF_DEPOSIT;
        default -> throw new RuntimeException("value");
      };
      default -> throw new RuntimeException("value");
    };
  }
}