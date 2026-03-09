package org.gwtbootstrap3.client.ui.constants;

import com.google.gwt.dom.client.Style;
import org.gwtbootstrap3.client.ui.base.helper.EnumHelper;

public enum BgColor implements Style.HasCssName {
  PRIMARY("bg-primary"),
  PRIMARY_SUBTLE("bg-primary-subtle"),
  SECONDARY("bg-secondary"),
  SECONDARY_SUBTLE("bg-secondary-subtle"),
  SUCCESS("bg-success"),
  SUCCESS_SUBTLE("bg-success-subtle"),
  DANGER("bg-danger"),
  DANGER_SUBTLE("bg-danger-subtle"),
  WARNING("bg-warning"),
  WARNING_SUBTLE("bg-warning-subtle"),
  INFO("bg-info"),
  INFO_SUBTLE("bg-info-subtle"),
  LIGHT("bg-light"),
  LIGHT_SUBTLE("bg-light-subtle"),
  DARK("bg-dark"),
  DARK_SUBTLE("bg-dark-subtle"),
  BODY_SECONDARY("bg-body-secondary"),
  BODY_TERTIARY("bg-body-tertiary"),
  BODY("bg-body"),
  BLACK("bg-black"),
  WHITE("bg-white"),
  TRANSPARENT("bg-transparent"),
  ;

  private final String cssClass;

  BgColor(String cssClass) {
    this.cssClass = cssClass;
  }

  @Override
  public String getCssName() {
    return cssClass;
  }

  public static BgColor fromStyleName(String styleName) {
    return EnumHelper.fromStyleName(styleName, BgColor.class, PRIMARY);
  }
}
