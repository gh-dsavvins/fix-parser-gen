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
public class DerivativeSecurityList extends AbstractMessage {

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
  private final SecurityReqID securityReqID = new SecurityReqID(this);
  private final SecurityResponseID securityResponseID = new SecurityResponseID(this);
  private final SecurityRequestResult securityRequestResult = new SecurityRequestResult(this);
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
  private final TotNoRelatedSym totNoRelatedSym = new TotNoRelatedSym(this);
  private final LastFragment lastFragment = new LastFragment(this);
  private final RelatedSymGroup4 relatedSymGroup4 = new RelatedSymGroup4(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {10, 1, 106, 80, 107, 80, 115, 2, 116, 3, 122, 4, 128, 5, 129, 6, 142, 7, 143, 8, 144, 9, 145, 10, 146, 80, 15, 80, 167, 80, 200, 80, 201, 80, 202, 80, 206, 80, 207, 80, 212, 11, 213, 12, 22, 80, 223, 80, 224, 80, 225, 80, 226, 80, 227, 80, 228, 80, 231, 80, 239, 80, 240, 80, 241, 13, 242, 14, 243, 15, 244, 16, 245, 17, 246, 18, 247, 19, 248, 80, 249, 80, 250, 80, 251, 80, 252, 80, 253, 80, 254, 80, 255, 80, 256, 20, 257, 80, 305, 21, 306, 22, 307, 23, 308, 24, 309, 25, 310, 26, 311, 27, 312, 28, 313, 29, 315, 30, 316, 31, 317, 32, 318, 33, 320, 34, 322, 35, 336, 80, 34, 36, 347, 37, 348, 80, 349, 80, 35, 38, 350, 80, 351, 80, 354, 80, 355, 80, 362, 39, 363, 40, 364, 41, 365, 42, 369, 43, 393, 44, 43, 45, 435, 46, 436, 47, 454, 80, 455, 80, 456, 80, 457, 81, 458, 81, 459, 81, 460, 80, 461, 80, 462, 48, 463, 49, 470, 80, 471, 80, 472, 80, 48, 80, 49, 50, 50, 51, 52, 52, 541, 80, 542, 53, 543, 80, 55, 80, 555, 80, 556, 80, 56, 54, 560, 55, 57, 56, 58, 80, 592, 57, 593, 58, 594, 59, 595, 60, 596, 80, 597, 80, 598, 80, 599, 80, 600, 80, 601, 80, 602, 80, 603, 80, 604, 80, 605, 80, 606, 80, 607, 80, 608, 80, 609, 80, 610, 80, 611, 80, 612, 80, 613, 80, 614, 80, 615, 80, 616, 80, 617, 80, 618, 80, 619, 80, 620, 80, 621, 80, 622, 80, 623, 80, 624, 80, 625, 80, 627, 82, 628, 82, 629, 82, 630, 82, 65, 80, 667, 80, 668, 80, 691, 80, 739, 80, 740, 80, 762, 80, 763, 61, 764, 80, 8, 62, 810, 63, 827, 80, 864, 80, 865, 80, 866, 80, 867, 80, 868, 80, 869, 80, 870, 80, 871, 80, 872, 80, 873, 80, 874, 80, 875, 80, 876, 80, 877, 64, 878, 65, 879, 66, 882, 67, 883, 68, 884, 69, 885, 70, 886, 71, 887, 83, 888, 83, 889, 83, 89, 72, 893, 73, 9, 74, 90, 75, 91, 76, 93, 77, 941, 78, 942, 80, 947, 80, 955, 80, 956, 80, 97, 79});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, checkSum, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, deliverToCompID, deliverToSubID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, xmlDataLen, xmlData, underlyingCouponPaymentDate, underlyingIssueDate, underlyingRepoCollateralSecurityType, underlyingRepurchaseTerm, underlyingRepurchaseRate, underlyingFactor, underlyingRedemptionDate, underlyingCreditRating, underlyingSecurityIDSource, underlyingIssuer, underlyingSecurityDesc, underlyingSecurityExchange, underlyingSecurityID, underlyingSecurityType, underlyingSymbol, underlyingSymbolSfx, underlyingMaturityMonthYear, underlyingPutOrCall, underlyingStrikePrice, underlyingOptAttribute, underlyingCurrency, securityReqID, securityResponseID, msgSeqNum, messageEncoding, msgType, encodedUnderlyingIssuerLen, encodedUnderlyingIssuer, encodedUnderlyingSecurityDescLen, encodedUnderlyingSecurityDesc, lastMsgSeqNumProcessed, totNoRelatedSym, possDupFlag, underlyingCouponRate, underlyingContractMultiplier, underlyingProduct, underlyingCFICode, senderCompID, senderSubID, sendingTime, underlyingMaturityDate, targetCompID, securityRequestResult, targetSubID, underlyingCountryOfIssue, underlyingStateOrProvinceOfIssue, underlyingLocaleOfIssue, underlyingInstrRegistry, underlyingSecuritySubType, beginString, underlyingPx, underlyingCPProgram, underlyingCPRegType, underlyingQty, underlyingDirtyPrice, underlyingEndPrice, underlyingStartValue, underlyingCurrentValue, underlyingEndValue, signature, lastFragment, bodyLength, secureDataLen, secureData, signatureLength, underlyingStrikeCurrency, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {relatedSymGroup4, underlyingSecurityAltIDGroup, hopsGroup, underlyingStipsGroup};

  public DerivativeSecurityList() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 80);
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
    valLim = securityReqID.write(valLim);
    valLim = securityResponseID.write(valLim);
    valLim = securityRequestResult.write(valLim);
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
    valLim = totNoRelatedSym.write(valLim);
    valLim = lastFragment.write(valLim);
    valLim = relatedSymGroup4.write(valLim);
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