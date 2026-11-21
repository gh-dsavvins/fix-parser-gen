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
public class ListStrikePrice extends AbstractMessage {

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
  private final ListID listID = new ListID(this);
  private final TotNoStrikes totNoStrikes = new TotNoStrikes(this);
  private final LastFragment lastFragment = new LastFragment(this);
  private final StrikesGroup strikesGroup = new StrikesGroup(this);
  private final UnderlyingsGroup1 underlyingsGroup1 = new UnderlyingsGroup1(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {10, 1, 106, 33, 107, 33, 11, 34, 115, 2, 116, 3, 122, 4, 128, 5, 129, 6, 140, 34, 142, 7, 143, 8, 144, 9, 145, 10, 15, 34, 167, 33, 200, 33, 201, 33, 202, 33, 206, 33, 207, 33, 212, 11, 213, 12, 22, 33, 223, 33, 224, 33, 225, 33, 226, 33, 227, 33, 228, 33, 231, 33, 239, 33, 240, 33, 241, 34, 242, 34, 243, 34, 244, 34, 245, 34, 246, 34, 247, 34, 255, 33, 256, 34, 305, 34, 306, 34, 307, 34, 308, 34, 309, 34, 310, 34, 311, 34, 312, 34, 313, 34, 315, 34, 316, 34, 317, 34, 318, 34, 34, 13, 347, 14, 348, 33, 349, 33, 35, 15, 350, 33, 351, 33, 354, 34, 355, 34, 362, 34, 363, 34, 364, 34, 365, 34, 369, 16, 422, 17, 428, 33, 43, 18, 435, 34, 436, 34, 44, 34, 454, 33, 455, 33, 456, 33, 457, 34, 458, 34, 459, 34, 460, 33, 461, 33, 462, 34, 463, 34, 470, 33, 471, 33, 472, 33, 48, 33, 49, 19, 50, 20, 52, 21, 526, 34, 54, 34, 541, 33, 542, 34, 543, 33, 55, 33, 56, 22, 57, 23, 58, 34, 592, 34, 593, 34, 594, 34, 595, 34, 627, 35, 628, 35, 629, 35, 630, 35, 65, 33, 66, 24, 667, 33, 691, 33, 711, 34, 762, 33, 763, 34, 8, 25, 810, 34, 864, 33, 865, 33, 866, 33, 867, 33, 868, 33, 873, 33, 874, 33, 875, 33, 876, 33, 877, 34, 878, 34, 879, 34, 882, 34, 883, 34, 884, 34, 885, 34, 886, 34, 887, 34, 888, 34, 889, 34, 89, 26, 893, 27, 9, 28, 90, 29, 91, 30, 93, 31, 941, 34, 947, 33, 97, 32});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, checkSum, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, deliverToCompID, deliverToSubID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, xmlDataLen, xmlData, msgSeqNum, messageEncoding, msgType, lastMsgSeqNumProcessed, totNoStrikes, possDupFlag, senderCompID, senderSubID, sendingTime, targetCompID, targetSubID, listID, beginString, signature, lastFragment, bodyLength, secureDataLen, secureData, signatureLength, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {strikesGroup, underlyingsGroup1, hopsGroup};

  public ListStrikePrice() {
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
    valLim = listID.write(valLim);
    valLim = totNoStrikes.write(valLim);
    valLim = lastFragment.write(valLim);
    valLim = strikesGroup.write(valLim);
    valLim = underlyingsGroup1.write(valLim);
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