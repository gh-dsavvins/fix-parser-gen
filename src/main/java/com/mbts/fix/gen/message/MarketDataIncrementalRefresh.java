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
public class MarketDataIncrementalRefresh extends AbstractMessage {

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
  private final MDReqID mDReqID = new MDReqID(this);
  private final MDEntriesGroup1 mDEntriesGroup1 = new MDEntriesGroup1(this);
  private final ApplQueueDepth applQueueDepth = new ApplQueueDepth(this);
  private final ApplQueueResolution applQueueResolution = new ApplQueueResolution(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {10, 1, 106, 33, 107, 33, 110, 33, 115, 2, 116, 3, 122, 4, 126, 33, 128, 5, 129, 6, 142, 7, 143, 8, 144, 9, 145, 10, 15, 33, 167, 33, 18, 33, 200, 33, 201, 33, 202, 33, 206, 33, 207, 33, 212, 11, 213, 12, 22, 33, 223, 33, 224, 33, 225, 33, 226, 33, 227, 33, 228, 33, 231, 33, 239, 33, 240, 33, 241, 33, 242, 33, 243, 33, 244, 33, 245, 33, 246, 33, 247, 33, 248, 33, 249, 33, 250, 33, 251, 33, 252, 33, 253, 33, 254, 33, 255, 33, 256, 33, 257, 33, 262, 13, 268, 33, 269, 33, 270, 33, 271, 33, 272, 33, 273, 33, 274, 33, 275, 33, 276, 33, 277, 33, 278, 33, 279, 33, 280, 33, 282, 33, 283, 33, 284, 33, 285, 33, 286, 33, 287, 33, 288, 33, 289, 33, 290, 33, 291, 33, 292, 33, 299, 33, 305, 33, 306, 33, 307, 33, 308, 33, 309, 33, 310, 33, 311, 33, 312, 33, 313, 33, 315, 33, 316, 33, 317, 33, 318, 33, 336, 33, 34, 14, 346, 33, 347, 15, 348, 33, 349, 33, 35, 16, 350, 33, 351, 33, 354, 33, 355, 33, 362, 33, 363, 33, 364, 33, 365, 33, 369, 17, 37, 33, 43, 18, 432, 33, 435, 33, 436, 33, 451, 33, 454, 33, 455, 33, 456, 33, 457, 33, 458, 33, 459, 33, 460, 33, 461, 33, 462, 33, 463, 33, 470, 33, 471, 33, 472, 33, 48, 33, 49, 19, 50, 20, 52, 21, 541, 33, 542, 33, 543, 33, 546, 33, 55, 33, 555, 33, 556, 33, 56, 22, 57, 23, 58, 33, 59, 33, 592, 33, 593, 33, 594, 33, 595, 33, 596, 33, 597, 33, 598, 33, 599, 33, 600, 33, 601, 33, 602, 33, 603, 33, 604, 33, 605, 33, 606, 33, 607, 33, 608, 33, 609, 33, 610, 33, 611, 33, 612, 33, 613, 33, 614, 33, 615, 33, 616, 33, 617, 33, 618, 33, 619, 33, 620, 33, 621, 33, 622, 33, 623, 33, 624, 33, 625, 33, 627, 34, 628, 34, 629, 34, 630, 34, 65, 33, 667, 33, 691, 33, 711, 33, 739, 33, 740, 33, 762, 33, 763, 33, 764, 33, 8, 24, 810, 33, 811, 33, 813, 25, 814, 26, 864, 33, 865, 33, 866, 33, 867, 33, 868, 33, 873, 33, 874, 33, 875, 33, 876, 33, 877, 33, 878, 33, 879, 33, 882, 33, 883, 33, 884, 33, 885, 33, 886, 33, 887, 33, 888, 33, 889, 33, 89, 27, 9, 28, 90, 29, 91, 30, 93, 31, 941, 33, 942, 33, 947, 33, 955, 33, 956, 33, 97, 32});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, checkSum, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, deliverToCompID, deliverToSubID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, xmlDataLen, xmlData, mDReqID, msgSeqNum, messageEncoding, msgType, lastMsgSeqNumProcessed, possDupFlag, senderCompID, senderSubID, sendingTime, targetCompID, targetSubID, beginString, applQueueDepth, applQueueResolution, signature, bodyLength, secureDataLen, secureData, signatureLength, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {mDEntriesGroup1, hopsGroup};

  public MarketDataIncrementalRefresh() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 33);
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
    valLim = mDReqID.write(valLim);
    valLim = mDEntriesGroup1.write(valLim);
    valLim = applQueueDepth.write(valLim);
    valLim = applQueueResolution.write(valLim);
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