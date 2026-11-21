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
public class SettlementInstructionRequest extends AbstractMessage {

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
  private final SettlInstReqID settlInstReqID = new SettlInstReqID(this);
  private final TransactTime transactTime = new TransactTime(this);
  private final PartyIDsGroup partyIDsGroup = new PartyIDsGroup(this);
  private final AllocAccount allocAccount = new AllocAccount(this);
  private final AllocAcctIDSource allocAcctIDSource = new AllocAcctIDSource(this);
  private final Side side = new Side(this);
  private final Product product = new Product(this);
  private final SecurityType securityType = new SecurityType(this);
  private final CFICode cFICode = new CFICode(this);
  private final EffectiveTime effectiveTime = new EffectiveTime(this);
  private final ExpireTime expireTime = new ExpireTime(this);
  private final LastUpdateTime lastUpdateTime = new LastUpdateTime(this);
  private final StandInstDbType standInstDbType = new StandInstDbType(this);
  private final StandInstDbName standInstDbName = new StandInstDbName(this);
  private final StandInstDbID standInstDbID = new StandInstDbID(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {10, 1, 115, 2, 116, 3, 122, 4, 126, 5, 128, 6, 129, 7, 142, 8, 143, 9, 144, 10, 145, 11, 167, 12, 168, 13, 169, 14, 170, 15, 171, 16, 212, 17, 213, 18, 34, 19, 347, 20, 35, 21, 369, 22, 43, 23, 447, 44, 448, 44, 452, 44, 453, 44, 460, 24, 461, 25, 49, 26, 50, 27, 52, 28, 523, 44, 54, 29, 56, 30, 57, 31, 60, 32, 627, 45, 628, 45, 629, 45, 630, 45, 661, 33, 779, 34, 79, 35, 791, 36, 8, 37, 802, 44, 803, 44, 89, 38, 9, 39, 90, 40, 91, 41, 93, 42, 97, 43});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, checkSum, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, expireTime, deliverToCompID, deliverToSubID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, securityType, effectiveTime, standInstDbType, standInstDbName, standInstDbID, xmlDataLen, xmlData, msgSeqNum, messageEncoding, msgType, lastMsgSeqNumProcessed, possDupFlag, product, cFICode, senderCompID, senderSubID, sendingTime, side, targetCompID, targetSubID, transactTime, allocAcctIDSource, lastUpdateTime, allocAccount, settlInstReqID, beginString, signature, bodyLength, secureDataLen, secureData, signatureLength, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {partyIDsGroup, hopsGroup};

  public SettlementInstructionRequest() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 44);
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
    valLim = settlInstReqID.write(valLim);
    valLim = transactTime.write(valLim);
    valLim = partyIDsGroup.write(valLim);
    valLim = allocAccount.write(valLim);
    valLim = allocAcctIDSource.write(valLim);
    valLim = side.write(valLim);
    valLim = product.write(valLim);
    valLim = securityType.write(valLim);
    valLim = cFICode.write(valLim);
    valLim = effectiveTime.write(valLim);
    valLim = expireTime.write(valLim);
    valLim = lastUpdateTime.write(valLim);
    valLim = standInstDbType.write(valLim);
    valLim = standInstDbName.write(valLim);
    valLim = standInstDbID.write(valLim);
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