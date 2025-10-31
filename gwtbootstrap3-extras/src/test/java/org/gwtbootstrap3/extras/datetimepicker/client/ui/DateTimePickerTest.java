package org.gwtbootstrap3.extras.datetimepicker.client.ui;

import com.google.gwt.core.client.ScriptInjector;
import com.google.gwt.user.client.ui.RootPanel;
import java.util.Date;
import java.util.concurrent.atomic.AtomicBoolean;
import org.gwtbootstrap3.extras.CommonGWTTestCase;
import org.gwtbootstrap3.extras.datetimepicker.client.DateTimePickerTestClientBundle;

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
    datePicker.getValue();
    assertEquals(new Date(1761096614000L), datePicker.getValue());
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
    datePicker.destroy();
    datePicker.addShowHandler(showEvent -> called.set(true));
    RootPanel.get().add(datePicker);
    datePicker.show();
    assertFalse(called.get());
  }
}