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
public class CollateralReport extends AbstractMessage {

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
  private final CollRptID collRptID = new CollRptID(this);
  private final CollInquiryID collInquiryID = new CollInquiryID(this);
  private final CollStatus collStatus = new CollStatus(this);
  private final TotNumReports totNumReports = new TotNumReports(this);
  private final LastRptRequested lastRptRequested = new LastRptRequested(this);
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
  private final MiscFeesGroup miscFeesGroup = new MiscFeesGroup(this);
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
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {1, 1, 10, 2, 106, 3, 107, 4, 11, 5, 115, 6, 116, 7, 122, 8, 124, 125, 128, 9, 129, 10, 136, 126, 137, 126, 138, 126, 139, 126, 142, 11, 143, 12, 144, 13, 145, 14, 15, 15, 159, 16, 165, 127, 167, 17, 169, 18, 17, 125, 170, 19, 171, 20, 172, 21, 198, 22, 200, 23, 201, 24, 202, 25, 206, 26, 207, 27, 212, 28, 213, 29, 218, 30, 22, 31, 220, 32, 221, 33, 222, 34, 223, 35, 224, 36, 225, 37, 226, 38, 227, 39, 228, 40, 231, 41, 232, 128, 233, 128, 234, 128, 239, 42, 240, 43, 241, 129, 242, 129, 243, 129, 244, 129, 245, 129, 246, 129, 247, 129, 248, 130, 249, 130, 250, 130, 251, 130, 252, 130, 253, 130, 254, 130, 255, 44, 256, 129, 257, 130, 305, 129, 306, 129, 307, 129, 308, 129, 309, 129, 310, 129, 311, 129, 312, 129, 313, 129, 315, 129, 316, 129, 317, 129, 318, 129, 336, 45, 34, 46, 347, 47, 348, 48, 349, 49, 35, 50, 350, 51, 351, 52, 354, 53, 355, 54, 362, 129, 363, 129, 364, 129, 365, 129, 369, 55, 37, 56, 423, 57, 43, 58, 435, 129, 436, 129, 44, 59, 447, 131, 448, 131, 452, 131, 453, 131, 454, 132, 455, 132, 456, 132, 457, 129, 458, 129, 459, 129, 460, 60, 461, 61, 462, 129, 463, 129, 470, 62, 471, 63, 472, 64, 48, 65, 49, 66, 50, 67, 52, 68, 523, 131, 526, 69, 53, 70, 54, 71, 541, 72, 542, 129, 543, 73, 55, 74, 555, 130, 556, 130, 56, 75, 57, 76, 571, 133, 58, 77, 581, 78, 592, 129, 593, 129, 594, 129, 595, 129, 596, 130, 597, 130, 598, 130, 599, 130, 600, 130, 601, 130, 602, 130, 603, 130, 604, 130, 605, 130, 606, 130, 607, 130, 608, 130, 609, 130, 610, 130, 611, 130, 612, 130, 613, 130, 614, 130, 615, 130, 616, 130, 617, 130, 618, 130, 619, 130, 620, 130, 621, 130, 622, 130, 623, 130, 624, 130, 625, 79, 627, 134, 628, 134, 629, 134, 630, 134, 64, 80, 65, 81, 662, 82, 663, 83, 667, 84, 691, 85, 699, 86, 711, 129, 715, 87, 716, 88, 717, 89, 739, 130, 740, 130, 761, 90, 762, 91, 763, 129, 764, 130, 768, 135, 769, 135, 770, 135, 771, 135, 781, 127, 782, 127, 783, 127, 784, 127, 785, 127, 786, 127, 787, 127, 788, 92, 8, 93, 801, 127, 802, 131, 803, 131, 810, 129, 818, 133, 85, 127, 854, 94, 864, 136, 865, 136, 866, 136, 867, 136, 868, 136, 873, 95, 874, 96, 875, 97, 876, 98, 877, 129, 878, 129, 879, 129, 882, 129, 883, 129, 884, 129, 885, 129, 886, 129, 887, 129, 888, 129, 889, 129, 89, 99, 891, 126, 897, 133, 898, 100, 899, 101, 9, 102, 90, 103, 900, 104, 901, 105, 908, 106, 909, 107, 91, 108, 910, 109, 911, 110, 912, 111, 913, 112, 914, 113, 915, 114, 916, 115, 917, 116, 918, 117, 919, 118, 920, 119, 921, 120, 922, 121, 93, 122, 941, 129, 942, 130, 947, 123, 955, 130, 956, 130, 97, 124});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, account, checkSum, issuer, securityDesc, clOrdID, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, deliverToCompID, deliverToSubID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, currency, accruedInterestAmt, securityType, standInstDbType, standInstDbName, standInstDbID, settlDeliveryType, secondaryOrderID, maturityMonthYear, putOrCall, strikePrice, optAttribute, securityExchange, xmlDataLen, xmlData, spread, securityIDSource, benchmarkCurveCurrency, benchmarkCurveName, benchmarkCurvePoint, couponRate, couponPaymentDate, issueDate, repurchaseTerm, repurchaseRate, factor, contractMultiplier, repoCollateralSecurityType, redemptionDate, creditRating, tradingSessionID, msgSeqNum, messageEncoding, encodedIssuerLen, encodedIssuer, msgType, encodedSecurityDescLen, encodedSecurityDesc, encodedTextLen, encodedText, lastMsgSeqNumProcessed, orderID, priceType, possDupFlag, price, product, cFICode, countryOfIssue, stateOrProvinceOfIssue, localeOfIssue, securityID, senderCompID, senderSubID, sendingTime, secondaryClOrdID, quantity, side, maturityDate, instrRegistry, symbol, targetCompID, targetSubID, text, accountType, tradingSessionSubID, settlDate, symbolSfx, benchmarkPrice, benchmarkPriceType, contractSettlMonth, pool, benchmarkSecurityID, clearingBusinessDate, settlSessID, settlSessSubID, benchmarkSecurityIDSource, securitySubType, terminationType, beginString, qtyType, datedDate, interestAccrualDate, cPProgram, cPRegType, signature, marginRatio, marginExcess, bodyLength, secureDataLen, totalNetValue, cashOutstanding, collRptID, collInquiryID, secureData, collStatus, totNumReports, lastRptRequested, agreementDesc, agreementID, agreementDate, startDate, endDate, agreementCurrency, deliveryType, endAccruedInterestAmt, startCash, endCash, signatureLength, strikeCurrency, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {execsGroup1, miscFeesGroup, dlvyInstGroup, stipulationsGroup, underlyingsGroup, legsGroup1, partyIDsGroup, securityAltIDGroup, tradesGroup, hopsGroup, trdRegTimestampsGroup, eventsGroup};

  public CollateralReport() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 125);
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
    valLim = collRptID.write(valLim);
    valLim = collInquiryID.write(valLim);
    valLim = collStatus.write(valLim);
    valLim = totNumReports.write(valLim);
    valLim = lastRptRequested.write(valLim);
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
    valLim = miscFeesGroup.write(valLim);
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