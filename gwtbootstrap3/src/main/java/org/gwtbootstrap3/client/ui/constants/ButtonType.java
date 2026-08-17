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

/**
 * @author Sven Jacobs
 */
public enum ButtonType implements Type, Style.HasCssName {
  NONE(""),
  PRIMARY("btn-primary"),
  SECONDARY("btn-secondary"),
  SUCCESS("btn-success"),
  DANGER("btn-danger"),
  WARNING("btn-warning"),
  INFO("btn-info"),
  LIGHT("btn-light"),
  DARK("btn-dark"),
  LINK("btn-link"),
  LINK_PRIMARY("btn-link " + LinkType.PRIMARY.getCssName()),
  LINK_SECONDARY("btn-link " + LinkType.SECONDARY.getCssName()),
  LINK_SUCCESS("btn-link " + LinkType.SUCCESS.getCssName()),
  LINK_DANGER("btn-link " + LinkType.DANGER.getCssName()),
  LINK_WARNING("btn-link " + LinkType.WARNING.getCssName()),
  LINK_INFO("btn-link " + LinkType.INFO.getCssName()),
  LINK_LIGHT("btn-link " + LinkType.LIGHT.getCssName()),
  LINK_DARK("btn-link " + LinkType.DARK.getCssName()),
  LINK_BODY_EMPHASIS("btn-link " + LinkType.BODY_EMPHASIS.getCssName()),
  OUTLINE_PRIMARY("btn-outline-primary"),
  OUTLINE_SECONDARY("btn-outline-secondary"),
  OUTLINE_SUCCESS("btn-outline-success"),
  OUTLINE_DANGER("btn-outline-danger"),
  OUTLINE_WARNING("btn-outline-warning"),
  OUTLINE_INFO("btn-outline-info"),
  OUTLINE_LIGHT("btn-outline-light"),
  OUTLINE_DARK("btn-outline-dark"),
  ;

  private final String cssClass;

  ButtonType(String cssClass) {
    this.cssClass = cssClass;
  }

  @Override
  public String getCssName() {
    return cssClass;
  }

  public static ButtonType fromStyleName(String styleName) {
    return EnumHelper.fromStyleName(styleName, ButtonType.class, null);
  }
}
