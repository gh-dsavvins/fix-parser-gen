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
public class Logon extends AbstractMessage {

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
  private final EncryptMethod encryptMethod = new EncryptMethod(this);
  private final HeartBtInt heartBtInt = new HeartBtInt(this);
  private final RawDataLength rawDataLength = new RawDataLength(this);
  private final RawData rawData = new RawData(this);
  private final ResetSeqNumFlag resetSeqNumFlag = new ResetSeqNumFlag(this);
  private final NextExpectedMsgSeqNum nextExpectedMsgSeqNum = new NextExpectedMsgSeqNum(this);
  private final MaxMessageSize maxMessageSize = new MaxMessageSize(this);
  private final MsgTypesGroup msgTypesGroup = new MsgTypesGroup(this);
  private final TestMessageIndicator testMessageIndicator = new TestMessageIndicator(this);
  private final Username username = new Username(this);
  private final Password password = new Password(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {10, 1, 108, 2, 115, 3, 116, 4, 122, 5, 128, 6, 129, 7, 141, 8, 142, 9, 143, 10, 144, 11, 145, 12, 212, 13, 213, 14, 34, 15, 347, 16, 35, 17, 369, 18, 372, 40, 383, 19, 384, 40, 385, 40, 43, 20, 464, 21, 49, 22, 50, 23, 52, 24, 553, 25, 554, 26, 56, 27, 57, 28, 627, 41, 628, 41, 629, 41, 630, 41, 789, 29, 8, 30, 89, 31, 9, 32, 90, 33, 91, 34, 93, 35, 95, 36, 96, 37, 97, 38, 98, 39});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, checkSum, heartBtInt, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, deliverToCompID, deliverToSubID, resetSeqNumFlag, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, xmlDataLen, xmlData, msgSeqNum, messageEncoding, msgType, lastMsgSeqNumProcessed, maxMessageSize, possDupFlag, testMessageIndicator, senderCompID, senderSubID, sendingTime, username, password, targetCompID, targetSubID, nextExpectedMsgSeqNum, beginString, signature, bodyLength, secureDataLen, secureData, signatureLength, rawDataLength, rawData, possResend, encryptMethod};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {msgTypesGroup, hopsGroup};

  public Logon() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 40);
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
    valLim = encryptMethod.write(valLim);
    valLim = heartBtInt.write(valLim);
    valLim = rawDataLength.write(valLim);
    valLim = rawData.write(valLim);
    valLim = resetSeqNumFlag.write(valLim);
    valLim = nextExpectedMsgSeqNum.write(valLim);
    valLim = maxMessageSize.write(valLim);
    valLim = msgTypesGroup.write(valLim);
    valLim = testMessageIndicator.write(valLim);
    valLim = username.write(valLim);
    valLim = password.write(valLim);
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