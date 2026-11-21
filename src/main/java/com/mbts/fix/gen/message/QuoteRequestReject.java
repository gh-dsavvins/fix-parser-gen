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
public class QuoteRequestReject extends AbstractMessage {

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
  private final QuoteReqID quoteReqID = new QuoteReqID(this);
  private final RFQReqID rFQReqID = new RFQReqID(this);
  private final QuoteRequestRejectReason quoteRequestRejectReason = new QuoteRequestRejectReason(this);
  private final RelatedSymGroup5 relatedSymGroup5 = new RelatedSymGroup5(this);
  private final Text text = new Text(this);
  private final EncodedTextLen encodedTextLen = new EncodedTextLen(this);
  private final EncodedText encodedText = new EncodedText(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {1, 36, 10, 1, 106, 36, 107, 36, 115, 2, 116, 3, 122, 4, 126, 36, 128, 5, 129, 6, 131, 7, 140, 36, 142, 8, 143, 9, 144, 10, 145, 11, 146, 36, 15, 36, 152, 36, 167, 36, 192, 36, 193, 36, 200, 36, 201, 36, 202, 36, 206, 36, 207, 36, 212, 12, 213, 13, 218, 36, 22, 36, 220, 36, 221, 36, 222, 36, 223, 36, 224, 36, 225, 36, 226, 36, 227, 36, 228, 36, 229, 36, 231, 36, 232, 36, 233, 36, 234, 36, 235, 36, 236, 36, 239, 36, 240, 36, 241, 36, 242, 36, 243, 36, 244, 36, 245, 36, 246, 36, 247, 36, 248, 36, 249, 36, 250, 36, 251, 36, 252, 36, 253, 36, 254, 36, 255, 36, 256, 36, 257, 36, 303, 36, 305, 36, 306, 36, 307, 36, 308, 36, 309, 36, 310, 36, 311, 36, 312, 36, 313, 36, 315, 36, 316, 36, 317, 36, 318, 36, 336, 36, 34, 14, 347, 15, 348, 36, 349, 36, 35, 16, 350, 36, 351, 36, 354, 17, 355, 18, 362, 36, 363, 36, 364, 36, 365, 36, 369, 19, 38, 36, 40, 36, 423, 36, 43, 20, 435, 36, 436, 36, 44, 36, 447, 36, 448, 36, 452, 36, 453, 36, 454, 36, 455, 36, 456, 36, 457, 36, 458, 36, 459, 36, 460, 36, 461, 36, 462, 36, 463, 36, 468, 36, 469, 36, 470, 36, 471, 36, 472, 36, 48, 36, 49, 21, 50, 22, 516, 36, 52, 23, 523, 36, 524, 36, 525, 36, 537, 36, 538, 36, 539, 36, 54, 36, 541, 36, 542, 36, 543, 36, 545, 36, 55, 36, 555, 36, 556, 36, 56, 24, 57, 25, 58, 26, 581, 36, 587, 36, 588, 36, 592, 36, 593, 36, 594, 36, 595, 36, 596, 36, 597, 36, 598, 36, 599, 36, 60, 36, 600, 36, 601, 36, 602, 36, 603, 36, 604, 36, 605, 36, 606, 36, 607, 36, 608, 36, 609, 36, 610, 36, 611, 36, 612, 36, 613, 36, 614, 36, 615, 36, 616, 36, 617, 36, 618, 36, 619, 36, 620, 36, 621, 36, 622, 36, 623, 36, 624, 36, 625, 36, 627, 37, 628, 37, 629, 37, 63, 36, 630, 37, 64, 36, 640, 36, 644, 27, 65, 36, 658, 28, 660, 36, 662, 36, 663, 36, 667, 36, 676, 36, 677, 36, 678, 36, 679, 36, 680, 36, 683, 36, 687, 36, 688, 36, 689, 36, 690, 36, 691, 36, 692, 36, 695, 36, 696, 36, 697, 36, 698, 36, 699, 36, 701, 36, 711, 36, 735, 36, 739, 36, 740, 36, 761, 36, 762, 36, 763, 36, 764, 36, 788, 36, 8, 29, 802, 36, 803, 36, 804, 36, 805, 36, 810, 36, 854, 36, 864, 36, 865, 36, 866, 36, 867, 36, 868, 36, 873, 36, 874, 36, 875, 36, 876, 36, 877, 36, 878, 36, 879, 36, 882, 36, 883, 36, 884, 36, 885, 36, 886, 36, 887, 36, 888, 36, 889, 36, 89, 30, 898, 36, 9, 31, 90, 32, 91, 33, 913, 36, 914, 36, 915, 36, 916, 36, 917, 36, 918, 36, 919, 36, 93, 34, 941, 36, 942, 36, 947, 36, 955, 36, 956, 36, 97, 35});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, checkSum, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, deliverToCompID, deliverToSubID, quoteReqID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, xmlDataLen, xmlData, msgSeqNum, messageEncoding, msgType, encodedTextLen, encodedText, lastMsgSeqNumProcessed, possDupFlag, senderCompID, senderSubID, sendingTime, targetCompID, targetSubID, text, rFQReqID, quoteRequestRejectReason, beginString, signature, bodyLength, secureDataLen, secureData, signatureLength, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {relatedSymGroup5, hopsGroup};

  public QuoteRequestReject() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 36);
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
    valLim = quoteReqID.write(valLim);
    valLim = rFQReqID.write(valLim);
    valLim = quoteRequestRejectReason.write(valLim);
    valLim = relatedSymGroup5.write(valLim);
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