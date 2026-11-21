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
public class TradingSessionStatus extends AbstractMessage {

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
  private final TradSesReqID tradSesReqID = new TradSesReqID(this);
  private final TradingSessionID tradingSessionID = new TradingSessionID(this);
  private final TradingSessionSubID tradingSessionSubID = new TradingSessionSubID(this);
  private final TradSesMethod tradSesMethod = new TradSesMethod(this);
  private final TradSesMode tradSesMode = new TradSesMode(this);
  private final UnsolicitedIndicator unsolicitedIndicator = new UnsolicitedIndicator(this);
  private final TradSesStatus tradSesStatus = new TradSesStatus(this);
  private final TradSesStatusRejReason tradSesStatusRejReason = new TradSesStatusRejReason(this);
  private final TradSesStartTime tradSesStartTime = new TradSesStartTime(this);
  private final TradSesOpenTime tradSesOpenTime = new TradSesOpenTime(this);
  private final TradSesPreCloseTime tradSesPreCloseTime = new TradSesPreCloseTime(this);
  private final TradSesCloseTime tradSesCloseTime = new TradSesCloseTime(this);
  private final TradSesEndTime tradSesEndTime = new TradSesEndTime(this);
  private final TotalVolumeTraded totalVolumeTraded = new TotalVolumeTraded(this);
  private final Text text = new Text(this);
  private final EncodedTextLen encodedTextLen = new EncodedTextLen(this);
  private final EncodedText encodedText = new EncodedText(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {10, 1, 115, 2, 116, 3, 122, 4, 128, 5, 129, 6, 142, 7, 143, 8, 144, 9, 145, 10, 212, 11, 213, 12, 325, 13, 335, 14, 336, 15, 338, 16, 339, 17, 34, 18, 340, 19, 341, 20, 342, 21, 343, 22, 344, 23, 345, 24, 347, 25, 35, 26, 354, 27, 355, 28, 369, 29, 387, 30, 43, 31, 49, 32, 50, 33, 52, 34, 56, 35, 567, 36, 57, 37, 58, 38, 625, 39, 627, 47, 628, 47, 629, 47, 630, 47, 8, 40, 89, 41, 9, 42, 90, 43, 91, 44, 93, 45, 97, 46});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, checkSum, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, deliverToCompID, deliverToSubID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, xmlDataLen, xmlData, unsolicitedIndicator, tradSesReqID, tradingSessionID, tradSesMethod, tradSesMode, msgSeqNum, tradSesStatus, tradSesStartTime, tradSesOpenTime, tradSesPreCloseTime, tradSesCloseTime, tradSesEndTime, messageEncoding, msgType, encodedTextLen, encodedText, lastMsgSeqNumProcessed, totalVolumeTraded, possDupFlag, senderCompID, senderSubID, sendingTime, targetCompID, tradSesStatusRejReason, targetSubID, text, tradingSessionSubID, beginString, signature, bodyLength, secureDataLen, secureData, signatureLength, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {hopsGroup};

  public TradingSessionStatus() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 47);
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
    valLim = tradSesReqID.write(valLim);
    valLim = tradingSessionID.write(valLim);
    valLim = tradingSessionSubID.write(valLim);
    valLim = tradSesMethod.write(valLim);
    valLim = tradSesMode.write(valLim);
    valLim = unsolicitedIndicator.write(valLim);
    valLim = tradSesStatus.write(valLim);
    valLim = tradSesStatusRejReason.write(valLim);
    valLim = tradSesStartTime.write(valLim);
    valLim = tradSesOpenTime.write(valLim);
    valLim = tradSesPreCloseTime.write(valLim);
    valLim = tradSesCloseTime.write(valLim);
    valLim = tradSesEndTime.write(valLim);
    valLim = totalVolumeTraded.write(valLim);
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