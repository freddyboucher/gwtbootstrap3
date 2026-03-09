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

import java.util.List;
import java.util.stream.Collectors;

/**
 * Multiple select box.
 *
 * @author Xiaodong Sun
 */
public class MultipleSelect extends SelectBase<List<String>> {

  public MultipleSelect() {
  }

  @Override
  public final boolean isMultiple() {
    return true;
  }

  @Override
  public List<String> getValue() {
    return getSelectedValues();
  }

  private List<String> getSelectedValues() {
    return optionStream(false).filter(Option::isSelected).map(Option::getValue).collect(Collectors.toList());
  }

  @Override
  protected void setSelectedValue(List<String> value) {
    optionStream(false).forEach(option -> option.setSelected(value.contains(option.getValue()), false));
    updateTextBoxPlaceholder();
  }

  /**
   * Returns the selected items list. If no item is selected, this method
   * returns an empty list.
   *
   * @return the selected items list
   */
  public List<Option> getSelectedOptions() {
    return optionStream(false).filter(Option::isSelected).collect(Collectors.toList());
  }
}
