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
public class RFQRequest extends AbstractMessage {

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
  private final RFQReqID rFQReqID = new RFQReqID(this);
  private final RelatedSymGroup6 relatedSymGroup6 = new RelatedSymGroup6(this);
  private final SubscriptionRequestType subscriptionRequestType = new SubscriptionRequestType(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {10, 1, 106, 32, 107, 32, 115, 2, 116, 3, 122, 4, 128, 5, 129, 6, 140, 32, 142, 7, 143, 8, 144, 9, 145, 10, 146, 32, 167, 32, 200, 32, 201, 32, 202, 32, 206, 32, 207, 32, 212, 11, 213, 12, 22, 32, 223, 32, 224, 32, 225, 32, 226, 32, 227, 32, 228, 32, 231, 32, 239, 32, 240, 32, 241, 32, 242, 32, 243, 32, 244, 32, 245, 32, 246, 32, 247, 32, 248, 32, 249, 32, 250, 32, 251, 32, 252, 32, 253, 32, 254, 32, 255, 32, 256, 32, 257, 32, 263, 13, 303, 32, 305, 32, 306, 32, 307, 32, 308, 32, 309, 32, 310, 32, 311, 32, 312, 32, 313, 32, 315, 32, 316, 32, 317, 32, 318, 32, 336, 32, 34, 14, 347, 15, 348, 32, 349, 32, 35, 16, 350, 32, 351, 32, 362, 32, 363, 32, 364, 32, 365, 32, 369, 17, 43, 18, 435, 32, 436, 32, 454, 32, 455, 32, 456, 32, 457, 32, 458, 32, 459, 32, 460, 32, 461, 32, 462, 32, 463, 32, 470, 32, 471, 32, 472, 32, 48, 32, 49, 19, 50, 20, 52, 21, 537, 32, 541, 32, 542, 32, 543, 32, 55, 32, 555, 32, 556, 32, 56, 22, 57, 23, 592, 32, 593, 32, 594, 32, 595, 32, 596, 32, 597, 32, 598, 32, 599, 32, 600, 32, 601, 32, 602, 32, 603, 32, 604, 32, 605, 32, 606, 32, 607, 32, 608, 32, 609, 32, 610, 32, 611, 32, 612, 32, 613, 32, 614, 32, 615, 32, 616, 32, 617, 32, 618, 32, 619, 32, 620, 32, 621, 32, 622, 32, 623, 32, 624, 32, 625, 32, 627, 33, 628, 33, 629, 33, 630, 33, 644, 24, 65, 32, 667, 32, 691, 32, 711, 32, 739, 32, 740, 32, 762, 32, 763, 32, 764, 32, 8, 25, 810, 32, 864, 32, 865, 32, 866, 32, 867, 32, 868, 32, 873, 32, 874, 32, 875, 32, 876, 32, 877, 32, 878, 32, 879, 32, 882, 32, 883, 32, 884, 32, 885, 32, 886, 32, 887, 32, 888, 32, 889, 32, 89, 26, 9, 27, 90, 28, 91, 29, 93, 30, 941, 32, 942, 32, 947, 32, 955, 32, 956, 32, 97, 31});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, checkSum, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, deliverToCompID, deliverToSubID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, xmlDataLen, xmlData, subscriptionRequestType, msgSeqNum, messageEncoding, msgType, lastMsgSeqNumProcessed, possDupFlag, senderCompID, senderSubID, sendingTime, targetCompID, targetSubID, rFQReqID, beginString, signature, bodyLength, secureDataLen, secureData, signatureLength, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {relatedSymGroup6, hopsGroup};

  public RFQRequest() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 32);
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
    valLim = rFQReqID.write(valLim);
    valLim = relatedSymGroup6.write(valLim);
    valLim = subscriptionRequestType.write(valLim);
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