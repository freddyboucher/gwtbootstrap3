package org.gwtbootstrap3.client.ui;

import com.google.gwt.i18n.client.TimeZone;
import com.google.gwt.i18n.shared.DateTimeFormat;
import java.util.Date;

public class DatetimeInputGwt extends BaseGwt {

  public void testSetValue() {
    DatetimeInput datetimeBox = new DatetimeInput();
    assertNull(datetimeBox.getValue());
    DateTimeFormat format = DateTimeFormat.getFormat(DateTimeFormat.PredefinedFormat.ISO_8601);

    Date date = format.parse("2025-10-22T23:30:14.468+00:00");
    datetimeBox.setValueAsDate(date);
    assertEquals("2025-10-22T23:30:00.000+00:00", format.format(datetimeBox.getValueAsDate(), TimeZone.createTimeZone(0)));
  }
}