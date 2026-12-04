package org.gwtbootstrap3.client.ui.constants;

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

import com.google.gwt.dom.client.Style;
import org.gwtbootstrap3.client.ui.base.helper.EnumHelper;

public enum TextColor implements Style.HasCssName {
  NONE(""),
  PRIMARY("text-primary"),
  SECONDARY("text-secondary"),
  SUCCESS("text-success"),
  DANGER("text-danger"),
  WARNING("text-warning"),
  INFO("text-info"),
  LIGHT("text-light"),
  DARK("text-dark"),
  BODY("text-body"),
  BODY_SECONDARY("text-body-secondary"),
  BODY_TERTIARY("text-body-tertiary"),
  BLACK("text-black"),
  WHITE("text-white"),
  BLACK_50("text-black-50"),
  WHITE_50("text-white-50"),
  PRIMARY_EMPHASIS("text-primary-emphasis"),
  SECONDARY_EMPHASIS("text-secondary-emphasis"),
  SUCCESS_EMPHASIS("text-success-emphasis"),
  DANGER_EMPHASIS("text-danger-emphasis"),
  WARNING_EMPHASIS("text-warning-emphasis"),
  INFO_EMPHASIS("text-info-emphasis"),
  LIGHT_EMPHASIS("text-light-emphasis"),
  DARK_EMPHASIS("text-dark-emphasis"),
  BODY_EMPHASIS("text-body-emphasis"),
  ;

  private final String cssClass;

  TextColor(String cssClass) {
    this.cssClass = cssClass;
  }

  @Override
  public String getCssName() {
    return cssClass;
  }

  public static TextColor fromStyleName(String styleName) {
    return EnumHelper.fromStyleName(styleName, TextColor.class, PRIMARY);
  }
}
