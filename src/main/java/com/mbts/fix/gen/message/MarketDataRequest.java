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
public class MarketDataRequest extends AbstractMessage {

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
  private final SubscriptionRequestType subscriptionRequestType = new SubscriptionRequestType(this);
  private final MarketDepth marketDepth = new MarketDepth(this);
  private final MDUpdateType mDUpdateType = new MDUpdateType(this);
  private final AggregatedBook aggregatedBook = new AggregatedBook(this);
  private final OpenCloseSettlFlag openCloseSettlFlag = new OpenCloseSettlFlag(this);
  private final Scope scope = new Scope(this);
  private final MDImplicitDelete mDImplicitDelete = new MDImplicitDelete(this);
  private final MDEntryTypesGroup mDEntryTypesGroup = new MDEntryTypesGroup(this);
  private final RelatedSymGroup2 relatedSymGroup2 = new RelatedSymGroup2(this);
  private final TradingSessionsGroup tradingSessionsGroup = new TradingSessionsGroup(this);
  private final ApplQueueAction applQueueAction = new ApplQueueAction(this);
  private final ApplQueueMax applQueueMax = new ApplQueueMax(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {10, 1, 106, 40, 107, 40, 115, 2, 116, 3, 122, 4, 128, 5, 129, 6, 142, 7, 143, 8, 144, 9, 145, 10, 146, 40, 167, 40, 200, 40, 201, 40, 202, 40, 206, 40, 207, 40, 212, 11, 213, 12, 22, 40, 223, 40, 224, 40, 225, 40, 226, 40, 227, 40, 228, 40, 231, 40, 239, 40, 240, 40, 241, 40, 242, 40, 243, 40, 244, 40, 245, 40, 246, 40, 247, 40, 248, 40, 249, 40, 250, 40, 251, 40, 252, 40, 253, 40, 254, 40, 255, 40, 256, 40, 257, 40, 262, 13, 263, 14, 264, 15, 265, 16, 266, 17, 267, 41, 269, 41, 286, 18, 305, 40, 306, 40, 307, 40, 308, 40, 309, 40, 310, 40, 311, 40, 312, 40, 313, 40, 315, 40, 316, 40, 317, 40, 318, 40, 336, 42, 34, 19, 347, 20, 348, 40, 349, 40, 35, 21, 350, 40, 351, 40, 362, 40, 363, 40, 364, 40, 365, 40, 369, 22, 386, 42, 43, 23, 435, 40, 436, 40, 454, 40, 455, 40, 456, 40, 457, 40, 458, 40, 459, 40, 460, 40, 461, 40, 462, 40, 463, 40, 470, 40, 471, 40, 472, 40, 48, 40, 49, 24, 50, 25, 52, 26, 541, 40, 542, 40, 543, 40, 546, 27, 547, 28, 55, 40, 555, 40, 556, 40, 56, 29, 57, 30, 592, 40, 593, 40, 594, 40, 595, 40, 596, 40, 597, 40, 598, 40, 599, 40, 600, 40, 601, 40, 602, 40, 603, 40, 604, 40, 605, 40, 606, 40, 607, 40, 608, 40, 609, 40, 610, 40, 611, 40, 612, 40, 613, 40, 614, 40, 615, 40, 616, 40, 617, 40, 618, 40, 619, 40, 620, 40, 621, 40, 622, 40, 623, 40, 624, 40, 625, 42, 627, 43, 628, 43, 629, 43, 630, 43, 65, 40, 667, 40, 691, 40, 711, 40, 739, 40, 740, 40, 762, 40, 763, 40, 764, 40, 8, 31, 810, 40, 812, 32, 815, 33, 864, 40, 865, 40, 866, 40, 867, 40, 868, 40, 873, 40, 874, 40, 875, 40, 876, 40, 877, 40, 878, 40, 879, 40, 882, 40, 883, 40, 884, 40, 885, 40, 886, 40, 887, 40, 888, 40, 889, 40, 89, 34, 9, 35, 90, 36, 91, 37, 93, 38, 941, 40, 942, 40, 947, 40, 955, 40, 956, 40, 97, 39});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, checkSum, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, deliverToCompID, deliverToSubID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, xmlDataLen, xmlData, mDReqID, subscriptionRequestType, marketDepth, mDUpdateType, aggregatedBook, openCloseSettlFlag, msgSeqNum, messageEncoding, msgType, lastMsgSeqNumProcessed, possDupFlag, senderCompID, senderSubID, sendingTime, scope, mDImplicitDelete, targetCompID, targetSubID, beginString, applQueueMax, applQueueAction, signature, bodyLength, secureDataLen, secureData, signatureLength, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {relatedSymGroup2, mDEntryTypesGroup, tradingSessionsGroup, hopsGroup};

  public MarketDataRequest() {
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
    valLim = mDReqID.write(valLim);
    valLim = subscriptionRequestType.write(valLim);
    valLim = marketDepth.write(valLim);
    valLim = mDUpdateType.write(valLim);
    valLim = aggregatedBook.write(valLim);
    valLim = openCloseSettlFlag.write(valLim);
    valLim = scope.write(valLim);
    valLim = mDImplicitDelete.write(valLim);
    valLim = mDEntryTypesGroup.write(valLim);
    valLim = relatedSymGroup2.write(valLim);
    valLim = tradingSessionsGroup.write(valLim);
    valLim = applQueueAction.write(valLim);
    valLim = applQueueMax.write(valLim);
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