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

/**
 * @author Sven Jacobs
 */
public enum Order implements Size, Style.HasCssName {
  // Extra small (xs) devices (<576px)
  XS_0("order-0"),
  XS_1("order-1"),
  XS_2("order-2"),
  XS_3("order-3"),
  XS_4("order-4"),
  XS_5("order-5"),

  // Small (sm) devices (>=576px)
  SM_0("order-sm-0"),
  SM_1("order-sm-1"),
  SM_2("order-sm-2"),
  SM_3("order-sm-3"),
  SM_4("order-sm-4"),
  SM_5("order-sm-5"),

  // Medium (md) devices (>=768px)
  MD_0("order-md-0"),
  MD_1("order-md-1"),
  MD_2("order-md-2"),
  MD_3("order-md-3"),
  MD_4("order-md-4"),
  MD_5("order-md-5"),

  // Large (lg) devices (>=992px)
  LG_0("order-lg-0"),
  LG_1("order-lg-1"),
  LG_2("order-lg-2"),
  LG_3("order-lg-3"),
  LG_4("order-lg-4"),
  LG_5("order-lg-5"),

  // Extra large (xl) devices (>=1200px)
  XL_0("order-xl-0"),
  XL_1("order-xl-1"),
  XL_2("order-xl-2"),
  XL_3("order-xl-3"),
  XL_4("order-xl-4"),
  XL_5("order-xl-5"),

  // Extra extra large (xxl) devices (>=1400px)
  XXL_0("order-xxl-0"),
  XXL_1("order-xxl-1"),
  XXL_2("order-xxl-2"),
  XXL_3("order-xxl-3"),
  XXL_4("order-xxl-4"),
  XXL_5("order-xxl-5"),

  FIRST("order-first"),
  LAST("order-last");

  private final String cssClass;

  Order(String cssClass) {
    this.cssClass = cssClass;
  }

  @Override
  public String getCssName() {
    return cssClass;
  }
}
