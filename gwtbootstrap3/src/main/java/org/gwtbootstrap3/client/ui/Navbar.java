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

import com.google.gwt.dom.client.Document;
import org.gwtbootstrap3.client.ui.base.ComplexWidget;
import org.gwtbootstrap3.client.ui.base.HasBgColor;
import org.gwtbootstrap3.client.ui.base.helper.StyleHelper;
import org.gwtbootstrap3.client.ui.constants.Attributes;
import org.gwtbootstrap3.client.ui.constants.BgColor;
import org.gwtbootstrap3.client.ui.constants.ElementTags;
import org.gwtbootstrap3.client.ui.constants.NavbarExpandSize;
import org.gwtbootstrap3.client.ui.constants.NavbarPosition;
import org.gwtbootstrap3.client.ui.constants.Styles;

/**
 * @author Sven Jacobs
 * @author Joshua Godi
 * @see NavbarBrand
 * @see NavbarNav
 * @see NavbarText
 */
public class Navbar extends ComplexWidget implements HasBgColor {
  private static final String NAVIGATION = "navigation";

  public Navbar() {
    setElement(Document.get().createElement(ElementTags.NAV));
    setStyleName(Styles.NAVBAR);
    setBgColor(BgColor.BODY_TERTIARY);
    getElement().setAttribute(Attributes.ROLE, NAVIGATION);
  }

  public void setPosition(NavbarPosition type) {
    StyleHelper.addUniqueEnumStyleName(this, NavbarPosition.class, type);
  }

  public NavbarPosition getPosition() {
    return NavbarPosition.fromStyleName(getStyleName());
  }

  public void setNavbarExpand(NavbarExpandSize type) {
    StyleHelper.addUniqueEnumStyleName(this, NavbarExpandSize.class, type);
  }

  public NavbarExpandSize getNavbarExpand() {
    return NavbarExpandSize.fromStyleName(getStyleName());
  }

  @Override
  public void setBgColor(BgColor bgColor) {
    StyleHelper.addUniqueEnumStyleName(this, BgColor.class, bgColor);
  }

  @Override
  public BgColor getBgColor() {
    return BgColor.fromStyleName(getStyleName());
  }
}
