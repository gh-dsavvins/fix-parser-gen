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
public class IOI extends AbstractMessage {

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
  private final IOIID iOIID = new IOIID(this);
  private final IOITransType iOITransType = new IOITransType(this);
  private final IOIRefID iOIRefID = new IOIRefID(this);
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
  private final UnderlyingsGroup underlyingsGroup = new UnderlyingsGroup(this);
  private final Side side = new Side(this);
  private final QtyType qtyType = new QtyType(this);
  private final OrderQty orderQty = new OrderQty(this);
  private final CashOrderQty cashOrderQty = new CashOrderQty(this);
  private final OrderPercent orderPercent = new OrderPercent(this);
  private final RoundingDirection roundingDirection = new RoundingDirection(this);
  private final RoundingModulus roundingModulus = new RoundingModulus(this);
  private final IOIQty iOIQty = new IOIQty(this);
  private final Currency currency = new Currency(this);
  private final StipulationsGroup stipulationsGroup = new StipulationsGroup(this);
  private final LegsGroup legsGroup = new LegsGroup(this);
  private final PriceType priceType = new PriceType(this);
  private final Price price = new Price(this);
  private final ValidUntilTime validUntilTime = new ValidUntilTime(this);
  private final IOIQltyInd iOIQltyInd = new IOIQltyInd(this);
  private final IOINaturalFlag iOINaturalFlag = new IOINaturalFlag(this);
  private final IOIQualifiersGroup iOIQualifiersGroup = new IOIQualifiersGroup(this);
  private final Text text = new Text(this);
  private final EncodedTextLen encodedTextLen = new EncodedTextLen(this);
  private final EncodedText encodedText = new EncodedText(this);
  private final TransactTime transactTime = new TransactTime(this);
  private final URLLink uRLLink = new URLLink(this);
  private final RoutingIDsGroup routingIDsGroup = new RoutingIDsGroup(this);
  private final Spread spread = new Spread(this);
  private final BenchmarkCurveCurrency benchmarkCurveCurrency = new BenchmarkCurveCurrency(this);
  private final BenchmarkCurveName benchmarkCurveName = new BenchmarkCurveName(this);
  private final BenchmarkCurvePoint benchmarkCurvePoint = new BenchmarkCurvePoint(this);
  private final BenchmarkPrice benchmarkPrice = new BenchmarkPrice(this);
  private final BenchmarkPriceType benchmarkPriceType = new BenchmarkPriceType(this);
  private final BenchmarkSecurityID benchmarkSecurityID = new BenchmarkSecurityID(this);
  private final BenchmarkSecurityIDSource benchmarkSecurityIDSource = new BenchmarkSecurityIDSource(this);
  private final YieldType yieldType = new YieldType(this);
  private final Yield yield = new Yield(this);
  private final YieldCalcDate yieldCalcDate = new YieldCalcDate(this);
  private final YieldRedemptionDate yieldRedemptionDate = new YieldRedemptionDate(this);
  private final YieldRedemptionPrice yieldRedemptionPrice = new YieldRedemptionPrice(this);
  private final YieldRedemptionPriceType yieldRedemptionPriceType = new YieldRedemptionPriceType(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {10, 1, 104, 116, 106, 2, 107, 3, 115, 4, 116, 5, 122, 6, 128, 7, 129, 8, 130, 9, 142, 10, 143, 11, 144, 12, 145, 13, 149, 14, 15, 15, 152, 16, 167, 17, 199, 116, 200, 18, 201, 19, 202, 20, 206, 21, 207, 22, 212, 23, 213, 24, 215, 117, 216, 117, 217, 117, 218, 25, 22, 26, 220, 27, 221, 28, 222, 29, 223, 30, 224, 31, 225, 32, 226, 33, 227, 34, 228, 35, 23, 36, 231, 37, 232, 118, 233, 118, 234, 118, 235, 38, 236, 39, 239, 40, 240, 41, 241, 119, 242, 119, 243, 119, 244, 119, 245, 119, 246, 119, 247, 119, 248, 120, 249, 120, 25, 42, 250, 120, 251, 120, 252, 120, 253, 120, 254, 120, 255, 43, 256, 119, 257, 120, 26, 44, 27, 45, 28, 46, 305, 119, 306, 119, 307, 119, 308, 119, 309, 119, 310, 119, 311, 119, 312, 119, 313, 119, 315, 119, 316, 119, 317, 119, 318, 119, 34, 47, 347, 48, 348, 49, 349, 50, 35, 51, 350, 52, 351, 53, 354, 54, 355, 55, 362, 119, 363, 119, 364, 119, 365, 119, 369, 56, 38, 57, 423, 58, 43, 59, 435, 119, 436, 119, 44, 60, 454, 121, 455, 121, 456, 121, 457, 119, 458, 119, 459, 119, 460, 61, 461, 62, 462, 119, 463, 119, 468, 63, 469, 64, 470, 65, 471, 66, 472, 67, 48, 68, 49, 69, 50, 70, 516, 71, 52, 72, 54, 73, 541, 74, 542, 119, 543, 75, 55, 76, 555, 120, 556, 120, 56, 77, 57, 78, 58, 79, 592, 119, 593, 119, 594, 119, 595, 119, 596, 120, 597, 120, 598, 120, 599, 120, 60, 80, 600, 120, 601, 120, 602, 120, 603, 120, 604, 120, 605, 120, 606, 120, 607, 120, 608, 120, 609, 120, 610, 120, 611, 120, 612, 120, 613, 120, 614, 120, 615, 120, 616, 120, 617, 120, 618, 120, 619, 120, 62, 81, 620, 120, 621, 120, 622, 120, 623, 120, 624, 120, 627, 122, 628, 122, 629, 122, 630, 122, 65, 82, 662, 83, 663, 84, 667, 85, 682, 120, 683, 120, 688, 120, 689, 120, 691, 86, 696, 87, 697, 88, 698, 89, 699, 90, 701, 91, 711, 119, 739, 120, 740, 120, 761, 92, 762, 93, 763, 119, 764, 120, 788, 94, 8, 95, 810, 119, 854, 96, 864, 123, 865, 123, 866, 123, 867, 123, 868, 123, 873, 97, 874, 98, 875, 99, 876, 100, 877, 119, 878, 119, 879, 119, 882, 119, 883, 119, 884, 119, 885, 119, 886, 119, 887, 119, 888, 119, 889, 119, 89, 101, 898, 102, 9, 103, 90, 104, 91, 105, 913, 106, 914, 107, 915, 108, 916, 109, 917, 110, 918, 111, 919, 112, 93, 113, 941, 119, 942, 120, 947, 114, 955, 120, 956, 120, 97, 115});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, checkSum, issuer, securityDesc, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, deliverToCompID, deliverToSubID, iOINaturalFlag, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, uRLLink, currency, cashOrderQty, securityType, maturityMonthYear, putOrCall, strikePrice, optAttribute, securityExchange, xmlDataLen, xmlData, spread, securityIDSource, benchmarkCurveCurrency, benchmarkCurveName, benchmarkCurvePoint, couponRate, couponPaymentDate, issueDate, repurchaseTerm, repurchaseRate, factor, iOIID, contractMultiplier, yieldType, yield, repoCollateralSecurityType, redemptionDate, iOIQltyInd, creditRating, iOIRefID, iOIQty, iOITransType, msgSeqNum, messageEncoding, encodedIssuerLen, encodedIssuer, msgType, encodedSecurityDescLen, encodedSecurityDesc, encodedTextLen, encodedText, lastMsgSeqNumProcessed, orderQty, priceType, possDupFlag, price, product, cFICode, roundingDirection, roundingModulus, countryOfIssue, stateOrProvinceOfIssue, localeOfIssue, securityID, senderCompID, senderSubID, orderPercent, sendingTime, side, maturityDate, instrRegistry, symbol, targetCompID, targetSubID, text, transactTime, validUntilTime, symbolSfx, benchmarkPrice, benchmarkPriceType, contractSettlMonth, pool, yieldRedemptionDate, yieldRedemptionPrice, yieldRedemptionPriceType, benchmarkSecurityID, yieldCalcDate, benchmarkSecurityIDSource, securitySubType, terminationType, beginString, qtyType, datedDate, interestAccrualDate, cPProgram, cPRegType, signature, marginRatio, bodyLength, secureDataLen, secureData, agreementDesc, agreementID, agreementDate, startDate, endDate, agreementCurrency, deliveryType, signatureLength, strikeCurrency, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {iOIQualifiersGroup, routingIDsGroup, stipulationsGroup, underlyingsGroup, legsGroup, securityAltIDGroup, hopsGroup, eventsGroup};

  public IOI() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 116);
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
    valLim = iOIID.write(valLim);
    valLim = iOITransType.write(valLim);
    valLim = iOIRefID.write(valLim);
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
    valLim = underlyingsGroup.write(valLim);
    valLim = side.write(valLim);
    valLim = qtyType.write(valLim);
    valLim = orderQty.write(valLim);
    valLim = cashOrderQty.write(valLim);
    valLim = orderPercent.write(valLim);
    valLim = roundingDirection.write(valLim);
    valLim = roundingModulus.write(valLim);
    valLim = iOIQty.write(valLim);
    valLim = currency.write(valLim);
    valLim = stipulationsGroup.write(valLim);
    valLim = legsGroup.write(valLim);
    valLim = priceType.write(valLim);
    valLim = price.write(valLim);
    valLim = validUntilTime.write(valLim);
    valLim = iOIQltyInd.write(valLim);
    valLim = iOINaturalFlag.write(valLim);
    valLim = iOIQualifiersGroup.write(valLim);
    valLim = text.write(valLim);
    valLim = encodedTextLen.write(valLim);
    valLim = encodedText.write(valLim);
    valLim = transactTime.write(valLim);
    valLim = uRLLink.write(valLim);
    valLim = routingIDsGroup.write(valLim);
    valLim = spread.write(valLim);
    valLim = benchmarkCurveCurrency.write(valLim);
    valLim = benchmarkCurveName.write(valLim);
    valLim = benchmarkCurvePoint.write(valLim);
    valLim = benchmarkPrice.write(valLim);
    valLim = benchmarkPriceType.write(valLim);
    valLim = benchmarkSecurityID.write(valLim);
    valLim = benchmarkSecurityIDSource.write(valLim);
    valLim = yieldType.write(valLim);
    valLim = yield.write(valLim);
    valLim = yieldCalcDate.write(valLim);
    valLim = yieldRedemptionDate.write(valLim);
    valLim = yieldRedemptionPrice.write(valLim);
    valLim = yieldRedemptionPriceType.write(valLim);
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