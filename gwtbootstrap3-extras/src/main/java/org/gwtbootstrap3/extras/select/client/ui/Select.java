package org.gwtbootstrap3.extras.select.client.ui;

/*
 * #%L
 * GwtBootstrap3
 * %%
 * Copyright (C) 2013 - 2016 GwtBootstrap3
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

import com.google.gwt.event.logical.shared.ValueChangeEvent;
import java.util.Objects;

/**
 * Standard select box.
 *
 * @author Xiaodong Sun
 */
public class Select extends SelectBase<String> {

  public Select() {
  }

  @Override
  public final boolean isMultiple() {
    return false;
  }

  @Override
  public String getValue() {
    Option option = getSelectedOption();
    return option != null ? option.getValue() : selectElement.value;
  }

  @Override
  protected void setSelectedValue(String value) {
    selectElement.value = value;
    updateTextBoxPlaceholder();
  }

  /**
   * Returns the selected item or <code>null</code> if no item is selected.
   *
   * @return the selected items list
   */
  public Option getSelectedOption() {
    return optionStream(false).filter(Option::isSelected).findFirst().orElse(null);
  }

  public void setValueIfExist(String value, boolean fireEvents) {
    if (optionStream(false).anyMatch(option -> Objects.equals(option.getValue(), value))) {
      setSelectedValue(value);
      if (fireEvents) {
        ValueChangeEvent.fire(this, value);
      }
    }
  }
}
