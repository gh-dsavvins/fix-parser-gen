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
public class PositionReport extends AbstractMessage {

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
  private final PosReqID posReqID = new PosReqID(this);
  private final PosReqType posReqType = new PosReqType(this);
  private final SubscriptionRequestType subscriptionRequestType = new SubscriptionRequestType(this);
  private final TotalNumPosReports totalNumPosReports = new TotalNumPosReports(this);
  private final UnsolicitedIndicator unsolicitedIndicator = new UnsolicitedIndicator(this);
  private final PosReqResult posReqResult = new PosReqResult(this);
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
  private final SettlPrice settlPrice = new SettlPrice(this);
  private final SettlPriceType settlPriceType = new SettlPriceType(this);
  private final PriorSettlPrice priorSettlPrice = new PriorSettlPrice(this);
  private final LegsGroup1 legsGroup1 = new LegsGroup1(this);
  private final UnderlyingsGroup2 underlyingsGroup2 = new UnderlyingsGroup2(this);
  private final PositionsGroup positionsGroup = new PositionsGroup(this);
  private final PosAmtGroup posAmtGroup = new PosAmtGroup(this);
  private final RegistStatus registStatus = new RegistStatus(this);
  private final DeliveryDate deliveryDate = new DeliveryDate(this);
  private final Text text = new Text(this);
  private final EncodedTextLen encodedTextLen = new EncodedTextLen(this);
  private final EncodedText encodedText = new EncodedText(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {1, 1, 10, 2, 106, 3, 107, 4, 115, 5, 116, 6, 122, 7, 128, 8, 129, 9, 142, 10, 143, 11, 144, 12, 145, 13, 15, 14, 167, 15, 200, 16, 201, 17, 202, 18, 206, 19, 207, 20, 212, 21, 213, 22, 22, 23, 223, 24, 224, 25, 225, 26, 226, 27, 227, 28, 228, 29, 231, 30, 239, 31, 240, 32, 241, 93, 242, 93, 243, 93, 244, 93, 245, 93, 246, 93, 247, 93, 248, 94, 249, 94, 250, 94, 251, 94, 252, 94, 253, 94, 254, 94, 255, 33, 256, 93, 257, 94, 263, 34, 305, 93, 306, 93, 307, 93, 308, 93, 309, 93, 310, 93, 311, 93, 312, 93, 313, 93, 315, 93, 316, 93, 317, 93, 318, 93, 325, 35, 34, 36, 347, 37, 348, 38, 349, 39, 35, 40, 350, 41, 351, 42, 354, 43, 355, 44, 362, 93, 363, 93, 364, 93, 365, 93, 369, 45, 43, 46, 435, 93, 436, 93, 447, 95, 448, 95, 452, 95, 453, 95, 454, 96, 455, 96, 456, 96, 457, 93, 458, 93, 459, 93, 460, 47, 461, 48, 462, 93, 463, 93, 470, 49, 471, 50, 472, 51, 48, 52, 49, 53, 50, 54, 506, 55, 52, 56, 523, 95, 524, 97, 525, 97, 538, 97, 539, 97, 541, 57, 542, 93, 543, 58, 545, 97, 55, 59, 555, 94, 556, 94, 56, 60, 57, 61, 58, 62, 581, 63, 592, 93, 593, 93, 594, 93, 595, 93, 596, 94, 597, 94, 598, 94, 599, 94, 600, 94, 601, 94, 602, 94, 603, 94, 604, 94, 605, 94, 606, 94, 607, 94, 608, 94, 609, 94, 610, 94, 611, 94, 612, 94, 613, 94, 614, 94, 615, 94, 616, 94, 617, 94, 618, 94, 619, 94, 620, 94, 621, 94, 622, 94, 623, 94, 624, 94, 627, 98, 628, 98, 629, 98, 630, 98, 65, 64, 660, 65, 667, 66, 691, 67, 702, 97, 703, 97, 704, 97, 705, 97, 706, 97, 707, 99, 708, 99, 710, 68, 711, 93, 715, 69, 716, 70, 717, 71, 721, 72, 724, 73, 727, 74, 728, 75, 730, 76, 731, 77, 732, 93, 733, 93, 734, 78, 739, 94, 740, 94, 743, 79, 753, 99, 762, 80, 763, 93, 764, 94, 8, 81, 802, 95, 803, 95, 804, 97, 805, 97, 810, 93, 864, 100, 865, 100, 866, 100, 867, 100, 868, 100, 873, 82, 874, 83, 875, 84, 876, 85, 877, 93, 878, 93, 879, 93, 882, 93, 883, 93, 884, 93, 885, 93, 886, 93, 887, 93, 888, 93, 889, 93, 89, 86, 9, 87, 90, 88, 91, 89, 93, 90, 941, 93, 942, 94, 947, 91, 955, 94, 956, 94, 97, 92});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, account, checkSum, issuer, securityDesc, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, deliverToCompID, deliverToSubID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, currency, securityType, maturityMonthYear, putOrCall, strikePrice, optAttribute, securityExchange, xmlDataLen, xmlData, securityIDSource, couponRate, couponPaymentDate, issueDate, repurchaseTerm, repurchaseRate, factor, contractMultiplier, repoCollateralSecurityType, redemptionDate, creditRating, subscriptionRequestType, unsolicitedIndicator, msgSeqNum, messageEncoding, encodedIssuerLen, encodedIssuer, msgType, encodedSecurityDescLen, encodedSecurityDesc, encodedTextLen, encodedText, lastMsgSeqNumProcessed, possDupFlag, product, cFICode, countryOfIssue, stateOrProvinceOfIssue, localeOfIssue, securityID, senderCompID, senderSubID, registStatus, sendingTime, maturityDate, instrRegistry, symbol, targetCompID, targetSubID, text, accountType, symbolSfx, acctIDSource, contractSettlMonth, pool, posReqID, clearingBusinessDate, settlSessID, settlSessSubID, posMaintRptID, posReqType, totalNumPosReports, posReqResult, settlPrice, settlPriceType, priorSettlPrice, deliveryDate, securitySubType, beginString, datedDate, interestAccrualDate, cPProgram, cPRegType, signature, bodyLength, secureDataLen, secureData, signatureLength, strikeCurrency, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {underlyingsGroup2, legsGroup1, partyIDsGroup, securityAltIDGroup, positionsGroup, hopsGroup, posAmtGroup, eventsGroup};

  public PositionReport() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 93);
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
    valLim = posReqID.write(valLim);
    valLim = posReqType.write(valLim);
    valLim = subscriptionRequestType.write(valLim);
    valLim = totalNumPosReports.write(valLim);
    valLim = unsolicitedIndicator.write(valLim);
    valLim = posReqResult.write(valLim);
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
    valLim = settlPrice.write(valLim);
    valLim = settlPriceType.write(valLim);
    valLim = priorSettlPrice.write(valLim);
    valLim = legsGroup1.write(valLim);
    valLim = underlyingsGroup2.write(valLim);
    valLim = positionsGroup.write(valLim);
    valLim = posAmtGroup.write(valLim);
    valLim = registStatus.write(valLim);
    valLim = deliveryDate.write(valLim);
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