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
 * Basic implementation for the Bootstrap tooltip
 * <p/>
 * <a href="http://getbootstrap.com/javascript/#tooltips">Bootstrap Documentation</a>
 * <p/>
 * <p/>
 * <h3>UiBinder example</h3>
 * <p/>
 *
 * <pre>
 * {@code
 * <b:Tooltip text="...">
 *    ...
 * </b:Tooltip>
 * }
 * </pre>
 * <p/>
 *
 * @author Steven Jardine
 */
public class Tooltip extends AbstractTooltip {

  /**
   * Creates the empty Popover
   */
  public Tooltip() {
    super("bs.tooltip");
  }

  /**
   * Creates the tooltip with given title. Remember to set the content and widget as well.
   *
   * @param title title for the tooltip
   */
  public Tooltip(String title) {
    this();
    setTitle(title);
  }

  /**
   * Creates the tooltip around this widget
   *
   * @param w widget for the tooltip
   */
  public Tooltip(Widget w) {
    this();
    setWidget(w);
  }

  /**
   * Creates the tooltip around this widget with given title and content.
   *
   * @param w     widget for the tooltip
   * @param title title for the tooltip
   */
  public Tooltip(Widget w, String title) {
    this();
    setWidget(w);
    setTitle(title);
  }

  @Override
  public void destroy() {
    if (isInitialized()) {
      asBootstrapTooltip().dispose();
    }
  }

  @Override
  public void hide() {
    asBootstrapTooltip().hide();
  }

  @Override
  public void show() {
    asBootstrapTooltip().show();
  }

  @Override
  public void toggle() {
    asBootstrapTooltip().toggle();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void init() {
    getWidget().getElement().setAttribute("data-bs-toggle", "tooltip");
    populateDataBsConfig();
    new bootstrap.Tooltip(asWidget().getElement(), options);
    bindJavaScriptEvents();
  }

  @Override
  public boolean isInitialized() {
    return bootstrap.Tooltip.getInstance(this).isPresent();
  }

  @Override
  protected void updateWhenShowing() {
    asBootstrapTooltip().setContent(JsPropertyMap.of(".tooltip-inner", options.getAsAny("title").asString()));
  }

  public bootstrap.Tooltip asBootstrapTooltip() {
    return bootstrap.Tooltip.getOrCreateInstance(this);
  }
}
