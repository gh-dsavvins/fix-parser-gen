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
public class SecurityList extends AbstractMessage {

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
  private final TotNoRelatedSym totNoRelatedSym = new TotNoRelatedSym(this);
  private final LastFragment lastFragment = new LastFragment(this);
  private final RelatedSymGroup3 relatedSymGroup3 = new RelatedSymGroup3(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {10, 1, 106, 35, 107, 35, 115, 2, 116, 3, 122, 4, 128, 5, 129, 6, 142, 7, 143, 8, 144, 9, 145, 10, 146, 35, 15, 35, 167, 35, 200, 35, 201, 35, 202, 35, 206, 35, 207, 35, 212, 11, 213, 12, 218, 35, 22, 35, 220, 35, 221, 35, 222, 35, 223, 35, 224, 35, 225, 35, 226, 35, 227, 35, 228, 35, 231, 35, 232, 35, 233, 35, 234, 35, 235, 35, 236, 35, 239, 35, 240, 35, 241, 35, 242, 35, 243, 35, 244, 35, 245, 35, 246, 35, 247, 35, 248, 35, 249, 35, 250, 35, 251, 35, 252, 35, 253, 35, 254, 35, 255, 35, 256, 35, 257, 35, 305, 35, 306, 35, 307, 35, 308, 35, 309, 35, 310, 35, 311, 35, 312, 35, 313, 35, 315, 35, 316, 35, 317, 35, 318, 35, 320, 13, 322, 14, 336, 35, 34, 15, 347, 16, 348, 35, 349, 35, 35, 17, 350, 35, 351, 35, 354, 35, 355, 35, 362, 35, 363, 35, 364, 35, 365, 35, 369, 18, 393, 19, 43, 20, 435, 35, 436, 35, 454, 35, 455, 35, 456, 35, 457, 35, 458, 35, 459, 35, 460, 35, 461, 35, 462, 35, 463, 35, 470, 35, 471, 35, 472, 35, 48, 35, 49, 21, 50, 22, 52, 23, 541, 35, 542, 35, 543, 35, 55, 35, 555, 35, 556, 35, 56, 24, 560, 25, 561, 35, 562, 35, 57, 26, 58, 35, 587, 35, 592, 35, 593, 35, 594, 35, 595, 35, 596, 35, 597, 35, 598, 35, 599, 35, 600, 35, 601, 35, 602, 35, 603, 35, 604, 35, 605, 35, 606, 35, 607, 35, 608, 35, 609, 35, 610, 35, 611, 35, 612, 35, 613, 35, 614, 35, 615, 35, 616, 35, 617, 35, 618, 35, 619, 35, 620, 35, 621, 35, 622, 35, 623, 35, 624, 35, 625, 35, 627, 36, 628, 36, 629, 36, 630, 36, 65, 35, 662, 35, 663, 35, 667, 35, 668, 35, 676, 35, 677, 35, 678, 35, 679, 35, 680, 35, 683, 35, 688, 35, 689, 35, 690, 35, 691, 35, 696, 35, 697, 35, 698, 35, 699, 35, 701, 35, 711, 35, 739, 35, 740, 35, 761, 35, 762, 35, 763, 35, 764, 35, 788, 35, 8, 27, 810, 35, 827, 35, 864, 35, 865, 35, 866, 35, 867, 35, 868, 35, 869, 35, 870, 35, 871, 35, 872, 35, 873, 35, 874, 35, 875, 35, 876, 35, 877, 35, 878, 35, 879, 35, 882, 35, 883, 35, 884, 35, 885, 35, 886, 35, 887, 35, 888, 35, 889, 35, 89, 28, 893, 29, 898, 35, 9, 30, 90, 31, 91, 32, 913, 35, 914, 35, 915, 35, 916, 35, 917, 35, 918, 35, 919, 35, 93, 33, 941, 35, 942, 35, 947, 35, 955, 35, 956, 35, 97, 34});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, checkSum, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, deliverToCompID, deliverToSubID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, xmlDataLen, xmlData, securityReqID, securityResponseID, msgSeqNum, messageEncoding, msgType, lastMsgSeqNumProcessed, totNoRelatedSym, possDupFlag, senderCompID, senderSubID, sendingTime, targetCompID, securityRequestResult, targetSubID, beginString, signature, lastFragment, bodyLength, secureDataLen, secureData, signatureLength, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {relatedSymGroup3, hopsGroup};

  public SecurityList() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 35);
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
    valLim = totNoRelatedSym.write(valLim);
    valLim = lastFragment.write(valLim);
    valLim = relatedSymGroup3.write(valLim);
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