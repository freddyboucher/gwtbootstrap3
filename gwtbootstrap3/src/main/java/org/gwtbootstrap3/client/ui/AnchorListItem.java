package org.gwtbootstrap3.client.ui;

/*
 * #%L
 * GwtBootstrap3
 * %%
 * Copyright (C) 2013 - 2014 GwtBootstrap3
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

import com.google.gwt.dom.client.Element;
import com.google.gwt.event.dom.client.ClickEvent;
import com.google.gwt.event.dom.client.ClickHandler;
import com.google.gwt.event.dom.client.HasClickHandlers;
import com.google.gwt.event.shared.HandlerRegistration;
import com.google.gwt.user.client.ui.Focusable;
import com.google.gwt.user.client.ui.HasText;
import com.google.gwt.user.client.ui.HasWidgets;
import org.gwtbootstrap3.client.ui.base.AbstractListItem;
import org.gwtbootstrap3.client.ui.base.HasBadge;
import org.gwtbootstrap3.client.ui.base.HasDataToggle;
import org.gwtbootstrap3.client.ui.base.HasHref;
import org.gwtbootstrap3.client.ui.base.HasIcon;
import org.gwtbootstrap3.client.ui.base.HasIconPosition;
import org.gwtbootstrap3.client.ui.base.HasTarget;
import org.gwtbootstrap3.client.ui.base.HasTargetHistoryToken;
import org.gwtbootstrap3.client.ui.constants.BadgePosition;
import org.gwtbootstrap3.client.ui.constants.IconPosition;
import org.gwtbootstrap3.client.ui.constants.IconSize;
import org.gwtbootstrap3.client.ui.constants.IconType;
import org.gwtbootstrap3.client.ui.constants.Margin;
import org.gwtbootstrap3.client.ui.constants.Styles;
import org.gwtbootstrap3.client.ui.constants.TextBgColor;
import org.gwtbootstrap3.client.ui.constants.Toggle;

/**
 * @author Joshua Godi
 */
public class AnchorListItem extends AbstractListItem
    implements HasHref, HasTargetHistoryToken, HasClickHandlers, Focusable, HasDataToggle, HasIcon, HasIconPosition, HasBadge, HasTarget,
    HasWidgets, HasText {

  protected final Anchor anchor;

  public AnchorListItem() {
    anchor = new Anchor();
    anchor.addClickHandler(event -> delegateEvent(this, event));
    add(anchor, (Element) getElement());
    activeMixin.uiObject = anchor;
  }

  public AnchorListItem(String text) {
    this();
    setText(text);
  }

  @Override
  public void setText(String text) {
    anchor.setText(text);
  }

  @Override
  public String getText() {
    return anchor.getText();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public HandlerRegistration addClickHandler(ClickHandler handler) {
    return anchor.addHandler(handler, ClickEvent.getType());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public BadgePosition getBadgePosition() {
    return anchor.getBadgePosition();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getBadgeText() {
    return anchor.getBadgeText();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public Toggle getDataToggle() {
    return anchor.getDataToggle();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getHref() {
    return anchor.getHref();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IconType getIcon() {
    return anchor.getIcon();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IconPosition getIconPosition() {
    return anchor.getIconPosition();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public IconSize getIconSize() {
    return anchor.getIconSize();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public int getTabIndex() {
    return anchor.getTabIndex();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getTarget() {
    return anchor.getTarget();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getTargetHistoryToken() {
    return anchor.getTargetHistoryToken();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setAccessKey(char key) {
    anchor.setAccessKey(key);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setBadgePosition(BadgePosition badgePosition) {
    anchor.setBadgePosition(badgePosition);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setBadgeText(String badgeText) {
    anchor.setBadgeText(badgeText);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setDataToggle(Toggle toggle) {
    anchor.setDataToggle(toggle);
    if (Toggle.DROPDOWN == toggle) {
      addStyleName(Styles.DROPDOWN);
      anchor.addStyleName(Styles.DROPDOWN_TOGGLE);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setEnabled(boolean enabled) {
    super.setEnabled(enabled);
    anchor.setEnabled(enabled);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setFocus(boolean focused) {
    anchor.setFocus(focused);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setHref(String href) {
    anchor.setHref(href);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setIcon(IconType iconType) {
    anchor.setIcon(iconType);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setIconColor(String iconColor) {
    anchor.setIconColor(iconColor);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setIconMargin(Margin margin) {
    anchor.setIconMargin(margin);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setIconPosition(IconPosition iconPosition) {
    anchor.setIconPosition(iconPosition);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setIconSize(IconSize iconSize) {
    anchor.setIconSize(iconSize);
  }

  /**
   * {@inheritDoc}
   */

  @Override
  public void setTabIndex(int index) {
    anchor.setTabIndex(index);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setTarget(String target) {
    anchor.setTarget(target);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setTargetHistoryToken(String targetHistoryToken) {
    anchor.setTargetHistoryToken(targetHistoryToken);
  }

  @Override
  public void setBadgeTextBgColor(TextBgColor textBgColor) {
    anchor.setBadgeTextBgColor(textBgColor);
  }

  @Override
  public TextBgColor getBadgeTextBgColor() {
    return anchor.getBadgeTextBgColor();
  }

  @Override
  public void setBadgePills(boolean pills) {
    anchor.setBadgePills(pills);
  }

  public Anchor getAnchor() {
    return anchor;
  }

  @Override
  public void setIconStyleName(String styleName) {
    anchor.setIconStyleName(styleName);
  }

  @Override
  public Badge getBadge() {
    return anchor.getBadge();
  }
}
