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
public class NewOrderCross extends AbstractMessage {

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
  private final CrossID crossID = new CrossID(this);
  private final CrossType crossType = new CrossType(this);
  private final CrossPrioritization crossPrioritization = new CrossPrioritization(this);
  private final SidesGroup sidesGroup = new SidesGroup(this);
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
  private final UnderlyingsGroup underlyingsGroup = new UnderlyingsGroup(this);
  private final LegsGroup1 legsGroup1 = new LegsGroup1(this);
  private final SettlType settlType = new SettlType(this);
  private final SettlDate settlDate = new SettlDate(this);
  private final HandlInst handlInst = new HandlInst(this);
  private final ExecInst execInst = new ExecInst(this);
  private final MinQty minQty = new MinQty(this);
  private final MaxFloor maxFloor = new MaxFloor(this);
  private final ExDestination exDestination = new ExDestination(this);
  private final TradingSessionsGroup tradingSessionsGroup = new TradingSessionsGroup(this);
  private final ProcessCode processCode = new ProcessCode(this);
  private final PrevClosePx prevClosePx = new PrevClosePx(this);
  private final LocateReqd locateReqd = new LocateReqd(this);
  private final TransactTime transactTime = new TransactTime(this);
  private final StipulationsGroup stipulationsGroup = new StipulationsGroup(this);
  private final OrdType ordType = new OrdType(this);
  private final PriceType priceType = new PriceType(this);
  private final Price price = new Price(this);
  private final StopPx stopPx = new StopPx(this);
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
  private final Currency currency = new Currency(this);
  private final ComplianceID complianceID = new ComplianceID(this);
  private final IOIID iOIID = new IOIID(this);
  private final QuoteID quoteID = new QuoteID(this);
  private final TimeInForce timeInForce = new TimeInForce(this);
  private final EffectiveTime effectiveTime = new EffectiveTime(this);
  private final ExpireDate expireDate = new ExpireDate(this);
  private final ExpireTime expireTime = new ExpireTime(this);
  private final GTBookingInst gTBookingInst = new GTBookingInst(this);
  private final MaxShow maxShow = new MaxShow(this);
  private final PegOffsetValue pegOffsetValue = new PegOffsetValue(this);
  private final PegMoveType pegMoveType = new PegMoveType(this);
  private final PegOffsetType pegOffsetType = new PegOffsetType(this);
  private final PegLimitType pegLimitType = new PegLimitType(this);
  private final PegRoundDirection pegRoundDirection = new PegRoundDirection(this);
  private final PegScope pegScope = new PegScope(this);
  private final DiscretionInst discretionInst = new DiscretionInst(this);
  private final DiscretionOffsetValue discretionOffsetValue = new DiscretionOffsetValue(this);
  private final DiscretionMoveType discretionMoveType = new DiscretionMoveType(this);
  private final DiscretionOffsetType discretionOffsetType = new DiscretionOffsetType(this);
  private final DiscretionLimitType discretionLimitType = new DiscretionLimitType(this);
  private final DiscretionRoundDirection discretionRoundDirection = new DiscretionRoundDirection(this);
  private final DiscretionScope discretionScope = new DiscretionScope(this);
  private final TargetStrategy targetStrategy = new TargetStrategy(this);
  private final TargetStrategyParameters targetStrategyParameters = new TargetStrategyParameters(this);
  private final ParticipationRate participationRate = new ParticipationRate(this);
  private final CancellationRights cancellationRights = new CancellationRights(this);
  private final MoneyLaunderingStatus moneyLaunderingStatus = new MoneyLaunderingStatus(this);
  private final RegistID registID = new RegistID(this);
  private final Designation designation = new Designation(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {1, 133, 10, 1, 100, 2, 106, 3, 107, 4, 11, 133, 110, 5, 111, 6, 114, 7, 115, 8, 116, 9, 117, 10, 12, 133, 120, 133, 121, 133, 122, 11, 126, 12, 128, 13, 129, 14, 13, 133, 140, 15, 142, 16, 143, 17, 144, 18, 145, 19, 15, 20, 152, 133, 167, 21, 168, 22, 18, 23, 200, 24, 201, 25, 202, 26, 203, 133, 206, 27, 207, 28, 21, 29, 210, 30, 211, 31, 212, 32, 213, 33, 218, 34, 22, 35, 220, 36, 221, 37, 222, 38, 223, 39, 224, 40, 225, 41, 226, 42, 227, 43, 228, 44, 229, 133, 23, 45, 231, 46, 232, 134, 233, 134, 234, 134, 235, 47, 236, 48, 239, 49, 240, 50, 241, 135, 242, 135, 243, 135, 244, 135, 245, 135, 246, 135, 247, 135, 248, 136, 249, 136, 250, 136, 251, 136, 252, 136, 253, 136, 254, 136, 255, 51, 256, 135, 257, 136, 305, 135, 306, 135, 307, 135, 308, 135, 309, 135, 310, 135, 311, 135, 312, 135, 313, 135, 315, 135, 316, 135, 317, 135, 318, 135, 336, 137, 34, 52, 347, 53, 348, 54, 349, 55, 35, 56, 350, 57, 351, 58, 354, 133, 355, 133, 362, 135, 363, 135, 364, 135, 365, 135, 369, 59, 376, 60, 377, 133, 38, 133, 386, 137, 388, 61, 389, 62, 40, 63, 423, 64, 427, 65, 43, 66, 432, 67, 435, 135, 436, 135, 44, 68, 447, 133, 448, 133, 452, 133, 453, 133, 454, 138, 455, 138, 456, 138, 457, 135, 458, 135, 459, 135, 460, 69, 461, 70, 462, 135, 463, 135, 467, 133, 468, 133, 469, 133, 470, 71, 471, 72, 472, 73, 479, 133, 48, 74, 480, 75, 481, 76, 49, 77, 494, 78, 497, 133, 50, 79, 513, 80, 516, 133, 52, 81, 523, 133, 524, 133, 525, 133, 526, 133, 528, 133, 529, 133, 538, 133, 539, 133, 54, 133, 541, 82, 542, 135, 543, 83, 544, 133, 545, 133, 548, 84, 549, 85, 55, 86, 550, 87, 552, 133, 555, 136, 556, 136, 56, 88, 57, 89, 58, 133, 581, 133, 582, 133, 583, 133, 589, 133, 59, 90, 590, 133, 591, 133, 592, 135, 593, 135, 594, 135, 595, 135, 596, 136, 597, 136, 598, 136, 599, 136, 60, 91, 600, 136, 601, 136, 602, 136, 603, 136, 604, 136, 605, 136, 606, 136, 607, 136, 608, 136, 609, 136, 610, 136, 611, 136, 612, 136, 613, 136, 614, 136, 615, 136, 616, 136, 617, 136, 618, 136, 619, 136, 620, 136, 621, 136, 622, 136, 623, 136, 624, 136, 625, 137, 627, 139, 628, 139, 629, 139, 63, 92, 630, 139, 635, 133, 64, 93, 65, 94, 659, 133, 660, 133, 661, 133, 662, 95, 663, 96, 667, 97, 691, 98, 696, 99, 697, 100, 698, 101, 699, 102, 70, 133, 701, 103, 711, 135, 736, 133, 739, 136, 740, 136, 75, 133, 761, 104, 762, 105, 763, 135, 764, 136, 77, 133, 775, 133, 78, 133, 79, 133, 8, 106, 80, 133, 802, 133, 803, 133, 804, 133, 805, 133, 81, 107, 810, 135, 835, 108, 836, 109, 837, 110, 838, 111, 840, 112, 841, 113, 842, 114, 843, 115, 844, 116, 846, 117, 847, 118, 848, 119, 849, 120, 854, 133, 864, 140, 865, 140, 866, 140, 867, 140, 868, 140, 873, 121, 874, 122, 875, 123, 876, 124, 877, 135, 878, 135, 879, 135, 882, 135, 883, 135, 884, 135, 885, 135, 886, 135, 887, 135, 888, 135, 889, 135, 89, 125, 9, 126, 90, 127, 91, 128, 93, 129, 941, 135, 942, 136, 947, 130, 955, 136, 956, 136, 97, 131, 99, 132});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, checkSum, exDestination, issuer, securityDesc, minQty, maxFloor, locateReqd, onBehalfOfCompID, onBehalfOfSubID, quoteID, origSendingTime, expireTime, deliverToCompID, deliverToSubID, prevClosePx, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, currency, securityType, effectiveTime, execInst, maturityMonthYear, putOrCall, strikePrice, optAttribute, securityExchange, handlInst, maxShow, pegOffsetValue, xmlDataLen, xmlData, spread, securityIDSource, benchmarkCurveCurrency, benchmarkCurveName, benchmarkCurvePoint, couponRate, couponPaymentDate, issueDate, repurchaseTerm, repurchaseRate, factor, iOIID, contractMultiplier, yieldType, yield, repoCollateralSecurityType, redemptionDate, creditRating, msgSeqNum, messageEncoding, encodedIssuerLen, encodedIssuer, msgType, encodedSecurityDescLen, encodedSecurityDesc, lastMsgSeqNumProcessed, complianceID, discretionInst, discretionOffsetValue, ordType, priceType, gTBookingInst, possDupFlag, expireDate, price, product, cFICode, countryOfIssue, stateOrProvinceOfIssue, localeOfIssue, securityID, cancellationRights, moneyLaunderingStatus, senderCompID, designation, senderSubID, registID, sendingTime, maturityDate, instrRegistry, crossID, crossType, symbol, crossPrioritization, targetCompID, targetSubID, timeInForce, transactTime, settlType, settlDate, symbolSfx, benchmarkPrice, benchmarkPriceType, contractSettlMonth, pool, yieldRedemptionDate, yieldRedemptionPrice, yieldRedemptionPriceType, benchmarkSecurityID, yieldCalcDate, benchmarkSecurityIDSource, securitySubType, beginString, processCode, pegMoveType, pegOffsetType, pegLimitType, pegRoundDirection, pegScope, discretionMoveType, discretionOffsetType, discretionLimitType, discretionRoundDirection, discretionScope, targetStrategy, targetStrategyParameters, participationRate, datedDate, interestAccrualDate, cPProgram, cPRegType, signature, bodyLength, secureDataLen, secureData, signatureLength, strikeCurrency, possResend, stopPx};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {sidesGroup, stipulationsGroup, underlyingsGroup, legsGroup1, tradingSessionsGroup, securityAltIDGroup, hopsGroup, eventsGroup};

  public NewOrderCross() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 133);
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
    valLim = crossID.write(valLim);
    valLim = crossType.write(valLim);
    valLim = crossPrioritization.write(valLim);
    valLim = sidesGroup.write(valLim);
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
    valLim = underlyingsGroup.write(valLim);
    valLim = legsGroup1.write(valLim);
    valLim = settlType.write(valLim);
    valLim = settlDate.write(valLim);
    valLim = handlInst.write(valLim);
    valLim = execInst.write(valLim);
    valLim = minQty.write(valLim);
    valLim = maxFloor.write(valLim);
    valLim = exDestination.write(valLim);
    valLim = tradingSessionsGroup.write(valLim);
    valLim = processCode.write(valLim);
    valLim = prevClosePx.write(valLim);
    valLim = locateReqd.write(valLim);
    valLim = transactTime.write(valLim);
    valLim = stipulationsGroup.write(valLim);
    valLim = ordType.write(valLim);
    valLim = priceType.write(valLim);
    valLim = price.write(valLim);
    valLim = stopPx.write(valLim);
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
    valLim = currency.write(valLim);
    valLim = complianceID.write(valLim);
    valLim = iOIID.write(valLim);
    valLim = quoteID.write(valLim);
    valLim = timeInForce.write(valLim);
    valLim = effectiveTime.write(valLim);
    valLim = expireDate.write(valLim);
    valLim = expireTime.write(valLim);
    valLim = gTBookingInst.write(valLim);
    valLim = maxShow.write(valLim);
    valLim = pegOffsetValue.write(valLim);
    valLim = pegMoveType.write(valLim);
    valLim = pegOffsetType.write(valLim);
    valLim = pegLimitType.write(valLim);
    valLim = pegRoundDirection.write(valLim);
    valLim = pegScope.write(valLim);
    valLim = discretionInst.write(valLim);
    valLim = discretionOffsetValue.write(valLim);
    valLim = discretionMoveType.write(valLim);
    valLim = discretionOffsetType.write(valLim);
    valLim = discretionLimitType.write(valLim);
    valLim = discretionRoundDirection.write(valLim);
    valLim = discretionScope.write(valLim);
    valLim = targetStrategy.write(valLim);
    valLim = targetStrategyParameters.write(valLim);
    valLim = participationRate.write(valLim);
    valLim = cancellationRights.write(valLim);
    valLim = moneyLaunderingStatus.write(valLim);
    valLim = registID.write(valLim);
    valLim = designation.write(valLim);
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