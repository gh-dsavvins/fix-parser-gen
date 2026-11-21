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
public class TradeCaptureReportRequest extends AbstractMessage {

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
  private final TradeReportID tradeReportID = new TradeReportID(this);
  private final SecondaryTradeReportID secondaryTradeReportID = new SecondaryTradeReportID(this);
  private final ExecID execID = new ExecID(this);
  private final ExecType execType = new ExecType(this);
  private final OrderID orderID = new OrderID(this);
  private final ClOrdID clOrdID = new ClOrdID(this);
  private final MatchStatus matchStatus = new MatchStatus(this);
  private final TrdType trdType = new TrdType(this);
  private final TrdSubType trdSubType = new TrdSubType(this);
  private final TransferReason transferReason = new TransferReason(this);
  private final SecondaryTrdType secondaryTrdType = new SecondaryTrdType(this);
  private final TradeLinkID tradeLinkID = new TradeLinkID(this);
  private final TrdMatchID trdMatchID = new TrdMatchID(this);
  private final PartyIDsGroup partyIDsGroup = new PartyIDsGroup(this);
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
  private final LegsGroup1 legsGroup1 = new LegsGroup1(this);
  private final DatesGroup datesGroup = new DatesGroup(this);
  private final ClearingBusinessDate clearingBusinessDate = new ClearingBusinessDate(this);
  private final TradingSessionID tradingSessionID = new TradingSessionID(this);
  private final TradingSessionSubID tradingSessionSubID = new TradingSessionSubID(this);
  private final TimeBracket timeBracket = new TimeBracket(this);
  private final Side side = new Side(this);
  private final MultiLegReportingType multiLegReportingType = new MultiLegReportingType(this);
  private final TradeInputSource tradeInputSource = new TradeInputSource(this);
  private final TradeInputDevice tradeInputDevice = new TradeInputDevice(this);
  private final ResponseTransportType responseTransportType = new ResponseTransportType(this);
  private final ResponseDestination responseDestination = new ResponseDestination(this);
  private final Text text = new Text(this);
  private final EncodedTextLen encodedTextLen = new EncodedTextLen(this);
  private final EncodedText encodedText = new EncodedText(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {10, 1, 106, 2, 107, 3, 11, 4, 115, 5, 116, 6, 122, 7, 128, 8, 129, 9, 142, 10, 143, 11, 144, 12, 145, 13, 150, 14, 167, 15, 17, 16, 200, 17, 201, 18, 202, 19, 206, 20, 207, 21, 212, 22, 213, 23, 22, 24, 223, 25, 224, 26, 225, 27, 226, 28, 227, 29, 228, 30, 231, 31, 239, 32, 240, 33, 241, 111, 242, 111, 243, 111, 244, 111, 245, 111, 246, 111, 247, 111, 248, 112, 249, 112, 250, 112, 251, 112, 252, 112, 253, 112, 254, 112, 255, 34, 256, 111, 257, 112, 263, 35, 305, 111, 306, 111, 307, 111, 308, 111, 309, 111, 310, 111, 311, 111, 312, 111, 313, 111, 315, 111, 316, 111, 317, 111, 318, 111, 336, 36, 34, 37, 347, 38, 348, 39, 349, 40, 35, 41, 350, 42, 351, 43, 354, 44, 355, 45, 362, 111, 363, 111, 364, 111, 365, 111, 369, 46, 37, 47, 43, 48, 435, 111, 436, 111, 442, 49, 447, 113, 448, 113, 452, 113, 453, 113, 454, 114, 455, 114, 456, 114, 457, 111, 458, 111, 459, 111, 460, 50, 461, 51, 462, 111, 463, 111, 470, 52, 471, 53, 472, 54, 48, 55, 49, 56, 50, 57, 52, 58, 523, 113, 54, 59, 541, 60, 542, 111, 543, 61, 55, 62, 555, 112, 556, 112, 56, 63, 568, 64, 569, 65, 57, 66, 571, 67, 573, 68, 578, 69, 579, 70, 58, 71, 580, 115, 592, 111, 593, 111, 594, 111, 595, 111, 596, 112, 597, 112, 598, 112, 599, 112, 60, 115, 600, 112, 601, 112, 602, 112, 603, 112, 604, 112, 605, 112, 606, 112, 607, 112, 608, 112, 609, 112, 610, 112, 611, 112, 612, 112, 613, 112, 614, 112, 615, 112, 616, 112, 617, 112, 618, 112, 619, 112, 620, 112, 621, 112, 622, 112, 623, 112, 624, 112, 625, 72, 627, 116, 628, 116, 629, 116, 630, 116, 65, 73, 667, 74, 668, 75, 691, 76, 711, 111, 715, 77, 725, 78, 726, 79, 739, 112, 740, 112, 75, 115, 762, 80, 763, 111, 764, 112, 788, 81, 8, 82, 802, 113, 803, 113, 810, 111, 818, 83, 820, 84, 828, 85, 829, 86, 830, 87, 855, 88, 864, 117, 865, 117, 866, 117, 867, 117, 868, 117, 869, 89, 870, 118, 871, 118, 872, 118, 873, 90, 874, 91, 875, 92, 876, 93, 877, 111, 878, 111, 879, 111, 880, 94, 882, 111, 883, 111, 884, 111, 885, 111, 886, 111, 887, 111, 888, 111, 889, 111, 89, 95, 898, 96, 9, 97, 90, 98, 91, 99, 913, 100, 914, 101, 915, 102, 916, 103, 917, 104, 918, 105, 919, 106, 93, 107, 941, 111, 942, 112, 943, 108, 947, 109, 955, 112, 956, 112, 97, 110});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, checkSum, issuer, securityDesc, clOrdID, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, deliverToCompID, deliverToSubID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, execType, securityType, execID, maturityMonthYear, putOrCall, strikePrice, optAttribute, securityExchange, xmlDataLen, xmlData, securityIDSource, couponRate, couponPaymentDate, issueDate, repurchaseTerm, repurchaseRate, factor, contractMultiplier, repoCollateralSecurityType, redemptionDate, creditRating, subscriptionRequestType, tradingSessionID, msgSeqNum, messageEncoding, encodedIssuerLen, encodedIssuer, msgType, encodedSecurityDescLen, encodedSecurityDesc, encodedTextLen, encodedText, lastMsgSeqNumProcessed, orderID, possDupFlag, multiLegReportingType, product, cFICode, countryOfIssue, stateOrProvinceOfIssue, localeOfIssue, securityID, senderCompID, senderSubID, sendingTime, side, maturityDate, instrRegistry, symbol, targetCompID, tradeRequestID, tradeRequestType, targetSubID, tradeReportID, matchStatus, tradeInputSource, tradeInputDevice, text, tradingSessionSubID, symbolSfx, contractSettlMonth, deliveryForm, pool, clearingBusinessDate, responseTransportType, responseDestination, securitySubType, terminationType, beginString, secondaryTradeReportID, tradeLinkID, trdType, trdSubType, transferReason, secondaryTrdType, pctAtRisk, datedDate, interestAccrualDate, cPProgram, cPRegType, trdMatchID, signature, marginRatio, bodyLength, secureDataLen, secureData, agreementDesc, agreementID, agreementDate, startDate, endDate, agreementCurrency, deliveryType, signatureLength, timeBracket, strikeCurrency, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {underlyingsGroup, legsGroup1, partyIDsGroup, securityAltIDGroup, datesGroup, hopsGroup, eventsGroup, instrAttribGroup};

  public TradeCaptureReportRequest() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 111);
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
    valLim = tradeReportID.write(valLim);
    valLim = secondaryTradeReportID.write(valLim);
    valLim = execID.write(valLim);
    valLim = execType.write(valLim);
    valLim = orderID.write(valLim);
    valLim = clOrdID.write(valLim);
    valLim = matchStatus.write(valLim);
    valLim = trdType.write(valLim);
    valLim = trdSubType.write(valLim);
    valLim = transferReason.write(valLim);
    valLim = secondaryTrdType.write(valLim);
    valLim = tradeLinkID.write(valLim);
    valLim = trdMatchID.write(valLim);
    valLim = partyIDsGroup.write(valLim);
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
    valLim = legsGroup1.write(valLim);
    valLim = datesGroup.write(valLim);
    valLim = clearingBusinessDate.write(valLim);
    valLim = tradingSessionID.write(valLim);
    valLim = tradingSessionSubID.write(valLim);
    valLim = timeBracket.write(valLim);
    valLim = side.write(valLim);
    valLim = multiLegReportingType.write(valLim);
    valLim = tradeInputSource.write(valLim);
    valLim = tradeInputDevice.write(valLim);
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