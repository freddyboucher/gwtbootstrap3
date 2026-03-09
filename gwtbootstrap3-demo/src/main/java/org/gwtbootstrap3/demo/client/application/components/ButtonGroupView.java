package org.gwtbootstrap3.demo.client.application.components;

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
import com.google.gwt.event.logical.shared.ValueChangeEvent;
import com.google.gwt.uibinder.client.UiBinder;
import com.google.gwt.uibinder.client.UiField;
import com.google.gwt.user.client.ui.FlowPanel;
import com.google.gwt.user.client.ui.Widget;
import org.gwtbootstrap3.client.ui.SimpleRadioButton;
import org.gwtbootstrap3.client.ui.constants.Margin;
import org.gwtbootstrap3.client.ui.gwt.Composite;
import org.gwtbootstrap3.client.ui.html.Paragraph;

/**
 * @author Joshua Godi
 */
public class ButtonGroupView extends Composite {
  private static final Binder BINDER = GWT.create(Binder.class);

  interface Binder extends UiBinder<Widget, ButtonGroupView> {
  }

  @UiField
  SimpleRadioButton radio1;
  @UiField
  SimpleRadioButton radio2;
  @UiField
  SimpleRadioButton radio3;
  @UiField
  SimpleRadioButton radio4;
  @UiField
  FlowPanel log;

  public ButtonGroupView() {
    initWidget(BINDER.createAndBindUi(this));

    radio1.addValueChangeHandler(event -> log("radio1", event));
    radio2.addValueChangeHandler(event -> log("radio2", event));
    radio3.addValueChangeHandler(event -> log("radio3", event));
    radio4.addValueChangeHandler(event -> log("radio4", event));
  }

  private void log(String radio, ValueChangeEvent<Boolean> event) {
    Paragraph paragraph = new Paragraph("Value of " + radio + " changed to: " + event.getValue());
    paragraph.setMargin(Margin.M_0);
    log.add(paragraph);
    paragraph.getElement().scrollIntoView();
  }
}