package org.gwtbootstrap3.client.ui.form.error;

/*
 * #%L
 * GwtBootstrap3
 * %%
 * Copyright (C) 2015 GwtBootstrap3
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

import com.google.gwt.editor.client.EditorError;
import com.google.gwt.safehtml.shared.SafeHtmlBuilder;
import com.google.gwt.user.client.ui.HasWidgets;
import com.google.gwt.user.client.ui.Widget;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import org.gwtbootstrap3.client.ui.Feedback;
import org.gwtbootstrap3.client.ui.base.HasValidation;
import org.gwtbootstrap3.client.ui.constants.FeedbackValidation;
import org.gwtbootstrap3.client.ui.constants.Validation;

/**
 * This is the default {@link ErrorHandler} implementation. If there is a {@link Feedback} that is a sibling of
 * the {@link HasValidation} then error messages will be displayed in the {@link Feedback}.
 * <p>
 * Example:
 *
 * <pre>{@code
 * <b:html.Div>
 *      <b:FormLabel for="username">User</b:FormLabel>
 *      <b:TextBox b:id="username" ui:field="username" />
 *      <b:Feedback/>
 * </b:html.Div>
 * }</pre>
 *
 * @author Steven Jardine
 */
public class DefaultErrorHandler implements ErrorHandler {

  private boolean initialized;
  private final Widget inputWidget;
  private Feedback feedback;
  private HasValidation hasValidation;

  /**
   * Default error handler.
   *
   * @param parent the parent of this error handler.
   */
  public DefaultErrorHandler(Widget widget) {
    assert widget != null;
    inputWidget = widget;
    inputWidget.addAttachHandler(event -> init());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void cleanup() {
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void clearErrors() {
    if (hasValidation == null) {
      return;
    }
    hasValidation.setValidation(Validation.NONE);
    if (feedback != null) {
      feedback.setText(null);
    }
  }

  /**
   * Initialize the instance. Only 1 time on initialization.
   */
  private void init() {
    if (initialized) {
      return;
    }
    Widget parent = inputWidget.getParent();
    if (parent instanceof HasWidgets) {
      List<Widget> widgets = StreamSupport.stream(((HasWidgets) parent).spliterator(), false).collect(Collectors.toList());
      feedback = widgets.stream().skip(widgets.indexOf(inputWidget)).filter(w -> w instanceof Feedback).findFirst().map(w -> (Feedback) w)
          .orElse(null);
      if (inputWidget instanceof HasValidation) {
        hasValidation = (HasValidation) inputWidget;
      }
    }
    if (inputWidget.isAttached() || hasValidation != null) {
      initialized = true;
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void showErrors(List<EditorError> errors) {
    init();
    if (hasValidation != null) {
      hasValidation.setValidation(errors.isEmpty() ? Validation.NONE : Validation.INVALID);
    }
    if (feedback != null) {
      feedback.setValidation(FeedbackValidation.INVALID);
      SafeHtmlBuilder sb = new SafeHtmlBuilder();
      for (int i = 0; i < errors.size(); i++) {
        sb.appendEscaped(errors.get(i).getMessage());
        if (i < errors.size() - 1) {
          sb.appendHtmlConstant("<br>");
        }
      }
      feedback.setHTML(sb.toSafeHtml().asString());
    }
  }
}
