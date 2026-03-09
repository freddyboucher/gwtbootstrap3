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

import com.google.gwt.user.client.ui.Widget;
import com.google.web.bindery.event.shared.HandlerRegistration;
import elemental2.core.Global;
import elemental2.dom.Event;
import jsinterop.base.JsPropertyMap;
import org.gwtbootstrap3.client.shared.event.ToastHiddenEvent;
import org.gwtbootstrap3.client.shared.event.ToastHiddenHandler;
import org.gwtbootstrap3.client.shared.event.ToastHideEvent;
import org.gwtbootstrap3.client.shared.event.ToastHideHandler;
import org.gwtbootstrap3.client.shared.event.ToastShowEvent;
import org.gwtbootstrap3.client.shared.event.ToastShowHandler;
import org.gwtbootstrap3.client.shared.event.ToastShownEvent;
import org.gwtbootstrap3.client.shared.event.ToastShownHandler;
import org.gwtbootstrap3.client.shared.js.bootstrap;
import org.gwtbootstrap3.client.ui.base.button.CloseButton;
import org.gwtbootstrap3.client.ui.constants.ButtonDismiss;
import org.gwtbootstrap3.client.ui.constants.Styles;
import org.gwtbootstrap3.client.ui.html.Div;
import org.gwtbootstrap3.client.ui.html.Text;

public class Toast extends Div implements IsClosable {

  protected final JsPropertyMap options = JsPropertyMap.of();
  protected ToastHeader header = new ToastHeader();
  protected ToastBody body = new ToastBody();
  protected final CloseButton closeButton = new CloseButton();

  public Toast() {
    setStyleName(Styles.TOAST);
    getElement().setAttribute("role", "alert");
    closeButton.setDataDismiss(ButtonDismiss.TOAST);
    add(body);
    setClosable(true);
  }

  public Toast(String title) {
    this();
    setTitle(title);
  }

  public Toast(String title, String text) {
    this(title);
    add(new Text(text));
  }

  @Override
  public void setTitle(String title) {
    header.setText(title);
    if (title != null && header.getParent() == null) {
      insert(header, 0);
    } else {
      header.removeFromParent();
    }
    setClosable(isClosable());
  }

  @Override
  protected void onLoad() {
    super.onLoad();
    asHTMLElement().addEventListener("show.bs.toast", this::onShow);
    asHTMLElement().addEventListener("shown.bs.toast", this::onShown);
    asHTMLElement().addEventListener("hide.bs.toast", this::onHide);
    asHTMLElement().addEventListener("hidden.bs.toast", this::onHidden);
  }

  @Override
  protected void onUnload() {
    super.onUnload();
    asHTMLElement().removeEventListener("show.bs.toast", this::onShow);
    asHTMLElement().removeEventListener("shown.bs.toast", this::onShown);
    asHTMLElement().removeEventListener("hide.bs.toast", this::onHide);
    asHTMLElement().removeEventListener("hidden.bs.toast", this::onHidden);
  }

  @Override
  public void add(Widget w) {
    // User can supply own ToastHeader
    if (w instanceof ToastHeader) {
      header.removeFromParent();
      header = (ToastHeader) w;
      insert(w, 0);
    } else if (w instanceof ToastBody) {
      body.removeFromParent();
      body = (ToastBody) w;
      super.add(w);
    } else {
      body.add(w);
    }
    setClosable(isClosable());
  }

  public void setShow(boolean show) {
    setStyleName(Styles.SHOW, show);
  }

  @Override
  public void setClosable(boolean closable) {
    if (closable) {
      if (header.getParent() != null) {
        header.add(closeButton);
      } else {
        body.add(closeButton);
      }
    } else {
      closeButton.removeFromParent();
    }
  }

  @Override
  public boolean isClosable() {
    return closeButton.getParent() != null;
  }

  public void show() {
    asBootstrapToast().show();
  }

  public bootstrap.Toast asBootstrapToast() {
    return bootstrap.Toast.getOrCreateInstance(this);
  }

  public void hide() {
    asBootstrapToast().hide();
  }

  public HandlerRegistration addShowHandler(ToastShowHandler toastShowHandler) {
    return addHandler(toastShowHandler, ToastShowEvent.getType());
  }

  public HandlerRegistration addShownHandler(ToastShownHandler toastShownHandler) {
    return addHandler(toastShownHandler, ToastShownEvent.getType());
  }

  public HandlerRegistration addHideHandler(ToastHideHandler toastHideHandler) {
    return addHandler(toastHideHandler, ToastHideEvent.getType());
  }

  public HandlerRegistration addHiddenHandler(ToastHiddenHandler toastHiddenHandler) {
    return addHandler(toastHiddenHandler, ToastHiddenEvent.getType());
  }

  /**
   * Can be override by subclasses to handle Toast's "show" event however it's
   * recommended to add an event handler to the toast.
   *
   * @param evt Event
   * @see ToastShowEvent
   */
  protected void onShow(Event evt) {
    fireEvent(new ToastShowEvent(this, evt));
  }

  /**
   * Can be override by subclasses to handle Toast's "shown" event however
   * it's recommended to add an event handler to the toast.
   *
   * @param evt Event
   * @see ToastShownEvent
   */
  protected void onShown(Event evt) {
    fireEvent(new ToastShownEvent(this, evt));
  }

  /**
   * Can be override by subclasses to handle Toast's "hide" event however it's
   * recommended to add an event handler to the toast.
   *
   * @param evt Event
   * @see ToastHideEvent
   */
  protected void onHide(Event evt) {
    fireEvent(new ToastHideEvent(this, evt));
  }

  /**
   * Can be override by subclasses to handle Toast's "hidden" event however
   * it's recommended to add an event handler to the toast.
   *
   * @param evt Event
   * @see ToastHiddenEvent
   */
  protected void onHidden(Event evt) {
    fireEvent(new ToastHiddenEvent(this, evt));
  }

  public ToastHeader getHeader() {
    return header;
  }

  public ToastBody getBody() {
    return body;
  }

  public void setAnimation(boolean animation) {
    options.set("animation", animation);
    populateDataBsConfig();
  }

  public void setAutohide(boolean autohide) {
    options.set("autohide", autohide);
    populateDataBsConfig();
  }

  public void setDelay(int delay) {
    options.set("delay", delay);
    populateDataBsConfig();
  }

  protected void populateDataBsConfig() {
    getElement().setAttribute("data-bs-config", Global.JSON.stringify(options));
  }
}
