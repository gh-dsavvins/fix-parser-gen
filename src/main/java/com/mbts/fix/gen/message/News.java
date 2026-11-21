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
public class News extends AbstractMessage {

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
  private final OrigTime origTime = new OrigTime(this);
  private final Urgency urgency = new Urgency(this);
  private final Headline headline = new Headline(this);
  private final EncodedHeadlineLen encodedHeadlineLen = new EncodedHeadlineLen(this);
  private final EncodedHeadline encodedHeadline = new EncodedHeadline(this);
  private final RoutingIDsGroup routingIDsGroup = new RoutingIDsGroup(this);
  private final RelatedSymGroup relatedSymGroup = new RelatedSymGroup(this);
  private final LegsGroup1 legsGroup1 = new LegsGroup1(this);
  private final UnderlyingsGroup underlyingsGroup = new UnderlyingsGroup(this);
  private final LinesOfTextGroup linesOfTextGroup = new LinesOfTextGroup(this);
  private final URLLink uRLLink = new URLLink(this);
  private final RawDataLength rawDataLength = new RawDataLength(this);
  private final RawData rawData = new RawData(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {10, 1, 106, 38, 107, 38, 115, 2, 116, 3, 122, 4, 128, 5, 129, 6, 142, 7, 143, 8, 144, 9, 145, 10, 146, 38, 148, 11, 149, 12, 167, 38, 200, 38, 201, 38, 202, 38, 206, 38, 207, 38, 212, 13, 213, 14, 215, 39, 216, 39, 217, 39, 22, 38, 223, 38, 224, 38, 225, 38, 226, 38, 227, 38, 228, 38, 231, 38, 239, 38, 240, 38, 241, 40, 242, 40, 243, 40, 244, 40, 245, 40, 246, 40, 247, 40, 248, 41, 249, 41, 250, 41, 251, 41, 252, 41, 253, 41, 254, 41, 255, 38, 256, 40, 257, 41, 305, 40, 306, 40, 307, 40, 308, 40, 309, 40, 310, 40, 311, 40, 312, 40, 313, 40, 315, 40, 316, 40, 317, 40, 318, 40, 33, 42, 34, 15, 347, 16, 348, 38, 349, 38, 35, 17, 350, 38, 351, 38, 354, 42, 355, 42, 358, 18, 359, 19, 362, 40, 363, 40, 364, 40, 365, 40, 369, 20, 42, 21, 43, 22, 435, 40, 436, 40, 454, 38, 455, 38, 456, 38, 457, 40, 458, 40, 459, 40, 460, 38, 461, 38, 462, 40, 463, 40, 470, 38, 471, 38, 472, 38, 48, 38, 49, 23, 50, 24, 52, 25, 541, 38, 542, 40, 543, 38, 55, 38, 555, 41, 556, 41, 56, 26, 57, 27, 58, 42, 592, 40, 593, 40, 594, 40, 595, 40, 596, 41, 597, 41, 598, 41, 599, 41, 600, 41, 601, 41, 602, 41, 603, 41, 604, 41, 605, 41, 606, 41, 607, 41, 608, 41, 609, 41, 61, 28, 610, 41, 611, 41, 612, 41, 613, 41, 614, 41, 615, 41, 616, 41, 617, 41, 618, 41, 619, 41, 620, 41, 621, 41, 622, 41, 623, 41, 624, 41, 627, 43, 628, 43, 629, 43, 630, 43, 65, 38, 667, 38, 691, 38, 711, 40, 739, 41, 740, 41, 762, 38, 763, 40, 764, 41, 8, 29, 810, 40, 864, 38, 865, 38, 866, 38, 867, 38, 868, 38, 873, 38, 874, 38, 875, 38, 876, 38, 877, 40, 878, 40, 879, 40, 882, 40, 883, 40, 884, 40, 885, 40, 886, 40, 887, 40, 888, 40, 889, 40, 89, 30, 9, 31, 90, 32, 91, 33, 93, 34, 941, 40, 942, 41, 947, 38, 95, 35, 955, 41, 956, 41, 96, 36, 97, 37});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, checkSum, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, deliverToCompID, deliverToSubID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, headline, uRLLink, xmlDataLen, xmlData, msgSeqNum, messageEncoding, msgType, encodedHeadlineLen, encodedHeadline, lastMsgSeqNumProcessed, origTime, possDupFlag, senderCompID, senderSubID, sendingTime, targetCompID, targetSubID, urgency, beginString, signature, bodyLength, secureDataLen, secureData, signatureLength, rawDataLength, rawData, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {relatedSymGroup, routingIDsGroup, underlyingsGroup, legsGroup1, linesOfTextGroup, hopsGroup};

  public News() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 38);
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
    valLim = origTime.write(valLim);
    valLim = urgency.write(valLim);
    valLim = headline.write(valLim);
    valLim = encodedHeadlineLen.write(valLim);
    valLim = encodedHeadline.write(valLim);
    valLim = routingIDsGroup.write(valLim);
    valLim = relatedSymGroup.write(valLim);
    valLim = legsGroup1.write(valLim);
    valLim = underlyingsGroup.write(valLim);
    valLim = linesOfTextGroup.write(valLim);
    valLim = uRLLink.write(valLim);
    valLim = rawDataLength.write(valLim);
    valLim = rawData.write(valLim);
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