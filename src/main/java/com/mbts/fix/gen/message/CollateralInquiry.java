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
public class CollateralInquiry extends AbstractMessage {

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
  private final CollInquiryQualifierGroup collInquiryQualifierGroup = new CollInquiryQualifierGroup(this);
  private final SubscriptionRequestType subscriptionRequestType = new SubscriptionRequestType(this);
  private final ResponseTransportType responseTransportType = new ResponseTransportType(this);
  private final ResponseDestination responseDestination = new ResponseDestination(this);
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
  private final MarginExcess marginExcess = new MarginExcess(this);
  private final TotalNetValue totalNetValue = new TotalNetValue(this);
  private final CashOutstanding cashOutstanding = new CashOutstanding(this);
  private final TrdRegTimestampsGroup trdRegTimestampsGroup = new TrdRegTimestampsGroup(this);
  private final Side side = new Side(this);
  private final Price price = new Price(this);
  private final PriceType priceType = new PriceType(this);
  private final AccruedInterestAmt accruedInterestAmt = new AccruedInterestAmt(this);
  private final EndAccruedInterestAmt endAccruedInterestAmt = new EndAccruedInterestAmt(this);
  private final StartCash startCash = new StartCash(this);
  private final EndCash endCash = new EndCash(this);
  private final Spread spread = new Spread(this);
  private final BenchmarkCurveCurrency benchmarkCurveCurrency = new BenchmarkCurveCurrency(this);
  private final BenchmarkCurveName benchmarkCurveName = new BenchmarkCurveName(this);
  private final BenchmarkCurvePoint benchmarkCurvePoint = new BenchmarkCurvePoint(this);
  private final BenchmarkPrice benchmarkPrice = new BenchmarkPrice(this);
  private final BenchmarkPriceType benchmarkPriceType = new BenchmarkPriceType(this);
  private final BenchmarkSecurityID benchmarkSecurityID = new BenchmarkSecurityID(this);
  private final BenchmarkSecurityIDSource benchmarkSecurityIDSource = new BenchmarkSecurityIDSource(this);
  private final StipulationsGroup stipulationsGroup = new StipulationsGroup(this);
  private final SettlDeliveryType settlDeliveryType = new SettlDeliveryType(this);
  private final StandInstDbType standInstDbType = new StandInstDbType(this);
  private final StandInstDbName standInstDbName = new StandInstDbName(this);
  private final StandInstDbID standInstDbID = new StandInstDbID(this);
  private final DlvyInstGroup dlvyInstGroup = new DlvyInstGroup(this);
  private final TradingSessionID tradingSessionID = new TradingSessionID(this);
  private final TradingSessionSubID tradingSessionSubID = new TradingSessionSubID(this);
  private final SettlSessID settlSessID = new SettlSessID(this);
  private final SettlSessSubID settlSessSubID = new SettlSessSubID(this);
  private final ClearingBusinessDate clearingBusinessDate = new ClearingBusinessDate(this);
  private final Text text = new Text(this);
  private final EncodedTextLen encodedTextLen = new EncodedTextLen(this);
  private final EncodedText encodedText = new EncodedText(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {1, 1, 10, 2, 106, 3, 107, 4, 11, 5, 115, 6, 116, 7, 122, 8, 124, 124, 128, 9, 129, 10, 142, 11, 143, 12, 144, 13, 145, 14, 15, 15, 159, 16, 165, 125, 167, 17, 169, 18, 17, 124, 170, 19, 171, 20, 172, 21, 198, 22, 200, 23, 201, 24, 202, 25, 206, 26, 207, 27, 212, 28, 213, 29, 218, 30, 22, 31, 220, 32, 221, 33, 222, 34, 223, 35, 224, 36, 225, 37, 226, 38, 227, 39, 228, 40, 231, 41, 232, 126, 233, 126, 234, 126, 239, 42, 240, 43, 241, 127, 242, 127, 243, 127, 244, 127, 245, 127, 246, 127, 247, 127, 248, 128, 249, 128, 250, 128, 251, 128, 252, 128, 253, 128, 254, 128, 255, 44, 256, 127, 257, 128, 263, 45, 305, 127, 306, 127, 307, 127, 308, 127, 309, 127, 310, 127, 311, 127, 312, 127, 313, 127, 315, 127, 316, 127, 317, 127, 318, 127, 336, 46, 34, 47, 347, 48, 348, 49, 349, 50, 35, 51, 350, 52, 351, 53, 354, 54, 355, 55, 362, 127, 363, 127, 364, 127, 365, 127, 369, 56, 37, 57, 423, 58, 43, 59, 435, 127, 436, 127, 44, 60, 447, 129, 448, 129, 452, 129, 453, 129, 454, 130, 455, 130, 456, 130, 457, 127, 458, 127, 459, 127, 460, 61, 461, 62, 462, 127, 463, 127, 470, 63, 471, 64, 472, 65, 48, 66, 49, 67, 50, 68, 52, 69, 523, 129, 526, 70, 53, 71, 54, 72, 541, 73, 542, 127, 543, 74, 55, 75, 555, 128, 556, 128, 56, 76, 57, 77, 571, 131, 58, 78, 581, 79, 592, 127, 593, 127, 594, 127, 595, 127, 596, 128, 597, 128, 598, 128, 599, 128, 600, 128, 601, 128, 602, 128, 603, 128, 604, 128, 605, 128, 606, 128, 607, 128, 608, 128, 609, 128, 610, 128, 611, 128, 612, 128, 613, 128, 614, 128, 615, 128, 616, 128, 617, 128, 618, 128, 619, 128, 620, 128, 621, 128, 622, 128, 623, 128, 624, 128, 625, 80, 627, 132, 628, 132, 629, 132, 630, 132, 64, 81, 65, 82, 662, 83, 663, 84, 667, 85, 691, 86, 699, 87, 711, 127, 715, 88, 716, 89, 717, 90, 725, 91, 726, 92, 739, 128, 740, 128, 761, 93, 762, 94, 763, 127, 764, 128, 768, 133, 769, 133, 770, 133, 771, 133, 781, 125, 782, 125, 783, 125, 784, 125, 785, 125, 786, 125, 787, 125, 788, 95, 8, 96, 801, 125, 802, 129, 803, 129, 810, 127, 818, 131, 85, 125, 854, 97, 864, 134, 865, 134, 866, 134, 867, 134, 868, 134, 873, 98, 874, 99, 875, 100, 876, 101, 877, 127, 878, 127, 879, 127, 882, 127, 883, 127, 884, 127, 885, 127, 886, 127, 887, 127, 888, 127, 889, 127, 89, 102, 896, 135, 897, 131, 898, 103, 899, 104, 9, 105, 90, 106, 900, 107, 901, 108, 909, 109, 91, 110, 913, 111, 914, 112, 915, 113, 916, 114, 917, 115, 918, 116, 919, 117, 920, 118, 921, 119, 922, 120, 93, 121, 938, 135, 941, 127, 942, 128, 947, 122, 955, 128, 956, 128, 97, 123});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, account, checkSum, issuer, securityDesc, clOrdID, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, deliverToCompID, deliverToSubID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, currency, accruedInterestAmt, securityType, standInstDbType, standInstDbName, standInstDbID, settlDeliveryType, secondaryOrderID, maturityMonthYear, putOrCall, strikePrice, optAttribute, securityExchange, xmlDataLen, xmlData, spread, securityIDSource, benchmarkCurveCurrency, benchmarkCurveName, benchmarkCurvePoint, couponRate, couponPaymentDate, issueDate, repurchaseTerm, repurchaseRate, factor, contractMultiplier, repoCollateralSecurityType, redemptionDate, creditRating, subscriptionRequestType, tradingSessionID, msgSeqNum, messageEncoding, encodedIssuerLen, encodedIssuer, msgType, encodedSecurityDescLen, encodedSecurityDesc, encodedTextLen, encodedText, lastMsgSeqNumProcessed, orderID, priceType, possDupFlag, price, product, cFICode, countryOfIssue, stateOrProvinceOfIssue, localeOfIssue, securityID, senderCompID, senderSubID, sendingTime, secondaryClOrdID, quantity, side, maturityDate, instrRegistry, symbol, targetCompID, targetSubID, text, accountType, tradingSessionSubID, settlDate, symbolSfx, benchmarkPrice, benchmarkPriceType, contractSettlMonth, pool, benchmarkSecurityID, clearingBusinessDate, settlSessID, settlSessSubID, responseTransportType, responseDestination, benchmarkSecurityIDSource, securitySubType, terminationType, beginString, qtyType, datedDate, interestAccrualDate, cPProgram, cPRegType, signature, marginRatio, marginExcess, bodyLength, secureDataLen, totalNetValue, cashOutstanding, collInquiryID, secureData, agreementDesc, agreementID, agreementDate, startDate, endDate, agreementCurrency, deliveryType, endAccruedInterestAmt, startCash, endCash, signatureLength, strikeCurrency, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {execsGroup1, dlvyInstGroup, stipulationsGroup, underlyingsGroup, legsGroup1, partyIDsGroup, securityAltIDGroup, tradesGroup, hopsGroup, trdRegTimestampsGroup, eventsGroup, collInquiryQualifierGroup};

  public CollateralInquiry() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 124);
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
    valLim = collInquiryQualifierGroup.write(valLim);
    valLim = subscriptionRequestType.write(valLim);
    valLim = responseTransportType.write(valLim);
    valLim = responseDestination.write(valLim);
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
    valLim = marginExcess.write(valLim);
    valLim = totalNetValue.write(valLim);
    valLim = cashOutstanding.write(valLim);
    valLim = trdRegTimestampsGroup.write(valLim);
    valLim = side.write(valLim);
    valLim = price.write(valLim);
    valLim = priceType.write(valLim);
    valLim = accruedInterestAmt.write(valLim);
    valLim = endAccruedInterestAmt.write(valLim);
    valLim = startCash.write(valLim);
    valLim = endCash.write(valLim);
    valLim = spread.write(valLim);
    valLim = benchmarkCurveCurrency.write(valLim);
    valLim = benchmarkCurveName.write(valLim);
    valLim = benchmarkCurvePoint.write(valLim);
    valLim = benchmarkPrice.write(valLim);
    valLim = benchmarkPriceType.write(valLim);
    valLim = benchmarkSecurityID.write(valLim);
    valLim = benchmarkSecurityIDSource.write(valLim);
    valLim = stipulationsGroup.write(valLim);
    valLim = settlDeliveryType.write(valLim);
    valLim = standInstDbType.write(valLim);
    valLim = standInstDbName.write(valLim);
    valLim = standInstDbID.write(valLim);
    valLim = dlvyInstGroup.write(valLim);
    valLim = tradingSessionID.write(valLim);
    valLim = tradingSessionSubID.write(valLim);
    valLim = settlSessID.write(valLim);
    valLim = settlSessSubID.write(valLim);
    valLim = clearingBusinessDate.write(valLim);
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