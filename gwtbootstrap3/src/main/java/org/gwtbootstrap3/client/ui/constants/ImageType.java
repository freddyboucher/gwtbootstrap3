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
 * @author Joshua Godi
 */
public enum ImageType implements Type, Style.HasCssName {
  DEFAULT(""),
  ROUNDED_0("rounded-0"),
  ROUNDED_1("rounded-1"),
  ROUNDED_2("rounded-2"),
  ROUNDED_3("rounded-3"),
  ROUNDED_4("rounded-4"),
  ROUNDED_5("rounded-5"),
  ROUNDED_CIRCLE("rounded-circle"),
  ROUNDED_PILL("rounded-pill"),
  THUMBNAIL("img-thumbnail");

  private final String cssClass;

  ImageType(String cssClass) {
    this.cssClass = cssClass;
  }

  @Override
  public String getCssName() {
    return cssClass;
  }

  public static ImageType fromStyleName(String styleName) {
    return EnumHelper.fromStyleName(styleName, ImageType.class, DEFAULT);
  }
}
