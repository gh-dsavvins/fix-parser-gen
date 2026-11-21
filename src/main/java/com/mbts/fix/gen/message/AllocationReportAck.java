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
public class AllocationReportAck extends AbstractMessage {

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
  private final AllocReportID allocReportID = new AllocReportID(this);
  private final AllocID allocID = new AllocID(this);
  private final PartyIDsGroup partyIDsGroup = new PartyIDsGroup(this);
  private final SecondaryAllocID secondaryAllocID = new SecondaryAllocID(this);
  private final TradeDate tradeDate = new TradeDate(this);
  private final TransactTime transactTime = new TransactTime(this);
  private final AllocStatus allocStatus = new AllocStatus(this);
  private final AllocRejCode allocRejCode = new AllocRejCode(this);
  private final AllocReportType allocReportType = new AllocReportType(this);
  private final AllocIntermedReqType allocIntermedReqType = new AllocIntermedReqType(this);
  private final MatchStatus matchStatus = new MatchStatus(this);
  private final Product product = new Product(this);
  private final SecurityType securityType = new SecurityType(this);
  private final Text text = new Text(this);
  private final EncodedTextLen encodedTextLen = new EncodedTextLen(this);
  private final EncodedText encodedText = new EncodedText(this);
  private final AllocsGroup2 allocsGroup2 = new AllocsGroup2(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {10, 1, 115, 2, 116, 3, 122, 4, 128, 5, 129, 6, 142, 7, 143, 8, 144, 9, 145, 10, 161, 45, 167, 11, 212, 12, 213, 13, 34, 14, 347, 15, 35, 16, 354, 17, 355, 18, 360, 45, 361, 45, 366, 45, 369, 19, 43, 20, 447, 46, 448, 46, 452, 46, 453, 46, 460, 21, 467, 45, 49, 22, 50, 23, 52, 24, 523, 46, 56, 25, 57, 26, 573, 27, 58, 28, 60, 29, 627, 47, 628, 47, 629, 47, 630, 47, 661, 45, 70, 30, 75, 31, 755, 32, 776, 45, 78, 45, 79, 45, 793, 33, 794, 34, 8, 35, 802, 46, 803, 46, 808, 36, 87, 37, 88, 38, 89, 39, 9, 40, 90, 41, 91, 42, 93, 43, 97, 44});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, checkSum, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, deliverToCompID, deliverToSubID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, securityType, xmlDataLen, xmlData, msgSeqNum, messageEncoding, msgType, encodedTextLen, encodedText, lastMsgSeqNumProcessed, possDupFlag, product, senderCompID, senderSubID, sendingTime, targetCompID, targetSubID, matchStatus, text, transactTime, allocID, tradeDate, allocReportID, secondaryAllocID, allocReportType, beginString, allocIntermedReqType, allocStatus, allocRejCode, signature, bodyLength, secureDataLen, secureData, signatureLength, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {allocsGroup2, partyIDsGroup, hopsGroup};

  public AllocationReportAck() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 45);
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
    valLim = allocReportID.write(valLim);
    valLim = allocID.write(valLim);
    valLim = partyIDsGroup.write(valLim);
    valLim = secondaryAllocID.write(valLim);
    valLim = tradeDate.write(valLim);
    valLim = transactTime.write(valLim);
    valLim = allocStatus.write(valLim);
    valLim = allocRejCode.write(valLim);
    valLim = allocReportType.write(valLim);
    valLim = allocIntermedReqType.write(valLim);
    valLim = matchStatus.write(valLim);
    valLim = product.write(valLim);
    valLim = securityType.write(valLim);
    valLim = text.write(valLim);
    valLim = encodedTextLen.write(valLim);
    valLim = encodedText.write(valLim);
    valLim = allocsGroup2.write(valLim);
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