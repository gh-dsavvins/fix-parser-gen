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
public class AssignmentReport extends AbstractMessage {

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
  private final AsgnRptID asgnRptID = new AsgnRptID(this);
  private final TotNumAssignmentReports totNumAssignmentReports = new TotNumAssignmentReports(this);
  private final LastRptRequested lastRptRequested = new LastRptRequested(this);
  private final PartyIDsGroup partyIDsGroup = new PartyIDsGroup(this);
  private final Account account = new Account(this);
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
  private final PositionsGroup positionsGroup = new PositionsGroup(this);
  private final PosAmtGroup posAmtGroup = new PosAmtGroup(this);
  private final ThresholdAmount thresholdAmount = new ThresholdAmount(this);
  private final SettlPrice settlPrice = new SettlPrice(this);
  private final SettlPriceType settlPriceType = new SettlPriceType(this);
  private final UnderlyingSettlPrice underlyingSettlPrice = new UnderlyingSettlPrice(this);
  private final ExpireDate expireDate = new ExpireDate(this);
  private final AssignmentMethod assignmentMethod = new AssignmentMethod(this);
  private final AssignmentUnit assignmentUnit = new AssignmentUnit(this);
  private final OpenInterest openInterest = new OpenInterest(this);
  private final ExerciseMethod exerciseMethod = new ExerciseMethod(this);
  private final SettlSessID settlSessID = new SettlSessID(this);
  private final SettlSessSubID settlSessSubID = new SettlSessSubID(this);
  private final ClearingBusinessDate clearingBusinessDate = new ClearingBusinessDate(this);
  private final Text text = new Text(this);
  private final EncodedTextLen encodedTextLen = new EncodedTextLen(this);
  private final EncodedText encodedText = new EncodedText(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {1, 1, 10, 2, 106, 3, 107, 4, 115, 5, 116, 6, 122, 7, 128, 8, 129, 9, 142, 10, 143, 11, 144, 12, 145, 13, 15, 14, 167, 15, 200, 16, 201, 17, 202, 18, 206, 19, 207, 20, 212, 21, 213, 22, 22, 23, 223, 24, 224, 25, 225, 26, 226, 27, 227, 28, 228, 29, 231, 30, 239, 31, 240, 32, 241, 92, 242, 92, 243, 92, 244, 92, 245, 92, 246, 92, 247, 92, 248, 93, 249, 93, 250, 93, 251, 93, 252, 93, 253, 93, 254, 93, 255, 33, 256, 92, 257, 93, 305, 92, 306, 92, 307, 92, 308, 92, 309, 92, 310, 92, 311, 92, 312, 92, 313, 92, 315, 92, 316, 92, 317, 92, 318, 92, 34, 34, 347, 35, 348, 36, 349, 37, 35, 38, 350, 39, 351, 40, 354, 41, 355, 42, 362, 92, 363, 92, 364, 92, 365, 92, 369, 43, 43, 44, 432, 45, 435, 92, 436, 92, 447, 94, 448, 94, 452, 94, 453, 94, 454, 95, 455, 95, 456, 95, 457, 92, 458, 92, 459, 92, 460, 46, 461, 47, 462, 92, 463, 92, 470, 48, 471, 49, 472, 50, 48, 51, 49, 52, 50, 53, 52, 54, 523, 94, 524, 96, 525, 96, 538, 96, 539, 96, 541, 55, 542, 92, 543, 56, 545, 96, 55, 57, 555, 93, 556, 93, 56, 58, 57, 59, 58, 60, 581, 61, 592, 92, 593, 92, 594, 92, 595, 92, 596, 93, 597, 93, 598, 93, 599, 93, 600, 93, 601, 93, 602, 93, 603, 93, 604, 93, 605, 93, 606, 93, 607, 93, 608, 93, 609, 93, 610, 93, 611, 93, 612, 93, 613, 93, 614, 93, 615, 93, 616, 93, 617, 93, 618, 93, 619, 93, 620, 93, 621, 93, 622, 93, 623, 93, 624, 93, 627, 97, 628, 97, 629, 97, 630, 97, 65, 62, 667, 63, 691, 64, 702, 96, 703, 96, 704, 96, 705, 96, 706, 96, 707, 98, 708, 98, 711, 92, 715, 65, 716, 66, 717, 67, 730, 68, 731, 69, 732, 70, 739, 93, 740, 93, 744, 71, 745, 72, 746, 73, 747, 74, 753, 98, 762, 75, 763, 92, 764, 93, 8, 76, 802, 94, 803, 94, 804, 96, 805, 96, 810, 92, 832, 77, 833, 78, 834, 79, 864, 99, 865, 99, 866, 99, 867, 99, 868, 99, 873, 80, 874, 81, 875, 82, 876, 83, 877, 92, 878, 92, 879, 92, 882, 92, 883, 92, 884, 92, 885, 92, 886, 92, 887, 92, 888, 92, 889, 92, 89, 84, 9, 85, 90, 86, 91, 87, 912, 88, 93, 89, 941, 92, 942, 93, 947, 90, 955, 93, 956, 93, 97, 91});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, account, checkSum, issuer, securityDesc, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, deliverToCompID, deliverToSubID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, currency, securityType, maturityMonthYear, putOrCall, strikePrice, optAttribute, securityExchange, xmlDataLen, xmlData, securityIDSource, couponRate, couponPaymentDate, issueDate, repurchaseTerm, repurchaseRate, factor, contractMultiplier, repoCollateralSecurityType, redemptionDate, creditRating, msgSeqNum, messageEncoding, encodedIssuerLen, encodedIssuer, msgType, encodedSecurityDescLen, encodedSecurityDesc, encodedTextLen, encodedText, lastMsgSeqNumProcessed, possDupFlag, expireDate, product, cFICode, countryOfIssue, stateOrProvinceOfIssue, localeOfIssue, securityID, senderCompID, senderSubID, sendingTime, maturityDate, instrRegistry, symbol, targetCompID, targetSubID, text, accountType, symbolSfx, contractSettlMonth, pool, clearingBusinessDate, settlSessID, settlSessSubID, settlPrice, settlPriceType, underlyingSettlPrice, assignmentMethod, assignmentUnit, openInterest, exerciseMethod, securitySubType, beginString, totNumAssignmentReports, asgnRptID, thresholdAmount, datedDate, interestAccrualDate, cPProgram, cPRegType, signature, bodyLength, secureDataLen, secureData, lastRptRequested, signatureLength, strikeCurrency, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {underlyingsGroup, legsGroup1, partyIDsGroup, securityAltIDGroup, positionsGroup, hopsGroup, posAmtGroup, eventsGroup};

  public AssignmentReport() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 92);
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
    valLim = asgnRptID.write(valLim);
    valLim = totNumAssignmentReports.write(valLim);
    valLim = lastRptRequested.write(valLim);
    valLim = partyIDsGroup.write(valLim);
    valLim = account.write(valLim);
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
    valLim = positionsGroup.write(valLim);
    valLim = posAmtGroup.write(valLim);
    valLim = thresholdAmount.write(valLim);
    valLim = settlPrice.write(valLim);
    valLim = settlPriceType.write(valLim);
    valLim = underlyingSettlPrice.write(valLim);
    valLim = expireDate.write(valLim);
    valLim = assignmentMethod.write(valLim);
    valLim = assignmentUnit.write(valLim);
    valLim = openInterest.write(valLim);
    valLim = exerciseMethod.write(valLim);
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