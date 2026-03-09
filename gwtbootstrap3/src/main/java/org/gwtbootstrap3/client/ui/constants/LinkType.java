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

public enum LinkType implements Type, Style.HasCssName {
  DEFAULT(""),
  PRIMARY("link-primary"),
  SECONDARY("link-secondary"),
  SUCCESS("link-success"),
  DANGER("link-danger"),
  WARNING("link-warning"),
  INFO("link-info"),
  LIGHT("link-light"),
  DARK("link-dark"),
  BODY_EMPHASIS("link-body-emphasis"),
  ;

  private final String cssClass;

  LinkType(String cssClass) {
    this.cssClass = cssClass;
  }

  @Override
  public String getCssName() {
    return cssClass;
  }

  public static LinkType fromStyleName(String styleName) {
    return EnumHelper.fromStyleName(styleName, LinkType.class, null);
  }
}
