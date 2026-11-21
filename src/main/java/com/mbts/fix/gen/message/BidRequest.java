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
public class BidRequest extends AbstractMessage {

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
  private final BidID bidID = new BidID(this);
  private final ClientBidID clientBidID = new ClientBidID(this);
  private final BidRequestTransType bidRequestTransType = new BidRequestTransType(this);
  private final ListName listName = new ListName(this);
  private final TotNoRelatedSym totNoRelatedSym = new TotNoRelatedSym(this);
  private final BidType bidType = new BidType(this);
  private final NumTickets numTickets = new NumTickets(this);
  private final Currency currency = new Currency(this);
  private final SideValue1 sideValue1 = new SideValue1(this);
  private final SideValue2 sideValue2 = new SideValue2(this);
  private final BidDescriptorsGroup bidDescriptorsGroup = new BidDescriptorsGroup(this);
  private final BidComponentsGroup bidComponentsGroup = new BidComponentsGroup(this);
  private final LiquidityIndType liquidityIndType = new LiquidityIndType(this);
  private final WtAverageLiquidity wtAverageLiquidity = new WtAverageLiquidity(this);
  private final ExchangeForPhysical exchangeForPhysical = new ExchangeForPhysical(this);
  private final OutMainCntryUIndex outMainCntryUIndex = new OutMainCntryUIndex(this);
  private final CrossPercent crossPercent = new CrossPercent(this);
  private final ProgRptReqs progRptReqs = new ProgRptReqs(this);
  private final ProgPeriodInterval progPeriodInterval = new ProgPeriodInterval(this);
  private final IncTaxInd incTaxInd = new IncTaxInd(this);
  private final ForexReq forexReq = new ForexReq(this);
  private final NumBidders numBidders = new NumBidders(this);
  private final TradeDate tradeDate = new TradeDate(this);
  private final BidTradeType bidTradeType = new BidTradeType(this);
  private final BasisPxType basisPxType = new BasisPxType(this);
  private final StrikeTime strikeTime = new StrikeTime(this);
  private final Text text = new Text(this);
  private final EncodedTextLen encodedTextLen = new EncodedTextLen(this);
  private final EncodedText encodedText = new EncodedText(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {1, 57, 10, 1, 115, 2, 116, 3, 121, 4, 122, 5, 128, 6, 129, 7, 142, 8, 143, 9, 144, 10, 145, 11, 15, 12, 212, 13, 213, 14, 336, 57, 34, 15, 347, 16, 35, 17, 354, 18, 355, 19, 369, 20, 374, 21, 390, 22, 391, 23, 392, 24, 393, 25, 394, 26, 395, 27, 396, 28, 397, 29, 398, 58, 399, 58, 400, 58, 401, 58, 402, 58, 403, 58, 404, 58, 405, 58, 406, 58, 407, 58, 408, 58, 409, 30, 410, 31, 411, 32, 412, 33, 413, 34, 414, 35, 415, 36, 416, 37, 417, 38, 418, 39, 419, 40, 420, 57, 43, 41, 430, 57, 441, 58, 443, 42, 49, 43, 50, 44, 52, 45, 54, 57, 56, 46, 57, 47, 58, 48, 625, 57, 627, 59, 628, 59, 629, 59, 63, 57, 630, 59, 64, 57, 66, 57, 660, 57, 75, 49, 8, 50, 89, 51, 9, 52, 90, 53, 91, 54, 93, 55, 97, 56});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, checkSum, onBehalfOfCompID, onBehalfOfSubID, forexReq, origSendingTime, deliverToCompID, deliverToSubID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, currency, xmlDataLen, xmlData, msgSeqNum, messageEncoding, msgType, encodedTextLen, encodedText, lastMsgSeqNumProcessed, bidRequestTransType, bidID, clientBidID, listName, totNoRelatedSym, bidType, numTickets, sideValue1, sideValue2, liquidityIndType, wtAverageLiquidity, exchangeForPhysical, outMainCntryUIndex, crossPercent, progRptReqs, progPeriodInterval, incTaxInd, numBidders, bidTradeType, basisPxType, possDupFlag, strikeTime, senderCompID, senderSubID, sendingTime, targetCompID, targetSubID, text, tradeDate, beginString, signature, bodyLength, secureDataLen, secureData, signatureLength, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {bidComponentsGroup, bidDescriptorsGroup, hopsGroup};

  public BidRequest() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 57);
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
    valLim = bidID.write(valLim);
    valLim = clientBidID.write(valLim);
    valLim = bidRequestTransType.write(valLim);
    valLim = listName.write(valLim);
    valLim = totNoRelatedSym.write(valLim);
    valLim = bidType.write(valLim);
    valLim = numTickets.write(valLim);
    valLim = currency.write(valLim);
    valLim = sideValue1.write(valLim);
    valLim = sideValue2.write(valLim);
    valLim = bidDescriptorsGroup.write(valLim);
    valLim = bidComponentsGroup.write(valLim);
    valLim = liquidityIndType.write(valLim);
    valLim = wtAverageLiquidity.write(valLim);
    valLim = exchangeForPhysical.write(valLim);
    valLim = outMainCntryUIndex.write(valLim);
    valLim = crossPercent.write(valLim);
    valLim = progRptReqs.write(valLim);
    valLim = progPeriodInterval.write(valLim);
    valLim = incTaxInd.write(valLim);
    valLim = forexReq.write(valLim);
    valLim = numBidders.write(valLim);
    valLim = tradeDate.write(valLim);
    valLim = bidTradeType.write(valLim);
    valLim = basisPxType.write(valLim);
    valLim = strikeTime.write(valLim);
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