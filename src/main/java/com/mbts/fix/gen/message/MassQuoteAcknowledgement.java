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
public class MassQuoteAcknowledgement extends AbstractMessage {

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
  private final QuoteID quoteID = new QuoteID(this);
  private final QuoteStatus quoteStatus = new QuoteStatus(this);
  private final QuoteRejectReason quoteRejectReason = new QuoteRejectReason(this);
  private final QuoteResponseLevel quoteResponseLevel = new QuoteResponseLevel(this);
  private final QuoteType quoteType = new QuoteType(this);
  private final PartyIDsGroup partyIDsGroup = new PartyIDsGroup(this);
  private final Account account = new Account(this);
  private final AcctIDSource acctIDSource = new AcctIDSource(this);
  private final AccountType accountType = new AccountType(this);
  private final Text text = new Text(this);
  private final EncodedTextLen encodedTextLen = new EncodedTextLen(this);
  private final EncodedText encodedText = new EncodedText(this);
  private final QuoteSetsGroup quoteSetsGroup = new QuoteSetsGroup(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {1, 1, 10, 2, 106, 42, 107, 42, 115, 3, 116, 4, 117, 5, 122, 6, 128, 7, 129, 8, 131, 9, 132, 42, 133, 42, 134, 42, 135, 42, 142, 10, 143, 11, 144, 12, 145, 13, 15, 42, 167, 42, 188, 42, 189, 42, 190, 42, 191, 42, 192, 42, 193, 42, 200, 42, 201, 42, 202, 42, 206, 42, 207, 42, 212, 14, 213, 15, 22, 42, 223, 42, 224, 42, 225, 42, 226, 42, 227, 42, 228, 42, 231, 42, 239, 42, 240, 42, 241, 42, 242, 42, 243, 42, 244, 42, 245, 42, 246, 42, 247, 42, 248, 42, 249, 42, 250, 42, 251, 42, 252, 42, 253, 42, 254, 42, 255, 42, 256, 42, 257, 42, 295, 42, 296, 42, 297, 16, 299, 42, 300, 17, 301, 18, 302, 42, 304, 42, 305, 42, 306, 42, 307, 42, 308, 42, 309, 42, 310, 42, 311, 42, 312, 42, 313, 42, 315, 42, 316, 42, 317, 42, 318, 42, 336, 42, 34, 19, 347, 20, 348, 42, 349, 42, 35, 21, 350, 42, 351, 42, 354, 22, 355, 23, 362, 42, 363, 42, 364, 42, 365, 42, 368, 42, 369, 24, 40, 42, 43, 25, 435, 42, 436, 42, 447, 43, 448, 43, 452, 43, 453, 43, 454, 42, 455, 42, 456, 42, 457, 42, 458, 42, 459, 42, 460, 42, 461, 42, 462, 42, 463, 42, 470, 42, 471, 42, 472, 42, 48, 42, 49, 26, 50, 27, 52, 28, 523, 43, 537, 29, 541, 42, 542, 42, 543, 42, 55, 42, 555, 42, 556, 42, 56, 30, 57, 31, 58, 32, 581, 33, 592, 42, 593, 42, 594, 42, 595, 42, 596, 42, 597, 42, 598, 42, 599, 42, 60, 42, 600, 42, 601, 42, 602, 42, 603, 42, 604, 42, 605, 42, 606, 42, 607, 42, 608, 42, 609, 42, 610, 42, 611, 42, 612, 42, 613, 42, 614, 42, 615, 42, 616, 42, 617, 42, 618, 42, 619, 42, 62, 42, 620, 42, 621, 42, 622, 42, 623, 42, 624, 42, 625, 42, 627, 44, 628, 44, 629, 44, 630, 44, 631, 42, 632, 42, 633, 42, 634, 42, 64, 42, 642, 42, 643, 42, 65, 42, 660, 34, 667, 42, 691, 42, 739, 42, 740, 42, 762, 42, 763, 42, 764, 42, 8, 35, 802, 43, 803, 43, 810, 42, 864, 42, 865, 42, 866, 42, 867, 42, 868, 42, 873, 42, 874, 42, 875, 42, 876, 42, 877, 42, 878, 42, 879, 42, 882, 42, 883, 42, 884, 42, 885, 42, 886, 42, 887, 42, 888, 42, 889, 42, 89, 36, 893, 42, 9, 37, 90, 38, 91, 39, 93, 40, 941, 42, 942, 42, 947, 42, 955, 42, 956, 42, 97, 41});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, account, checkSum, onBehalfOfCompID, onBehalfOfSubID, quoteID, origSendingTime, deliverToCompID, deliverToSubID, quoteReqID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, xmlDataLen, xmlData, quoteStatus, quoteRejectReason, quoteResponseLevel, msgSeqNum, messageEncoding, msgType, encodedTextLen, encodedText, lastMsgSeqNumProcessed, possDupFlag, senderCompID, senderSubID, sendingTime, quoteType, targetCompID, targetSubID, text, accountType, acctIDSource, beginString, signature, bodyLength, secureDataLen, secureData, signatureLength, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {quoteSetsGroup, partyIDsGroup, hopsGroup};

  public MassQuoteAcknowledgement() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 42);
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
    valLim = quoteID.write(valLim);
    valLim = quoteStatus.write(valLim);
    valLim = quoteRejectReason.write(valLim);
    valLim = quoteResponseLevel.write(valLim);
    valLim = quoteType.write(valLim);
    valLim = partyIDsGroup.write(valLim);
    valLim = account.write(valLim);
    valLim = acctIDSource.write(valLim);
    valLim = accountType.write(valLim);
    valLim = text.write(valLim);
    valLim = encodedTextLen.write(valLim);
    valLim = encodedText.write(valLim);
    valLim = quoteSetsGroup.write(valLim);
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