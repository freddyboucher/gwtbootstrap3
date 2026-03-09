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
import com.google.gwt.uibinder.client.UiBinder;
import com.google.gwt.uibinder.client.UiField;
import com.google.gwt.user.client.ui.Widget;
import org.gwtbootstrap3.client.ui.Button;
import org.gwtbootstrap3.client.ui.Feedback;
import org.gwtbootstrap3.client.ui.TextBox;
import org.gwtbootstrap3.client.ui.constants.FeedbackValidation;
import org.gwtbootstrap3.client.ui.constants.Validation;
import org.gwtbootstrap3.client.ui.gwt.Composite;

/**
 * @author Joshua Godi
 */
public class FormsView extends Composite {
  private static final Binder BINDER = GWT.create(Binder.class);
  @UiField
  TextBox textBox;
  @UiField
  Button none;
  @UiField
  Button success;
  @UiField
  Button error;
  @UiField
  Feedback feedback;

  interface Binder extends UiBinder<Widget, FormsView> {
  }

  public FormsView() {
    initWidget(BINDER.createAndBindUi(this));

    none.addClickHandler(event -> textBox.setValidation(Validation.NONE));
    success.addClickHandler(event -> {
      textBox.setValidation(Validation.VALID);
      feedback.setValidation(FeedbackValidation.VALID);
    });
    error.addClickHandler(event -> {
      textBox.setValidation(Validation.INVALID);
      feedback.setValidation(FeedbackValidation.INVALID);
    });
  }
}
