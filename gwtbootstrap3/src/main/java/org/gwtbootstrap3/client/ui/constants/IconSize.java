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
public enum IconSize implements Size, Style.HasCssName {
  NONE(""),
  FS_6("fs-6"),
  FS_5("fs-5"),
  FS_4("fs-4"),
  FS_3("fs-3"),
  FS_2("fs-2"),
  FS_1("fs-1");

  private final String cssClass;

  IconSize(String cssClass) {
    this.cssClass = cssClass;
  }

  @Override
  public String getCssName() {
    return cssClass;
  }

  public static IconSize fromStyleName(String styleName) {
    return EnumHelper.fromStyleName(styleName, IconSize.class, NONE);
  }
}
