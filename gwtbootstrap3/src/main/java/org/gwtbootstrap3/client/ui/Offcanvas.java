package org.gwtbootstrap3.client.ui;

/*
 * #%L
 * GwtBootstrap3
 * %%
 * Copyright (C) 2013 - 2015 GwtBootstrap3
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

import com.google.gwt.user.client.ui.RootPanel;
import com.google.gwt.user.client.ui.Widget;
import com.google.web.bindery.event.shared.HandlerRegistration;
import elemental2.dom.Event;
import org.gwtbootstrap3.client.shared.event.OffcanvasHiddenEvent;
import org.gwtbootstrap3.client.shared.event.OffcanvasHiddenHandler;
import org.gwtbootstrap3.client.shared.event.OffcanvasHideEvent;
import org.gwtbootstrap3.client.shared.event.OffcanvasHideHandler;
import org.gwtbootstrap3.client.shared.event.OffcanvasHidePreventedEvent;
import org.gwtbootstrap3.client.shared.event.OffcanvasHidePreventedHandler;
import org.gwtbootstrap3.client.shared.event.OffcanvasShowEvent;
import org.gwtbootstrap3.client.shared.event.OffcanvasShowHandler;
import org.gwtbootstrap3.client.shared.event.OffcanvasShownEvent;
import org.gwtbootstrap3.client.shared.event.OffcanvasShownHandler;
import org.gwtbootstrap3.client.shared.js.bootstrap;
import org.gwtbootstrap3.client.ui.base.helper.StyleHelper;
import org.gwtbootstrap3.client.ui.constants.Attributes;
import org.gwtbootstrap3.client.ui.constants.ModalBackdrop;
import org.gwtbootstrap3.client.ui.constants.OffcanvasPlacement;
import org.gwtbootstrap3.client.ui.constants.Styles;
import org.gwtbootstrap3.client.ui.html.Div;

/**
 * A sidebar that slides in from an edge of the viewport.
 * <p/>
 * <h3>UiBinder example</h3>
 * <p/>
 * <pre>
 * {@code
 *     <b:Offcanvas placement="START" title="Important information" b:id="offcanvas1">
 *         <b:OffcanvasBody>
 *             <g:HTML>Lorem ipsum...</g:HTML>
 *         </b:OffcanvasBody>
 *     </b:Offcanvas>
 *     <b:Button target="#offcanvas1" toggle="OFFCANVAS">Show offcanvas</b:Button>
 * }
 * </pre>
 * <p/>
 * It's also possible to specify a custom offcanvas header:
 * <p/>
 * <pre>
 * {@code
 *     <b:Offcanvas placement="START">
 *         <b:OffcanvasHeader>
 *             <g:HTML>
 *                 <h5>Custom header</h5>
 *             </g:HTML>
 *         </b:OffcanvasHeader>
 *         ...
 *     </b:Offcanvas>
 * }
 * </pre>
 *
 * @see OffcanvasHeader
 * @see OffcanvasBody
 * @see OffcanvasShowEvent
 * @see OffcanvasShownEvent
 * @see OffcanvasHideEvent
 * @see OffcanvasHiddenEvent
 * @see OffcanvasHidePreventedEvent
 */
public class Offcanvas extends Div implements IsClosable {

  private OffcanvasHeader header = new OffcanvasHeader();

  private HandlerRegistration removeOnHideHandlerReg;

  public Offcanvas() {
    setStyleName(Styles.OFFCANVAS);
    getElement().setAttribute(Attributes.TABINDEX, "-1");
    add(header);
  }

  public void setPlacement(OffcanvasPlacement placement) {
    StyleHelper.addUniqueEnumStyleName(this, OffcanvasPlacement.class, placement);
  }

  public OffcanvasPlacement getPlacement() {
    return OffcanvasPlacement.fromStyleName(getStyleName());
  }

  @Override
  protected void onLoad() {
    super.onLoad();
    asHTMLElement().addEventListener("show.bs.offcanvas", this::onShow);
    asHTMLElement().addEventListener("shown.bs.offcanvas", this::onShown);
    asHTMLElement().addEventListener("hide.bs.offcanvas", this::onHide);
    asHTMLElement().addEventListener("hidden.bs.offcanvas", this::onHidden);
    asHTMLElement().addEventListener("hidePrevented.bs.offcanvas", this::onHidePrevented);
  }

  @Override
  protected void onUnload() {
    super.onUnload();
    asHTMLElement().removeEventListener("show.bs.offcanvas", this::onShow);
    asHTMLElement().removeEventListener("shown.bs.offcanvas", this::onShown);
    asHTMLElement().removeEventListener("hide.bs.offcanvas", this::onHide);
    asHTMLElement().removeEventListener("hidden.bs.offcanvas", this::onHidden);
    asHTMLElement().removeEventListener("hidePrevented.bs.offcanvas", this::onHidePrevented);
  }

  @Override
  public void add(Widget w) {
    // User can supply own OffcanvasHeader
    if (w instanceof OffcanvasHeader) {
      header.removeFromParent();
      header = (OffcanvasHeader) w;
    }

    super.add(w);
  }

  public void setTitle(String title) {
    header.setTitle(title);
  }

  @Override
  public void setClosable(boolean closable) {
    header.setClosable(closable);
  }

  @Override
  public boolean isClosable() {
    return header.isClosable();
  }

  /**
   * If set to true, will remove the offcanvas from the DOM completely and unbind any events to
   * the offcanvas.
   *
   * @param removeOnHide - true to remove the offcanvas and unbind events on hide, false to
   *                      keep it in the DOM
   */
  public void setRemoveOnHide(boolean removeOnHide) {
    if (removeOnHideHandlerReg != null) {
      removeOnHideHandlerReg.removeHandler();
      removeOnHideHandlerReg = null;
    }
    if (removeOnHide) {
      removeOnHideHandlerReg = addHiddenHandler(evt -> {
        // Do logical detach
        removeFromParent();
      });
    }
  }

  /**
   * Sets the backdrop behavior of the offcanvas. Uses the same {@code data-bs-backdrop}
   * attribute and values ({@code true}/{@code false}/{@code static}) as {@link Modal}.
   *
   * @param backdrop backdrop behavior of the offcanvas
   * @see ModalBackdrop
   */
  public void setDataBackdrop(ModalBackdrop backdrop) {
    if (backdrop != null) {
      getElement().setAttribute(Attributes.DATA_BACKDROP, backdrop.getBackdrop());
    } else {
      getElement().removeAttribute(Attributes.DATA_BACKDROP);
    }
  }

  /**
   * Closes the offcanvas when the escape key is pressed. Defaults to {@code true} in
   * Bootstrap.
   *
   * @param keyboard whether the escape key closes the offcanvas
   */
  public void setDataKeyboard(boolean keyboard) {
    getElement().setAttribute(Attributes.DATA_KEYBOARD, Boolean.toString(keyboard));
  }

  /**
   * Allows body scrolling while the offcanvas is open. Defaults to {@code false} in Bootstrap.
   *
   * @param scroll whether the page body may scroll while the offcanvas is shown
   */
  public void setDataScroll(boolean scroll) {
    getElement().setAttribute(Attributes.DATA_SCROLL, Boolean.toString(scroll));
  }

  public void toggle() {
    asBootstrapOffcanvas().toggle();
  }

  public void show() {
    checkIsAttached();
    asBootstrapOffcanvas().show();
  }

  public bootstrap.Offcanvas asBootstrapOffcanvas() {
    return bootstrap.Offcanvas.getOrCreateInstance(this);
  }

  public void hide() {
    asBootstrapOffcanvas().hide();
  }

  public HandlerRegistration addShowHandler(OffcanvasShowHandler offcanvasShowHandler) {
    return addHandler(offcanvasShowHandler, OffcanvasShowEvent.getType());
  }

  public HandlerRegistration addShownHandler(OffcanvasShownHandler offcanvasShownHandler) {
    return addHandler(offcanvasShownHandler, OffcanvasShownEvent.getType());
  }

  public HandlerRegistration addHideHandler(OffcanvasHideHandler offcanvasHideHandler) {
    return addHandler(offcanvasHideHandler, OffcanvasHideEvent.getType());
  }

  public HandlerRegistration addHiddenHandler(OffcanvasHiddenHandler offcanvasHiddenHandler) {
    return addHandler(offcanvasHiddenHandler, OffcanvasHiddenEvent.getType());
  }

  public HandlerRegistration addHidePreventedHandler(OffcanvasHidePreventedHandler offcanvasHidePreventedHandler) {
    return addHandler(offcanvasHidePreventedHandler, OffcanvasHidePreventedEvent.getType());
  }

  /**
   * Can be override by subclasses to handle Offcanvas's "show" event however it's recommended
   * to add an event handler to the offcanvas.
   *
   * @param evt Event
   * @see OffcanvasShowEvent
   */
  protected void onShow(Event evt) {
    fireEvent(new OffcanvasShowEvent(this, evt));
  }

  /**
   * Can be override by subclasses to handle Offcanvas's "shown" event however it's recommended
   * to add an event handler to the offcanvas.
   *
   * @param evt Event
   * @see OffcanvasShownEvent
   */
  protected void onShown(Event evt) {
    fireEvent(new OffcanvasShownEvent(this, evt));
  }

  /**
   * Can be override by subclasses to handle Offcanvas's "hide" event however it's recommended
   * to add an event handler to the offcanvas.
   *
   * @param evt Event
   * @see OffcanvasHideEvent
   */
  protected void onHide(Event evt) {
    fireEvent(new OffcanvasHideEvent(this, evt));
  }

  /**
   * Can be override by subclasses to handle Offcanvas's "hidden" event however it's
   * recommended to add an event handler to the offcanvas.
   *
   * @param evt Event
   * @see OffcanvasHiddenEvent
   */
  protected void onHidden(Event evt) {
    fireEvent(new OffcanvasHiddenEvent(this, evt));
  }

  /**
   * Can be override by subclasses to handle Offcanvas's "hidePrevented" event however it's
   * recommended to add an event handler to the offcanvas.
   *
   * @param evt Event
   * @see OffcanvasHidePreventedEvent
   */
  protected void onHidePrevented(Event evt) {
    fireEvent(new OffcanvasHidePreventedEvent(this, evt));
  }

  private void checkIsAttached() {
    if (!isAttached()) {
      RootPanel.get().add(this);
    }
  }

  public OffcanvasHeader getHeader() {
    return header;
  }
}
