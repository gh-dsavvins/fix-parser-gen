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
public class TradeCaptureReportRequestAck extends AbstractMessage {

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
  private final TradeRequestID tradeRequestID = new TradeRequestID(this);
  private final TradeRequestType tradeRequestType = new TradeRequestType(this);
  private final SubscriptionRequestType subscriptionRequestType = new SubscriptionRequestType(this);
  private final TotNumTradeReports totNumTradeReports = new TotNumTradeReports(this);
  private final TradeRequestResult tradeRequestResult = new TradeRequestResult(this);
  private final TradeRequestStatus tradeRequestStatus = new TradeRequestStatus(this);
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
  private final MultiLegReportingType multiLegReportingType = new MultiLegReportingType(this);
  private final ResponseTransportType responseTransportType = new ResponseTransportType(this);
  private final ResponseDestination responseDestination = new ResponseDestination(this);
  private final Text text = new Text(this);
  private final EncodedTextLen encodedTextLen = new EncodedTextLen(this);
  private final EncodedText encodedText = new EncodedText(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {10, 1, 106, 2, 107, 3, 115, 4, 116, 5, 122, 6, 128, 7, 129, 8, 142, 9, 143, 10, 144, 11, 145, 12, 167, 13, 200, 14, 201, 15, 202, 16, 206, 17, 207, 18, 212, 19, 213, 20, 22, 21, 223, 22, 224, 23, 225, 24, 226, 25, 227, 26, 228, 27, 231, 28, 239, 29, 240, 30, 241, 83, 242, 83, 243, 83, 244, 83, 245, 83, 246, 83, 247, 83, 248, 84, 249, 84, 250, 84, 251, 84, 252, 84, 253, 84, 254, 84, 255, 31, 256, 83, 257, 84, 263, 32, 305, 83, 306, 83, 307, 83, 308, 83, 309, 83, 310, 83, 311, 83, 312, 83, 313, 83, 315, 83, 316, 83, 317, 83, 318, 83, 34, 33, 347, 34, 348, 35, 349, 36, 35, 37, 350, 38, 351, 39, 354, 40, 355, 41, 362, 83, 363, 83, 364, 83, 365, 83, 369, 42, 43, 43, 435, 83, 436, 83, 442, 44, 454, 85, 455, 85, 456, 85, 457, 83, 458, 83, 459, 83, 460, 45, 461, 46, 462, 83, 463, 83, 470, 47, 471, 48, 472, 49, 48, 50, 49, 51, 50, 52, 52, 53, 541, 54, 542, 83, 543, 55, 55, 56, 555, 84, 556, 84, 56, 57, 568, 58, 569, 59, 57, 60, 58, 61, 592, 83, 593, 83, 594, 83, 595, 83, 596, 84, 597, 84, 598, 84, 599, 84, 600, 84, 601, 84, 602, 84, 603, 84, 604, 84, 605, 84, 606, 84, 607, 84, 608, 84, 609, 84, 610, 84, 611, 84, 612, 84, 613, 84, 614, 84, 615, 84, 616, 84, 617, 84, 618, 84, 619, 84, 620, 84, 621, 84, 622, 84, 623, 84, 624, 84, 627, 86, 628, 86, 629, 86, 630, 86, 65, 62, 667, 63, 691, 64, 711, 83, 725, 65, 726, 66, 739, 84, 740, 84, 748, 67, 749, 68, 750, 69, 762, 70, 763, 83, 764, 84, 8, 71, 810, 83, 864, 87, 865, 87, 866, 87, 867, 87, 868, 87, 873, 72, 874, 73, 875, 74, 876, 75, 877, 83, 878, 83, 879, 83, 882, 83, 883, 83, 884, 83, 885, 83, 886, 83, 887, 83, 888, 83, 889, 83, 89, 76, 9, 77, 90, 78, 91, 79, 93, 80, 941, 83, 942, 84, 947, 81, 955, 84, 956, 84, 97, 82});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, checkSum, issuer, securityDesc, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, deliverToCompID, deliverToSubID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, securityType, maturityMonthYear, putOrCall, strikePrice, optAttribute, securityExchange, xmlDataLen, xmlData, securityIDSource, couponRate, couponPaymentDate, issueDate, repurchaseTerm, repurchaseRate, factor, contractMultiplier, repoCollateralSecurityType, redemptionDate, creditRating, subscriptionRequestType, msgSeqNum, messageEncoding, encodedIssuerLen, encodedIssuer, msgType, encodedSecurityDescLen, encodedSecurityDesc, encodedTextLen, encodedText, lastMsgSeqNumProcessed, possDupFlag, multiLegReportingType, product, cFICode, countryOfIssue, stateOrProvinceOfIssue, localeOfIssue, securityID, senderCompID, senderSubID, sendingTime, maturityDate, instrRegistry, symbol, targetCompID, tradeRequestID, tradeRequestType, targetSubID, text, symbolSfx, contractSettlMonth, pool, responseTransportType, responseDestination, totNumTradeReports, tradeRequestResult, tradeRequestStatus, securitySubType, beginString, datedDate, interestAccrualDate, cPProgram, cPRegType, signature, bodyLength, secureDataLen, secureData, signatureLength, strikeCurrency, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {underlyingsGroup, legsGroup1, securityAltIDGroup, hopsGroup, eventsGroup};

  public TradeCaptureReportRequestAck() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 83);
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
    valLim = tradeRequestID.write(valLim);
    valLim = tradeRequestType.write(valLim);
    valLim = subscriptionRequestType.write(valLim);
    valLim = totNumTradeReports.write(valLim);
    valLim = tradeRequestResult.write(valLim);
    valLim = tradeRequestStatus.write(valLim);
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
    valLim = multiLegReportingType.write(valLim);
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