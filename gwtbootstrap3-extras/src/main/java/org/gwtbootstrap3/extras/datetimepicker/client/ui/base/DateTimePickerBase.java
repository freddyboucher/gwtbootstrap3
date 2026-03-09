package org.gwtbootstrap3.extras.datetimepicker.client.ui.base;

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

import static org.gwtbootstrap3.extras.datetimepicker.client.ui.base.DateTimePickerBase.DateTimePickerJQuery.$;

import com.google.gwt.core.client.ScriptInjector;
import com.google.gwt.dom.client.Element;
import com.google.gwt.editor.client.EditorError;
import com.google.gwt.editor.client.HasEditorErrors;
import com.google.gwt.editor.client.LeafValueEditor;
import com.google.gwt.event.dom.client.BlurEvent;
import com.google.gwt.event.logical.shared.ValueChangeEvent;
import com.google.gwt.event.logical.shared.ValueChangeHandler;
import com.google.gwt.event.shared.HandlerRegistration;
import com.google.gwt.i18n.shared.DateTimeFormat;
import com.google.gwt.user.client.ui.HasEnabled;
import com.google.gwt.user.client.ui.HasName;
import com.google.gwt.user.client.ui.HasValue;
import com.google.gwt.user.client.ui.HasVisibility;
import com.google.gwt.user.client.ui.IsWidget;
import com.google.gwt.user.client.ui.Widget;
import elemental2.core.JsDate;
import elemental2.dom.Event;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import jsinterop.annotations.JsMethod;
import jsinterop.annotations.JsOverlay;
import jsinterop.annotations.JsPackage;
import jsinterop.annotations.JsType;
import jsinterop.base.JsPropertyMap;
import org.gwtbootstrap3.client.shared.event.HideEvent;
import org.gwtbootstrap3.client.shared.event.HideHandler;
import org.gwtbootstrap3.client.shared.event.ShowEvent;
import org.gwtbootstrap3.client.shared.event.ShowHandler;
import org.gwtbootstrap3.client.shared.js.JQuery;
import org.gwtbootstrap3.client.shared.js.JsDateHelper;
import org.gwtbootstrap3.client.ui.TextBox;
import org.gwtbootstrap3.client.ui.base.HasId;
import org.gwtbootstrap3.client.ui.base.HasPlaceholder;
import org.gwtbootstrap3.client.ui.base.HasReadOnly;
import org.gwtbootstrap3.client.ui.base.HasResponsiveness;
import org.gwtbootstrap3.client.ui.base.HasSize;
import org.gwtbootstrap3.client.ui.base.ValueBoxBase;
import org.gwtbootstrap3.client.ui.base.helper.StyleHelper;
import org.gwtbootstrap3.client.ui.base.mixin.BlankValidatorMixin;
import org.gwtbootstrap3.client.ui.base.mixin.ErrorHandlerMixin;
import org.gwtbootstrap3.client.ui.constants.DeviceSize;
import org.gwtbootstrap3.client.ui.constants.InputSize;
import org.gwtbootstrap3.client.ui.form.error.ErrorHandler;
import org.gwtbootstrap3.client.ui.form.error.ErrorHandlerType;
import org.gwtbootstrap3.client.ui.form.error.HasErrorHandler;
import org.gwtbootstrap3.client.ui.form.validator.HasBlankValidator;
import org.gwtbootstrap3.client.ui.form.validator.HasValidators;
import org.gwtbootstrap3.client.ui.form.validator.ValidationChangedEvent.ValidationChangedHandler;
import org.gwtbootstrap3.client.ui.form.validator.Validator;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.constants.DateTimePickerDayOfWeek;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.constants.DateTimePickerFormatViewType;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.constants.DateTimePickerLanguage;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.constants.DateTimePickerPosition;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.constants.DateTimePickerView;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.constants.HasAutoClose;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.constants.HasDateTimePickerHandlers;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.constants.HasDaysOfWeekDisabled;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.constants.HasEndDate;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.constants.HasForceParse;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.constants.HasFormat;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.constants.HasHighlightToday;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.constants.HasKeyboardNavigation;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.constants.HasLanguage;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.constants.HasMaxView;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.constants.HasMinView;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.constants.HasMinuteStep;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.constants.HasPosition;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.constants.HasShowClearButton;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.constants.HasShowMeridian;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.constants.HasShowTodayButton;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.constants.HasStartDate;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.constants.HasStartView;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.constants.HasViewSelect;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.constants.HasWeekStart;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.events.ChangeDateEvent;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.events.ChangeDateHandler;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.events.ChangeMonthEvent;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.events.ChangeMonthHandler;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.events.ChangeYearEvent;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.events.ChangeYearHandler;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.events.OutOfRangeEvent;
import org.gwtbootstrap3.extras.datetimepicker.client.ui.base.events.OutOfRangeHandler;

/**
 * @author Joshua Godi
 * @author Steven Jardine
 */
public class DateTimePickerBase extends Widget
    implements HasEnabled, HasReadOnly, HasId, HasResponsiveness, HasVisibility, HasPlaceholder, HasAutoClose, HasDaysOfWeekDisabled,
    HasEndDate, HasForceParse, HasFormat, HasHighlightToday, HasKeyboardNavigation, HasMaxView, HasMinuteStep, HasMinView, HasShowMeridian,
    HasShowTodayButton, HasShowClearButton, HasStartDate, HasStartView, HasViewSelect, HasWeekStart, HasDateTimePickerHandlers, HasLanguage,
    HasName, HasValue<Date>, HasPosition, LeafValueEditor<Date>, HasEditorErrors<Date>, HasErrorHandler, HasValidators<Date>,
    HasBlankValidator<Date>, HasSize<InputSize> {

  private final TextBox textBox;
  private final ErrorHandlerMixin<Date> errorHandlerMixin = new ErrorHandlerMixin<>(this);
  private final DatePickerValidatorMixin validatorMixin = new DatePickerValidatorMixin(this, errorHandlerMixin.getErrorHandler());

  /**
   * DEFAULT values
   */
  public String format = "mm/dd/yyyy hh:ii";
  private DateTimePickerFormatViewType formatViewType = DateTimePickerFormatViewType.DATE_TIME;
  private DateTimePickerDayOfWeek weekStart = DateTimePickerDayOfWeek.SUNDAY;
  private DateTimePickerDayOfWeek[] daysOfWeekDisabled = {};
  private boolean autoClose;
  private DateTimePickerView startView = DateTimePickerView.MONTH;
  private DateTimePickerView minView = DateTimePickerView.HOUR;
  private DateTimePickerView maxView = DateTimePickerView.DECADE;
  private boolean showTodayButton;
  private boolean showClearButton;
  private boolean highlightToday;
  private boolean keyboardNavigation = true;
  private boolean forceParse = true;
  private int minuteStep = 5;
  private DateTimePickerView viewSelect = DateTimePickerView.HOUR;
  private boolean showMeridian;
  private DateTimePickerLanguage language = DateTimePickerLanguage.EN;
  private DateTimePickerPosition position = DateTimePickerPosition.BOTTOM_RIGHT;
  private Date currentValue;

  public DateTimePickerBase() {
    textBox = new TextBox();
    setElement((Element) textBox.getElement());
  }

  public TextBox getTextBox() {
    return textBox;
  }

  public void setAlignment(ValueBoxBase.TextAlignment align) {
    textBox.setAlignment(align);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setPlaceholder(String placeHolder) {
    textBox.setPlaceholder(placeHolder);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getPlaceholder() {
    return textBox.getPlaceholder();
  }

  public void setReadOnly(boolean readOnly) {
    textBox.setReadOnly(readOnly);
  }

  public boolean isReadOnly() {
    return textBox.isReadOnly();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean isEnabled() {
    return textBox.isEnabled();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setEnabled(boolean enabled) {
    textBox.setEnabled(enabled);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setId(String id) {
    textBox.setId(id);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getId() {
    return textBox.getId();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setName(String name) {
    textBox.setName(name);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getName() {
    return textBox.getName();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setVisibleOn(DeviceSize deviceSize) {
    StyleHelper.setVisibleOn(this, deviceSize);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setHiddenOn(DeviceSize deviceSize) {
    StyleHelper.setHiddenOn(this, deviceSize);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setLanguage(DateTimePickerLanguage language) {
    this.language = language;

    // Inject the JS for the language
    if (language.getJs() != null && !language.isInjected()) {
      ScriptInjector.fromString(language.getJs().getText()).setWindow(ScriptInjector.TOP_WINDOW).inject();
      language.setInjected(true);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public DateTimePickerLanguage getLanguage() {
    return language;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setPosition(DateTimePickerPosition position) {
    this.position = position;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public DateTimePickerPosition getPosition() {
    return position;
  }

  public void show() {
    datetimepicker("show");
  }

  public void hide() {
    datetimepicker("hide");
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setAutoClose(boolean autoClose) {
    this.autoClose = autoClose;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void onShow(Event e) {
    validatorMixin.setShowing(true);
    $(".datetimepicker.dropdown-menu").find(".prev").html("«");
    $(".datetimepicker.dropdown-menu").find(".next").html("»");
    fireEvent(new ShowEvent(e));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public HandlerRegistration addShowHandler(ShowHandler showHandler) {
    return addHandler(showHandler, ShowEvent.getType());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void onHide(Event e) {
    validatorMixin.setShowing(false);
    validate(getValidateOnBlur());
    fireEvent(new HideEvent(e));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public HandlerRegistration addHideHandler(HideHandler hideHandler) {
    return addHandler(hideHandler, HideEvent.getType());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void onChangeDate(Event e) {
    fireEvent(new ChangeDateEvent(e));
    ValueChangeEvent.fire(this, getValue());
    hide();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public HandlerRegistration addChangeDateHandler(ChangeDateHandler changeDateHandler) {
    return addHandler(changeDateHandler, ChangeDateEvent.getType());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void onChangeYear(Event e) {
    fireEvent(new ChangeYearEvent(e));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public HandlerRegistration addChangeYearHandler(ChangeYearHandler changeYearHandler) {
    return addHandler(changeYearHandler, ChangeYearEvent.getType());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void onChangeMonth(Event e) {
    fireEvent(new ChangeMonthEvent(e));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public HandlerRegistration addChangeMonthHandler(ChangeMonthHandler changeMonthHandler) {
    return addHandler(changeMonthHandler, ChangeMonthEvent.getType());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void onOutOfRange(Event e) {
    fireEvent(new OutOfRangeEvent(e));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public HandlerRegistration addOutOfRangeHandler(OutOfRangeHandler outOfRangeHandler) {
    return addHandler(outOfRangeHandler, OutOfRangeEvent.getType());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setDaysOfWeekDisabled(DateTimePickerDayOfWeek... daysOfWeekDisabled) {
    datetimepicker("setDaysOfWeekDisabled", toDaysOfWeekDisabledString(daysOfWeekDisabled));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setEndDate(Date endDate) {
    datetimepicker("setEndDate", JsDateHelper.create(endDate));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setEndDate(String endDate) {
    datetimepicker("setEndDate", endDate);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void clearEndDate() {
    setEndDate((String) null);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setForceParse(boolean forceParse) {
    this.forceParse = forceParse;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setHighlightToday(boolean highlightToday) {
    this.highlightToday = highlightToday;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setHasKeyboardNavigation(boolean hasKeyboardNavigation) {
    keyboardNavigation = hasKeyboardNavigation;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setMaxView(DateTimePickerView dateTimePickerView) {
    maxView = dateTimePickerView;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setMinView(DateTimePickerView dateTimePickerView) {
    minView = dateTimePickerView;

    // We keep the view select the same as the min view
    if (viewSelect != minView) {
      setViewSelect(dateTimePickerView);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setMinuteStep(int minuteStep) {
    this.minuteStep = minuteStep;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setShowMeridian(boolean showMeridian) {
    this.showMeridian = showMeridian;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setShowTodayButton(boolean showTodayButton) {
    this.showTodayButton = showTodayButton;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setShowClearButton(boolean showClearButton) {
    this.showClearButton = showClearButton;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setStartDate(Date startDate) {
    datetimepicker("setStartDate", JsDateHelper.create(startDate));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setStartDate(String startDate) {
    datetimepicker("setStartDate", startDate);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void clearStartDate() {
    setStartDate((String) null);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setStartView(DateTimePickerView dateTimePickerView) {
    startView = dateTimePickerView;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setViewSelect(DateTimePickerView dateTimePickerView) {
    viewSelect = dateTimePickerView;

    // We keep the min view the same as the view select
    if (viewSelect != minView) {
      setMinView(dateTimePickerView);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setWeekStart(DateTimePickerDayOfWeek weekStart) {
    this.weekStart = weekStart;
  }

  /**
   * Convert GWT date time format to bootstrap date time format
   *
   * @param format date time format using GWT notation
   * @return date time format using bootstrap notation
   */
  public static String toBootstrapDateFormat(String format) {
    assert !format.contains("~");
    // Replace long day name "EEEE" with "DD"
    format = format.replace("EEEE", "DD");
    // Replace short day name "EE" with "DD"
    format = format.replaceAll("E{1,3}", "D");
    // Replace minutes "m" with "i"
    format = format.replaceAll("m", "i");
    // Replace "H" with "h" and vice versa
    format = format.replaceAll("H", "~");
    format = format.replaceAll("h", "H");
    format = format.replaceAll("~", "h");
    // Replace "a" with "P" for AM/PM markers
    format = format.replaceAll("a", "P");

    // If there are at least 3 Ms there is month name in wording
    if (format.contains("MMM")) {
      // Replace long date month "MMMM" with "MM"
      format = format.replace("MMMM", "MM");
      // Replace month name "MMM" with "M"
      format = format.replace("MMM", "M");
    } else {
      // Replace month number with leading 0 "MM" with "mm"
      format = format.replace("MM", "mm");
      // Replace month number "M" with "m"
      format = format.replace("M", "m");
    }
    if (!format.contains("yy")) {
      // Replace full year format "y" with "yyyy"
      format = format.replace("y", "yyyy");
    }
    return format;
  }

  public static String toGwtDatetimeFormat(String format) {
    assert !format.contains("~");
    // Replace long day name "EEEE" with "DD"
    format = format.replace("DD", "EEEE");
    // Replace short day name "EE" with "DD"
    format = format.replaceAll("D", "EEE");
    // Replace "H" with "h" and vice versa
    format = format.replaceAll("h", "~");
    format = format.replaceAll("H", "h");
    format = format.replaceAll("~", "H");
    // Replace "a" with "P" for AM/PM markers
    format = format.replaceAll("P", "a");
    // Replace long date month "MMMM" with "MM"
    format = format.replace("MM", "~~~~");
    // Replace month name "MMM" with "M"
    format = format.replace("M", "MMM");
    format = format.replace("~~~~", "MMMM");
    // Replace month number with leading 0 "MM" with "mm"
    format = format.replace("mm", "MM");
    // Replace month number "M" with "m"
    format = format.replace("m", "M");
    // Replace minutes "m" with "i"
    format = format.replaceAll("i", "m");
    // Replace full year format "y" with "yyyy"
    format = format.replace("yyyy", "y");
    return format;
  }

  /**
   * Sets format of the date using GWT notation
   *
   * @param format date time format in GWT notation
   */
  public void setGWTFormat(String format) {
    setFormat(toBootstrapDateFormat(format));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setFormat(String format) {
    Date oldValue = getValue();
    this.format = format;
    applyOptions();
    if (oldValue != null) {
      setValue(oldValue);
    }
  }

  /**
   * Sets the format view type.
   *
   * @param formatViewType
   * @see DateTimePickerFormatViewType
   */
  public void setFormatViewType(DateTimePickerFormatViewType formatViewType) {
    if (formatViewType != null) {
      this.formatViewType = formatViewType;
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public Date getValue() {
    if (isAttached()) {
      if (textBox.getText().isEmpty()) {
        return null;
      }
      JsDate jsDate = datetimepicker("getDate").cast();
      return jsDate != null ? new Date((long) jsDate.getTime()) : null;
    } else {
      return currentValue;
    }
  }

  public String getBaseValue() {
    return textBox.getValue();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public HandlerRegistration addValueChangeHandler(ValueChangeHandler<Date> dateValueChangeHandler) {
    textBox.addValueChangeHandler(event -> ValueChangeEvent.fire(this, getValue()));
    return addHandler(dateValueChangeHandler, ValueChangeEvent.getType());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setValue(Date value) {
    setValue(value, false);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setValue(Date value, boolean fireEvents) {
    currentValue = null;
    errorHandlerMixin.clearErrors();
    if (isAttached()) {
      datetimepicker("update", JsDateHelper.create(value));
    } else if (value == null) {
      currentValue = null;
    } else {
      DateTimeFormat dateTimeFormat = DateTimeFormat.getFormat(toGwtDatetimeFormat(format));
      String formatted = dateTimeFormat.format(value);
      textBox.setText(formatted);
      currentValue = dateTimeFormat.parse(formatted);
    }
    if (value == null) {
      textBox.setText("");
    }

    if (fireEvents) {
      ValueChangeEvent.fire(this, getValue());
    }
  }

  @Override
  protected void onLoad() {
    super.onLoad();
    datetimepicker(createOptions()).on("show", (e, param1) -> onShow(e)).on("hide", (e1, param1) -> onHide(e1))
        .on("changeDate", (e2, param1) -> onChangeDate(e2)).on("changeYear", (e3, param1) -> onChangeYear(e3))
        .on("changeMonth", (e4, param1) -> onChangeMonth(e4)).on("outOfRange", (e5, param1) -> onOutOfRange(e5));
    setValue(currentValue);
  }

  @Override
  protected void onUnload() {
    currentValue = getValue();
    super.onUnload();
    destroy();
  }

  public void remove() {
    datetimepicker("remove");
  }

  public void applyOptions() {
    if (isAttached()) {
      // If configuring not for the first time, datetimepicker must be removed first.
      remove();
      datetimepicker(createOptions());
    }
  }

  protected JsPropertyMap createOptions() {
    JsPropertyMap options = JsPropertyMap.of();
    options.set("format", format);
    options.set("formatViewType", formatViewType.getValue());
    options.set("language", language.getCode());
    options.set("weekStart", weekStart.getValue());
    options.set("daysOfWeekDisabled", toDaysOfWeekDisabledString(daysOfWeekDisabled));
    options.set("autoclose", autoClose);
    options.set("startView", startView.getValue());
    options.set("minView", minView.getValue());
    options.set("maxView", maxView.getValue());
    options.set("todayBtn", showTodayButton);
    options.set("clearBtn", showClearButton);
    options.set("todayHighlight", highlightToday);
    options.set("keyboardNavigation", keyboardNavigation);
    options.set("forceParse", forceParse);
    options.set("minuteStep", minuteStep);
    options.set("showMeridian", showMeridian);
    options.set("pickerPosition", position.getPosition());
    return options;
  }

  public void destroy() {
    remove();
    $(this).off("show").off("hide").off("changeDate").off("changeYear").off("changeMonth").off("outOfRange");
  }

  protected DateTimePickerJQuery datetimepicker(String cmd) {
    return $(this).datetimepicker(cmd);
  }

  protected DateTimePickerJQuery datetimepicker(Object cmd) {
    return $(this).datetimepicker(cmd);
  }

  protected DateTimePickerJQuery datetimepicker(String cmd, Object value) {
    return $(this).datetimepicker(cmd, value);
  }

  protected String toDaysOfWeekDisabledString(DateTimePickerDayOfWeek... dateTimePickerDayOfWeeks) {
    daysOfWeekDisabled = dateTimePickerDayOfWeeks;
    if (dateTimePickerDayOfWeeks != null) {
      return Stream.of(dateTimePickerDayOfWeeks).map(DateTimePickerDayOfWeek::getValue).map(String::valueOf)
          .collect(Collectors.joining(","));
    }
    return "";
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public com.google.web.bindery.event.shared.HandlerRegistration addValidationChangedHandler(ValidationChangedHandler handler) {
    return validatorMixin.addValidationChangedHandler(handler);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean getAllowBlank() {
    return validatorMixin.getAllowBlank();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setAllowBlank(boolean allowBlank) {
    validatorMixin.setAllowBlank(allowBlank);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void addValidator(Validator<Date> validator) {
    validatorMixin.addValidator(validator);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean getValidateOnBlur() {
    return validatorMixin.getValidateOnBlur();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean removeValidator(Validator<Date> validator) {
    return validatorMixin.removeValidator(validator);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void reset() {
    validatorMixin.reset();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setValidateOnBlur(boolean validateOnBlur) {
    validatorMixin.setValidateOnBlur(validateOnBlur);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setValidators(Validator<Date>... validators) {
    validatorMixin.setValidators(validators);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean validate() {
    return validatorMixin.validate();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean validate(boolean show) {
    return validatorMixin.validate(show);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ErrorHandler getErrorHandler() {
    return errorHandlerMixin.getErrorHandler();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setErrorHandler(ErrorHandler errorHandler) {
    errorHandlerMixin.setErrorHandler(errorHandler);
    validatorMixin.setErrorHandler(errorHandler);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ErrorHandlerType getErrorHandlerType() {
    return errorHandlerMixin.getErrorHandlerType();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setErrorHandlerType(ErrorHandlerType errorHandlerType) {
    errorHandlerMixin.setErrorHandlerType(errorHandlerType);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void showErrors(List<EditorError> errors) {
    errorHandlerMixin.showErrors(errors);
  }

  @Override
  public void setSize(InputSize size) {
    textBox.setSize(size);
  }

  @Override
  public InputSize getSize() {
    return textBox.getSize();
  }

  @JsType(isNative = true, namespace = JsPackage.GLOBAL)
  public static class DateTimePickerJQuery extends JQuery {
    @JsMethod(namespace = JsPackage.GLOBAL, name = "$")
    public static native DateTimePickerJQuery $(Element element);

    @JsOverlay
    public static DateTimePickerJQuery $(IsWidget widget) {
      return $(widget.asWidget().getElement());
    }

    public native DateTimePickerJQuery datetimepicker(String cmd);

    public native DateTimePickerJQuery datetimepicker(Object cmd);

    public native DateTimePickerJQuery datetimepicker(String cmd, Object value);
  }

  static class DatePickerValidatorMixin extends BlankValidatorMixin<DateTimePickerBase, Date> {

    private boolean showing;

    public void setShowing(boolean showing) {
      this.showing = showing;
    }

    public DatePickerValidatorMixin(DateTimePickerBase inputWidget, ErrorHandler errorHandler) {
      super(inputWidget, errorHandler);
    }

    @Override
    protected com.google.web.bindery.event.shared.HandlerRegistration setupBlurValidation() {
      return getInputWidget().addDomHandler(event -> getInputWidget().validate(!showing && getValidateOnBlur()), BlurEvent.getType());
    }
  }
}
