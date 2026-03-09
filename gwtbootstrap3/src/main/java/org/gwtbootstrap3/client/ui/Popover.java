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

import com.google.gwt.user.client.ui.Widget;
import jsinterop.base.JsPropertyMap;
import org.gwtbootstrap3.client.shared.js.bootstrap;
import org.gwtbootstrap3.client.ui.base.AbstractTooltip;

/**
 * Basic implementation for the Bootstrap Popover
 * <p/>
 * <a href="http://getbootstrap.com/javascript/#popovers">Bootstrap Documentation</a>
 * <p/>
 * <p/>
 * <h3>UiBinder example</h3>
 * <p/>
 *
 * <pre>
 * {@code
 * <b:Popover text="...">
 *    ...
 * </b:Popover>
 * }
 * </pre>
 * <p/>
 *
 * @author Steven Jardine
 */
public class Popover extends AbstractTooltip {

  /**
   * Creates the empty Popover
   */
  public Popover() {
    super("bs.popover");
  }

  /**
   * Creates the popover with given title. Remember to set the content and widget as well.
   *
   * @param title title for the popover
   */
  public Popover(String title) {
    this();
    setTitle(title);
  }

  /**
   * Creates the popover with given title and content. Remember to set the widget as well.
   *
   * @param title title for the popover
   */
  public Popover(String title, String content) {
    this();
    setTitle(title);
    setContent(content);
  }

  /**
   * Creates the popover around this widget
   *
   * @param w widget for the popover
   */
  public Popover(Widget w) {
    this();
    setWidget(w);
  }

  /**
   * Creates the popover around this widget with given title and content.
   *
   * @param w       widget for the popover
   * @param title   title for the popover
   * @param content content for the popover
   */
  public Popover(Widget w, String title, String content) {
    this();
    setWidget(w);
    setTitle(title);
    setContent(content);
  }

  @Override
  public void destroy() {
    if (isInitialized()) {
      asBootstrapPopover().dispose();
    }
  }

  @Override
  public void hide() {
    asBootstrapPopover().hide();
  }

  @Override
  public void show() {
    asBootstrapPopover().show();
  }

  @Override
  public void toggle() {
    asBootstrapPopover().toggle();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void init() {
    getWidget().getElement().setAttribute("data-bs-toggle", "popover");
    populateDataBsConfig();
    new bootstrap.Popover(asWidget().getElement(), options);
    bindJavaScriptEvents();
  }

  /**
   * @param content the content of the popover to set
   */
  public void setContent(String content) {
    options.set("content", content);
    if (isInitialized()) {
      populateDataBsConfig();
      if (showing) {
        updateWhenShowing();
      }
    }
  }

  @Override
  public boolean isInitialized() {
    return bootstrap.Popover.getInstance(this).isPresent();
  }

  @Override
  protected void updateWhenShowing() {
    JsPropertyMap<String> map = JsPropertyMap.of();
    if (options.has("title")) {
      map.set(".popover-header", options.getAsAny("title").asString());
    }
    if (options.has("content")) {
      map.set(".popover-body", options.getAsAny("content").asString());
    }
    asBootstrapPopover().setContent(map);
  }

  public bootstrap.Popover asBootstrapPopover() {
    return bootstrap.Popover.getOrCreateInstance(this);
  }
}
