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
public class CollateralAssignment extends AbstractMessage {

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
  private final CollAsgnID collAsgnID = new CollAsgnID(this);
  private final CollReqID collReqID = new CollReqID(this);
  private final CollAsgnReason collAsgnReason = new CollAsgnReason(this);
  private final CollAsgnTransType collAsgnTransType = new CollAsgnTransType(this);
  private final CollAsgnRefID collAsgnRefID = new CollAsgnRefID(this);
  private final TransactTime transactTime = new TransactTime(this);
  private final ExpireTime expireTime = new ExpireTime(this);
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
  private final UnderlyingsGroup3 underlyingsGroup3 = new UnderlyingsGroup3(this);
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
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {1, 1, 10, 2, 106, 3, 107, 4, 11, 5, 115, 6, 116, 7, 122, 8, 124, 127, 126, 9, 128, 10, 129, 11, 136, 128, 137, 128, 138, 128, 139, 128, 142, 12, 143, 13, 144, 14, 145, 15, 15, 16, 159, 17, 165, 129, 167, 18, 169, 19, 17, 127, 170, 20, 171, 21, 172, 22, 198, 23, 200, 24, 201, 25, 202, 26, 206, 27, 207, 28, 212, 29, 213, 30, 218, 31, 22, 32, 220, 33, 221, 34, 222, 35, 223, 36, 224, 37, 225, 38, 226, 39, 227, 40, 228, 41, 231, 42, 232, 130, 233, 130, 234, 130, 239, 43, 240, 44, 241, 131, 242, 131, 243, 131, 244, 131, 245, 131, 246, 131, 247, 131, 248, 132, 249, 132, 250, 132, 251, 132, 252, 132, 253, 132, 254, 132, 255, 45, 256, 131, 257, 132, 305, 131, 306, 131, 307, 131, 308, 131, 309, 131, 310, 131, 311, 131, 312, 131, 313, 131, 315, 131, 316, 131, 317, 131, 318, 131, 336, 46, 34, 47, 347, 48, 348, 49, 349, 50, 35, 51, 350, 52, 351, 53, 354, 54, 355, 55, 362, 131, 363, 131, 364, 131, 365, 131, 369, 56, 37, 57, 423, 58, 43, 59, 435, 131, 436, 131, 44, 60, 447, 133, 448, 133, 452, 133, 453, 133, 454, 134, 455, 134, 456, 134, 457, 131, 458, 131, 459, 131, 460, 61, 461, 62, 462, 131, 463, 131, 470, 63, 471, 64, 472, 65, 48, 66, 49, 67, 50, 68, 52, 69, 523, 133, 526, 70, 53, 71, 54, 72, 541, 73, 542, 131, 543, 74, 55, 75, 555, 132, 556, 132, 56, 76, 57, 77, 571, 135, 58, 78, 581, 79, 592, 131, 593, 131, 594, 131, 595, 131, 596, 132, 597, 132, 598, 132, 599, 132, 60, 80, 600, 132, 601, 132, 602, 132, 603, 132, 604, 132, 605, 132, 606, 132, 607, 132, 608, 132, 609, 132, 610, 132, 611, 132, 612, 132, 613, 132, 614, 132, 615, 132, 616, 132, 617, 132, 618, 132, 619, 132, 620, 132, 621, 132, 622, 132, 623, 132, 624, 132, 625, 81, 627, 136, 628, 136, 629, 136, 630, 136, 64, 82, 65, 83, 662, 84, 663, 85, 667, 86, 691, 87, 699, 88, 711, 131, 715, 89, 716, 90, 717, 91, 739, 132, 740, 132, 761, 92, 762, 93, 763, 131, 764, 132, 768, 137, 769, 137, 770, 137, 771, 137, 781, 129, 782, 129, 783, 129, 784, 129, 785, 129, 786, 129, 787, 129, 788, 94, 8, 95, 801, 129, 802, 133, 803, 133, 810, 131, 818, 135, 85, 129, 854, 96, 864, 138, 865, 138, 866, 138, 867, 138, 868, 138, 873, 97, 874, 98, 875, 99, 876, 100, 877, 131, 878, 131, 879, 131, 882, 131, 883, 131, 884, 131, 885, 131, 886, 131, 887, 131, 888, 131, 889, 131, 89, 101, 891, 128, 894, 102, 895, 103, 897, 135, 898, 104, 899, 105, 9, 106, 90, 107, 900, 108, 901, 109, 902, 110, 903, 111, 907, 112, 91, 113, 913, 114, 914, 115, 915, 116, 916, 117, 917, 118, 918, 119, 919, 120, 920, 121, 921, 122, 922, 123, 93, 124, 941, 131, 942, 132, 944, 131, 947, 125, 955, 132, 956, 132, 97, 126});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, account, checkSum, issuer, securityDesc, clOrdID, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, expireTime, deliverToCompID, deliverToSubID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, currency, accruedInterestAmt, securityType, standInstDbType, standInstDbName, standInstDbID, settlDeliveryType, secondaryOrderID, maturityMonthYear, putOrCall, strikePrice, optAttribute, securityExchange, xmlDataLen, xmlData, spread, securityIDSource, benchmarkCurveCurrency, benchmarkCurveName, benchmarkCurvePoint, couponRate, couponPaymentDate, issueDate, repurchaseTerm, repurchaseRate, factor, contractMultiplier, repoCollateralSecurityType, redemptionDate, creditRating, tradingSessionID, msgSeqNum, messageEncoding, encodedIssuerLen, encodedIssuer, msgType, encodedSecurityDescLen, encodedSecurityDesc, encodedTextLen, encodedText, lastMsgSeqNumProcessed, orderID, priceType, possDupFlag, price, product, cFICode, countryOfIssue, stateOrProvinceOfIssue, localeOfIssue, securityID, senderCompID, senderSubID, sendingTime, secondaryClOrdID, quantity, side, maturityDate, instrRegistry, symbol, targetCompID, targetSubID, text, accountType, transactTime, tradingSessionSubID, settlDate, symbolSfx, benchmarkPrice, benchmarkPriceType, contractSettlMonth, pool, benchmarkSecurityID, clearingBusinessDate, settlSessID, settlSessSubID, benchmarkSecurityIDSource, securitySubType, terminationType, beginString, qtyType, datedDate, interestAccrualDate, cPProgram, cPRegType, signature, collReqID, collAsgnReason, marginRatio, marginExcess, bodyLength, secureDataLen, totalNetValue, cashOutstanding, collAsgnID, collAsgnTransType, collAsgnRefID, secureData, agreementDesc, agreementID, agreementDate, startDate, endDate, agreementCurrency, deliveryType, endAccruedInterestAmt, startCash, endCash, signatureLength, strikeCurrency, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {execsGroup1, miscFeesGroup, dlvyInstGroup, stipulationsGroup, underlyingsGroup3, legsGroup1, partyIDsGroup, securityAltIDGroup, tradesGroup, hopsGroup, trdRegTimestampsGroup, eventsGroup};

  public CollateralAssignment() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 127);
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
    valLim = collAsgnID.write(valLim);
    valLim = collReqID.write(valLim);
    valLim = collAsgnReason.write(valLim);
    valLim = collAsgnTransType.write(valLim);
    valLim = collAsgnRefID.write(valLim);
    valLim = transactTime.write(valLim);
    valLim = expireTime.write(valLim);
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
    valLim = underlyingsGroup3.write(valLim);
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