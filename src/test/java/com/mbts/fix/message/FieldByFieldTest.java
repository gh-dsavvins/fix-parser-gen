package com.mbts.fix.message;

import com.mbts.fix.api.Message;
import com.mbts.fix.gen.DefaultFixDictionary;
import com.mbts.fix.gen.field.MsgType;
import com.mbts.fix.gen.message.ExecutionReport;
import com.mbts.fix.gen.message.NewOrderSingle;
import com.mbts.fix.gen.message.OrderCancelReplaceRequest;
import com.mbts.fix.gen.message.OrderCancelRequest;
import com.mbts.fix.gen.message.Reject;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Parses every test message and checks every field, in order, against the raw message:
 * tag number and value bytes. Unknown fields (tag -1) are checked by the tag text in the bytes.
 */
public class FieldByFieldTest {

  private static final String SOH = "\u0001";

  static Stream<Object[]> messages() throws IOException {
    String path = FieldByFieldTest.class.getClassLoader().getResource("42_test_messages_no_unknown.txt").getFile();
    List<String> lines = Files.readAllLines(Paths.get(path));
    return IntStream.range(0, lines.size()).mapToObj(i -> new Object[]{i + 1, lines.get(i).replaceAll("\\|", SOH)});
  }

  @ParameterizedTest(name = "message {0}")
  @MethodSource("messages")
  void everyField(int lineNo, String raw) {
    ExecutionReport er = new ExecutionReport();
    NewOrderSingle nos = new NewOrderSingle();
    OrderCancelRequest ocr = new OrderCancelRequest();
    OrderCancelReplaceRequest ocrr = new OrderCancelReplaceRequest();
    Reject r = new Reject();
    Function<String, Message> fn = mt -> switch (mt) {
      case MsgType.ORDER_SINGLE -> nos;
      case MsgType.EXECUTION_REPORT -> er;
      case MsgType.ORDER_CANCEL_REQUEST -> ocr;
      case MsgType.ORDER_CANCEL_REPLACE_REQUEST -> ocrr;
      case MsgType.REJECT -> r;
      default -> null;
    };

    List<String> expected = new ArrayList<>();
    for (String f : raw.split(SOH)) {
      if (!f.isEmpty()) {
        expected.add(f);
      }
    }

    byte[] bytes = raw.getBytes();
    AbstractMessage m = (AbstractMessage) new DefaultFixDictionary().map(bytes, 0, bytes.length, fn);

    List<String> actual = new ArrayList<>();
    for (AbstractField f = m.head; f != null; f = f.next) {
      String value = new String(m.bytes, f.valBeg, f.valLim - f.valBeg);
      int tag = f.tag().tag();
      String tagText;
      if (tag == -1) {
        String text = new String(m.bytes, f.fldBeg, f.valLim - f.fldBeg);
        int eq = text.indexOf('=');
        tagText = eq < 0 ? text : text.substring(0, eq);
      } else {
        tagText = Integer.toString(tag);
      }
      actual.add(tagText + "=" + value);
      if (f == m.tail) {
        break;
      }
    }

    assertEquals(String.join("|", expected), String.join("|", actual), "message " + lineNo);
  }
}
