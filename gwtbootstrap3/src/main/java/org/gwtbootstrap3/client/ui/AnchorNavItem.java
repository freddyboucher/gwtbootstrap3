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

import elemental2.dom.HTMLElement;
import jsinterop.base.Js;
import org.gwtbootstrap3.client.ui.constants.IconSize;
import org.gwtbootstrap3.client.ui.constants.IconType;
import org.gwtbootstrap3.client.ui.constants.Styles;

public class AnchorNavItem extends AnchorListItem {

  /**
   * Creates the default widget with no text
   */
  public AnchorNavItem() {
    this("");
  }

  /**
   * Creates the default widget with the desired text
   *
   * @param text text for the list item
   */
  public AnchorNavItem(String text) {
    super(text);
    setStyleName(Styles.NAV_ITEM);
    anchor.setStyleName(Styles.NAV_LINK);
  }

  public AnchorNavItem(String text, IconType iconType) {
    this(text);
    setIcon(iconType);
  }

  public AnchorNavItem(String text, IconType iconType, IconSize iconSize) {
    this(text, iconType);
    setIconSize(iconSize);
  }

  public AnchorNavItem(String text, String badgeText) {
    this(text);
    setBadgeText(badgeText);
  }

  @Override
  public HTMLElement asHTMLElement() {
    return Js.cast(anchor.getElement());
  }
}
