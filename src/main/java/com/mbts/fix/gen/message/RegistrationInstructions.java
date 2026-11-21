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
public class RegistrationInstructions extends AbstractMessage {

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
  private final RegistID registID = new RegistID(this);
  private final RegistTransType registTransType = new RegistTransType(this);
  private final RegistRefID registRefID = new RegistRefID(this);
  private final ClOrdID clOrdID = new ClOrdID(this);
  private final PartyIDsGroup partyIDsGroup = new PartyIDsGroup(this);
  private final Account account = new Account(this);
  private final AcctIDSource acctIDSource = new AcctIDSource(this);
  private final RegistAcctType registAcctType = new RegistAcctType(this);
  private final TaxAdvantageType taxAdvantageType = new TaxAdvantageType(this);
  private final OwnershipType ownershipType = new OwnershipType(this);
  private final RegistDtlsGroup registDtlsGroup = new RegistDtlsGroup(this);
  private final DistribInstsGroup distribInstsGroup = new DistribInstsGroup(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {1, 1, 10, 2, 11, 3, 115, 4, 116, 5, 122, 6, 128, 7, 129, 8, 142, 9, 143, 10, 144, 11, 145, 12, 212, 13, 213, 14, 34, 15, 347, 16, 35, 17, 369, 18, 43, 19, 447, 39, 448, 39, 452, 39, 453, 39, 473, 40, 474, 40, 475, 40, 477, 41, 478, 41, 482, 40, 486, 40, 49, 20, 493, 21, 495, 22, 498, 41, 499, 41, 50, 23, 500, 41, 501, 41, 502, 41, 508, 24, 509, 40, 510, 41, 511, 40, 512, 41, 513, 25, 514, 26, 517, 27, 52, 28, 522, 40, 523, 39, 524, 40, 525, 40, 538, 40, 539, 40, 545, 40, 56, 29, 57, 30, 627, 42, 628, 42, 629, 42, 630, 42, 660, 31, 8, 32, 802, 39, 803, 39, 804, 40, 805, 40, 89, 33, 9, 34, 90, 35, 91, 36, 93, 37, 97, 38});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, account, checkSum, clOrdID, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, deliverToCompID, deliverToSubID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, xmlDataLen, xmlData, msgSeqNum, messageEncoding, msgType, lastMsgSeqNumProcessed, possDupFlag, senderCompID, registAcctType, taxAdvantageType, senderSubID, registRefID, registID, registTransType, ownershipType, sendingTime, targetCompID, targetSubID, acctIDSource, beginString, signature, bodyLength, secureDataLen, secureData, signatureLength, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {partyIDsGroup, registDtlsGroup, distribInstsGroup, hopsGroup};

  public RegistrationInstructions() {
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
    valLim = registID.write(valLim);
    valLim = registTransType.write(valLim);
    valLim = registRefID.write(valLim);
    valLim = clOrdID.write(valLim);
    valLim = partyIDsGroup.write(valLim);
    valLim = account.write(valLim);
    valLim = acctIDSource.write(valLim);
    valLim = registAcctType.write(valLim);
    valLim = taxAdvantageType.write(valLim);
    valLim = ownershipType.write(valLim);
    valLim = registDtlsGroup.write(valLim);
    valLim = distribInstsGroup.write(valLim);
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