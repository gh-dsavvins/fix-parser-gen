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
public class PositionMaintenanceReport extends AbstractMessage {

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
  private final PosMaintRptID posMaintRptID = new PosMaintRptID(this);
  private final PosTransType posTransType = new PosTransType(this);
  private final PosReqID posReqID = new PosReqID(this);
  private final PosMaintAction posMaintAction = new PosMaintAction(this);
  private final OrigPosReqRefID origPosReqRefID = new OrigPosReqRefID(this);
  private final PosMaintStatus posMaintStatus = new PosMaintStatus(this);
  private final PosMaintResult posMaintResult = new PosMaintResult(this);
  private final ClearingBusinessDate clearingBusinessDate = new ClearingBusinessDate(this);
  private final SettlSessID settlSessID = new SettlSessID(this);
  private final SettlSessSubID settlSessSubID = new SettlSessSubID(this);
  private final PartyIDsGroup partyIDsGroup = new PartyIDsGroup(this);
  private final Account account = new Account(this);
  private final AcctIDSource acctIDSource = new AcctIDSource(this);
  private final AccountType accountType = new AccountType(this);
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
  private final Currency currency = new Currency(this);
  private final LegsGroup1 legsGroup1 = new LegsGroup1(this);
  private final UnderlyingsGroup underlyingsGroup = new UnderlyingsGroup(this);
  private final TradingSessionsGroup tradingSessionsGroup = new TradingSessionsGroup(this);
  private final TransactTime transactTime = new TransactTime(this);
  private final PositionsGroup positionsGroup = new PositionsGroup(this);
  private final PosAmtGroup posAmtGroup = new PosAmtGroup(this);
  private final AdjustmentType adjustmentType = new AdjustmentType(this);
  private final ThresholdAmount thresholdAmount = new ThresholdAmount(this);
  private final Text text = new Text(this);
  private final EncodedTextLen encodedTextLen = new EncodedTextLen(this);
  private final EncodedText encodedText = new EncodedText(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {1, 1, 10, 2, 106, 3, 107, 4, 115, 5, 116, 6, 122, 7, 128, 8, 129, 9, 142, 10, 143, 11, 144, 12, 145, 13, 15, 14, 167, 15, 200, 16, 201, 17, 202, 18, 206, 19, 207, 20, 212, 21, 213, 22, 22, 23, 223, 24, 224, 25, 225, 26, 226, 27, 227, 28, 228, 29, 231, 30, 239, 31, 240, 32, 241, 91, 242, 91, 243, 91, 244, 91, 245, 91, 246, 91, 247, 91, 248, 92, 249, 92, 250, 92, 251, 92, 252, 92, 253, 92, 254, 92, 255, 33, 256, 91, 257, 92, 305, 91, 306, 91, 307, 91, 308, 91, 309, 91, 310, 91, 311, 91, 312, 91, 313, 91, 315, 91, 316, 91, 317, 91, 318, 91, 336, 93, 34, 34, 347, 35, 348, 36, 349, 37, 35, 38, 350, 39, 351, 40, 354, 41, 355, 42, 362, 91, 363, 91, 364, 91, 365, 91, 369, 43, 386, 93, 43, 44, 435, 91, 436, 91, 447, 94, 448, 94, 452, 94, 453, 94, 454, 95, 455, 95, 456, 95, 457, 91, 458, 91, 459, 91, 460, 45, 461, 46, 462, 91, 463, 91, 470, 47, 471, 48, 472, 49, 48, 50, 49, 51, 50, 52, 52, 53, 523, 94, 524, 96, 525, 96, 538, 96, 539, 96, 541, 54, 542, 91, 543, 55, 545, 96, 55, 56, 555, 92, 556, 92, 56, 57, 57, 58, 58, 59, 581, 60, 592, 91, 593, 91, 594, 91, 595, 91, 596, 92, 597, 92, 598, 92, 599, 92, 60, 61, 600, 92, 601, 92, 602, 92, 603, 92, 604, 92, 605, 92, 606, 92, 607, 92, 608, 92, 609, 92, 610, 92, 611, 92, 612, 92, 613, 92, 614, 92, 615, 92, 616, 92, 617, 92, 618, 92, 619, 92, 620, 92, 621, 92, 622, 92, 623, 92, 624, 92, 625, 93, 627, 97, 628, 97, 629, 97, 630, 97, 65, 62, 660, 63, 667, 64, 691, 65, 702, 96, 703, 96, 704, 96, 705, 96, 706, 96, 707, 98, 708, 98, 709, 66, 710, 67, 711, 91, 712, 68, 713, 69, 715, 70, 716, 71, 717, 72, 718, 73, 721, 74, 722, 75, 723, 76, 739, 92, 740, 92, 753, 98, 762, 77, 763, 91, 764, 92, 8, 78, 802, 94, 803, 94, 804, 96, 805, 96, 810, 91, 834, 79, 864, 99, 865, 99, 866, 99, 867, 99, 868, 99, 873, 80, 874, 81, 875, 82, 876, 83, 877, 91, 878, 91, 879, 91, 882, 91, 883, 91, 884, 91, 885, 91, 886, 91, 887, 91, 888, 91, 889, 91, 89, 84, 9, 85, 90, 86, 91, 87, 93, 88, 941, 91, 942, 92, 947, 89, 955, 92, 956, 92, 97, 90});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, account, checkSum, issuer, securityDesc, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, deliverToCompID, deliverToSubID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, currency, securityType, maturityMonthYear, putOrCall, strikePrice, optAttribute, securityExchange, xmlDataLen, xmlData, securityIDSource, couponRate, couponPaymentDate, issueDate, repurchaseTerm, repurchaseRate, factor, contractMultiplier, repoCollateralSecurityType, redemptionDate, creditRating, msgSeqNum, messageEncoding, encodedIssuerLen, encodedIssuer, msgType, encodedSecurityDescLen, encodedSecurityDesc, encodedTextLen, encodedText, lastMsgSeqNumProcessed, possDupFlag, product, cFICode, countryOfIssue, stateOrProvinceOfIssue, localeOfIssue, securityID, senderCompID, senderSubID, sendingTime, maturityDate, instrRegistry, symbol, targetCompID, targetSubID, text, accountType, transactTime, symbolSfx, acctIDSource, contractSettlMonth, pool, posTransType, posReqID, posMaintAction, origPosReqRefID, clearingBusinessDate, settlSessID, settlSessSubID, adjustmentType, posMaintRptID, posMaintStatus, posMaintResult, securitySubType, beginString, thresholdAmount, datedDate, interestAccrualDate, cPProgram, cPRegType, signature, bodyLength, secureDataLen, secureData, signatureLength, strikeCurrency, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {underlyingsGroup, legsGroup1, tradingSessionsGroup, partyIDsGroup, securityAltIDGroup, positionsGroup, hopsGroup, posAmtGroup, eventsGroup};

  public PositionMaintenanceReport() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 91);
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
    valLim = posMaintRptID.write(valLim);
    valLim = posTransType.write(valLim);
    valLim = posReqID.write(valLim);
    valLim = posMaintAction.write(valLim);
    valLim = origPosReqRefID.write(valLim);
    valLim = posMaintStatus.write(valLim);
    valLim = posMaintResult.write(valLim);
    valLim = clearingBusinessDate.write(valLim);
    valLim = settlSessID.write(valLim);
    valLim = settlSessSubID.write(valLim);
    valLim = partyIDsGroup.write(valLim);
    valLim = account.write(valLim);
    valLim = acctIDSource.write(valLim);
    valLim = accountType.write(valLim);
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
    valLim = currency.write(valLim);
    valLim = legsGroup1.write(valLim);
    valLim = underlyingsGroup.write(valLim);
    valLim = tradingSessionsGroup.write(valLim);
    valLim = transactTime.write(valLim);
    valLim = positionsGroup.write(valLim);
    valLim = posAmtGroup.write(valLim);
    valLim = adjustmentType.write(valLim);
    valLim = thresholdAmount.write(valLim);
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