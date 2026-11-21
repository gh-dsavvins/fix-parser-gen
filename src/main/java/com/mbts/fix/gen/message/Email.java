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
public class Email extends AbstractMessage {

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
  private final EmailThreadID emailThreadID = new EmailThreadID(this);
  private final EmailType emailType = new EmailType(this);
  private final OrigTime origTime = new OrigTime(this);
  private final Subject subject = new Subject(this);
  private final EncodedSubjectLen encodedSubjectLen = new EncodedSubjectLen(this);
  private final EncodedSubject encodedSubject = new EncodedSubject(this);
  private final RoutingIDsGroup routingIDsGroup = new RoutingIDsGroup(this);
  private final RelatedSymGroup relatedSymGroup = new RelatedSymGroup(this);
  private final UnderlyingsGroup underlyingsGroup = new UnderlyingsGroup(this);
  private final LegsGroup1 legsGroup1 = new LegsGroup1(this);
  private final OrderID orderID = new OrderID(this);
  private final ClOrdID clOrdID = new ClOrdID(this);
  private final LinesOfTextGroup linesOfTextGroup = new LinesOfTextGroup(this);
  private final RawDataLength rawDataLength = new RawDataLength(this);
  private final RawData rawData = new RawData(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {10, 1, 106, 40, 107, 40, 11, 2, 115, 3, 116, 4, 122, 5, 128, 6, 129, 7, 142, 8, 143, 9, 144, 10, 145, 11, 146, 40, 147, 12, 164, 13, 167, 40, 200, 40, 201, 40, 202, 40, 206, 40, 207, 40, 212, 14, 213, 15, 215, 41, 216, 41, 217, 41, 22, 40, 223, 40, 224, 40, 225, 40, 226, 40, 227, 40, 228, 40, 231, 40, 239, 40, 240, 40, 241, 42, 242, 42, 243, 42, 244, 42, 245, 42, 246, 42, 247, 42, 248, 43, 249, 43, 250, 43, 251, 43, 252, 43, 253, 43, 254, 43, 255, 40, 256, 42, 257, 43, 305, 42, 306, 42, 307, 42, 308, 42, 309, 42, 310, 42, 311, 42, 312, 42, 313, 42, 315, 42, 316, 42, 317, 42, 318, 42, 33, 44, 34, 16, 347, 17, 348, 40, 349, 40, 35, 18, 350, 40, 351, 40, 354, 44, 355, 44, 356, 19, 357, 20, 362, 42, 363, 42, 364, 42, 365, 42, 369, 21, 37, 22, 42, 23, 43, 24, 435, 42, 436, 42, 454, 40, 455, 40, 456, 40, 457, 42, 458, 42, 459, 42, 460, 40, 461, 40, 462, 42, 463, 42, 470, 40, 471, 40, 472, 40, 48, 40, 49, 25, 50, 26, 52, 27, 541, 40, 542, 42, 543, 40, 55, 40, 555, 43, 556, 43, 56, 28, 57, 29, 58, 44, 592, 42, 593, 42, 594, 42, 595, 42, 596, 43, 597, 43, 598, 43, 599, 43, 600, 43, 601, 43, 602, 43, 603, 43, 604, 43, 605, 43, 606, 43, 607, 43, 608, 43, 609, 43, 610, 43, 611, 43, 612, 43, 613, 43, 614, 43, 615, 43, 616, 43, 617, 43, 618, 43, 619, 43, 620, 43, 621, 43, 622, 43, 623, 43, 624, 43, 627, 45, 628, 45, 629, 45, 630, 45, 65, 40, 667, 40, 691, 40, 711, 42, 739, 43, 740, 43, 762, 40, 763, 42, 764, 43, 8, 30, 810, 42, 864, 40, 865, 40, 866, 40, 867, 40, 868, 40, 873, 40, 874, 40, 875, 40, 876, 40, 877, 42, 878, 42, 879, 42, 882, 42, 883, 42, 884, 42, 885, 42, 886, 42, 887, 42, 888, 42, 889, 42, 89, 31, 9, 32, 90, 33, 91, 34, 93, 35, 94, 36, 941, 42, 942, 43, 947, 40, 95, 37, 955, 43, 956, 43, 96, 38, 97, 39});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, checkSum, clOrdID, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, deliverToCompID, deliverToSubID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, subject, emailThreadID, xmlDataLen, xmlData, msgSeqNum, messageEncoding, msgType, encodedSubjectLen, encodedSubject, lastMsgSeqNumProcessed, orderID, origTime, possDupFlag, senderCompID, senderSubID, sendingTime, targetCompID, targetSubID, beginString, signature, bodyLength, secureDataLen, secureData, signatureLength, emailType, rawDataLength, rawData, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {relatedSymGroup, routingIDsGroup, underlyingsGroup, legsGroup1, linesOfTextGroup, hopsGroup};

  public Email() {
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
    valLim = emailThreadID.write(valLim);
    valLim = emailType.write(valLim);
    valLim = origTime.write(valLim);
    valLim = subject.write(valLim);
    valLim = encodedSubjectLen.write(valLim);
    valLim = encodedSubject.write(valLim);
    valLim = routingIDsGroup.write(valLim);
    valLim = relatedSymGroup.write(valLim);
    valLim = underlyingsGroup.write(valLim);
    valLim = legsGroup1.write(valLim);
    valLim = orderID.write(valLim);
    valLim = clOrdID.write(valLim);
    valLim = linesOfTextGroup.write(valLim);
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