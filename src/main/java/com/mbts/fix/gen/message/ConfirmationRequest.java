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
public class ConfirmationRequest extends AbstractMessage {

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
  private final ConfirmReqID confirmReqID = new ConfirmReqID(this);
  private final ConfirmType confirmType = new ConfirmType(this);
  private final OrdersGroup1 ordersGroup1 = new OrdersGroup1(this);
  private final AllocID allocID = new AllocID(this);
  private final SecondaryAllocID secondaryAllocID = new SecondaryAllocID(this);
  private final IndividualAllocID individualAllocID = new IndividualAllocID(this);
  private final TransactTime transactTime = new TransactTime(this);
  private final AllocAccount allocAccount = new AllocAccount(this);
  private final AllocAcctIDSource allocAcctIDSource = new AllocAcctIDSource(this);
  private final AllocAccountType allocAccountType = new AllocAccountType(this);
  private final Text text = new Text(this);
  private final EncodedTextLen encodedTextLen = new EncodedTextLen(this);
  private final EncodedText encodedText = new EncodedText(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {10, 1, 11, 42, 115, 2, 116, 3, 122, 4, 128, 5, 129, 6, 142, 7, 143, 8, 144, 9, 145, 10, 198, 42, 212, 11, 213, 12, 34, 13, 347, 14, 35, 15, 354, 16, 355, 17, 369, 18, 37, 42, 38, 42, 43, 19, 467, 20, 49, 21, 50, 22, 52, 23, 526, 42, 56, 24, 57, 25, 58, 26, 60, 27, 627, 43, 628, 43, 629, 43, 630, 43, 66, 42, 661, 28, 70, 29, 73, 42, 756, 42, 757, 42, 758, 42, 759, 42, 760, 42, 773, 30, 79, 31, 793, 32, 798, 33, 799, 42, 8, 34, 800, 42, 806, 42, 807, 42, 859, 35, 89, 36, 9, 37, 90, 38, 91, 39, 93, 40, 97, 41});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, checkSum, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, deliverToCompID, deliverToSubID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, xmlDataLen, xmlData, msgSeqNum, messageEncoding, msgType, encodedTextLen, encodedText, lastMsgSeqNumProcessed, possDupFlag, individualAllocID, senderCompID, senderSubID, sendingTime, targetCompID, targetSubID, text, transactTime, allocAcctIDSource, allocID, confirmType, allocAccount, secondaryAllocID, allocAccountType, beginString, confirmReqID, signature, bodyLength, secureDataLen, secureData, signatureLength, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {ordersGroup1, hopsGroup};

  public ConfirmationRequest() {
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
    valLim = confirmReqID.write(valLim);
    valLim = confirmType.write(valLim);
    valLim = ordersGroup1.write(valLim);
    valLim = allocID.write(valLim);
    valLim = secondaryAllocID.write(valLim);
    valLim = individualAllocID.write(valLim);
    valLim = transactTime.write(valLim);
    valLim = allocAccount.write(valLim);
    valLim = allocAcctIDSource.write(valLim);
    valLim = allocAccountType.write(valLim);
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