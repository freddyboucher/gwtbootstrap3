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

import com.google.gwt.dom.client.Element;
import com.google.gwt.event.dom.client.ClickEvent;
import com.google.gwt.event.dom.client.ClickHandler;
import com.google.gwt.event.dom.client.HasClickHandlers;
import com.google.gwt.event.shared.HandlerRegistration;
import com.google.gwt.user.client.ui.Focusable;
import com.google.gwt.user.client.ui.HasText;
import com.google.gwt.user.client.ui.HasWidgets;
import com.google.gwt.user.client.ui.Widget;
import elemental2.dom.Event;
import elemental2.dom.HTMLElement;
import java.util.List;
import jsinterop.base.Js;
import org.gwtbootstrap3.client.shared.event.TabShowEvent;
import org.gwtbootstrap3.client.shared.event.TabShowHandler;
import org.gwtbootstrap3.client.shared.event.TabShownEvent;
import org.gwtbootstrap3.client.shared.event.TabShownHandler;
import org.gwtbootstrap3.client.shared.js.bootstrap;
import org.gwtbootstrap3.client.ui.base.AbstractListItem;
import org.gwtbootstrap3.client.ui.base.HasBadge;
import org.gwtbootstrap3.client.ui.base.HasDataTarget;
import org.gwtbootstrap3.client.ui.base.HasDataToggle;
import org.gwtbootstrap3.client.ui.base.HasIcon;
import org.gwtbootstrap3.client.ui.base.HasIconPosition;
import org.gwtbootstrap3.client.ui.constants.BadgePosition;
import org.gwtbootstrap3.client.ui.constants.IconPosition;
import org.gwtbootstrap3.client.ui.constants.IconSize;
import org.gwtbootstrap3.client.ui.constants.IconType;
import org.gwtbootstrap3.client.ui.constants.Margin;
import org.gwtbootstrap3.client.ui.constants.Styles;
import org.gwtbootstrap3.client.ui.constants.TextBgColor;
import org.gwtbootstrap3.client.ui.constants.Toggle;

public class ButtonNavItem extends AbstractListItem
    implements HasClickHandlers, Focusable, HasDataToggle, HasIcon, HasIconPosition, HasBadge, HasWidgets, HasText, HasDataTarget {

  protected final Button button;

  /**
   * Creates the default widget with no text
   */
  public ButtonNavItem() {
    this("");
  }

  /**
   * Creates the default widget with the desired text
   *
   * @param text text for the list item
   */
  public ButtonNavItem(String text) {
    button = new Button(text);
    button.addClickHandler(event -> delegateEvent(this, event));
    add(button, (Element) getElement());
    activeMixin.uiObject = button;
    setStyleName(Styles.NAV_ITEM);
    button.setStyleName(Styles.NAV_LINK);
  }

  public ButtonNavItem(String text, IconType iconType) {
    this(text);
    setIcon(iconType);
  }

  public ButtonNavItem(String text, IconType iconType, IconSize iconSize) {
    this(text, iconType);
    setIconSize(iconSize);
  }

  public ButtonNavItem(String text, String badgeText) {
    this(text);
    setBadgeText(badgeText);
  }

  /**
   * Forces the tab pane associated with this list item to be shown and default fires the events
   */
  public void showTab() {
    showTab(true);
  }

  /**
   * Forces the tab pane associated with this list item to be shown
   *
   * @param fireEvents true=fire show/hide events, false=don't fire show/hide events
   */
  public void showTab(boolean fireEvents) {
    asBootstrapTab().show();

    if (fireEvents) {
      fireEvent(new TabShowEvent(this, null));
    }
  }

  /**
   * Add a show handler for the tab
   *
   * @param showHandler show handler
   * @return HandlerRegistration to manage handles
   */
  public HandlerRegistration addShowHandler(TabShowHandler showHandler) {
    return addHandler(showHandler, TabShowEvent.getType());
  }

  /**
   * Add a shown handler for the tab
   *
   * @param shownHandler show handler
   * @return HandlerRegistration to manage handles
   */
  public HandlerRegistration addShownHandler(TabShownHandler shownHandler) {
    return addHandler(shownHandler, TabShownEvent.getType());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setDataTargetWidgets(List<Widget> widgets) {
    button.setDataTargetWidgets(widgets);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setDataTargetWidget(Widget widget) {
    button.setDataTargetWidget(widget);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setDataTarget(String dataTarget) {
    button.setDataTarget(dataTarget);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getDataTarget() {
    return button.getDataTarget();
  }

  @Override
  protected void onAttach() {
    super.onAttach();
    if (getParent() instanceof Nav) {
      setDataToggle(Toggle.TAB);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected void onLoad() {
    super.onLoad();
    asHTMLElement().addEventListener("show.bs.tab", this::onShow);
    asHTMLElement().addEventListener("shown.bs.tab", this::onShown);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected void onUnload() {
    super.onUnload();
    asHTMLElement().removeEventListener("show.bs.tab", this::onShow);
    asHTMLElement().removeEventListener("shown.bs.tab", this::onShown);
  }

  /**
   * Can be override by subclasses to handle Tabs's "show" event however
   * it's recommended to add an event handler to the tab.
   *
   * @param evt Event
   * @see org.gwtbootstrap3.client.shared.event.ShowEvent
   */
  protected void onShow(Event evt) {
    fireEvent(new TabShowEvent(this, evt));
  }

  /**
   * Can be override by subclasses to handle Tabs's "shown" event however
   * it's recommended to add an event handler to the tab.
   *
   * @param evt Event
   * @see org.gwtbootstrap3.client.shared.event.ShownEvent
   */
  protected void onShown(Event evt) {
    fireEvent(new TabShownEvent(this, evt));
  }

  @Override
  public HTMLElement asHTMLElement() {
    return Js.cast(button.getElement());
  }

  public bootstrap.Tab asBootstrapTab() {
    return bootstrap.Tab.getOrCreateInstance(button);
  }

  @Override
  public void setText(String text) {
    button.setText(text);
  }

  @Override
  public String getText() {
    return button.getText();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public HandlerRegistration addClickHandler(ClickHandler handler) {
    return button.addHandler(handler, ClickEvent.getType());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public BadgePosition getBadgePosition() {
    return button.getBadgePosition();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getBadgeText() {
    return button.getBadgeText();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public Toggle getDataToggle() {
    return button.getDataToggle();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IconType getIcon() {
    return button.getIcon();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IconPosition getIconPosition() {
    return button.getIconPosition();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IconSize getIconSize() {
    return button.getIconSize();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public int getTabIndex() {
    return button.getTabIndex();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setAccessKey(char key) {
    button.setAccessKey(key);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setBadgePosition(BadgePosition badgePosition) {
    button.setBadgePosition(badgePosition);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setBadgeText(String badgeText) {
    button.setBadgeText(badgeText);
  }

  @Override
  public void setBadgePills(boolean pills) {
    button.setBadgePills(pills);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setDataToggle(Toggle toggle) {
    button.setDataToggle(toggle);
    if (Toggle.DROPDOWN == toggle) {
      addStyleName(Styles.DROPDOWN);
      button.addStyleName(Styles.DROPDOWN_TOGGLE);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setEnabled(boolean enabled) {
    super.setEnabled(enabled);
    button.setEnabled(enabled);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setFocus(boolean focused) {
    button.setFocus(focused);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setIcon(IconType iconType) {
    button.setIcon(iconType);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setIconColor(String iconColor) {
    button.setIconColor(iconColor);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setIconMargin(Margin margin) {
    button.setIconMargin(margin);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setIconPosition(IconPosition iconPosition) {
    button.setIconPosition(iconPosition);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setIconSize(IconSize iconSize) {
    button.setIconSize(iconSize);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setTabIndex(int index) {
    button.setTabIndex(index);
  }

  @Override
  public void setBadgeTextBgColor(TextBgColor textBgColor) {
    button.setBadgeTextBgColor(textBgColor);
  }

  @Override
  public TextBgColor getBadgeTextBgColor() {
    return button.getBadgeTextBgColor();
  }

  public Button getButton() {
    return button;
  }

  @Override
  public void setIconStyleName(String styleName) {
    button.setIconStyleName(styleName);
  }

  @Override
  public Badge getBadge() {
    return button.getBadge();
  }
}
