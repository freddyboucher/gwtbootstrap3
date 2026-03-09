package org.gwtbootstrap3.client.ui.constants;

import com.google.gwt.dom.client.Style;
import org.gwtbootstrap3.client.ui.base.helper.EnumHelper;

public enum FeedbackValidation implements Style.HasCssName {
  INVALID("invalid-feedback"),
  VALID("valid-feedback");

  private final String cssClass;

  FeedbackValidation(String cssClass) {
    this.cssClass = cssClass;
  }

  @Override
  public String getCssName() {
    return cssClass;
  }

  public static FeedbackValidation fromStyleName(String styleName) {
    return EnumHelper.fromStyleName(styleName, FeedbackValidation.class, VALID);
  }
}
