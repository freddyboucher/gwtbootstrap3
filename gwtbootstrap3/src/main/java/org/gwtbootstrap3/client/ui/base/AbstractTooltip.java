package org.gwtbootstrap3.client.ui.base;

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
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 * #L%
 */

import com.google.gwt.safehtml.shared.SafeHtml;
import com.google.gwt.safehtml.shared.annotations.IsSafeHtml;
import com.google.gwt.user.client.ui.HasOneWidget;
import com.google.gwt.user.client.ui.HasWidgets;
import com.google.gwt.user.client.ui.IsWidget;
import com.google.gwt.user.client.ui.Widget;
import com.google.web.bindery.event.shared.HandlerRegistration;
import elemental2.core.Global;
import elemental2.dom.Event;
import elemental2.dom.HTMLElement;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;
import jsinterop.base.Js;
import jsinterop.base.JsPropertyMap;
import org.gwtbootstrap3.client.shared.event.HiddenEvent;
import org.gwtbootstrap3.client.shared.event.HiddenHandler;
import org.gwtbootstrap3.client.shared.event.HideEvent;
import org.gwtbootstrap3.client.shared.event.HideHandler;
import org.gwtbootstrap3.client.shared.event.InsertedEvent;
import org.gwtbootstrap3.client.shared.event.ShowEvent;
import org.gwtbootstrap3.client.shared.event.ShowHandler;
import org.gwtbootstrap3.client.shared.event.ShownEvent;
import org.gwtbootstrap3.client.shared.event.ShownHandler;
import org.gwtbootstrap3.client.ui.constants.Placement;
import org.gwtbootstrap3.client.ui.constants.Trigger;

/**
 * Common implementation for the Bootstrap tooltip and popover.
 *
 * @author Joshua Godi
 * @author Pontus Enmark
 * @author Steven Jardine
 */
public abstract class AbstractTooltip implements IsWidget, HasWidgets, HasOneWidget, HasId {

  protected final JsPropertyMap options = JsPropertyMap.of();
  protected Widget widget;
  private String id;
  private final String dataTarget;
  protected boolean showing;

  /**
   * Creates the empty Tooltip
   */
  public AbstractTooltip(String dataTarget) {
    this.dataTarget = dataTarget;
  }

  /**
   * Creates the tooltip with given title. Remember to set the widget as well
   *
   * @param title title for the tooltip
   */
  public AbstractTooltip(String dataTarget, String title) {
    this(dataTarget);
    setTitle(title);
  }

  /**
   * Creates the tooltip around this widget
   *
   * @param w widget for the tooltip
   */
  public AbstractTooltip(String dataTarget, Widget w) {
    this(dataTarget);
    setWidget(w);
  }

  /**
   * Creates the tooltip around this widget with given title
   *
   * @param w     widget for the tooltip
   * @param title title for the tooltip
   */
  public AbstractTooltip(String dataTarget, Widget w, String title) {
    this(dataTarget);
    setWidget(w);
    setTitle(title);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void add(Widget child) {
    if (getWidget() != null) {
      throw new IllegalStateException("Can only contain one child widget");
    }
    setWidget(child);
  }

  /**
   * Adds a hidden handler to the Tooltip that will be fired when the Tooltip's hidden event is fired
   *
   * @param hiddenHandler HiddenHandler to handle the hidden event
   * @return HandlerRegistration of the handler
   */
  public HandlerRegistration addHiddenHandler(HiddenHandler hiddenHandler) {
    return widget.addHandler(hiddenHandler, HiddenEvent.getType());
  }

  /**
   * Adds a hide handler to the Tooltip that will be fired when the Tooltip's hide event is fired
   *
   * @param hideHandler HideHandler to handle the hide event
   * @return HandlerRegistration of the handler
   */
  public HandlerRegistration addHideHandler(HideHandler hideHandler) {
    return widget.addHandler(hideHandler, HideEvent.getType());
  }

  /**
   * Adds a show handler to the Tooltip that will be fired when the Tooltip's show event is fired
   *
   * @param showHandler ShowHandler to handle the show event
   * @return HandlerRegistration of the handler
   */
  public HandlerRegistration addShowHandler(ShowHandler showHandler) {
    return widget.addHandler(showHandler, ShowEvent.getType());
  }

  /**
   * Adds a shown handler to the Tooltip that will be fired when the Tooltip's shown event is fired
   *
   * @param shownHandler ShownHandler to handle the shown event
   * @return HandlerRegistration of the handler
   */
  public HandlerRegistration addShownHandler(ShownHandler shownHandler) {
    return widget.addHandler(shownHandler, ShownEvent.getType());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public Widget asWidget() {
    return widget;
  }

  protected void bindJavaScriptEvents() {
    asHTMLElement().addEventListener("show." + dataTarget, this::onShow);
    asHTMLElement().addEventListener("shown." + dataTarget, this::onShown);
    asHTMLElement().addEventListener("hide." + dataTarget, this::onHide);
    asHTMLElement().addEventListener("hidden." + dataTarget, this::onHidden);
    asHTMLElement().addEventListener("inserted." + dataTarget, this::onInserted);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void clear() {
    widget = null;
  }

  /**
   * Force the Tooltip to be destroyed
   */
  public abstract void destroy();

  /**
   * {@inheritDoc}
   */
  @Override
  public String getId() {
    return widget == null ? id : widget.getElement().getId();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public Widget getWidget() {
    return widget;
  }

  /**
   * Force hide the Tooltip
   */
  public abstract void hide();

  /**
   * Initializes the tooltip for use.
   */
  public abstract void init();

  public abstract boolean isInitialized();

  /**
   * {@inheritDoc}
   */
  @Override
  public Iterator<Widget> iterator() {
    // Simple iterator for the widget
    return new Iterator<Widget>() {

      boolean hasElement = widget != null;

      Widget returned;

      /** {@inheritDoc} */
      @Override
      public boolean hasNext() {
        return hasElement;
      }

      /** {@inheritDoc} */
      @Override
      public Widget next() {
        if (!hasElement || widget == null) {
          throw new NoSuchElementException();
        }
        hasElement = false;
        return returned = widget;
      }

      /** {@inheritDoc} */
      @Override
      public void remove() {
        if (returned != null) {
          AbstractTooltip.this.remove(returned);
        }
      }
    };
  }

  /**
   * Can be override by subclasses to handle Tooltip's "hidden" event however
   * it's recommended to add an event handler to the tooltip.
   *
   * @param evt Event
   * @see HiddenEvent
   */
  protected void onHidden(Event evt) {
    showing = false;
    widget.fireEvent(new HiddenEvent(evt));
  }

  /**
   * Can be override by subclasses to handle Tooltip's "hide" event however
   * it's recommended to add an event handler to the tooltip.
   *
   * @param evt Event
   * @see HideEvent
   */
  protected void onHide(Event evt) {
    widget.fireEvent(new HideEvent(evt));
  }

  /**
   * Can be override by subclasses to handle Tooltip's "inserted" event however
   * it's recommended to add an event handler to the tooltip.
   *
   * @param evt Event
   * @see InsertedEvent
   */
  protected void onInserted(Event evt) {
    widget.fireEvent(new InsertedEvent(evt));
  }

  /**
   * Can be override by subclasses to handle Tooltip's "show" event however
   * it's recommended to add an event handler to the tooltip.
   *
   * @param evt Event
   * @see ShowEvent
   */
  protected void onShow(Event evt) {
    widget.fireEvent(new ShowEvent(evt));
  }

  /**
   * Can be override by subclasses to handle Tooltip's "shown" event however
   * it's recommended to add an event handler to the tooltip.
   *
   * @param evt Event
   * @see ShownEvent
   */
  protected void onShown(Event evt) {
    showing = true;
    widget.fireEvent(new ShownEvent(evt));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean remove(Widget w) {
    // Validate.
    if (widget != w) {
      return false;
    }
    // Logical detach.
    clear();
    return true;
  }

  public void setContainer(String container) {
    options.set("container", container);
    if (isInitialized()) {
      populateDataBsConfig();
    }
  }

  public void setSanitize(boolean sanitize) {
    options.set("sanitize", sanitize);
    if (isInitialized()) {
      throw new UnsupportedOperationException();
    }
  }

  public void setDelay(int delay) {
    options.set("delay", JsPropertyMap.of("show", delay, "hide", delay));
    if (isInitialized()) {
      populateDataBsConfig();
    }
  }

  public void setCustomClass(String customClass) {
    options.set("customClass", customClass);
    if (isInitialized()) {
      populateDataBsConfig();
    }
  }

  /**
   * Sets the tooltip's display string in HTML format
   *
   * @param text String display string in HTML format
   */
  public void setHtml(SafeHtml html) {
    setTitle(html == null ? "" : html.asString());
  }

  public void setHtml(@IsSafeHtml String html) {
    setIsHtml(true);
    if (html == null) {
      setTitle("");
    } else {
      setTitle(html);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setId(String id) {
    this.id = id;
    if (widget != null) {
      widget.getElement().setId(id);
    }
  }

  public void setAnimation(boolean animation) {
    options.set("animation", animation);
    if (isInitialized()) {
      populateDataBsConfig();
    }
  }

  public void setIsHtml(boolean isHTML) {
    options.set("html", isHTML);
    if (isInitialized()) {
      populateDataBsConfig();
    }
  }

  public void setPlacement(Placement placement) {
    if (placement == null) {
      options.delete("placement");
    } else {
      options.set("placement", placement.getCssName());
    }
    if (isInitialized()) {
      populateDataBsConfig();
    }
  }

  /**
   * Set the tooltip's selector
   *
   * @param selector the tooltip's selector
   */
  public void setSelector(String selector) {
    options.set("selector", selector);
    if (isInitialized()) {
      populateDataBsConfig();
    }
  }

  /**
   * Convenience method. Sets the tooltop's display string.
   *
   * @param text String display string.
   * @deprecated use {@link #setTitle(String)}.
   */
  public void setText(String text) {
    setTitle(text);
  }

  /**
   * Sets the tooltip's display string
   *
   * @param title String display string
   */
  public void setTitle(String title) {
    options.set("title", title);
    if (isInitialized()) {
      populateDataBsConfig();
      if (showing) {
        updateWhenShowing();
      }
    }
  }

  protected void populateDataBsConfig() {
    getWidget().getElement().setAttribute("data-bs-config", Global.JSON.stringify(options));
  }

  public void setTrigger(String trigger) {
    if (trigger == null || trigger.isEmpty()) {
      options.delete("trigger");
    } else {
      options.set("trigger", trigger.toLowerCase());
    }
    if (isInitialized()) {
      populateDataBsConfig();
    }
  }

  public void setTrigger(Trigger... triggers) {
    setTrigger(triggers != null ? Arrays.stream(triggers).map(Trigger::getCssName).collect(Collectors.joining(" ")) : null);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setWidget(IsWidget w) {
    setWidget(w.asWidget());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setWidget(Widget w) {
    // Validate
    if (w == widget) {
      return;
    }

    // Detach new child
    if (w != null) {
      w.removeFromParent();
    }

    // Remove old child
    if (widget != null) {
      remove(widget);
    }

    // Logical attach, but don't physical attach; done by the Bootstrap tooltip/popover plugin.
    widget = w;
    if (widget == null) {
      return;
    }

    // When we attach it, configure the tooltip
    widget.addAttachHandler(event -> init());
  }

  /**
   * Force show the Tooltip
   */
  public abstract void show();

  /**
   * Toggle the Tooltip to either show/hide
   */
  public abstract void toggle();

  /**
   * {@inheritDoc}
   */
  @Override
  public String toString() {
    return asWidget().toString();
  }

  /**
   * Update the title. This should only be called when the title is already showing. It causes a small flicker but
   * updates the title immediately.
   */
  protected abstract void updateWhenShowing();

  public HTMLElement asHTMLElement() {
    return Js.cast(getWidget().asWidget().getElement());
  }
}
