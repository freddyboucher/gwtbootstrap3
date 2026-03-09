package org.gwtbootstrap3.demo.client.application.css;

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

import com.google.gwt.core.client.GWT;
import com.google.gwt.i18n.client.TimeZone;
import com.google.gwt.i18n.shared.DateTimeFormat;
import com.google.gwt.uibinder.client.UiBinder;
import com.google.gwt.uibinder.client.UiField;
import com.google.gwt.user.client.Window;
import com.google.gwt.user.client.ui.Widget;
import com.google.gwt.user.datepicker.client.CalendarUtil;
import java.util.Date;
import org.gwtbootstrap3.client.ui.Button;
import org.gwtbootstrap3.client.ui.DateInput;
import org.gwtbootstrap3.client.ui.DatetimeInput;
import org.gwtbootstrap3.client.ui.Toast;
import org.gwtbootstrap3.client.ui.constants.TextBgColor;
import org.gwtbootstrap3.client.ui.gwt.Composite;
import org.gwtbootstrap3.demo.client.application.ApplicationModule;

public class InputsView extends Composite {
  private static final Binder BINDER = GWT.create(Binder.class);
  public static final DateTimeFormat DATE_TIME_FORMAT = DateTimeFormat.getFormat(DateTimeFormat.PredefinedFormat.ISO_8601);
  @UiField
  DateInput dateInput;
  @UiField
  Button dateInputSetMin;
  @UiField
  Button dateInputSetMax;
  @UiField
  Button dateInputReadonly;
  @UiField
  Button dateInputDisable;
  @UiField
  Button dateInputGetValue;
  @UiField
  Button dateInputSetValue;

  @UiField
  DatetimeInput datetimeInput;
  @UiField
  Button datetimeInputSetMin;
  @UiField
  Button datetimeInputSetMax;
  @UiField
  Button datetimeInputReadonly;
  @UiField
  Button datetimeInputDisable;
  @UiField
  Button datetimeInputGetValue;
  @UiField
  Button datetimeInputSetValue;

  interface Binder extends UiBinder<Widget, InputsView> {
  }

  public InputsView() {
    initWidget(BINDER.createAndBindUi(this));
    dateInputSetValue.addClickHandler(e -> dateInput.setValueAsDate(dateInputSetValue.isActive() ? new Date() : null));
    dateInputGetValue.addClickHandler(e -> {
      Date date = dateInput.getValueAsDate();
      Window.alert(date != null ? DATE_TIME_FORMAT.format(date, TimeZone.createTimeZone(0)) : String.valueOf(date));
    });
    dateInputSetMin.addClickHandler(e -> {
      if (dateInputSetMin.isActive()) {
        Date date = new Date();
        CalendarUtil.addMonthsToDate(date, -12);
        dateInput.setMinAsDate(date);
      } else {
        dateInput.setMin(null);
      }
    });
    dateInputSetMax.addClickHandler(e -> {
      if (dateInputSetMax.isActive()) {
        Date date = new Date();
        CalendarUtil.addMonthsToDate(date, 1);
        dateInput.setMaxAsDate(date);
      } else {
        dateInput.setMax(null);
      }
    });
    dateInputDisable.addClickHandler(e -> dateInput.setEnabled(!dateInputDisable.isActive()));
    dateInputReadonly.addClickHandler(e -> dateInput.setReadOnly(dateInputReadonly.isActive()));
    dateInput.addValueChangeHandler(e -> {
      Toast toast = new Toast("Value Change Event",
          e.getValue() != null ? DATE_TIME_FORMAT.format(dateInput.getValueAsDate(), TimeZone.createTimeZone(0)) : e.getValue());
      toast.setTextBgColor(TextBgColor.LIGHT);
      toast.addHiddenHandler(evt -> toast.removeFromParent());
      toast.setAutohide(true);
      toast.show();
      ApplicationModule.TOAST_CONTAINER.add(toast);
    });

    datetimeInputSetValue.addClickHandler(e -> datetimeInput.setValueAsDate(datetimeInputSetValue.isActive() ? new Date() : null));
    datetimeInputGetValue.addClickHandler(e -> {
      Date date = datetimeInput.getValueAsDate();
      Window.alert(date != null ? DATE_TIME_FORMAT.format(date) : String.valueOf(date));
    });
    datetimeInputSetMin.addClickHandler(e -> {
      if (datetimeInputSetMin.isActive()) {
        Date date = new Date();
        CalendarUtil.addMonthsToDate(date, -12);
        datetimeInput.setMinAsDate(date);
      } else {
        datetimeInput.setMinAsDate(null);
      }
    });
    datetimeInputSetMax.addClickHandler(e -> {
      if (datetimeInputSetMax.isActive()) {
        Date date = new Date();
        CalendarUtil.addMonthsToDate(date, 1);
        datetimeInput.setMaxAsDate(date);
      } else {
        datetimeInput.setMaxAsDate(null);
      }
    });
    datetimeInputDisable.addClickHandler(e -> datetimeInput.setEnabled(!datetimeInputDisable.isActive()));
    datetimeInputReadonly.addClickHandler(e -> datetimeInput.setReadOnly(datetimeInputReadonly.isActive()));
    datetimeInput.addValueChangeHandler(e -> {
      Toast toast =
          new Toast("Value Change Event", e.getValue() != null ? DATE_TIME_FORMAT.format(datetimeInput.getValueAsDate()) : e.getValue());
      toast.setTextBgColor(TextBgColor.LIGHT);
      toast.addHiddenHandler(evt -> toast.removeFromParent());
      toast.setAutohide(true);
      toast.show();
      ApplicationModule.TOAST_CONTAINER.add(toast);
    });
  }
}
