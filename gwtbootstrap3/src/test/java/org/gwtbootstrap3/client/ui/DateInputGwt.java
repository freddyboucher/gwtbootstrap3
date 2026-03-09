package org.gwtbootstrap3.client.ui;

import com.google.gwt.i18n.client.TimeZone;
import com.google.gwt.i18n.shared.DateTimeFormat;
import java.util.Date;
import org.gwtbootstrap3.client.ui.constants.Styles;

public class DateInputGwt extends BaseGwt {

  public void testSetValue() {
    DateInput dateInput = new DateInput();
    assertNull(dateInput.getValue());
    DateTimeFormat format = DateTimeFormat.getFormat(DateTimeFormat.PredefinedFormat.ISO_8601);

    Date date = format.parse("2025-10-22T23:30:14.468+00:00");
    dateInput.setValueAsDate(date);
    assertEquals("2025-10-22", dateInput.getText());
    assertEquals("2025-10-22T00:00:00.000+00:00", format.format(dateInput.getValueAsDate(), TimeZone.createTimeZone(0)));
  }

  public void testStyleName() {
    DateInput dateInput = new DateInput();
    assertEquals(Styles.FORM_CONTROL, dateInput.getStyleName());
    dateInput.setReadOnly(true);
    assertEquals(Styles.FORM_CONTROL, dateInput.getStyleName());
  }
}