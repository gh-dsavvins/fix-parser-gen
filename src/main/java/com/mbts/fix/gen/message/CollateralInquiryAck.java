package com.mbts.fix.gen.message;

import com.mbts.fix.gen.group.*;
import com.mbts.fix.api.*;

import com.mbts.fix.gen.FixTag;
import com.mbts.fix.gen.field.*;
import java.util.function.BiFunction;
import lombok.Getter;
import com.mbts.fix.message.*; 

@Getter
@SuppressWarnings ("unused")
public class CollateralInquiryAck extends AbstractMessage {

  private final BeginString beginString = new BeginString(this);
  private final BodyLength bodyLength = new BodyLength(this);
  private final MsgType msgType = new MsgType(this);
  private final SenderCompID senderCompID = new SenderCompID(this);
  private final TargetCompID targetCompID = new TargetCompID(this);
  private final OnBehalfOfCompID onBehalfOfCompID = new OnBehalfOfCompID(this);
  private final DeliverToCompID deliverToCompID = new DeliverToCompID(this);
  private final SecureDataLen secureDataLen = new SecureDataLen(this);
  private final SecureData secureData = new SecureData(this);
  private final MsgSeqNum msgSeqNum = new MsgSeqNum(this);
  private final SenderSubID senderSubID = new SenderSubID(this);
  private final SenderLocationID senderLocationID = new SenderLocationID(this);
  private final TargetSubID targetSubID = new TargetSubID(this);
  private final TargetLocationID targetLocationID = new TargetLocationID(this);
  private final OnBehalfOfSubID onBehalfOfSubID = new OnBehalfOfSubID(this);
  private final OnBehalfOfLocationID onBehalfOfLocationID = new OnBehalfOfLocationID(this);
  private final DeliverToSubID deliverToSubID = new DeliverToSubID(this);
  private final DeliverToLocationID deliverToLocationID = new DeliverToLocationID(this);
  private final PossDupFlag possDupFlag = new PossDupFlag(this);
  private final PossResend possResend = new PossResend(this);
  private final SendingTime sendingTime = new SendingTime(this);
  private final OrigSendingTime origSendingTime = new OrigSendingTime(this);
  private final XmlDataLen xmlDataLen = new XmlDataLen(this);
  private final XmlData xmlData = new XmlData(this);
  private final MessageEncoding messageEncoding = new MessageEncoding(this);
  private final LastMsgSeqNumProcessed lastMsgSeqNumProcessed = new LastMsgSeqNumProcessed(this);
  private final HopsGroup hopsGroup = new HopsGroup(this);
  private final CollInquiryID collInquiryID = new CollInquiryID(this);
  private final CollInquiryStatus collInquiryStatus = new CollInquiryStatus(this);
  private final CollInquiryResult collInquiryResult = new CollInquiryResult(this);
  private final CollInquiryQualifierGroup collInquiryQualifierGroup = new CollInquiryQualifierGroup(this);
  private final TotNumReports totNumReports = new TotNumReports(this);
  private final PartyIDsGroup partyIDsGroup = new PartyIDsGroup(this);
  private final Account account = new Account(this);
  private final AccountType accountType = new AccountType(this);
  private final ClOrdID clOrdID = new ClOrdID(this);
  private final OrderID orderID = new OrderID(this);
  private final SecondaryOrderID secondaryOrderID = new SecondaryOrderID(this);
  private final SecondaryClOrdID secondaryClOrdID = new SecondaryClOrdID(this);
  private final ExecsGroup1 execsGroup1 = new ExecsGroup1(this);
  private final TradesGroup tradesGroup = new TradesGroup(this);
  private final Symbol symbol = new Symbol(this);
  private final SymbolSfx symbolSfx = new SymbolSfx(this);
  private final SecurityID securityID = new SecurityID(this);
  private final SecurityIDSource securityIDSource = new SecurityIDSource(this);
  private final SecurityAltIDGroup securityAltIDGroup = new SecurityAltIDGroup(this);
  private final Product product = new Product(this);
  private final CFICode cFICode = new CFICode(this);
  private final SecurityType securityType = new SecurityType(this);
  private final SecuritySubType securitySubType = new SecuritySubType(this);
  private final MaturityMonthYear maturityMonthYear = new MaturityMonthYear(this);
  private final MaturityDate maturityDate = new MaturityDate(this);
  private final PutOrCall putOrCall = new PutOrCall(this);
  private final CouponPaymentDate couponPaymentDate = new CouponPaymentDate(this);
  private final IssueDate issueDate = new IssueDate(this);
  private final RepoCollateralSecurityType repoCollateralSecurityType = new RepoCollateralSecurityType(this);
  private final RepurchaseTerm repurchaseTerm = new RepurchaseTerm(this);
  private final RepurchaseRate repurchaseRate = new RepurchaseRate(this);
  private final Factor factor = new Factor(this);
  private final CreditRating creditRating = new CreditRating(this);
  private final InstrRegistry instrRegistry = new InstrRegistry(this);
  private final CountryOfIssue countryOfIssue = new CountryOfIssue(this);
  private final StateOrProvinceOfIssue stateOrProvinceOfIssue = new StateOrProvinceOfIssue(this);
  private final LocaleOfIssue localeOfIssue = new LocaleOfIssue(this);
  private final RedemptionDate redemptionDate = new RedemptionDate(this);
  private final StrikePrice strikePrice = new StrikePrice(this);
  private final StrikeCurrency strikeCurrency = new StrikeCurrency(this);
  private final OptAttribute optAttribute = new OptAttribute(this);
  private final ContractMultiplier contractMultiplier = new ContractMultiplier(this);
  private final CouponRate couponRate = new CouponRate(this);
  private final SecurityExchange securityExchange = new SecurityExchange(this);
  private final Issuer issuer = new Issuer(this);
  private final EncodedIssuerLen encodedIssuerLen = new EncodedIssuerLen(this);
  private final EncodedIssuer encodedIssuer = new EncodedIssuer(this);
  private final SecurityDesc securityDesc = new SecurityDesc(this);
  private final EncodedSecurityDescLen encodedSecurityDescLen = new EncodedSecurityDescLen(this);
  private final EncodedSecurityDesc encodedSecurityDesc = new EncodedSecurityDesc(this);
  private final Pool pool = new Pool(this);
  private final ContractSettlMonth contractSettlMonth = new ContractSettlMonth(this);
  private final CPProgram cPProgram = new CPProgram(this);
  private final CPRegType cPRegType = new CPRegType(this);
  private final EventsGroup eventsGroup = new EventsGroup(this);
  private final DatedDate datedDate = new DatedDate(this);
  private final InterestAccrualDate interestAccrualDate = new InterestAccrualDate(this);
  private final AgreementDesc agreementDesc = new AgreementDesc(this);
  private final AgreementID agreementID = new AgreementID(this);
  private final AgreementDate agreementDate = new AgreementDate(this);
  private final AgreementCurrency agreementCurrency = new AgreementCurrency(this);
  private final TerminationType terminationType = new TerminationType(this);
  private final StartDate startDate = new StartDate(this);
  private final EndDate endDate = new EndDate(this);
  private final DeliveryType deliveryType = new DeliveryType(this);
  private final MarginRatio marginRatio = new MarginRatio(this);
  private final SettlDate settlDate = new SettlDate(this);
  private final Quantity quantity = new Quantity(this);
  private final QtyType qtyType = new QtyType(this);
  private final Currency currency = new Currency(this);
  private final LegsGroup1 legsGroup1 = new LegsGroup1(this);
  private final UnderlyingsGroup underlyingsGroup = new UnderlyingsGroup(this);
  private final TradingSessionID tradingSessionID = new TradingSessionID(this);
  private final TradingSessionSubID tradingSessionSubID = new TradingSessionSubID(this);
  private final SettlSessID settlSessID = new SettlSessID(this);
  private final SettlSessSubID settlSessSubID = new SettlSessSubID(this);
  private final ClearingBusinessDate clearingBusinessDate = new ClearingBusinessDate(this);
  private final ResponseTransportType responseTransportType = new ResponseTransportType(this);
  private final ResponseDestination responseDestination = new ResponseDestination(this);
  private final Text text = new Text(this);
  private final EncodedTextLen encodedTextLen = new EncodedTextLen(this);
  private final EncodedText encodedText = new EncodedText(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {1, 1, 10, 2, 106, 3, 107, 4, 11, 5, 115, 6, 116, 7, 122, 8, 124, 104, 128, 9, 129, 10, 142, 11, 143, 12, 144, 13, 145, 14, 15, 15, 167, 16, 17, 104, 198, 17, 200, 18, 201, 19, 202, 20, 206, 21, 207, 22, 212, 23, 213, 24, 22, 25, 223, 26, 224, 27, 225, 28, 226, 29, 227, 30, 228, 31, 231, 32, 239, 33, 240, 34, 241, 105, 242, 105, 243, 105, 244, 105, 245, 105, 246, 105, 247, 105, 248, 106, 249, 106, 250, 106, 251, 106, 252, 106, 253, 106, 254, 106, 255, 35, 256, 105, 257, 106, 305, 105, 306, 105, 307, 105, 308, 105, 309, 105, 310, 105, 311, 105, 312, 105, 313, 105, 315, 105, 316, 105, 317, 105, 318, 105, 336, 36, 34, 37, 347, 38, 348, 39, 349, 40, 35, 41, 350, 42, 351, 43, 354, 44, 355, 45, 362, 105, 363, 105, 364, 105, 365, 105, 369, 46, 37, 47, 43, 48, 435, 105, 436, 105, 447, 107, 448, 107, 452, 107, 453, 107, 454, 108, 455, 108, 456, 108, 457, 105, 458, 105, 459, 105, 460, 49, 461, 50, 462, 105, 463, 105, 470, 51, 471, 52, 472, 53, 48, 54, 49, 55, 50, 56, 52, 57, 523, 107, 526, 58, 53, 59, 541, 60, 542, 105, 543, 61, 55, 62, 555, 106, 556, 106, 56, 63, 57, 64, 571, 109, 58, 65, 581, 66, 592, 105, 593, 105, 594, 105, 595, 105, 596, 106, 597, 106, 598, 106, 599, 106, 600, 106, 601, 106, 602, 106, 603, 106, 604, 106, 605, 106, 606, 106, 607, 106, 608, 106, 609, 106, 610, 106, 611, 106, 612, 106, 613, 106, 614, 106, 615, 106, 616, 106, 617, 106, 618, 106, 619, 106, 620, 106, 621, 106, 622, 106, 623, 106, 624, 106, 625, 67, 627, 110, 628, 110, 629, 110, 630, 110, 64, 68, 65, 69, 667, 70, 691, 71, 711, 105, 715, 72, 716, 73, 717, 74, 725, 75, 726, 76, 739, 106, 740, 106, 762, 77, 763, 105, 764, 106, 788, 78, 8, 79, 802, 107, 803, 107, 810, 105, 818, 109, 854, 80, 864, 111, 865, 111, 866, 111, 867, 111, 868, 111, 873, 81, 874, 82, 875, 83, 876, 84, 877, 105, 878, 105, 879, 105, 882, 105, 883, 105, 884, 105, 885, 105, 886, 105, 887, 105, 888, 105, 889, 105, 89, 85, 896, 112, 897, 109, 898, 86, 9, 87, 90, 88, 909, 89, 91, 90, 911, 91, 913, 92, 914, 93, 915, 94, 916, 95, 917, 96, 918, 97, 919, 98, 93, 99, 938, 112, 941, 105, 942, 106, 945, 100, 946, 101, 947, 102, 955, 106, 956, 106, 97, 103});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, account, checkSum, issuer, securityDesc, clOrdID, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, deliverToCompID, deliverToSubID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, currency, securityType, secondaryOrderID, maturityMonthYear, putOrCall, strikePrice, optAttribute, securityExchange, xmlDataLen, xmlData, securityIDSource, couponRate, couponPaymentDate, issueDate, repurchaseTerm, repurchaseRate, factor, contractMultiplier, repoCollateralSecurityType, redemptionDate, creditRating, tradingSessionID, msgSeqNum, messageEncoding, encodedIssuerLen, encodedIssuer, msgType, encodedSecurityDescLen, encodedSecurityDesc, encodedTextLen, encodedText, lastMsgSeqNumProcessed, orderID, possDupFlag, product, cFICode, countryOfIssue, stateOrProvinceOfIssue, localeOfIssue, securityID, senderCompID, senderSubID, sendingTime, secondaryClOrdID, quantity, maturityDate, instrRegistry, symbol, targetCompID, targetSubID, text, accountType, tradingSessionSubID, settlDate, symbolSfx, contractSettlMonth, pool, clearingBusinessDate, settlSessID, settlSessSubID, responseTransportType, responseDestination, securitySubType, terminationType, beginString, qtyType, datedDate, interestAccrualDate, cPProgram, cPRegType, signature, marginRatio, bodyLength, secureDataLen, collInquiryID, secureData, totNumReports, agreementDesc, agreementID, agreementDate, startDate, endDate, agreementCurrency, deliveryType, signatureLength, collInquiryStatus, collInquiryResult, strikeCurrency, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {execsGroup1, underlyingsGroup, legsGroup1, partyIDsGroup, securityAltIDGroup, tradesGroup, hopsGroup, eventsGroup, collInquiryQualifierGroup};

  public CollateralInquiryAck() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 104);
  }

  @Override
  protected AbstractField msgType() {
    return beginString;
  }

  @Override
  protected void writeUnmapped() {
    valBeg = 24;
    valLim = 24;
    int bodyBeg = 24;
    valLim = collInquiryID.write(valLim);
    valLim = collInquiryStatus.write(valLim);
    valLim = collInquiryResult.write(valLim);
    valLim = collInquiryQualifierGroup.write(valLim);
    valLim = totNumReports.write(valLim);
    valLim = partyIDsGroup.write(valLim);
    valLim = account.write(valLim);
    valLim = accountType.write(valLim);
    valLim = clOrdID.write(valLim);
    valLim = orderID.write(valLim);
    valLim = secondaryOrderID.write(valLim);
    valLim = secondaryClOrdID.write(valLim);
    valLim = execsGroup1.write(valLim);
    valLim = tradesGroup.write(valLim);
    valLim = symbol.write(valLim);
    valLim = symbolSfx.write(valLim);
    valLim = securityID.write(valLim);
    valLim = securityIDSource.write(valLim);
    valLim = securityAltIDGroup.write(valLim);
    valLim = product.write(valLim);
    valLim = cFICode.write(valLim);
    valLim = securityType.write(valLim);
    valLim = securitySubType.write(valLim);
    valLim = maturityMonthYear.write(valLim);
    valLim = maturityDate.write(valLim);
    valLim = putOrCall.write(valLim);
    valLim = couponPaymentDate.write(valLim);
    valLim = issueDate.write(valLim);
    valLim = repoCollateralSecurityType.write(valLim);
    valLim = repurchaseTerm.write(valLim);
    valLim = repurchaseRate.write(valLim);
    valLim = factor.write(valLim);
    valLim = creditRating.write(valLim);
    valLim = instrRegistry.write(valLim);
    valLim = countryOfIssue.write(valLim);
    valLim = stateOrProvinceOfIssue.write(valLim);
    valLim = localeOfIssue.write(valLim);
    valLim = redemptionDate.write(valLim);
    valLim = strikePrice.write(valLim);
    valLim = strikeCurrency.write(valLim);
    valLim = optAttribute.write(valLim);
    valLim = contractMultiplier.write(valLim);
    valLim = couponRate.write(valLim);
    valLim = securityExchange.write(valLim);
    valLim = issuer.write(valLim);
    valLim = encodedIssuerLen.write(valLim);
    valLim = encodedIssuer.write(valLim);
    valLim = securityDesc.write(valLim);
    valLim = encodedSecurityDescLen.write(valLim);
    valLim = encodedSecurityDesc.write(valLim);
    valLim = pool.write(valLim);
    valLim = contractSettlMonth.write(valLim);
    valLim = cPProgram.write(valLim);
    valLim = cPRegType.write(valLim);
    valLim = eventsGroup.write(valLim);
    valLim = datedDate.write(valLim);
    valLim = interestAccrualDate.write(valLim);
    valLim = agreementDesc.write(valLim);
    valLim = agreementID.write(valLim);
    valLim = agreementDate.write(valLim);
    valLim = agreementCurrency.write(valLim);
    valLim = terminationType.write(valLim);
    valLim = startDate.write(valLim);
    valLim = endDate.write(valLim);
    valLim = deliveryType.write(valLim);
    valLim = marginRatio.write(valLim);
    valLim = settlDate.write(valLim);
    valLim = quantity.write(valLim);
    valLim = qtyType.write(valLim);
    valLim = currency.write(valLim);
    valLim = legsGroup1.write(valLim);
    valLim = underlyingsGroup.write(valLim);
    valLim = tradingSessionID.write(valLim);
    valLim = tradingSessionSubID.write(valLim);
    valLim = settlSessID.write(valLim);
    valLim = settlSessSubID.write(valLim);
    valLim = clearingBusinessDate.write(valLim);
    valLim = responseTransportType.write(valLim);
    valLim = responseDestination.write(valLim);
    valLim = text.write(valLim);
    valLim = encodedTextLen.write(valLim);
    valLim = encodedText.write(valLim);
    int bodyLim = valLim;
    writeUnmapped(bodyLength, bodyLim - bodyBeg, beginString, checkSum);
  }

  @Override
  protected Tag unknownTag() {
    return FixTag.unknown;
  }

  @Override
  protected int writeMapped() {
    int fldLim = super.writeMapped();
    calcAndWriteBodyLengthMapped(bodyLength, beginString);
    calcAndWriteCheckSum(checkSum);
    return fldLim;
  }

}