package org.gwtbootstrap3.extras.datepicker.client.ui;

import com.google.gwt.core.client.ScriptInjector;
import com.google.gwt.user.client.ui.RootPanel;
import java.util.Date;
import java.util.concurrent.atomic.AtomicBoolean;
import org.gwtbootstrap3.extras.CommonGWTTestCase;
import org.gwtbootstrap3.extras.datepicker.client.DatePickerTestClientBundle;

public class DatePickerTest extends CommonGWTTestCase {

  @Override
  protected void gwtSetUp() throws Exception {
    super.gwtSetUp();
    ScriptInjector.fromString(DatePickerTestClientBundle.INSTANCE.datePicker().getText()).setWindow(ScriptInjector.TOP_WINDOW).inject();
  }

  public void testGetValue() {
    DatePicker datePicker = new DatePicker();
    RootPanel.get().add(datePicker);
    assertNull(datePicker.getValue());

    Date date = new Date(1761096614468L);
    datePicker.setValue(date);
    datePicker.getValue();
    assertEquals(date, datePicker.getValue());
  }

  public void testSetFormat() {
    DatePicker datePicker = new DatePicker();
    RootPanel.get().add(datePicker);
    datePicker.setGWTFormat("yyyy.MM.dd");
    // setValue after setGWTFormat
    datePicker.setValue(new Date(1761096614468L));
    assertEquals("2025.10.22", datePicker.getBaseValue());
  }

  public void testSetFormat2() {
    DatePicker datePicker = new DatePicker();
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
    DatePicker datePicker = new DatePicker();
    datePicker.addShowHandler(showEvent -> called.set(true));
    RootPanel.get().add(datePicker);
    datePicker.show();
    assertTrue(called.get());
  }

  public void testDestroy() {
    AtomicBoolean called = new AtomicBoolean(false);
    DatePicker datePicker = new DatePicker();
    datePicker.destroy();
    datePicker.addShowHandler(showEvent -> called.set(true));
    RootPanel.get().add(datePicker);
    datePicker.show();
    assertFalse(called.get());
  }
}