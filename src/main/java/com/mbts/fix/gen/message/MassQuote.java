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
public class MassQuote extends AbstractMessage {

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
  private final QuoteType quoteType = new QuoteType(this);
  private final QuoteResponseLevel quoteResponseLevel = new QuoteResponseLevel(this);
  private final PartyIDsGroup partyIDsGroup = new PartyIDsGroup(this);
  private final Account account = new Account(this);
  private final AcctIDSource acctIDSource = new AcctIDSource(this);
  private final AccountType accountType = new AccountType(this);
  private final DefBidSize defBidSize = new DefBidSize(this);
  private final DefOfferSize defOfferSize = new DefOfferSize(this);
  private final QuoteSetsGroup1 quoteSetsGroup1 = new QuoteSetsGroup1(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {1, 1, 10, 2, 106, 39, 107, 39, 115, 3, 116, 4, 117, 5, 122, 6, 128, 7, 129, 8, 131, 9, 132, 39, 133, 39, 134, 39, 135, 39, 142, 10, 143, 11, 144, 12, 145, 13, 15, 39, 167, 39, 188, 39, 189, 39, 190, 39, 191, 39, 192, 39, 193, 39, 200, 39, 201, 39, 202, 39, 206, 39, 207, 39, 212, 14, 213, 15, 22, 39, 223, 39, 224, 39, 225, 39, 226, 39, 227, 39, 228, 39, 231, 39, 239, 39, 240, 39, 241, 39, 242, 39, 243, 39, 244, 39, 245, 39, 246, 39, 247, 39, 248, 39, 249, 39, 250, 39, 251, 39, 252, 39, 253, 39, 254, 39, 255, 39, 256, 39, 257, 39, 293, 16, 294, 17, 295, 39, 296, 39, 299, 39, 301, 18, 302, 39, 304, 39, 305, 39, 306, 39, 307, 39, 308, 39, 309, 39, 310, 39, 311, 39, 312, 39, 313, 39, 315, 39, 316, 39, 317, 39, 318, 39, 336, 39, 34, 19, 347, 20, 348, 39, 349, 39, 35, 21, 350, 39, 351, 39, 362, 39, 363, 39, 364, 39, 365, 39, 367, 39, 369, 22, 40, 39, 43, 23, 435, 39, 436, 39, 447, 40, 448, 40, 452, 40, 453, 40, 454, 39, 455, 39, 456, 39, 457, 39, 458, 39, 459, 39, 460, 39, 461, 39, 462, 39, 463, 39, 470, 39, 471, 39, 472, 39, 48, 39, 49, 24, 50, 25, 52, 26, 523, 40, 537, 27, 541, 39, 542, 39, 543, 39, 55, 39, 555, 39, 556, 39, 56, 28, 57, 29, 581, 30, 592, 39, 593, 39, 594, 39, 595, 39, 596, 39, 597, 39, 598, 39, 599, 39, 60, 39, 600, 39, 601, 39, 602, 39, 603, 39, 604, 39, 605, 39, 606, 39, 607, 39, 608, 39, 609, 39, 610, 39, 611, 39, 612, 39, 613, 39, 614, 39, 615, 39, 616, 39, 617, 39, 618, 39, 619, 39, 62, 39, 620, 39, 621, 39, 622, 39, 623, 39, 624, 39, 625, 39, 627, 41, 628, 41, 629, 41, 630, 41, 631, 39, 632, 39, 633, 39, 634, 39, 64, 39, 642, 39, 643, 39, 65, 39, 660, 31, 667, 39, 691, 39, 739, 39, 740, 39, 762, 39, 763, 39, 764, 39, 8, 32, 802, 40, 803, 40, 810, 39, 864, 39, 865, 39, 866, 39, 867, 39, 868, 39, 873, 39, 874, 39, 875, 39, 876, 39, 877, 39, 878, 39, 879, 39, 882, 39, 883, 39, 884, 39, 885, 39, 886, 39, 887, 39, 888, 39, 889, 39, 89, 33, 893, 39, 9, 34, 90, 35, 91, 36, 93, 37, 941, 39, 942, 39, 947, 39, 955, 39, 956, 39, 97, 38});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, account, checkSum, onBehalfOfCompID, onBehalfOfSubID, quoteID, origSendingTime, deliverToCompID, deliverToSubID, quoteReqID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, xmlDataLen, xmlData, defBidSize, defOfferSize, quoteResponseLevel, msgSeqNum, messageEncoding, msgType, lastMsgSeqNumProcessed, possDupFlag, senderCompID, senderSubID, sendingTime, quoteType, targetCompID, targetSubID, accountType, acctIDSource, beginString, signature, bodyLength, secureDataLen, secureData, signatureLength, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {quoteSetsGroup1, partyIDsGroup, hopsGroup};

  public MassQuote() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 39);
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
    valLim = quoteType.write(valLim);
    valLim = quoteResponseLevel.write(valLim);
    valLim = partyIDsGroup.write(valLim);
    valLim = account.write(valLim);
    valLim = acctIDSource.write(valLim);
    valLim = accountType.write(valLim);
    valLim = defBidSize.write(valLim);
    valLim = defOfferSize.write(valLim);
    valLim = quoteSetsGroup1.write(valLim);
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