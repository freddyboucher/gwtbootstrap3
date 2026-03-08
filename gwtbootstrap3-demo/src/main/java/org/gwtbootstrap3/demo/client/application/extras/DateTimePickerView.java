package org.gwtbootstrap3.demo.client.application.extras;

/*
 * #%L
 * GwtBootstrap3
 * %%
 * Copyright (C) 2016 GwtBootstrap3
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
import com.google.gwt.dom.client.Style;
import com.google.gwt.event.dom.client.ClickEvent;
import com.google.gwt.i18n.client.DateTimeFormat;
import com.google.gwt.uibinder.client.UiBinder;
import com.google.gwt.uibinder.client.UiField;
import com.google.gwt.uibinder.client.UiHandler;
import com.google.gwt.user.client.Window;
import com.google.gwt.user.client.ui.Composite;
import com.google.gwt.user.client.ui.FlowPanel;
import com.google.gwt.user.client.ui.Widget;
import com.google.gwt.user.datepicker.client.CalendarUtil;
import java.util.Date;
import java.util.function.Consumer;
import org.gwtbootstrap3.client.ui.Button;
import org.gwtbootstrap3.client.ui.html.Div;
import org.gwtbootstrap3.client.ui.html.Paragraph;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.DateTimePicker;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.constants.DateTimePickerDayOfWeek;

/**
 * @author Joshua Godi
 */
public class DateTimePickerView extends Composite {
  private static final Binder BINDER = GWT.create(Binder.class);
  private static final DateTimeFormat FORMAT = DateTimeFormat.getFormat(DateTimeFormat.PredefinedFormat.DATE_TIME_SHORT);
  @UiField(provided = true)
  DateTimePicker eventDateTimePicker;
  @UiField
  FlowPanel logRow;
  @UiField
  Button endDate;
  @UiField
  Button clearLogButton;
  @UiField
  DateTimePicker methods;
  @UiField
  Button startDate;
  @UiField
  Button disableSundays;
  @UiField
  Button editable;
  @UiField
  Button readonly;
  @UiField
  Button disable;
  @UiField
  Button enable;
  @UiField
  Button getValue;
  @UiField
  Button enableSundays;
  @UiField
  Button show;
  @UiField
  Button hide;
  @UiField
  Button setValue;
  @UiField
  Button addRemove;
  @UiField
  Div eventDateTimePickerDiv;
  @UiField
  Button setFormat;

  public DateTimePickerView() {
    eventDateTimePicker = new DateTimePicker();
    eventDateTimePicker.setGWTFormat(FORMAT.getPattern());
    eventDateTimePicker.setValue(new Date());

    initWidget(BINDER.createAndBindUi(this));
    methods.setGWTFormat(FORMAT.getPattern());

    Consumer<String> addLog = text -> {
      Paragraph paragraph = new Paragraph(text);
      paragraph.getElement().getStyle().setMarginBottom(0, Style.Unit.PX);
      logRow.add(paragraph);
    };

    eventDateTimePicker.addChangeDateHandler(
        evt -> addLog.accept("Changed Date Event Fired! (" + FORMAT.format(eventDateTimePicker.getValue()) + ")"));
    eventDateTimePicker.addChangeMonthHandler(
        evt -> addLog.accept("Changed Month Event Fired! (" + FORMAT.format(eventDateTimePicker.getValue()) + ")"));
    eventDateTimePicker.addChangeYearHandler(
        evt -> addLog.accept("Changed Year Event Fired! (" + FORMAT.format(eventDateTimePicker.getValue()) + ")"));
    eventDateTimePicker.addOutOfRangeHandler(
        evt -> addLog.accept("Out of Range Event Fired! (" + FORMAT.format(eventDateTimePicker.getValue()) + ")"));
    eventDateTimePicker.addShowHandler(evt -> addLog.accept("Show Event Fired"));
    eventDateTimePicker.addHideHandler(evt -> addLog.accept("Hide Event Fired"));
    eventDateTimePicker.addValueChangeHandler(
        evt -> addLog.accept("Value Change Event Fired! (" + FORMAT.format(eventDateTimePicker.getValue()) + ")"));
  }

  @UiHandler("addRemove")
  public void handleAddRemove(ClickEvent event) {
    if (eventDateTimePicker.isAttached()) {
      eventDateTimePicker.removeFromParent();
    } else {
      eventDateTimePickerDiv.add(eventDateTimePicker);
    }
  }

  @UiHandler("clearLogButton")
  public void handleClearLog(ClickEvent event) {
    logRow.clear();
  }

  @UiHandler("endDate")
  public void handleEndDate(ClickEvent event) {
    Date date = new Date();
    CalendarUtil.addDaysToDate(date, 3);
    methods.setEndDate(date);
  }

  @UiHandler("startDate")
  public void handleStartDate(ClickEvent event) {
    Date date = new Date();
    CalendarUtil.addDaysToDate(date, -3);
    methods.setStartDate(date);
  }

  @UiHandler("getValue")
  public void handleGetValue(ClickEvent event) {
    Window.alert(methods.getValue().toString());
  }

  @UiHandler("setValue")
  public void handleSetValue(ClickEvent event) {
    Date date = new Date();
    CalendarUtil.addDaysToDate(date, -1);
    methods.setValue(date);
  }

  @UiHandler("enable")
  public void handleEnable(ClickEvent event) {
    methods.setEnabled(true);
  }

  @UiHandler("disable")
  public void handledisable(ClickEvent event) {
    methods.setEnabled(false);
  }

  @UiHandler("readonly")
  public void handleReadOnly(ClickEvent event) {
    methods.setReadOnly(true);
  }

  @UiHandler("editable")
  public void handleEditable(ClickEvent event) {
    methods.setReadOnly(false);
  }

  @UiHandler("disableSundays")
  public void handleDisableSundays(ClickEvent event) {
    methods.setDaysOfWeekDisabled(DateTimePickerDayOfWeek.SUNDAY);
  }

  @UiHandler("enableSundays")
  public void handleEnableSundays(ClickEvent event) {
    methods.setDaysOfWeekDisabled();
  }

  @UiHandler("hide")
  public void handleHide(ClickEvent event) {
    methods.hide();
  }

  @UiHandler("show")
  public void handleShow(ClickEvent event) {
    methods.show();
  }

  @UiHandler("setFormat")
  public void handleSetFormat(ClickEvent event) {
    methods.setFormat("dd.mm.yyyy");
  }

  interface Binder extends UiBinder<Widget, DateTimePickerView> {
  }
}
