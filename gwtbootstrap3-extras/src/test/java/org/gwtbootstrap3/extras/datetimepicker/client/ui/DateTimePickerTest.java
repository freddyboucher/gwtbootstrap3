package org.gwtbootstrap3.extras.datetimepicker.client.ui;

import com.google.gwt.core.client.ScriptInjector;
import com.google.gwt.i18n.client.LocaleInfo;
import com.google.gwt.i18n.shared.DateTimeFormat;
import com.google.gwt.user.client.ui.RootPanel;
import java.util.Date;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import org.gwtbootstrap3.extras.CommonGWTTestCase;
import org.gwtbootstrap3.extras.datetimepicker.client.DateTimePickerTestClientBundle;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.DateTimePickerBase;

public class DateTimePickerTest extends CommonGWTTestCase {

  @Override
  protected void gwtSetUp() throws Exception {
    super.gwtSetUp();
    ScriptInjector.fromString(DateTimePickerTestClientBundle.INSTANCE.dateTimePicker().getText()).setWindow(ScriptInjector.TOP_WINDOW)
        .inject();
  }

  public void testGetValue() {
    DateTimePicker datePicker = new DateTimePicker();
    RootPanel.get().add(datePicker);
    assertNull(datePicker.getValue());

    datePicker.setValue(new Date(1761096614468L));
    assertEquals(new Date(1761096614000L), datePicker.getValue());

    // check if it still works when removed from the DOM
    datePicker.removeFromParent();
    assertEquals(new Date(1761096614000L), datePicker.getValue());

    datePicker.setValue(new Date(1772804479044L));
    assertEquals(new Date(1772804460000L), datePicker.getValue());
    RootPanel.get().add(datePicker);
    assertEquals(new Date(1772804460000L), datePicker.getValue());

    datePicker.setValue(null);
    assertNull(datePicker.getValue());
    datePicker.removeFromParent();
    assertNull(datePicker.getValue());
  }

  public void testsetValue() {
    DateTimePicker datePicker = new DateTimePicker();
    RootPanel.get().add(datePicker);
    assertNull(datePicker.getValue());

    AtomicBoolean valueChangeFired = new AtomicBoolean();
    datePicker.addValueChangeHandler(event -> {
      valueChangeFired.set(true);
      assertEquals(new Date(1761096614000L), event.getValue());
      assertEquals(event.getValue(), datePicker.getValue());
    });
    datePicker.setValue(new Date(1761096614468L), true);
    assertTrue(valueChangeFired.get());
  }

  public void testSetFormat() {
    DateTimePicker datePicker = new DateTimePicker();
    RootPanel.get().add(datePicker);
    datePicker.setGWTFormat("yyyy.MM.dd");
    // setValue after setGWTFormat
    datePicker.setValue(new Date(1761096614468L));
    assertEquals("2025.10.22", datePicker.getBaseValue());
  }

  public void testSetFormat2() {
    DateTimePicker datePicker = new DateTimePicker();
    RootPanel.get().add(datePicker);
    // setValue before setGWTFormat
    datePicker.setValue(new Date(1761096614468L));
    datePicker.setGWTFormat("yyyy.MM.dd");
    assertEquals("2025.10.22", datePicker.getBaseValue());

    // test Handler is still working after a setGWTFormat
    AtomicBoolean called = new AtomicBoolean(false);
    datePicker.addShowHandler(showEvent -> called.set(true));
    datePicker.show();
    assertTrue(called.get());
  }

  public void testEvent() {
    AtomicBoolean called = new AtomicBoolean(false);
    DateTimePicker datePicker = new DateTimePicker();
    datePicker.addShowHandler(showEvent -> called.set(true));
    RootPanel.get().add(datePicker);
    datePicker.show();
    assertTrue(called.get());
  }

  public void testDestroy() {
    AtomicBoolean called = new AtomicBoolean(false);
    DateTimePicker datePicker = new DateTimePicker();
    datePicker.addShowHandler(showEvent -> called.set(true));
    RootPanel.get().add(datePicker);
    datePicker.removeFromParent();
    datePicker.show();
    assertFalse(called.get());
  }

  public void testToBootstrapDateFormat() {
    assertEquals("default", LocaleInfo.getCurrentLocale().getLocaleName());
    Function<DateTimeFormat.PredefinedFormat, String> toGwtDateTimeFormat =
        predefinedFormat -> DateTimeFormat.getFormat(predefinedFormat).getPattern();
    Function<DateTimeFormat.PredefinedFormat, String> toBootstrapDate =
        predefinedFormat -> DateTimePicker.toBootstrapDateFormat(toGwtDateTimeFormat.apply(predefinedFormat));

    assertEquals("y MMMM d, EEEE HH:mm:ss zzzz", toGwtDateTimeFormat.apply(DateTimeFormat.PredefinedFormat.DATE_TIME_FULL));
    assertEquals("yyyy MM d, DD hh:ii:ss zzzz", toBootstrapDate.apply(DateTimeFormat.PredefinedFormat.DATE_TIME_FULL));

    assertEquals("y MMMM d HH:mm:ss z", toGwtDateTimeFormat.apply(DateTimeFormat.PredefinedFormat.DATE_TIME_LONG));
    assertEquals("yyyy MM d hh:ii:ss z", toBootstrapDate.apply(DateTimeFormat.PredefinedFormat.DATE_TIME_LONG));

    assertEquals("y MMM d HH:mm:ss", toGwtDateTimeFormat.apply(DateTimeFormat.PredefinedFormat.DATE_TIME_MEDIUM));
    assertEquals("yyyy M d hh:ii:ss", toBootstrapDate.apply(DateTimeFormat.PredefinedFormat.DATE_TIME_MEDIUM));

    assertEquals("y-MM-dd HH:mm", toGwtDateTimeFormat.apply(DateTimeFormat.PredefinedFormat.DATE_TIME_SHORT));
    assertEquals("yyyy-mm-dd hh:ii", toBootstrapDate.apply(DateTimeFormat.PredefinedFormat.DATE_TIME_SHORT));

    assertEquals("y MMM d, EEE", toGwtDateTimeFormat.apply(DateTimeFormat.PredefinedFormat.YEAR_MONTH_WEEKDAY_DAY));
    assertEquals("yyyy M d, D", toBootstrapDate.apply(DateTimeFormat.PredefinedFormat.YEAR_MONTH_WEEKDAY_DAY));

    assertEquals("yyyy-MM-dd'T'HH:mm:ss.SSSZZZ", toGwtDateTimeFormat.apply(DateTimeFormat.PredefinedFormat.ISO_8601));
    assertEquals("yyyy-mm-dd'T'hh:ii:ss.SSSZZZ", toBootstrapDate.apply(DateTimeFormat.PredefinedFormat.ISO_8601));
    assertEquals("y-MM-dd'T'HH:mm:ss.SSSZZZ",
        DateTimePickerBase.toGwtDatetimeFormat(toBootstrapDate.apply(DateTimeFormat.PredefinedFormat.ISO_8601)));

    assertEquals("EEE, d MMM yyyy HH:mm:ss Z", toGwtDateTimeFormat.apply(DateTimeFormat.PredefinedFormat.RFC_2822));
    assertEquals("D, d M yyyy hh:ii:ss Z", toBootstrapDate.apply(DateTimeFormat.PredefinedFormat.RFC_2822));
    assertEquals("EEE, d MMM y HH:mm:ss Z",
        DateTimePickerBase.toGwtDatetimeFormat(toBootstrapDate.apply(DateTimeFormat.PredefinedFormat.RFC_2822)));

    for (DateTimeFormat.PredefinedFormat predefinedFormat : DateTimeFormat.PredefinedFormat.values()) {
      if (predefinedFormat != DateTimeFormat.PredefinedFormat.ISO_8601 && predefinedFormat != DateTimeFormat.PredefinedFormat.RFC_2822) {
        assertEquals(predefinedFormat.name(), toGwtDateTimeFormat.apply(predefinedFormat),
            DateTimePickerBase.toGwtDatetimeFormat(toBootstrapDate.apply(predefinedFormat)));
      }
    }
  }
}