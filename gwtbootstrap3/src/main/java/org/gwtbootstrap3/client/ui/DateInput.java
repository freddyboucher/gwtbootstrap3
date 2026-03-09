package org.gwtbootstrap3.client.ui;

/*
 * #%L
 * GwtBootstrap3
 * %%
 * Copyright (C) 2013 GwtBootstrap3
 * %%
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 * #L%
 */

import com.google.gwt.i18n.client.TimeZone;
import com.google.gwt.i18n.shared.DateTimeFormat;
import com.google.gwt.text.client.DateTimeFormatRenderer;
import java.util.Date;
import org.gwtbootstrap3.client.ui.constants.InputType;

public class DateInput extends Input {

  public static final DateTimeFormat UTC_DATE_TIME_FORMAT = DateTimeFormat.getFormat("yyyy-MM-dd z");
  public static final DateTimeFormat DATE_TIME_FORMAT = DateTimeFormat.getFormat("yyyy-MM-dd");
  public static final DateTimeFormatRenderer RENDERER = new DateTimeFormatRenderer(DATE_TIME_FORMAT, TimeZone.createTimeZone(0));

  public DateInput() {
    super(InputType.DATE);
  }

  public void setValueAsDate(Date value) {
    setValueAsDate(value, false);
  }

  public void setValueAsDate(Date date, boolean fireEvents) {
    setValue(RENDERER.render(date), fireEvents);
  }

  public Date getValueAsDate() {
    String value = getValue();
    if (value == null) {
      return null;
    }
    return UTC_DATE_TIME_FORMAT.parse(value + " UTC");
  }

  public void setMinAsDate(Date date) {
    setMin(RENDERER.render(date));
  }

  public void setMaxAsDate(Date date) {
    setMax(RENDERER.render(date));
  }
}
