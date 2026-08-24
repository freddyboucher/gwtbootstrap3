package org.gwtbootstrap3.demo.client.application.extras;

/*
 * #%L
 * GwtBootstrap3
 * %%
 * Copyright (C) 2013 - 2016 GwtBootstrap3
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
import com.google.gwt.core.client.Scheduler;
import com.google.gwt.event.dom.client.ClickEvent;
import com.google.gwt.i18n.client.NumberFormat;
import com.google.gwt.uibinder.client.UiBinder;
import com.google.gwt.uibinder.client.UiField;
import com.google.gwt.uibinder.client.UiHandler;
import com.google.gwt.user.client.Window;
import com.google.gwt.user.client.ui.FlowPanel;
import com.google.gwt.user.client.ui.Widget;
import elemental2.core.JsMath;
import java.util.Arrays;
import java.util.Date;
import java.util.stream.IntStream;
import org.gwtbootstrap3.client.ui.Button;
import org.gwtbootstrap3.client.ui.constants.Validation;
import org.gwtbootstrap3.client.ui.gwt.Composite;
import org.gwtbootstrap3.client.ui.html.Paragraph;
import org.gwtbootstrap3.extras.select.client.ui.MultipleSelect;
import org.gwtbootstrap3.extras.select.client.ui.Option;
import org.gwtbootstrap3.extras.select.client.ui.Select;

/**
 * @author godi
 */
public class BootstrapSelectView extends Composite {
  private static final Binder BINDER = GWT.create(Binder.class);

  @UiField
  Select simpleSelect;
  @UiField
  Select firstSelect;
  @UiField(provided = true)
  Select perfSelect;
  @UiField
  MultipleSelect multiSelect;
  @UiField
  Button setValueSimple;
  @UiField
  Button setValueMultiple;
  @UiField
  Button disableEnableSimple;
  @UiField
  Button disableEnableMultiple;
  @UiField
  FlowPanel logRow;
  @UiField
  Paragraph initialRenderingTime;
  @UiField
  Select validationSelect;

  interface Binder extends UiBinder<Widget, BootstrapSelectView> {
  }

  public BootstrapSelectView() {
    Option refreshOption = new Option();
    refreshOption.setEnabled(false);
    perfSelect = new Select() {
      @Override
      protected void refreshOptions() {
        refreshOption.removeFromParent();
        refreshOption.setText("Refreshing...");
        Date before = new Date();
        super.refreshOptions();
        insert(refreshOption, 0);
        Scheduler.get().scheduleDeferred(() -> refreshOption.setText("Refresh took " + (new Date().getTime() - before.getTime()) + "ms"));
      }
    };
    initWidget(BINDER.createAndBindUi(this));
    simpleSelect.addValueChangeHandler(event -> addEventLog(true, "valuechange", event.getValue()));
    multiSelect.addValueChangeHandler(event -> addEventLog(false, "valuechange", String.join(", ", event.getValue())));

    Date before = new Date();
    NumberFormat numberFormat = NumberFormat.getFormat("00000");
    IntStream.range(0, 20000).forEach(value -> {
      Option option = new Option(numberFormat.format(value) + " " + generateString(JsMath.random() * 300));
      option.getAnchor().addStyleName("font-monospace");
      perfSelect.add(option);
    });
    initialRenderingTime.setText("Initial rendering took " + (new Date().getTime() - before.getTime()) + "ms");

    validationSelect.addValueChangeHandler(event -> validationSelect.setValidation(Validation.valueOf(event.getValue())));
  }

  private String generateString(double length) {
    String result = "";
    String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789 ";
    var charactersLength = characters.length();
    for (var i = 0; i < length; i++) {
      result += characters.charAt(JsMath.floor(JsMath.random() * charactersLength));
    }
    return result;
  }

  @UiHandler("disableEnableSimple")
  void onClickDisableEnableSimple(ClickEvent event) {
    disableEnableSimple.setText(simpleSelect.isEnabled() ? "Enable" : "Disable");
    simpleSelect.setEnabled(!simpleSelect.isEnabled());
  }

  @UiHandler("getValueSimple")
  void onClickGetValueSimple(ClickEvent event) {
    Window.alert("Simple select value: " + simpleSelect.getValue());
  }

  @UiHandler("setValueSimple")
  void onClickSetValueSimple(ClickEvent event) {
    simpleSelect.setValue("2", true);
  }

  @UiHandler("disableEnableMultiple")
  void onClickDisableEnableMultiple(ClickEvent event) {
    disableEnableMultiple.setText(multiSelect.isEnabled() ? "Enable" : "Disable");
    multiSelect.setEnabled(!multiSelect.isEnabled());
  }

  @UiHandler("getValueMultiple")
  void onClickGetValueMultiple(ClickEvent event) {
    Window.alert("Multiple select value: " + multiSelect.getValue());
  }

  @UiHandler("setValueMultiple")
  void onClickSetValueMultiple(ClickEvent event) {
    multiSelect.setValue(Arrays.asList("2", "Relish"), true);
  }

  private void addEventLog(boolean simple, String eventName, String logSuffix) {
    Paragraph logEntry = new Paragraph();
    logEntry.setHTML("<b>" + eventName + "</b> event fired on <b>" + (simple ? "simple" : "multiple") + "</b> select! " + logSuffix);
    logRow.add(logEntry);
  }

  @UiHandler("clearLogButton")
  void onClickclearLogButton(ClickEvent event) {
    logRow.clear();
  }
}