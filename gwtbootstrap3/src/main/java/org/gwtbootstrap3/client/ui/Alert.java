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

import com.google.gwt.user.client.ui.HasText;
import com.google.gwt.user.client.ui.HasWidgets;
import com.google.web.bindery.event.shared.HandlerRegistration;
import elemental2.dom.Event;
import org.gwtbootstrap3.client.shared.event.AlertCloseEvent;
import org.gwtbootstrap3.client.shared.event.AlertCloseHandler;
import org.gwtbootstrap3.client.shared.event.AlertClosedEvent;
import org.gwtbootstrap3.client.shared.event.AlertClosedHandler;
import org.gwtbootstrap3.client.shared.js.bootstrap;
import org.gwtbootstrap3.client.ui.base.HasType;
import org.gwtbootstrap3.client.ui.base.button.CloseButton;
import org.gwtbootstrap3.client.ui.base.helper.StyleHelper;
import org.gwtbootstrap3.client.ui.constants.AlertType;
import org.gwtbootstrap3.client.ui.constants.ButtonDismiss;
import org.gwtbootstrap3.client.ui.constants.Styles;
import org.gwtbootstrap3.client.ui.html.Div;
import org.gwtbootstrap3.client.ui.html.Text;

/**
 * Alert block.
 * <p/>
 * Use {@link #setDismissible(boolean)} to add a close ("x") button.
 *
 * @author Sven Jacobs
 * @author Joshua Godi
 * @see AlertCloseEvent
 * @see AlertClosedEvent
 */
public class Alert extends Div implements HasWidgets, HasText, HasType<AlertType> {
  private final Text text = new Text();
  private final CloseButton closeButton = new CloseButton();
  private final HandlerRegistration closedHandlerReg;

  /**
   * Builds a default alert
   */
  public Alert() {
    this(AlertType.DEFAULT);
  }

  public Alert(AlertType alertType) {
    setStyleName(Styles.ALERT);
    setType(alertType);
    closeButton.setDataDismiss(ButtonDismiss.ALERT);
    closedHandlerReg = addCloseHandler(new AlertCloseHandler() {
      @Override
      public void onClose(AlertCloseEvent evt) {
        // Do logical detach
        removeFromParent();
        closedHandlerReg.removeHandler();
      }
    });
  }

  /**
   * Builds a default alert with the desired text
   *
   * @param text text for the alert
   */
  public Alert(String text) {
    this();
    setText(text);
  }

  public Alert(String text, AlertType alertType) {
    this(alertType);
    setText(text);
  }

  @Override
  protected void onLoad() {
    super.onLoad();

    // Bind the events
    asHTMLElement().addEventListener("close.bs.alert", this::onClose);
    asHTMLElement().addEventListener("closed.bs.alert", this::onClosed);
  }

  @Override
  protected void onUnload() {
    super.onUnload();

    // Unbind the events
    asHTMLElement().removeEventListener("close.bs.alert", this::onClose);
    asHTMLElement().removeEventListener("closed.bs.alert", this::onClosed);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getText() {
    return text.getText();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setText(String text) {
    this.text.setText(text);
    insert(this.text, 0);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setType(AlertType type) {
    StyleHelper.addUniqueEnumStyleName(this, AlertType.class, type);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public AlertType getType() {
    return AlertType.fromStyleName(getStyleName());
  }

  /**
   * Adds a close button to the alert
   *
   * @param dismissible Adds close button when {@code true}
   */
  public void setDismissible(boolean dismissible) {
    if (dismissible) {
      add(closeButton);
      addStyleName(Styles.ALERT_DISMISSIBLE);
    } else {
      closeButton.removeFromParent();
      removeStyleName(Styles.ALERT_DISMISSIBLE);
    }
  }

  /**
   * Returns if the alert can be closed or not
   *
   * @return true = alert can be closed, false = alert cannot be closed
   */
  public boolean isDismissible() {
    return closeButton.getParent() != null;
  }

  /**
   * Sets whether the Alert should fade out before it is removed
   *
   * @param fade The alert will fade on close before it is removed when {@code true}
   */
  public void setFade(boolean fade) {
    setStyleName(Styles.FADE, fade);
    setStyleName(Styles.SHOW, fade);
  }

  /**
   * Returns if the alert will fade out before it is removed
   *
   * @return true = alert will fade out, false = alert won't fade out
   */
  public boolean isFade() {
    return StyleHelper.containsStyle(getStyleName(), Styles.FADE);
  }

  /**
   * Closes alert.
   */
  public void close() {
    asBootstrapAlert().close();
  }

  /**
   * Event fired when the close is initiated on the alert
   *
   * @param evt event
   */
  protected void onClose(Event evt) {
    fireEvent(new AlertCloseEvent(evt));
  }

  /**
   * Event fired when the alert is fully closed (will wait for CSS transitions)
   *
   * @param evt event
   */
  protected void onClosed(Event evt) {
    fireEvent(new AlertClosedEvent(evt));
  }

  /**
   * Add a handler to be used when the close event is fired
   *
   * @param handler handler for event
   * @return handler registration for the handler
   */
  public HandlerRegistration addCloseHandler(AlertCloseHandler handler) {
    return addHandler(handler, AlertCloseEvent.getType());
  }

  /**
   * Add a handler to be used when the closed event is fired
   *
   * @param handler handler for event
   * @return handler registration for the handler
   */
  public HandlerRegistration addClosedHandler(AlertClosedHandler handler) {
    return addHandler(handler, AlertClosedEvent.getType());
  }

  public bootstrap.Alert asBootstrapAlert() {
    return bootstrap.Alert.getOrCreateInstance(this);
  }
}
