package org.gwtbootstrap3.client.ui.base.button;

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
import org.gwtbootstrap3.client.ui.Badge;
import org.gwtbootstrap3.client.ui.base.HasBadge;
import org.gwtbootstrap3.client.ui.base.HasIcon;
import org.gwtbootstrap3.client.ui.base.HasIconPosition;
import org.gwtbootstrap3.client.ui.base.mixin.IconTextMixin;
import org.gwtbootstrap3.client.ui.constants.BadgePosition;
import org.gwtbootstrap3.client.ui.constants.IconPosition;
import org.gwtbootstrap3.client.ui.constants.IconSize;
import org.gwtbootstrap3.client.ui.constants.IconType;
import org.gwtbootstrap3.client.ui.constants.Margin;
import org.gwtbootstrap3.client.ui.constants.TextBgColor;

/**
 * Base class for buttons that can contain an icon.
 *
 * @author Sven Jacobs
 * @see org.gwtbootstrap3.client.ui.Icon
 */
public abstract class AbstractIconButton extends AbstractButton implements HasText, HasIcon, HasIconPosition, HasBadge {

  IconTextMixin<AbstractIconButton> iconTextMixin = new IconTextMixin<>(this);

  @Override
  public void setText(String text) {
    iconTextMixin.setText(text);
  }

  @Override
  public String getText() {
    return iconTextMixin.getText();
  }

  @Override
  public void setIcon(IconType iconType) {
    iconTextMixin.setIcon(iconType);
  }

  @Override
  public IconType getIcon() {
    return iconTextMixin.getIcon();
  }

  @Override
  public void setIconPosition(IconPosition iconPosition) {
    iconTextMixin.setIconPosition(iconPosition);
  }

  @Override
  public IconPosition getIconPosition() {
    return iconTextMixin.getIconPosition();
  }

  @Override
  public void setIconSize(IconSize iconSize) {
    iconTextMixin.setIconSize(iconSize);
  }

  @Override
  public IconSize getIconSize() {
    return iconTextMixin.getIconSize();
  }

  @Override
  public void setIconMargin(Margin margin) {
    iconTextMixin.setIconMargin(margin);
  }

  @Override
  public void setBadgeText(String badgeText) {
    iconTextMixin.setBadgeText(badgeText);
  }

  @Override
  public String getBadgeText() {
    return iconTextMixin.getBadgeText();
  }

  @Override
  public void setBadgePosition(BadgePosition badgePosition) {
    iconTextMixin.setBadgePosition(badgePosition);
  }

  @Override
  public BadgePosition getBadgePosition() {
    return iconTextMixin.getBadgePosition();
  }

  @Override
  public void setIconColor(String iconColor) {
    iconTextMixin.setIconColor(iconColor);
  }

  @Override
  public void setBadgeTextBgColor(TextBgColor badgeStyle) {
    iconTextMixin.setBadgeTextBgColor(badgeStyle);
  }

  @Override
  public TextBgColor getBadgeTextBgColor() {
    return iconTextMixin.getBadgeTextBgColor();
  }

  @Override
  public void setIconStyleName(String styleName) {
    iconTextMixin.setIconStyleName(styleName);
  }

  @Override
  public Badge getBadge() {
    return iconTextMixin.getBadge();
  }

  @Override
  public void setBadgePills(boolean pills) {
    iconTextMixin.setBadgePills(pills);
  }
}
