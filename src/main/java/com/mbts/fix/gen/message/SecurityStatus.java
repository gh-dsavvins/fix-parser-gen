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
public class SecurityStatus extends AbstractMessage {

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
  private final SecurityStatusReqID securityStatusReqID = new SecurityStatusReqID(this);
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
  private final DeliveryForm deliveryForm = new DeliveryForm(this);
  private final PctAtRisk pctAtRisk = new PctAtRisk(this);
  private final InstrAttribGroup instrAttribGroup = new InstrAttribGroup(this);
  private final UnderlyingsGroup underlyingsGroup = new UnderlyingsGroup(this);
  private final LegsGroup1 legsGroup1 = new LegsGroup1(this);
  private final Currency currency = new Currency(this);
  private final TradingSessionID tradingSessionID = new TradingSessionID(this);
  private final TradingSessionSubID tradingSessionSubID = new TradingSessionSubID(this);
  private final UnsolicitedIndicator unsolicitedIndicator = new UnsolicitedIndicator(this);
  private final SecurityTradingStatus securityTradingStatus = new SecurityTradingStatus(this);
  private final FinancialStatus financialStatus = new FinancialStatus(this);
  private final CorporateAction corporateAction = new CorporateAction(this);
  private final HaltReasonChar haltReasonChar = new HaltReasonChar(this);
  private final InViewOfCommon inViewOfCommon = new InViewOfCommon(this);
  private final DueToRelated dueToRelated = new DueToRelated(this);
  private final BuyVolume buyVolume = new BuyVolume(this);
  private final SellVolume sellVolume = new SellVolume(this);
  private final HighPx highPx = new HighPx(this);
  private final LowPx lowPx = new LowPx(this);
  private final LastPx lastPx = new LastPx(this);
  private final TransactTime transactTime = new TransactTime(this);
  private final Adjustment adjustment = new Adjustment(this);
  private final Text text = new Text(this);
  private final EncodedTextLen encodedTextLen = new EncodedTextLen(this);
  private final EncodedText encodedText = new EncodedText(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {10, 1, 106, 2, 107, 3, 115, 4, 116, 5, 122, 6, 128, 7, 129, 8, 142, 9, 143, 10, 144, 11, 145, 12, 15, 13, 167, 14, 200, 15, 201, 16, 202, 17, 206, 18, 207, 19, 212, 20, 213, 21, 22, 22, 223, 23, 224, 24, 225, 25, 226, 26, 227, 27, 228, 28, 231, 29, 239, 30, 240, 31, 241, 94, 242, 94, 243, 94, 244, 94, 245, 94, 246, 94, 247, 94, 248, 95, 249, 95, 250, 95, 251, 95, 252, 95, 253, 95, 254, 95, 255, 32, 256, 94, 257, 95, 291, 33, 292, 34, 305, 94, 306, 94, 307, 94, 308, 94, 309, 94, 31, 35, 310, 94, 311, 94, 312, 94, 313, 94, 315, 94, 316, 94, 317, 94, 318, 94, 324, 36, 325, 37, 326, 38, 327, 39, 328, 40, 329, 41, 330, 42, 331, 43, 332, 44, 333, 45, 334, 46, 336, 47, 34, 48, 347, 49, 348, 50, 349, 51, 35, 52, 350, 53, 351, 54, 354, 55, 355, 56, 362, 94, 363, 94, 364, 94, 365, 94, 369, 57, 43, 58, 435, 94, 436, 94, 454, 96, 455, 96, 456, 96, 457, 94, 458, 94, 459, 94, 460, 59, 461, 60, 462, 94, 463, 94, 470, 61, 471, 62, 472, 63, 48, 64, 49, 65, 50, 66, 52, 67, 541, 68, 542, 94, 543, 69, 55, 70, 555, 95, 556, 95, 56, 71, 57, 72, 58, 73, 592, 94, 593, 94, 594, 94, 595, 94, 596, 95, 597, 95, 598, 95, 599, 95, 60, 74, 600, 95, 601, 95, 602, 95, 603, 95, 604, 95, 605, 95, 606, 95, 607, 95, 608, 95, 609, 95, 610, 95, 611, 95, 612, 95, 613, 95, 614, 95, 615, 95, 616, 95, 617, 95, 618, 95, 619, 95, 620, 95, 621, 95, 622, 95, 623, 95, 624, 95, 625, 75, 627, 97, 628, 97, 629, 97, 630, 97, 65, 76, 667, 77, 668, 78, 691, 79, 711, 94, 739, 95, 740, 95, 762, 80, 763, 94, 764, 95, 8, 81, 810, 94, 864, 98, 865, 98, 866, 98, 867, 98, 868, 98, 869, 82, 870, 99, 871, 99, 872, 99, 873, 83, 874, 84, 875, 85, 876, 86, 877, 94, 878, 94, 879, 94, 882, 94, 883, 94, 884, 94, 885, 94, 886, 94, 887, 94, 888, 94, 889, 94, 89, 87, 9, 88, 90, 89, 91, 90, 93, 91, 941, 94, 942, 95, 947, 92, 955, 95, 956, 95, 97, 93});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, checkSum, issuer, securityDesc, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, deliverToCompID, deliverToSubID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, currency, securityType, maturityMonthYear, putOrCall, strikePrice, optAttribute, securityExchange, xmlDataLen, xmlData, securityIDSource, couponRate, couponPaymentDate, issueDate, repurchaseTerm, repurchaseRate, factor, contractMultiplier, repoCollateralSecurityType, redemptionDate, creditRating, financialStatus, corporateAction, lastPx, securityStatusReqID, unsolicitedIndicator, securityTradingStatus, haltReasonChar, inViewOfCommon, dueToRelated, buyVolume, sellVolume, highPx, lowPx, adjustment, tradingSessionID, msgSeqNum, messageEncoding, encodedIssuerLen, encodedIssuer, msgType, encodedSecurityDescLen, encodedSecurityDesc, encodedTextLen, encodedText, lastMsgSeqNumProcessed, possDupFlag, product, cFICode, countryOfIssue, stateOrProvinceOfIssue, localeOfIssue, securityID, senderCompID, senderSubID, sendingTime, maturityDate, instrRegistry, symbol, targetCompID, targetSubID, text, transactTime, tradingSessionSubID, symbolSfx, contractSettlMonth, deliveryForm, pool, securitySubType, beginString, pctAtRisk, datedDate, interestAccrualDate, cPProgram, cPRegType, signature, bodyLength, secureDataLen, secureData, signatureLength, strikeCurrency, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {underlyingsGroup, legsGroup1, securityAltIDGroup, hopsGroup, eventsGroup, instrAttribGroup};

  public SecurityStatus() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 94);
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
    valLim = securityStatusReqID.write(valLim);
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
    valLim = deliveryForm.write(valLim);
    valLim = pctAtRisk.write(valLim);
    valLim = instrAttribGroup.write(valLim);
    valLim = underlyingsGroup.write(valLim);
    valLim = legsGroup1.write(valLim);
    valLim = currency.write(valLim);
    valLim = tradingSessionID.write(valLim);
    valLim = tradingSessionSubID.write(valLim);
    valLim = unsolicitedIndicator.write(valLim);
    valLim = securityTradingStatus.write(valLim);
    valLim = financialStatus.write(valLim);
    valLim = corporateAction.write(valLim);
    valLim = haltReasonChar.write(valLim);
    valLim = inViewOfCommon.write(valLim);
    valLim = dueToRelated.write(valLim);
    valLim = buyVolume.write(valLim);
    valLim = sellVolume.write(valLim);
    valLim = highPx.write(valLim);
    valLim = lowPx.write(valLim);
    valLim = lastPx.write(valLim);
    valLim = transactTime.write(valLim);
    valLim = adjustment.write(valLim);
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