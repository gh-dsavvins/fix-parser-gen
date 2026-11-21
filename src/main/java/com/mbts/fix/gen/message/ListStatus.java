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
public class ListStatus extends AbstractMessage {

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
  private final ListStatusType listStatusType = new ListStatusType(this);
  private final NoRpts noRpts = new NoRpts(this);
  private final ListOrderStatus listOrderStatus = new ListOrderStatus(this);
  private final RptSeq rptSeq = new RptSeq(this);
  private final ListStatusText listStatusText = new ListStatusText(this);
  private final EncodedListStatusTextLen encodedListStatusTextLen = new EncodedListStatusTextLen(this);
  private final EncodedListStatusText encodedListStatusText = new EncodedListStatusText(this);
  private final TransactTime transactTime = new TransactTime(this);
  private final TotNoOrders totNoOrders = new TotNoOrders(this);
  private final LastFragment lastFragment = new LastFragment(this);
  private final OrdersGroup2 ordersGroup2 = new OrdersGroup2(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {10, 1, 103, 41, 11, 41, 115, 2, 116, 3, 122, 4, 128, 5, 129, 6, 14, 41, 142, 7, 143, 8, 144, 9, 145, 10, 151, 41, 212, 11, 213, 12, 34, 13, 347, 14, 35, 15, 354, 41, 355, 41, 369, 16, 39, 41, 429, 17, 43, 18, 431, 19, 444, 20, 445, 21, 446, 22, 49, 23, 50, 24, 52, 25, 526, 41, 56, 26, 57, 27, 58, 41, 6, 41, 60, 28, 627, 42, 628, 42, 629, 42, 630, 42, 636, 41, 66, 29, 68, 30, 73, 41, 8, 31, 82, 32, 83, 33, 84, 41, 89, 34, 893, 35, 9, 36, 90, 37, 91, 38, 93, 39, 97, 40});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, checkSum, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, deliverToCompID, deliverToSubID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, xmlDataLen, xmlData, msgSeqNum, messageEncoding, msgType, lastMsgSeqNumProcessed, listStatusType, possDupFlag, listOrderStatus, listStatusText, encodedListStatusTextLen, encodedListStatusText, senderCompID, senderSubID, sendingTime, targetCompID, targetSubID, transactTime, listID, totNoOrders, beginString, noRpts, rptSeq, signature, lastFragment, bodyLength, secureDataLen, secureData, signatureLength, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {ordersGroup2, hopsGroup};

  public ListStatus() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 41);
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
    valLim = listStatusType.write(valLim);
    valLim = noRpts.write(valLim);
    valLim = listOrderStatus.write(valLim);
    valLim = rptSeq.write(valLim);
    valLim = listStatusText.write(valLim);
    valLim = encodedListStatusTextLen.write(valLim);
    valLim = encodedListStatusText.write(valLim);
    valLim = transactTime.write(valLim);
    valLim = totNoOrders.write(valLim);
    valLim = lastFragment.write(valLim);
    valLim = ordersGroup2.write(valLim);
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