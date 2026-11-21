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
public class OrderCancelReject extends AbstractMessage {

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
  private final OrderID orderID = new OrderID(this);
  private final SecondaryOrderID secondaryOrderID = new SecondaryOrderID(this);
  private final SecondaryClOrdID secondaryClOrdID = new SecondaryClOrdID(this);
  private final ClOrdID clOrdID = new ClOrdID(this);
  private final ClOrdLinkID clOrdLinkID = new ClOrdLinkID(this);
  private final OrigClOrdID origClOrdID = new OrigClOrdID(this);
  private final OrdStatus ordStatus = new OrdStatus(this);
  private final WorkingIndicator workingIndicator = new WorkingIndicator(this);
  private final OrigOrdModTime origOrdModTime = new OrigOrdModTime(this);
  private final ListID listID = new ListID(this);
  private final Account account = new Account(this);
  private final AcctIDSource acctIDSource = new AcctIDSource(this);
  private final AccountType accountType = new AccountType(this);
  private final TradeOriginationDate tradeOriginationDate = new TradeOriginationDate(this);
  private final TradeDate tradeDate = new TradeDate(this);
  private final TransactTime transactTime = new TransactTime(this);
  private final CxlRejResponseTo cxlRejResponseTo = new CxlRejResponseTo(this);
  private final CxlRejReason cxlRejReason = new CxlRejReason(this);
  private final Text text = new Text(this);
  private final EncodedTextLen encodedTextLen = new EncodedTextLen(this);
  private final EncodedText encodedText = new EncodedText(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {1, 1, 10, 2, 102, 3, 11, 4, 115, 5, 116, 6, 122, 7, 128, 8, 129, 9, 142, 10, 143, 11, 144, 12, 145, 13, 198, 14, 212, 15, 213, 16, 229, 17, 34, 18, 347, 19, 35, 20, 354, 21, 355, 22, 369, 23, 37, 24, 39, 25, 41, 26, 43, 27, 434, 28, 49, 29, 50, 30, 52, 31, 526, 32, 56, 33, 57, 34, 58, 35, 581, 36, 583, 37, 586, 38, 60, 39, 627, 51, 628, 51, 629, 51, 630, 51, 636, 40, 66, 41, 660, 42, 75, 43, 8, 44, 89, 45, 9, 46, 90, 47, 91, 48, 93, 49, 97, 50});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, account, checkSum, cxlRejReason, clOrdID, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, deliverToCompID, deliverToSubID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, secondaryOrderID, xmlDataLen, xmlData, tradeOriginationDate, msgSeqNum, messageEncoding, msgType, encodedTextLen, encodedText, lastMsgSeqNumProcessed, orderID, ordStatus, origClOrdID, possDupFlag, cxlRejResponseTo, senderCompID, senderSubID, sendingTime, secondaryClOrdID, targetCompID, targetSubID, text, accountType, clOrdLinkID, origOrdModTime, transactTime, workingIndicator, listID, acctIDSource, tradeDate, beginString, signature, bodyLength, secureDataLen, secureData, signatureLength, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {hopsGroup};

  public OrderCancelReject() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 51);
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
    valLim = orderID.write(valLim);
    valLim = secondaryOrderID.write(valLim);
    valLim = secondaryClOrdID.write(valLim);
    valLim = clOrdID.write(valLim);
    valLim = clOrdLinkID.write(valLim);
    valLim = origClOrdID.write(valLim);
    valLim = ordStatus.write(valLim);
    valLim = workingIndicator.write(valLim);
    valLim = origOrdModTime.write(valLim);
    valLim = listID.write(valLim);
    valLim = account.write(valLim);
    valLim = acctIDSource.write(valLim);
    valLim = accountType.write(valLim);
    valLim = tradeOriginationDate.write(valLim);
    valLim = tradeDate.write(valLim);
    valLim = transactTime.write(valLim);
    valLim = cxlRejResponseTo.write(valLim);
    valLim = cxlRejReason.write(valLim);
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