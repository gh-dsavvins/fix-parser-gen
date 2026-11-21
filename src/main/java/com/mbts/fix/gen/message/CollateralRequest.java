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
public class CollateralRequest extends AbstractMessage {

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
  private final CollReqID collReqID = new CollReqID(this);
  private final CollAsgnReason collAsgnReason = new CollAsgnReason(this);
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
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {1, 1, 10, 2, 106, 3, 107, 4, 11, 5, 115, 6, 116, 7, 122, 8, 124, 120, 126, 9, 128, 10, 129, 11, 136, 121, 137, 121, 138, 121, 139, 121, 142, 12, 143, 13, 144, 14, 145, 15, 15, 16, 159, 17, 167, 18, 17, 120, 198, 19, 200, 20, 201, 21, 202, 22, 206, 23, 207, 24, 212, 25, 213, 26, 218, 27, 22, 28, 220, 29, 221, 30, 222, 31, 223, 32, 224, 33, 225, 34, 226, 35, 227, 36, 228, 37, 231, 38, 232, 122, 233, 122, 234, 122, 239, 39, 240, 40, 241, 123, 242, 123, 243, 123, 244, 123, 245, 123, 246, 123, 247, 123, 248, 124, 249, 124, 250, 124, 251, 124, 252, 124, 253, 124, 254, 124, 255, 41, 256, 123, 257, 124, 305, 123, 306, 123, 307, 123, 308, 123, 309, 123, 310, 123, 311, 123, 312, 123, 313, 123, 315, 123, 316, 123, 317, 123, 318, 123, 336, 42, 34, 43, 347, 44, 348, 45, 349, 46, 35, 47, 350, 48, 351, 49, 354, 50, 355, 51, 362, 123, 363, 123, 364, 123, 365, 123, 369, 52, 37, 53, 423, 54, 43, 55, 435, 123, 436, 123, 44, 56, 447, 125, 448, 125, 452, 125, 453, 125, 454, 126, 455, 126, 456, 126, 457, 123, 458, 123, 459, 123, 460, 57, 461, 58, 462, 123, 463, 123, 470, 59, 471, 60, 472, 61, 48, 62, 49, 63, 50, 64, 52, 65, 523, 125, 526, 66, 53, 67, 54, 68, 541, 69, 542, 123, 543, 70, 55, 71, 555, 124, 556, 124, 56, 72, 57, 73, 571, 127, 58, 74, 581, 75, 592, 123, 593, 123, 594, 123, 595, 123, 596, 124, 597, 124, 598, 124, 599, 124, 60, 76, 600, 124, 601, 124, 602, 124, 603, 124, 604, 124, 605, 124, 606, 124, 607, 124, 608, 124, 609, 124, 610, 124, 611, 124, 612, 124, 613, 124, 614, 124, 615, 124, 616, 124, 617, 124, 618, 124, 619, 124, 620, 124, 621, 124, 622, 124, 623, 124, 624, 124, 625, 77, 627, 128, 628, 128, 629, 128, 630, 128, 64, 78, 65, 79, 662, 80, 663, 81, 667, 82, 691, 83, 699, 84, 711, 123, 715, 85, 716, 86, 717, 87, 739, 124, 740, 124, 761, 88, 762, 89, 763, 123, 764, 124, 768, 129, 769, 129, 770, 129, 771, 129, 788, 90, 8, 91, 802, 125, 803, 125, 810, 123, 818, 127, 854, 92, 864, 130, 865, 130, 866, 130, 867, 130, 868, 130, 873, 93, 874, 94, 875, 95, 876, 96, 877, 123, 878, 123, 879, 123, 882, 123, 883, 123, 884, 123, 885, 123, 886, 123, 887, 123, 888, 123, 889, 123, 89, 97, 891, 121, 894, 98, 895, 99, 897, 127, 898, 100, 899, 101, 9, 102, 90, 103, 900, 104, 901, 105, 91, 106, 913, 107, 914, 108, 915, 109, 916, 110, 917, 111, 918, 112, 919, 113, 920, 114, 921, 115, 922, 116, 93, 117, 941, 123, 942, 124, 944, 123, 947, 118, 955, 124, 956, 124, 97, 119});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, account, checkSum, issuer, securityDesc, clOrdID, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, expireTime, deliverToCompID, deliverToSubID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, currency, accruedInterestAmt, securityType, secondaryOrderID, maturityMonthYear, putOrCall, strikePrice, optAttribute, securityExchange, xmlDataLen, xmlData, spread, securityIDSource, benchmarkCurveCurrency, benchmarkCurveName, benchmarkCurvePoint, couponRate, couponPaymentDate, issueDate, repurchaseTerm, repurchaseRate, factor, contractMultiplier, repoCollateralSecurityType, redemptionDate, creditRating, tradingSessionID, msgSeqNum, messageEncoding, encodedIssuerLen, encodedIssuer, msgType, encodedSecurityDescLen, encodedSecurityDesc, encodedTextLen, encodedText, lastMsgSeqNumProcessed, orderID, priceType, possDupFlag, price, product, cFICode, countryOfIssue, stateOrProvinceOfIssue, localeOfIssue, securityID, senderCompID, senderSubID, sendingTime, secondaryClOrdID, quantity, side, maturityDate, instrRegistry, symbol, targetCompID, targetSubID, text, accountType, transactTime, tradingSessionSubID, settlDate, symbolSfx, benchmarkPrice, benchmarkPriceType, contractSettlMonth, pool, benchmarkSecurityID, clearingBusinessDate, settlSessID, settlSessSubID, benchmarkSecurityIDSource, securitySubType, terminationType, beginString, qtyType, datedDate, interestAccrualDate, cPProgram, cPRegType, signature, collReqID, collAsgnReason, marginRatio, marginExcess, bodyLength, secureDataLen, totalNetValue, cashOutstanding, secureData, agreementDesc, agreementID, agreementDate, startDate, endDate, agreementCurrency, deliveryType, endAccruedInterestAmt, startCash, endCash, signatureLength, strikeCurrency, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {execsGroup1, miscFeesGroup, stipulationsGroup, underlyingsGroup3, legsGroup1, partyIDsGroup, securityAltIDGroup, tradesGroup, hopsGroup, trdRegTimestampsGroup, eventsGroup};

  public CollateralRequest() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 120);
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
    valLim = collReqID.write(valLim);
    valLim = collAsgnReason.write(valLim);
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