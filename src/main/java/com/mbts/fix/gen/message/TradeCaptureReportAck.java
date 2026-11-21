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
public class TradeCaptureReportAck extends AbstractMessage {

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
  private final TradeReportID tradeReportID = new TradeReportID(this);
  private final TradeReportTransType tradeReportTransType = new TradeReportTransType(this);
  private final TradeReportType tradeReportType = new TradeReportType(this);
  private final TrdType trdType = new TrdType(this);
  private final TrdSubType trdSubType = new TrdSubType(this);
  private final SecondaryTrdType secondaryTrdType = new SecondaryTrdType(this);
  private final TransferReason transferReason = new TransferReason(this);
  private final ExecType execType = new ExecType(this);
  private final TradeReportRefID tradeReportRefID = new TradeReportRefID(this);
  private final SecondaryTradeReportRefID secondaryTradeReportRefID = new SecondaryTradeReportRefID(this);
  private final TrdRptStatus trdRptStatus = new TrdRptStatus(this);
  private final TradeReportRejectReason tradeReportRejectReason = new TradeReportRejectReason(this);
  private final SecondaryTradeReportID secondaryTradeReportID = new SecondaryTradeReportID(this);
  private final SubscriptionRequestType subscriptionRequestType = new SubscriptionRequestType(this);
  private final TradeLinkID tradeLinkID = new TradeLinkID(this);
  private final TrdMatchID trdMatchID = new TrdMatchID(this);
  private final ExecID execID = new ExecID(this);
  private final SecondaryExecID secondaryExecID = new SecondaryExecID(this);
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
  private final TransactTime transactTime = new TransactTime(this);
  private final TrdRegTimestampsGroup trdRegTimestampsGroup = new TrdRegTimestampsGroup(this);
  private final ResponseTransportType responseTransportType = new ResponseTransportType(this);
  private final ResponseDestination responseDestination = new ResponseDestination(this);
  private final Text text = new Text(this);
  private final EncodedTextLen encodedTextLen = new EncodedTextLen(this);
  private final EncodedText encodedText = new EncodedText(this);
  private final LegsGroup2 legsGroup2 = new LegsGroup2(this);
  private final ClearingFeeIndicator clearingFeeIndicator = new ClearingFeeIndicator(this);
  private final OrderCapacity orderCapacity = new OrderCapacity(this);
  private final OrderRestrictions orderRestrictions = new OrderRestrictions(this);
  private final CustOrderCapacity custOrderCapacity = new CustOrderCapacity(this);
  private final Account account = new Account(this);
  private final AcctIDSource acctIDSource = new AcctIDSource(this);
  private final AccountType accountType = new AccountType(this);
  private final PositionEffect positionEffect = new PositionEffect(this);
  private final PreallocMethod preallocMethod = new PreallocMethod(this);
  private final AllocsGroup4 allocsGroup4 = new AllocsGroup4(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {1, 1, 10, 2, 106, 3, 107, 4, 115, 5, 116, 6, 122, 7, 128, 8, 129, 9, 142, 10, 143, 11, 144, 12, 145, 13, 150, 14, 167, 15, 17, 16, 200, 17, 201, 18, 202, 19, 206, 20, 207, 21, 212, 22, 213, 23, 22, 24, 223, 25, 224, 26, 225, 27, 226, 28, 227, 29, 228, 30, 231, 31, 239, 32, 240, 33, 248, 104, 249, 104, 250, 104, 251, 104, 252, 104, 253, 104, 254, 104, 255, 34, 257, 104, 263, 35, 34, 36, 347, 37, 348, 38, 349, 39, 35, 40, 350, 41, 351, 42, 354, 43, 355, 44, 369, 45, 43, 46, 454, 105, 455, 105, 456, 105, 460, 47, 461, 48, 467, 106, 470, 49, 471, 50, 472, 51, 48, 52, 487, 53, 49, 54, 50, 55, 52, 56, 524, 104, 525, 104, 527, 57, 528, 58, 529, 59, 538, 104, 539, 104, 541, 60, 543, 61, 545, 104, 55, 62, 555, 104, 556, 104, 56, 63, 564, 104, 565, 104, 566, 104, 57, 64, 571, 65, 572, 66, 58, 67, 581, 68, 582, 69, 587, 104, 588, 104, 591, 70, 596, 104, 597, 104, 598, 104, 599, 104, 60, 71, 600, 104, 601, 104, 602, 104, 603, 104, 604, 104, 605, 104, 606, 104, 607, 104, 608, 104, 609, 104, 610, 104, 611, 104, 612, 104, 613, 104, 614, 104, 615, 104, 616, 104, 617, 104, 618, 104, 619, 104, 620, 104, 621, 104, 622, 104, 623, 104, 624, 104, 627, 107, 628, 107, 629, 107, 630, 107, 635, 72, 637, 104, 65, 73, 654, 104, 660, 74, 661, 106, 667, 75, 683, 104, 687, 104, 688, 104, 689, 104, 690, 104, 691, 76, 725, 77, 726, 78, 736, 106, 739, 104, 740, 104, 751, 79, 756, 106, 757, 106, 758, 106, 759, 106, 760, 106, 762, 80, 764, 104, 768, 108, 769, 108, 77, 81, 770, 108, 771, 108, 78, 106, 79, 106, 8, 82, 80, 106, 804, 104, 805, 104, 806, 106, 807, 106, 818, 83, 820, 84, 828, 85, 829, 86, 830, 87, 855, 88, 856, 89, 864, 109, 865, 109, 866, 109, 867, 109, 868, 109, 873, 90, 874, 91, 875, 92, 876, 93, 880, 94, 881, 95, 89, 96, 9, 97, 90, 98, 91, 99, 93, 100, 939, 101, 942, 104, 947, 102, 955, 104, 956, 104, 97, 103});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, account, checkSum, issuer, securityDesc, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, deliverToCompID, deliverToSubID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, execType, securityType, execID, maturityMonthYear, putOrCall, strikePrice, optAttribute, securityExchange, xmlDataLen, xmlData, securityIDSource, couponRate, couponPaymentDate, issueDate, repurchaseTerm, repurchaseRate, factor, contractMultiplier, repoCollateralSecurityType, redemptionDate, creditRating, subscriptionRequestType, msgSeqNum, messageEncoding, encodedIssuerLen, encodedIssuer, msgType, encodedSecurityDescLen, encodedSecurityDesc, encodedTextLen, encodedText, lastMsgSeqNumProcessed, possDupFlag, product, cFICode, countryOfIssue, stateOrProvinceOfIssue, localeOfIssue, securityID, tradeReportTransType, senderCompID, senderSubID, sendingTime, secondaryExecID, orderCapacity, orderRestrictions, maturityDate, instrRegistry, symbol, targetCompID, targetSubID, tradeReportID, tradeReportRefID, text, accountType, custOrderCapacity, preallocMethod, transactTime, clearingFeeIndicator, symbolSfx, acctIDSource, contractSettlMonth, pool, responseTransportType, responseDestination, tradeReportRejectReason, securitySubType, positionEffect, beginString, secondaryTradeReportID, tradeLinkID, trdType, trdSubType, transferReason, secondaryTrdType, tradeReportType, datedDate, interestAccrualDate, cPProgram, cPRegType, trdMatchID, secondaryTradeReportRefID, signature, bodyLength, secureDataLen, secureData, signatureLength, trdRptStatus, strikeCurrency, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {legsGroup2, securityAltIDGroup, allocsGroup4, hopsGroup, trdRegTimestampsGroup, eventsGroup};

  public TradeCaptureReportAck() {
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
    valLim = tradeReportID.write(valLim);
    valLim = tradeReportTransType.write(valLim);
    valLim = tradeReportType.write(valLim);
    valLim = trdType.write(valLim);
    valLim = trdSubType.write(valLim);
    valLim = secondaryTrdType.write(valLim);
    valLim = transferReason.write(valLim);
    valLim = execType.write(valLim);
    valLim = tradeReportRefID.write(valLim);
    valLim = secondaryTradeReportRefID.write(valLim);
    valLim = trdRptStatus.write(valLim);
    valLim = tradeReportRejectReason.write(valLim);
    valLim = secondaryTradeReportID.write(valLim);
    valLim = subscriptionRequestType.write(valLim);
    valLim = tradeLinkID.write(valLim);
    valLim = trdMatchID.write(valLim);
    valLim = execID.write(valLim);
    valLim = secondaryExecID.write(valLim);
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
    valLim = transactTime.write(valLim);
    valLim = trdRegTimestampsGroup.write(valLim);
    valLim = responseTransportType.write(valLim);
    valLim = responseDestination.write(valLim);
    valLim = text.write(valLim);
    valLim = encodedTextLen.write(valLim);
    valLim = encodedText.write(valLim);
    valLim = legsGroup2.write(valLim);
    valLim = clearingFeeIndicator.write(valLim);
    valLim = orderCapacity.write(valLim);
    valLim = orderRestrictions.write(valLim);
    valLim = custOrderCapacity.write(valLim);
    valLim = account.write(valLim);
    valLim = acctIDSource.write(valLim);
    valLim = accountType.write(valLim);
    valLim = positionEffect.write(valLim);
    valLim = preallocMethod.write(valLim);
    valLim = allocsGroup4.write(valLim);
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