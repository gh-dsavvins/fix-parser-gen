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
public class RequestForPositionsAck extends AbstractMessage {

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
  private final TotalNumPosReports totalNumPosReports = new TotalNumPosReports(this);
  private final UnsolicitedIndicator unsolicitedIndicator = new UnsolicitedIndicator(this);
  private final PosReqResult posReqResult = new PosReqResult(this);
  private final PosReqStatus posReqStatus = new PosReqStatus(this);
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
  private final ResponseTransportType responseTransportType = new ResponseTransportType(this);
  private final ResponseDestination responseDestination = new ResponseDestination(this);
  private final Text text = new Text(this);
  private final EncodedTextLen encodedTextLen = new EncodedTextLen(this);
  private final EncodedText encodedText = new EncodedText(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {1, 1, 10, 2, 106, 3, 107, 4, 115, 5, 116, 6, 122, 7, 128, 8, 129, 9, 142, 10, 143, 11, 144, 12, 145, 13, 15, 14, 167, 15, 200, 16, 201, 17, 202, 18, 206, 19, 207, 20, 212, 21, 213, 22, 22, 23, 223, 24, 224, 25, 225, 26, 226, 27, 227, 28, 228, 29, 231, 30, 239, 31, 240, 32, 241, 86, 242, 86, 243, 86, 244, 86, 245, 86, 246, 86, 247, 86, 248, 87, 249, 87, 250, 87, 251, 87, 252, 87, 253, 87, 254, 87, 255, 33, 256, 86, 257, 87, 305, 86, 306, 86, 307, 86, 308, 86, 309, 86, 310, 86, 311, 86, 312, 86, 313, 86, 315, 86, 316, 86, 317, 86, 318, 86, 325, 34, 34, 35, 347, 36, 348, 37, 349, 38, 35, 39, 350, 40, 351, 41, 354, 42, 355, 43, 362, 86, 363, 86, 364, 86, 365, 86, 369, 44, 43, 45, 435, 86, 436, 86, 447, 88, 448, 88, 452, 88, 453, 88, 454, 89, 455, 89, 456, 89, 457, 86, 458, 86, 459, 86, 460, 46, 461, 47, 462, 86, 463, 86, 470, 48, 471, 49, 472, 50, 48, 51, 49, 52, 50, 53, 52, 54, 523, 88, 541, 55, 542, 86, 543, 56, 55, 57, 555, 87, 556, 87, 56, 58, 57, 59, 58, 60, 581, 61, 592, 86, 593, 86, 594, 86, 595, 86, 596, 87, 597, 87, 598, 87, 599, 87, 600, 87, 601, 87, 602, 87, 603, 87, 604, 87, 605, 87, 606, 87, 607, 87, 608, 87, 609, 87, 610, 87, 611, 87, 612, 87, 613, 87, 614, 87, 615, 87, 616, 87, 617, 87, 618, 87, 619, 87, 620, 87, 621, 87, 622, 87, 623, 87, 624, 87, 627, 90, 628, 90, 629, 90, 630, 90, 65, 62, 660, 63, 667, 64, 691, 65, 710, 66, 711, 86, 721, 67, 725, 68, 726, 69, 727, 70, 728, 71, 729, 72, 739, 87, 740, 87, 762, 73, 763, 86, 764, 87, 8, 74, 802, 88, 803, 88, 810, 86, 864, 91, 865, 91, 866, 91, 867, 91, 868, 91, 873, 75, 874, 76, 875, 77, 876, 78, 877, 86, 878, 86, 879, 86, 882, 86, 883, 86, 884, 86, 885, 86, 886, 86, 887, 86, 888, 86, 889, 86, 89, 79, 9, 80, 90, 81, 91, 82, 93, 83, 941, 86, 942, 87, 947, 84, 955, 87, 956, 87, 97, 85});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, account, checkSum, issuer, securityDesc, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, deliverToCompID, deliverToSubID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, currency, securityType, maturityMonthYear, putOrCall, strikePrice, optAttribute, securityExchange, xmlDataLen, xmlData, securityIDSource, couponRate, couponPaymentDate, issueDate, repurchaseTerm, repurchaseRate, factor, contractMultiplier, repoCollateralSecurityType, redemptionDate, creditRating, unsolicitedIndicator, msgSeqNum, messageEncoding, encodedIssuerLen, encodedIssuer, msgType, encodedSecurityDescLen, encodedSecurityDesc, encodedTextLen, encodedText, lastMsgSeqNumProcessed, possDupFlag, product, cFICode, countryOfIssue, stateOrProvinceOfIssue, localeOfIssue, securityID, senderCompID, senderSubID, sendingTime, maturityDate, instrRegistry, symbol, targetCompID, targetSubID, text, accountType, symbolSfx, acctIDSource, contractSettlMonth, pool, posReqID, posMaintRptID, responseTransportType, responseDestination, totalNumPosReports, posReqResult, posReqStatus, securitySubType, beginString, datedDate, interestAccrualDate, cPProgram, cPRegType, signature, bodyLength, secureDataLen, secureData, signatureLength, strikeCurrency, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {underlyingsGroup, legsGroup1, partyIDsGroup, securityAltIDGroup, hopsGroup, eventsGroup};

  public RequestForPositionsAck() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 86);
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
    valLim = totalNumPosReports.write(valLim);
    valLim = unsolicitedIndicator.write(valLim);
    valLim = posReqResult.write(valLim);
    valLim = posReqStatus.write(valLim);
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