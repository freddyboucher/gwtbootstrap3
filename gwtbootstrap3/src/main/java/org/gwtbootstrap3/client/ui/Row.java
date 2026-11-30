package org.gwtbootstrap3.client.ui;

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
import org.gwtbootstrap3.client.ui.constants.Gutter;
import org.gwtbootstrap3.client.ui.constants.Styles;
import org.gwtbootstrap3.client.ui.html.Div;

/**
 * A row of Bootstrap's fluid grid system.
 *
 * @author Sven Jacobs
 * @author Joshua Godi
 * @see Column
 */
public class Row extends Div {

  private static final String SEPARATOR = "[, ]+";

  public Row() {
    setStyleName(Styles.ROW);
  }

  /**
   * Adds one or more additional gutter sizes.
   * <p/>
   * Additional gutters can be added with {@link #addGutter(Gutter...)}
   *
   * @param firstGutter  Gutter size
   * @param otherGutters Additional gutter sizes
   */
  public void setGutter(Gutter firstGutter, Gutter... otherGutters) {
    addEnumVarargsValues(new Gutter[]{firstGutter}, Gutter.class, true);
    addEnumVarargsValues(otherGutters, Gutter.class, false);
  }

  /**
   * Convenience method for UiBinder to set one or more gutter sizes.
   * <p/>
   * Gutter needs to be a space-separated String of {@link Gutter} enum
   * names, e.g. "GX_3 GY_SM_0"
   *
   * @param gutters Space-separated String of {@link Gutter}
   * @see Gutter
   */
  public void setGutter(String gutters) {
    addEnumStringValues(gutters, Gutter.class, true);
  }

  public void addGutter(Gutter... gutters) {
    addEnumVarargsValues(gutters, Gutter.class, false);
  }

  public void addGutter(String gutters) {
    addEnumStringValues(gutters, Gutter.class, false);
  }

  private <E extends Enum<? extends Style.HasCssName>> void addEnumVarargsValues(E[] values, Class<E> enumClass, boolean clearOld) {
    if (clearOld) {
      // Remove the previous values
      removeStyleNames(enumClass);
    }

    for (E value : values) {
      addStyleName(((Style.HasCssName) value).getCssName());
    }
  }

  private <E extends Enum<? extends Style.HasCssName>> void addEnumStringValues(String values, Class<E> enumClass, boolean clearOld) {
    if (clearOld) {
      // Remove the previous values
      removeStyleNames(enumClass);
    }

    // Add new ones
    String[] valuesSplit = values.split(SEPARATOR);
    for (String value : valuesSplit) {
      for (E constant : enumClass.getEnumConstants()) {
        if (value.equalsIgnoreCase(constant.name())) {
          addStyleName(((Style.HasCssName) constant).getCssName());
        }
      }
    }
  }

  private <E extends Enum<? extends Style.HasCssName>> void removeStyleNames(Class<E> enumClass) {
    for (E constant : enumClass.getEnumConstants()) {
      removeStyleName(((Style.HasCssName) constant).getCssName());
    }
  }
}
