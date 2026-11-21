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
public class OrderMassStatusRequest extends AbstractMessage {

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
  private final MassStatusReqID massStatusReqID = new MassStatusReqID(this);
  private final MassStatusReqType massStatusReqType = new MassStatusReqType(this);
  private final PartyIDsGroup partyIDsGroup = new PartyIDsGroup(this);
  private final Account account = new Account(this);
  private final AcctIDSource acctIDSource = new AcctIDSource(this);
  private final TradingSessionID tradingSessionID = new TradingSessionID(this);
  private final TradingSessionSubID tradingSessionSubID = new TradingSessionSubID(this);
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
  private final UnderlyingSymbol underlyingSymbol = new UnderlyingSymbol(this);
  private final UnderlyingSymbolSfx underlyingSymbolSfx = new UnderlyingSymbolSfx(this);
  private final UnderlyingSecurityID underlyingSecurityID = new UnderlyingSecurityID(this);
  private final UnderlyingSecurityIDSource underlyingSecurityIDSource = new UnderlyingSecurityIDSource(this);
  private final UnderlyingSecurityAltIDGroup underlyingSecurityAltIDGroup = new UnderlyingSecurityAltIDGroup(this);
  private final UnderlyingProduct underlyingProduct = new UnderlyingProduct(this);
  private final UnderlyingCFICode underlyingCFICode = new UnderlyingCFICode(this);
  private final UnderlyingSecurityType underlyingSecurityType = new UnderlyingSecurityType(this);
  private final UnderlyingSecuritySubType underlyingSecuritySubType = new UnderlyingSecuritySubType(this);
  private final UnderlyingMaturityMonthYear underlyingMaturityMonthYear = new UnderlyingMaturityMonthYear(this);
  private final UnderlyingMaturityDate underlyingMaturityDate = new UnderlyingMaturityDate(this);
  private final UnderlyingPutOrCall underlyingPutOrCall = new UnderlyingPutOrCall(this);
  private final UnderlyingCouponPaymentDate underlyingCouponPaymentDate = new UnderlyingCouponPaymentDate(this);
  private final UnderlyingIssueDate underlyingIssueDate = new UnderlyingIssueDate(this);
  private final UnderlyingRepoCollateralSecurityType underlyingRepoCollateralSecurityType = new UnderlyingRepoCollateralSecurityType(this);
  private final UnderlyingRepurchaseTerm underlyingRepurchaseTerm = new UnderlyingRepurchaseTerm(this);
  private final UnderlyingRepurchaseRate underlyingRepurchaseRate = new UnderlyingRepurchaseRate(this);
  private final UnderlyingFactor underlyingFactor = new UnderlyingFactor(this);
  private final UnderlyingCreditRating underlyingCreditRating = new UnderlyingCreditRating(this);
  private final UnderlyingInstrRegistry underlyingInstrRegistry = new UnderlyingInstrRegistry(this);
  private final UnderlyingCountryOfIssue underlyingCountryOfIssue = new UnderlyingCountryOfIssue(this);
  private final UnderlyingStateOrProvinceOfIssue underlyingStateOrProvinceOfIssue = new UnderlyingStateOrProvinceOfIssue(this);
  private final UnderlyingLocaleOfIssue underlyingLocaleOfIssue = new UnderlyingLocaleOfIssue(this);
  private final UnderlyingRedemptionDate underlyingRedemptionDate = new UnderlyingRedemptionDate(this);
  private final UnderlyingStrikePrice underlyingStrikePrice = new UnderlyingStrikePrice(this);
  private final UnderlyingStrikeCurrency underlyingStrikeCurrency = new UnderlyingStrikeCurrency(this);
  private final UnderlyingOptAttribute underlyingOptAttribute = new UnderlyingOptAttribute(this);
  private final UnderlyingContractMultiplier underlyingContractMultiplier = new UnderlyingContractMultiplier(this);
  private final UnderlyingCouponRate underlyingCouponRate = new UnderlyingCouponRate(this);
  private final UnderlyingSecurityExchange underlyingSecurityExchange = new UnderlyingSecurityExchange(this);
  private final UnderlyingIssuer underlyingIssuer = new UnderlyingIssuer(this);
  private final EncodedUnderlyingIssuerLen encodedUnderlyingIssuerLen = new EncodedUnderlyingIssuerLen(this);
  private final EncodedUnderlyingIssuer encodedUnderlyingIssuer = new EncodedUnderlyingIssuer(this);
  private final UnderlyingSecurityDesc underlyingSecurityDesc = new UnderlyingSecurityDesc(this);
  private final EncodedUnderlyingSecurityDescLen encodedUnderlyingSecurityDescLen = new EncodedUnderlyingSecurityDescLen(this);
  private final EncodedUnderlyingSecurityDesc encodedUnderlyingSecurityDesc = new EncodedUnderlyingSecurityDesc(this);
  private final UnderlyingCPProgram underlyingCPProgram = new UnderlyingCPProgram(this);
  private final UnderlyingCPRegType underlyingCPRegType = new UnderlyingCPRegType(this);
  private final UnderlyingCurrency underlyingCurrency = new UnderlyingCurrency(this);
  private final UnderlyingQty underlyingQty = new UnderlyingQty(this);
  private final UnderlyingPx underlyingPx = new UnderlyingPx(this);
  private final UnderlyingDirtyPrice underlyingDirtyPrice = new UnderlyingDirtyPrice(this);
  private final UnderlyingEndPrice underlyingEndPrice = new UnderlyingEndPrice(this);
  private final UnderlyingStartValue underlyingStartValue = new UnderlyingStartValue(this);
  private final UnderlyingCurrentValue underlyingCurrentValue = new UnderlyingCurrentValue(this);
  private final UnderlyingEndValue underlyingEndValue = new UnderlyingEndValue(this);
  private final UnderlyingStipsGroup underlyingStipsGroup = new UnderlyingStipsGroup(this);
  private final Side side = new Side(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {1, 1, 10, 2, 106, 3, 107, 4, 115, 5, 116, 6, 122, 7, 128, 8, 129, 9, 142, 10, 143, 11, 144, 12, 145, 13, 167, 14, 200, 15, 201, 16, 202, 17, 206, 18, 207, 19, 212, 20, 213, 21, 22, 22, 223, 23, 224, 24, 225, 25, 226, 26, 227, 27, 228, 28, 231, 29, 239, 30, 240, 31, 241, 32, 242, 33, 243, 34, 244, 35, 245, 36, 246, 37, 247, 38, 255, 39, 256, 40, 305, 41, 306, 42, 307, 43, 308, 44, 309, 45, 310, 46, 311, 47, 312, 48, 313, 49, 315, 50, 316, 51, 317, 52, 318, 53, 336, 54, 34, 55, 347, 56, 348, 57, 349, 58, 35, 59, 350, 60, 351, 61, 362, 62, 363, 63, 364, 64, 365, 65, 369, 66, 43, 67, 435, 68, 436, 69, 447, 123, 448, 123, 452, 123, 453, 123, 454, 124, 455, 124, 456, 124, 457, 125, 458, 125, 459, 125, 460, 70, 461, 71, 462, 72, 463, 73, 470, 74, 471, 75, 472, 76, 48, 77, 49, 78, 50, 79, 52, 80, 523, 123, 54, 81, 541, 82, 542, 83, 543, 84, 55, 85, 56, 86, 57, 87, 584, 88, 585, 89, 592, 90, 593, 91, 594, 92, 595, 93, 625, 94, 627, 126, 628, 126, 629, 126, 630, 126, 65, 95, 660, 96, 667, 97, 691, 98, 762, 99, 763, 100, 8, 101, 802, 123, 803, 123, 810, 102, 864, 127, 865, 127, 866, 127, 867, 127, 868, 127, 873, 103, 874, 104, 875, 105, 876, 106, 877, 107, 878, 108, 879, 109, 882, 110, 883, 111, 884, 112, 885, 113, 886, 114, 887, 128, 888, 128, 889, 128, 89, 115, 9, 116, 90, 117, 91, 118, 93, 119, 941, 120, 947, 121, 97, 122});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, account, checkSum, issuer, securityDesc, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, deliverToCompID, deliverToSubID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, securityType, maturityMonthYear, putOrCall, strikePrice, optAttribute, securityExchange, xmlDataLen, xmlData, securityIDSource, couponRate, couponPaymentDate, issueDate, repurchaseTerm, repurchaseRate, factor, contractMultiplier, repoCollateralSecurityType, redemptionDate, underlyingCouponPaymentDate, underlyingIssueDate, underlyingRepoCollateralSecurityType, underlyingRepurchaseTerm, underlyingRepurchaseRate, underlyingFactor, underlyingRedemptionDate, creditRating, underlyingCreditRating, underlyingSecurityIDSource, underlyingIssuer, underlyingSecurityDesc, underlyingSecurityExchange, underlyingSecurityID, underlyingSecurityType, underlyingSymbol, underlyingSymbolSfx, underlyingMaturityMonthYear, underlyingPutOrCall, underlyingStrikePrice, underlyingOptAttribute, underlyingCurrency, tradingSessionID, msgSeqNum, messageEncoding, encodedIssuerLen, encodedIssuer, msgType, encodedSecurityDescLen, encodedSecurityDesc, encodedUnderlyingIssuerLen, encodedUnderlyingIssuer, encodedUnderlyingSecurityDescLen, encodedUnderlyingSecurityDesc, lastMsgSeqNumProcessed, possDupFlag, underlyingCouponRate, underlyingContractMultiplier, product, cFICode, underlyingProduct, underlyingCFICode, countryOfIssue, stateOrProvinceOfIssue, localeOfIssue, securityID, senderCompID, senderSubID, sendingTime, side, maturityDate, underlyingMaturityDate, instrRegistry, symbol, targetCompID, targetSubID, massStatusReqID, massStatusReqType, underlyingCountryOfIssue, underlyingStateOrProvinceOfIssue, underlyingLocaleOfIssue, underlyingInstrRegistry, tradingSessionSubID, symbolSfx, acctIDSource, contractSettlMonth, pool, securitySubType, underlyingSecuritySubType, beginString, underlyingPx, datedDate, interestAccrualDate, cPProgram, cPRegType, underlyingCPProgram, underlyingCPRegType, underlyingQty, underlyingDirtyPrice, underlyingEndPrice, underlyingStartValue, underlyingCurrentValue, underlyingEndValue, signature, bodyLength, secureDataLen, secureData, signatureLength, underlyingStrikeCurrency, strikeCurrency, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {partyIDsGroup, securityAltIDGroup, underlyingSecurityAltIDGroup, hopsGroup, eventsGroup, underlyingStipsGroup};

  public OrderMassStatusRequest() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 123);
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
    valLim = massStatusReqID.write(valLim);
    valLim = massStatusReqType.write(valLim);
    valLim = partyIDsGroup.write(valLim);
    valLim = account.write(valLim);
    valLim = acctIDSource.write(valLim);
    valLim = tradingSessionID.write(valLim);
    valLim = tradingSessionSubID.write(valLim);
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
    valLim = underlyingSymbol.write(valLim);
    valLim = underlyingSymbolSfx.write(valLim);
    valLim = underlyingSecurityID.write(valLim);
    valLim = underlyingSecurityIDSource.write(valLim);
    valLim = underlyingSecurityAltIDGroup.write(valLim);
    valLim = underlyingProduct.write(valLim);
    valLim = underlyingCFICode.write(valLim);
    valLim = underlyingSecurityType.write(valLim);
    valLim = underlyingSecuritySubType.write(valLim);
    valLim = underlyingMaturityMonthYear.write(valLim);
    valLim = underlyingMaturityDate.write(valLim);
    valLim = underlyingPutOrCall.write(valLim);
    valLim = underlyingCouponPaymentDate.write(valLim);
    valLim = underlyingIssueDate.write(valLim);
    valLim = underlyingRepoCollateralSecurityType.write(valLim);
    valLim = underlyingRepurchaseTerm.write(valLim);
    valLim = underlyingRepurchaseRate.write(valLim);
    valLim = underlyingFactor.write(valLim);
    valLim = underlyingCreditRating.write(valLim);
    valLim = underlyingInstrRegistry.write(valLim);
    valLim = underlyingCountryOfIssue.write(valLim);
    valLim = underlyingStateOrProvinceOfIssue.write(valLim);
    valLim = underlyingLocaleOfIssue.write(valLim);
    valLim = underlyingRedemptionDate.write(valLim);
    valLim = underlyingStrikePrice.write(valLim);
    valLim = underlyingStrikeCurrency.write(valLim);
    valLim = underlyingOptAttribute.write(valLim);
    valLim = underlyingContractMultiplier.write(valLim);
    valLim = underlyingCouponRate.write(valLim);
    valLim = underlyingSecurityExchange.write(valLim);
    valLim = underlyingIssuer.write(valLim);
    valLim = encodedUnderlyingIssuerLen.write(valLim);
    valLim = encodedUnderlyingIssuer.write(valLim);
    valLim = underlyingSecurityDesc.write(valLim);
    valLim = encodedUnderlyingSecurityDescLen.write(valLim);
    valLim = encodedUnderlyingSecurityDesc.write(valLim);
    valLim = underlyingCPProgram.write(valLim);
    valLim = underlyingCPRegType.write(valLim);
    valLim = underlyingCurrency.write(valLim);
    valLim = underlyingQty.write(valLim);
    valLim = underlyingPx.write(valLim);
    valLim = underlyingDirtyPrice.write(valLim);
    valLim = underlyingEndPrice.write(valLim);
    valLim = underlyingStartValue.write(valLim);
    valLim = underlyingCurrentValue.write(valLim);
    valLim = underlyingEndValue.write(valLim);
    valLim = underlyingStipsGroup.write(valLim);
    valLim = side.write(valLim);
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