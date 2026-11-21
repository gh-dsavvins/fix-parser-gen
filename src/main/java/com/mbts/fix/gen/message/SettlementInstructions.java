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
public class SettlementInstructions extends AbstractMessage {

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
  private final SettlInstMsgID settlInstMsgID = new SettlInstMsgID(this);
  private final SettlInstReqID settlInstReqID = new SettlInstReqID(this);
  private final SettlInstMode settlInstMode = new SettlInstMode(this);
  private final SettlInstReqRejCode settlInstReqRejCode = new SettlInstReqRejCode(this);
  private final Text text = new Text(this);
  private final EncodedTextLen encodedTextLen = new EncodedTextLen(this);
  private final EncodedText encodedText = new EncodedText(this);
  private final ClOrdID clOrdID = new ClOrdID(this);
  private final TransactTime transactTime = new TransactTime(this);
  private final SettlInstGroup settlInstGroup = new SettlInstGroup(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {10, 1, 11, 2, 115, 3, 116, 4, 122, 5, 126, 39, 128, 6, 129, 7, 142, 8, 143, 9, 144, 10, 145, 11, 160, 12, 162, 39, 163, 39, 165, 39, 167, 39, 168, 39, 169, 39, 170, 39, 171, 39, 172, 39, 212, 13, 213, 14, 214, 39, 34, 15, 347, 16, 35, 17, 354, 18, 355, 19, 369, 20, 43, 21, 447, 39, 448, 39, 452, 39, 453, 39, 460, 39, 461, 39, 476, 39, 488, 39, 489, 39, 49, 22, 490, 39, 491, 39, 492, 39, 50, 23, 503, 39, 504, 39, 505, 39, 52, 24, 523, 39, 54, 39, 56, 25, 57, 26, 58, 27, 60, 28, 627, 40, 628, 40, 629, 40, 630, 40, 777, 29, 778, 39, 779, 39, 781, 39, 782, 39, 783, 39, 784, 39, 785, 39, 786, 39, 787, 39, 791, 30, 792, 31, 8, 32, 801, 39, 802, 39, 803, 39, 85, 39, 89, 33, 9, 34, 90, 35, 91, 36, 93, 37, 97, 38});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, checkSum, clOrdID, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, deliverToCompID, deliverToSubID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, settlInstMode, xmlDataLen, xmlData, msgSeqNum, messageEncoding, msgType, encodedTextLen, encodedText, lastMsgSeqNumProcessed, possDupFlag, senderCompID, senderSubID, sendingTime, targetCompID, targetSubID, text, transactTime, settlInstMsgID, settlInstReqID, settlInstReqRejCode, beginString, signature, bodyLength, secureDataLen, secureData, signatureLength, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {settlInstGroup, hopsGroup};

  public SettlementInstructions() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 39);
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
    valLim = settlInstMsgID.write(valLim);
    valLim = settlInstReqID.write(valLim);
    valLim = settlInstMode.write(valLim);
    valLim = settlInstReqRejCode.write(valLim);
    valLim = text.write(valLim);
    valLim = encodedTextLen.write(valLim);
    valLim = encodedText.write(valLim);
    valLim = clOrdID.write(valLim);
    valLim = transactTime.write(valLim);
    valLim = settlInstGroup.write(valLim);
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