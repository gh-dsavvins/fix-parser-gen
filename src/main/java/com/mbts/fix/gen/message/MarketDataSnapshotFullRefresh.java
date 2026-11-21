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
public class MarketDataSnapshotFullRefresh extends AbstractMessage {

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
  private final MDReqID mDReqID = new MDReqID(this);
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
  private final FinancialStatus financialStatus = new FinancialStatus(this);
  private final CorporateAction corporateAction = new CorporateAction(this);
  private final NetChgPrevDay netChgPrevDay = new NetChgPrevDay(this);
  private final MDEntriesGroup mDEntriesGroup = new MDEntriesGroup(this);
  private final ApplQueueDepth applQueueDepth = new ApplQueueDepth(this);
  private final ApplQueueResolution applQueueResolution = new ApplQueueResolution(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {10, 1, 106, 2, 107, 3, 110, 77, 115, 4, 116, 5, 122, 6, 126, 77, 128, 7, 129, 8, 142, 9, 143, 10, 144, 11, 145, 12, 15, 77, 167, 13, 18, 77, 200, 14, 201, 15, 202, 16, 206, 17, 207, 18, 212, 19, 213, 20, 22, 21, 223, 22, 224, 23, 225, 24, 226, 25, 227, 26, 228, 27, 231, 28, 239, 29, 240, 30, 241, 78, 242, 78, 243, 78, 244, 78, 245, 78, 246, 78, 247, 78, 248, 79, 249, 79, 250, 79, 251, 79, 252, 79, 253, 79, 254, 79, 255, 31, 256, 78, 257, 79, 262, 32, 268, 77, 269, 77, 270, 77, 271, 77, 272, 77, 273, 77, 274, 77, 275, 77, 276, 77, 277, 77, 282, 77, 283, 77, 284, 77, 286, 77, 287, 77, 288, 77, 289, 77, 290, 77, 291, 33, 292, 34, 299, 77, 305, 78, 306, 78, 307, 78, 308, 78, 309, 78, 310, 78, 311, 78, 312, 78, 313, 78, 315, 78, 316, 78, 317, 78, 318, 78, 336, 77, 34, 35, 346, 77, 347, 36, 348, 37, 349, 38, 35, 39, 350, 40, 351, 41, 354, 77, 355, 77, 362, 78, 363, 78, 364, 78, 365, 78, 369, 42, 37, 77, 43, 43, 432, 77, 435, 78, 436, 78, 451, 44, 454, 80, 455, 80, 456, 80, 457, 78, 458, 78, 459, 78, 460, 45, 461, 46, 462, 78, 463, 78, 470, 47, 471, 48, 472, 49, 48, 50, 49, 51, 50, 52, 52, 53, 541, 54, 542, 78, 543, 55, 546, 77, 55, 56, 555, 79, 556, 79, 56, 57, 57, 58, 58, 77, 59, 77, 592, 78, 593, 78, 594, 78, 595, 78, 596, 79, 597, 79, 598, 79, 599, 79, 600, 79, 601, 79, 602, 79, 603, 79, 604, 79, 605, 79, 606, 79, 607, 79, 608, 79, 609, 79, 610, 79, 611, 79, 612, 79, 613, 79, 614, 79, 615, 79, 616, 79, 617, 79, 618, 79, 619, 79, 620, 79, 621, 79, 622, 79, 623, 79, 624, 79, 625, 77, 627, 81, 628, 81, 629, 81, 630, 81, 65, 59, 667, 60, 691, 61, 711, 78, 739, 79, 740, 79, 762, 62, 763, 78, 764, 79, 8, 63, 810, 78, 811, 77, 813, 64, 814, 65, 864, 82, 865, 82, 866, 82, 867, 82, 868, 82, 873, 66, 874, 67, 875, 68, 876, 69, 877, 78, 878, 78, 879, 78, 882, 78, 883, 78, 884, 78, 885, 78, 886, 78, 887, 78, 888, 78, 889, 78, 89, 70, 9, 71, 90, 72, 91, 73, 93, 74, 941, 78, 942, 79, 947, 75, 955, 79, 956, 79, 97, 76});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, checkSum, issuer, securityDesc, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, deliverToCompID, deliverToSubID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, securityType, maturityMonthYear, putOrCall, strikePrice, optAttribute, securityExchange, xmlDataLen, xmlData, securityIDSource, couponRate, couponPaymentDate, issueDate, repurchaseTerm, repurchaseRate, factor, contractMultiplier, repoCollateralSecurityType, redemptionDate, creditRating, mDReqID, financialStatus, corporateAction, msgSeqNum, messageEncoding, encodedIssuerLen, encodedIssuer, msgType, encodedSecurityDescLen, encodedSecurityDesc, lastMsgSeqNumProcessed, possDupFlag, netChgPrevDay, product, cFICode, countryOfIssue, stateOrProvinceOfIssue, localeOfIssue, securityID, senderCompID, senderSubID, sendingTime, maturityDate, instrRegistry, symbol, targetCompID, targetSubID, symbolSfx, contractSettlMonth, pool, securitySubType, beginString, applQueueDepth, applQueueResolution, datedDate, interestAccrualDate, cPProgram, cPRegType, signature, bodyLength, secureDataLen, secureData, signatureLength, strikeCurrency, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {mDEntriesGroup, underlyingsGroup, legsGroup1, securityAltIDGroup, hopsGroup, eventsGroup};

  public MarketDataSnapshotFullRefresh() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 77);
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
    valLim = mDReqID.write(valLim);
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
    valLim = financialStatus.write(valLim);
    valLim = corporateAction.write(valLim);
    valLim = netChgPrevDay.write(valLim);
    valLim = mDEntriesGroup.write(valLim);
    valLim = applQueueDepth.write(valLim);
    valLim = applQueueResolution.write(valLim);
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