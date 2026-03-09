package org.gwtbootstrap3.client.ui.constants;

import com.google.gwt.dom.client.Style;
import org.gwtbootstrap3.client.ui.base.helper.EnumHelper;

public enum TextBgColor implements Style.HasCssName {
  NONE(""),
  PRIMARY("text-bg-primary"),
  SECONDARY("text-bg-secondary"),
  SUCCESS("text-bg-success"),
  DANGER("text-bg-danger"),
  WARNING("text-bg-warning"),
  INFO("text-bg-info"),
  LIGHT("text-bg-light"),
  DARK("text-bg-dark");

  private final String cssClass;

  TextBgColor(String cssClass) {
    this.cssClass = cssClass;
  }

  @Override
  public String getCssName() {
    return cssClass;
  }

  public static TextBgColor fromStyleName(String styleName) {
    return EnumHelper.fromStyleName(styleName, TextBgColor.class, PRIMARY);
  }
}
