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
public class QuoteRequest extends AbstractMessage {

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
  private final ClOrdID clOrdID = new ClOrdID(this);
  private final OrderCapacity orderCapacity = new OrderCapacity(this);
  private final RelatedSymGroup1 relatedSymGroup1 = new RelatedSymGroup1(this);
  private final Text text = new Text(this);
  private final EncodedTextLen encodedTextLen = new EncodedTextLen(this);
  private final EncodedText encodedText = new EncodedText(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {1, 37, 10, 1, 106, 37, 107, 37, 11, 2, 115, 3, 116, 4, 122, 5, 126, 37, 128, 6, 129, 7, 131, 8, 140, 37, 142, 9, 143, 10, 144, 11, 145, 12, 146, 37, 15, 37, 152, 37, 167, 37, 192, 37, 193, 37, 200, 37, 201, 37, 202, 37, 206, 37, 207, 37, 212, 13, 213, 14, 218, 37, 22, 37, 220, 37, 221, 37, 222, 37, 223, 37, 224, 37, 225, 37, 226, 37, 227, 37, 228, 37, 229, 37, 231, 37, 232, 37, 233, 37, 234, 37, 235, 37, 236, 37, 239, 37, 240, 37, 241, 37, 242, 37, 243, 37, 244, 37, 245, 37, 246, 37, 247, 37, 248, 37, 249, 37, 250, 37, 251, 37, 252, 37, 253, 37, 254, 37, 255, 37, 256, 37, 257, 37, 303, 37, 305, 37, 306, 37, 307, 37, 308, 37, 309, 37, 310, 37, 311, 37, 312, 37, 313, 37, 315, 37, 316, 37, 317, 37, 318, 37, 336, 37, 34, 15, 347, 16, 348, 37, 349, 37, 35, 17, 350, 37, 351, 37, 354, 18, 355, 19, 362, 37, 363, 37, 364, 37, 365, 37, 369, 20, 38, 37, 40, 37, 423, 37, 43, 21, 435, 37, 436, 37, 44, 37, 447, 37, 448, 37, 452, 37, 453, 37, 454, 37, 455, 37, 456, 37, 457, 37, 458, 37, 459, 37, 460, 37, 461, 37, 462, 37, 463, 37, 468, 37, 469, 37, 470, 37, 471, 37, 472, 37, 48, 37, 49, 22, 50, 23, 516, 37, 52, 24, 523, 37, 524, 37, 525, 37, 528, 25, 537, 37, 538, 37, 539, 37, 54, 37, 541, 37, 542, 37, 543, 37, 545, 37, 55, 37, 555, 37, 556, 37, 56, 26, 57, 27, 58, 28, 581, 37, 587, 37, 588, 37, 592, 37, 593, 37, 594, 37, 595, 37, 596, 37, 597, 37, 598, 37, 599, 37, 60, 37, 600, 37, 601, 37, 602, 37, 603, 37, 604, 37, 605, 37, 606, 37, 607, 37, 608, 37, 609, 37, 610, 37, 611, 37, 612, 37, 613, 37, 614, 37, 615, 37, 616, 37, 617, 37, 618, 37, 619, 37, 62, 37, 620, 37, 621, 37, 622, 37, 623, 37, 624, 37, 625, 37, 627, 38, 628, 38, 629, 38, 63, 37, 630, 38, 64, 37, 640, 37, 644, 29, 65, 37, 660, 37, 662, 37, 663, 37, 667, 37, 676, 37, 677, 37, 678, 37, 679, 37, 680, 37, 683, 37, 687, 37, 688, 37, 689, 37, 690, 37, 691, 37, 692, 37, 695, 37, 696, 37, 697, 37, 698, 37, 699, 37, 701, 37, 711, 37, 735, 37, 739, 37, 740, 37, 761, 37, 762, 37, 763, 37, 764, 37, 788, 37, 8, 30, 802, 37, 803, 37, 804, 37, 805, 37, 810, 37, 854, 37, 864, 37, 865, 37, 866, 37, 867, 37, 868, 37, 873, 37, 874, 37, 875, 37, 876, 37, 877, 37, 878, 37, 879, 37, 882, 37, 883, 37, 884, 37, 885, 37, 886, 37, 887, 37, 888, 37, 889, 37, 89, 31, 898, 37, 9, 32, 90, 33, 91, 34, 913, 37, 914, 37, 915, 37, 916, 37, 917, 37, 918, 37, 919, 37, 93, 35, 941, 37, 942, 37, 947, 37, 955, 37, 956, 37, 97, 36});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, checkSum, clOrdID, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, deliverToCompID, deliverToSubID, quoteReqID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, xmlDataLen, xmlData, msgSeqNum, messageEncoding, msgType, encodedTextLen, encodedText, lastMsgSeqNumProcessed, possDupFlag, senderCompID, senderSubID, sendingTime, orderCapacity, targetCompID, targetSubID, text, rFQReqID, beginString, signature, bodyLength, secureDataLen, secureData, signatureLength, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {relatedSymGroup1, hopsGroup};

  public QuoteRequest() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 37);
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
    valLim = clOrdID.write(valLim);
    valLim = orderCapacity.write(valLim);
    valLim = relatedSymGroup1.write(valLim);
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