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
public class NewOrderList extends AbstractMessage {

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
  private final BidID bidID = new BidID(this);
  private final ClientBidID clientBidID = new ClientBidID(this);
  private final ProgRptReqs progRptReqs = new ProgRptReqs(this);
  private final BidType bidType = new BidType(this);
  private final ProgPeriodInterval progPeriodInterval = new ProgPeriodInterval(this);
  private final CancellationRights cancellationRights = new CancellationRights(this);
  private final MoneyLaunderingStatus moneyLaunderingStatus = new MoneyLaunderingStatus(this);
  private final RegistID registID = new RegistID(this);
  private final ListExecInstType listExecInstType = new ListExecInstType(this);
  private final ListExecInst listExecInst = new ListExecInst(this);
  private final EncodedListExecInstLen encodedListExecInstLen = new EncodedListExecInstLen(this);
  private final EncodedListExecInst encodedListExecInst = new EncodedListExecInst(this);
  private final AllowableOneSidednessPct allowableOneSidednessPct = new AllowableOneSidednessPct(this);
  private final AllowableOneSidednessValue allowableOneSidednessValue = new AllowableOneSidednessValue(this);
  private final AllowableOneSidednessCurr allowableOneSidednessCurr = new AllowableOneSidednessCurr(this);
  private final TotNoOrders totNoOrders = new TotNoOrders(this);
  private final LastFragment lastFragment = new LastFragment(this);
  private final OrdersGroup ordersGroup = new OrdersGroup(this);
  private final SignatureLength signatureLength = new SignatureLength(this);
  private final Signature signature = new Signature(this);
  private final CheckSum checkSum = new CheckSum(this);
  private static final short[] SLOT_OF_TAG = slotOfTag(956, new short[] {1, 48, 10, 1, 100, 48, 106, 48, 107, 48, 11, 48, 110, 48, 111, 48, 114, 48, 115, 2, 116, 3, 117, 48, 12, 48, 120, 48, 121, 48, 122, 4, 126, 48, 128, 5, 129, 6, 13, 48, 140, 48, 142, 7, 143, 8, 144, 9, 145, 10, 15, 48, 152, 48, 160, 48, 167, 48, 168, 48, 18, 48, 192, 48, 193, 48, 200, 48, 201, 48, 202, 48, 203, 48, 206, 48, 207, 48, 21, 48, 210, 48, 211, 48, 212, 11, 213, 12, 218, 48, 22, 48, 220, 48, 221, 48, 222, 48, 223, 48, 224, 48, 225, 48, 226, 48, 227, 48, 228, 48, 229, 48, 23, 48, 231, 48, 232, 48, 233, 48, 234, 48, 235, 48, 236, 48, 239, 48, 240, 48, 241, 48, 242, 48, 243, 48, 244, 48, 245, 48, 246, 48, 247, 48, 255, 48, 256, 48, 305, 48, 306, 48, 307, 48, 308, 48, 309, 48, 310, 48, 311, 48, 312, 48, 313, 48, 315, 48, 316, 48, 317, 48, 318, 48, 336, 48, 34, 13, 347, 14, 348, 48, 349, 48, 35, 15, 350, 48, 351, 48, 352, 16, 353, 17, 354, 48, 355, 48, 362, 48, 363, 48, 364, 48, 365, 48, 369, 18, 376, 48, 377, 48, 38, 48, 386, 48, 388, 48, 389, 48, 390, 19, 391, 20, 394, 21, 40, 48, 401, 48, 414, 22, 415, 23, 423, 48, 427, 48, 43, 24, 432, 48, 433, 25, 435, 48, 436, 48, 44, 48, 447, 48, 448, 48, 452, 48, 453, 48, 454, 48, 455, 48, 456, 48, 457, 48, 458, 48, 459, 48, 460, 48, 461, 48, 462, 48, 463, 48, 467, 48, 468, 48, 469, 48, 470, 48, 471, 48, 472, 48, 479, 48, 48, 48, 480, 26, 481, 27, 49, 28, 494, 48, 497, 48, 50, 29, 513, 30, 516, 48, 52, 31, 523, 48, 524, 48, 525, 48, 526, 48, 528, 48, 529, 48, 538, 48, 539, 48, 54, 48, 541, 48, 542, 48, 543, 48, 544, 48, 545, 48, 55, 48, 56, 32, 57, 33, 58, 48, 581, 48, 582, 48, 583, 48, 589, 48, 59, 48, 590, 48, 591, 48, 592, 48, 593, 48, 594, 48, 595, 48, 60, 48, 625, 48, 627, 49, 628, 49, 629, 49, 63, 48, 630, 49, 635, 48, 64, 48, 640, 48, 65, 48, 66, 34, 660, 48, 661, 48, 662, 48, 663, 48, 667, 48, 67, 48, 68, 35, 69, 36, 691, 48, 696, 48, 697, 48, 698, 48, 699, 48, 70, 48, 701, 48, 711, 48, 73, 48, 736, 48, 75, 48, 761, 48, 762, 48, 763, 48, 765, 37, 766, 38, 767, 39, 77, 48, 775, 48, 78, 48, 79, 48, 8, 40, 80, 48, 802, 48, 803, 48, 804, 48, 805, 48, 81, 48, 810, 48, 835, 48, 836, 48, 837, 48, 838, 48, 840, 48, 841, 48, 842, 48, 843, 48, 844, 48, 846, 48, 847, 48, 848, 48, 849, 48, 854, 48, 864, 48, 865, 48, 866, 48, 867, 48, 868, 48, 873, 48, 874, 48, 875, 48, 876, 48, 877, 48, 878, 48, 879, 48, 882, 48, 883, 48, 884, 48, 885, 48, 886, 48, 887, 48, 888, 48, 889, 48, 89, 41, 893, 42, 9, 43, 90, 44, 91, 45, 93, 46, 941, 48, 947, 48, 97, 47, 99, 48});
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractField[] slotFields = {null, checkSum, onBehalfOfCompID, onBehalfOfSubID, origSendingTime, deliverToCompID, deliverToSubID, senderLocationID, targetLocationID, onBehalfOfLocationID, deliverToLocationID, xmlDataLen, xmlData, msgSeqNum, messageEncoding, msgType, encodedListExecInstLen, encodedListExecInst, lastMsgSeqNumProcessed, bidID, clientBidID, bidType, progRptReqs, progPeriodInterval, possDupFlag, listExecInstType, cancellationRights, moneyLaunderingStatus, senderCompID, senderSubID, registID, sendingTime, targetCompID, targetSubID, listID, totNoOrders, listExecInst, allowableOneSidednessPct, allowableOneSidednessValue, allowableOneSidednessCurr, beginString, signature, lastFragment, bodyLength, secureDataLen, secureData, signatureLength, possResend};
  @Getter(lombok.AccessLevel.NONE)
  private final AbstractGroup[] slotGroups = {ordersGroup, hopsGroup};

  public NewOrderList() {
    super();
    beginString.set("FIX.4.4");
    bodyLength.set(999);
    tagTable(SLOT_OF_TAG, 956, slotFields, slotGroups, 48);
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
    valLim = bidID.write(valLim);
    valLim = clientBidID.write(valLim);
    valLim = progRptReqs.write(valLim);
    valLim = bidType.write(valLim);
    valLim = progPeriodInterval.write(valLim);
    valLim = cancellationRights.write(valLim);
    valLim = moneyLaunderingStatus.write(valLim);
    valLim = registID.write(valLim);
    valLim = listExecInstType.write(valLim);
    valLim = listExecInst.write(valLim);
    valLim = encodedListExecInstLen.write(valLim);
    valLim = encodedListExecInst.write(valLim);
    valLim = allowableOneSidednessPct.write(valLim);
    valLim = allowableOneSidednessValue.write(valLim);
    valLim = allowableOneSidednessCurr.write(valLim);
    valLim = totNoOrders.write(valLim);
    valLim = lastFragment.write(valLim);
    valLim = ordersGroup.write(valLim);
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