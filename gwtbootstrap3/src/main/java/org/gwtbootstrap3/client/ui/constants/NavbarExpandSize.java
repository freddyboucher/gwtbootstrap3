package org.gwtbootstrap3.client.ui.constants;

import com.google.gwt.dom.client.Style;
import org.gwtbootstrap3.client.ui.base.helper.EnumHelper;

public enum NavbarExpandSize implements Size, Style.HasCssName {
  SM("navbar-expand-sm"), /* ≥576px */
  MD("navbar-expand-md"), /* ≥768px */
  LG("navbar-expand-lg"), /* ≥992px */
  XL("navbar-expand-xl"), /* ≥1200px */
  XXL("navbar-expand-xxl"); /* ≥1400px */

  private final String cssClass;

  NavbarExpandSize(String cssClass) {
    this.cssClass = cssClass;
  }

  @Override
  public String getCssName() {
    return cssClass;
  }

  public static NavbarExpandSize fromStyleName(String styleName) {
    return EnumHelper.fromStyleName(styleName, NavbarExpandSize.class, SM);
  }
}
