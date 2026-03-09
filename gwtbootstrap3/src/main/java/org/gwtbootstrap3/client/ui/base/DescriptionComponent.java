package org.gwtbootstrap3.client.ui.base;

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
import org.gwtbootstrap3.client.ui.constants.ColumnSize;
import org.gwtbootstrap3.client.ui.gwt.HTMLPanel;

/**
 * Marker interface for {@link org.gwtbootstrap3.client.ui.Description} components.
 *
 * @author Joshua Godi
 * @see org.gwtbootstrap3.client.ui.DescriptionTitle
 * @see org.gwtbootstrap3.client.ui.DescriptionData
 */
public abstract class DescriptionComponent extends HTMLPanel {
  private static final String SEPARATOR = "[, ]+";

  protected DescriptionComponent(String tag, String html) {
    super(tag, html);
  }

  public void setSize(ColumnSize firstSize, ColumnSize... otherSizes) {
    addEnumVarargsValues(new ColumnSize[]{firstSize}, ColumnSize.class, true);
    addEnumVarargsValues(otherSizes, ColumnSize.class, false);
  }

  public void setSize(String sizes) {
    addEnumStringValues(sizes, ColumnSize.class, true);
  }

  public void addSize(ColumnSize... sizes) {
    addEnumVarargsValues(sizes, ColumnSize.class, false);
  }

  public void addSize(String sizes) {
    addEnumStringValues(sizes, ColumnSize.class, false);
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
