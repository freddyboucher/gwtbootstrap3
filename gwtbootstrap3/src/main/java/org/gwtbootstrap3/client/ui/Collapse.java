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

import com.google.gwt.event.shared.HandlerRegistration;
import elemental2.dom.Event;
import org.gwtbootstrap3.client.shared.event.HiddenEvent;
import org.gwtbootstrap3.client.shared.event.HiddenHandler;
import org.gwtbootstrap3.client.shared.event.HideEvent;
import org.gwtbootstrap3.client.shared.event.HideHandler;
import org.gwtbootstrap3.client.shared.event.ShowEvent;
import org.gwtbootstrap3.client.shared.event.ShowHandler;
import org.gwtbootstrap3.client.shared.event.ShownEvent;
import org.gwtbootstrap3.client.shared.event.ShownHandler;
import org.gwtbootstrap3.client.shared.js.bootstrap;
import org.gwtbootstrap3.client.ui.base.helper.StyleHelper;
import org.gwtbootstrap3.client.ui.constants.Styles;
import org.gwtbootstrap3.client.ui.html.Div;

/**
 * @author Grant Slender
 */
public class Collapse extends Div {

  public Collapse() {
    // Set the default styles
    setStyleName(Styles.COLLAPSE);
  }

  @Override
  protected void onLoad() {
    super.onLoad();

    // Bind events
    asHTMLElement().addEventListener("show.bs.collapse", this::onShow);
    asHTMLElement().addEventListener("shown.bs.collapse", this::onShown);
    asHTMLElement().addEventListener("hide.bs.collapse", this::onHide);
    asHTMLElement().addEventListener("hidden.bs.collapse", this::onHidden);
  }

  @Override
  protected void onUnload() {
    super.onUnload();

    // Unbind the events
    asHTMLElement().removeEventListener("show.bs.collapse", this::onShow);
    asHTMLElement().removeEventListener("shown.bs.collapse", this::onShown);
    asHTMLElement().removeEventListener("hide.bs.collapse", this::onHide);
    asHTMLElement().removeEventListener("hidden.bs.collapse", this::onHidden);
  }

  /**
   * Causes the collapse to show or hide without animation and events
   *
   * @param show show or hide the collapse
   */
  public void setShow(boolean show) {
    setStyleName(Styles.SHOW, show);
  }

  /**
   * Causes the collapse to show or hide
   */
  public void toggle() {
    asBootstrapCollapse().toggle();
  }

  /**
   * Causes the collapse to show
   */
  public void show() {
    // getOrCreateInstance() defaults to {toggle: true}, so when no JS instance exists yet it toggles the
    // current DOM state on construction; skip the call if already shown to avoid it flipping to hidden instead
    if (!isShown()) {
      asBootstrapCollapse().show();
    }
  }

  /**
   * Causes the collapse to hide
   */
  public void hide() {
    // getOrCreateInstance() defaults to {toggle: true}, so when no JS instance exists yet it toggles the
    // current DOM state on construction; skip the call if already hidden to avoid it flipping to shown instead
    if (isShown()) {
      asBootstrapCollapse().hide();
    }
  }

  public boolean isShown() {
    return StyleHelper.containsStyle(getStyleName(), Styles.SHOW);
  }

  public boolean isHidden() {
    return !isShown();
  }

  public boolean isCollapsing() {
    return StyleHelper.containsStyle(getStyleName(), Styles.COLLAPSING);
  }

  public HandlerRegistration addShowHandler(ShowHandler showHandler) {
    return addHandler(showHandler, ShowEvent.getType());
  }

  public HandlerRegistration addShownHandler(ShownHandler shownHandler) {
    return addHandler(shownHandler, ShownEvent.getType());
  }

  public HandlerRegistration addHideHandler(HideHandler hideHandler) {
    return addHandler(hideHandler, HideEvent.getType());
  }

  public HandlerRegistration addHiddenHandler(HiddenHandler hiddenHandler) {
    return addHandler(hiddenHandler, HiddenEvent.getType());
  }

  /**
   * Fired when the collapse is starting to show
   */
  private void onShow(Event evt) {
    fireEvent(new ShowEvent(evt));
  }

  /**
   * Fired when the collapse has shown
   */
  private void onShown(Event evt) {
    fireEvent(new ShownEvent(evt));
  }

  /**
   * Fired when the collapse is starting to hide
   */
  private void onHide(Event evt) {
    fireEvent(new HideEvent(evt));
  }

  /**
   * Fired when the collapse has hidden
   */
  private void onHidden(Event evt) {
    fireEvent(new HiddenEvent(evt));
  }

  public bootstrap.Collapse asBootstrapCollapse() {
    return bootstrap.Collapse.getOrCreateInstance(this);
  }
}
