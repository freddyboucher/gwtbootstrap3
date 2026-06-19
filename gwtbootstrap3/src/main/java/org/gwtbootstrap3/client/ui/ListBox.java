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

import org.gwtbootstrap3.client.ui.base.HasId;
import org.gwtbootstrap3.client.ui.base.HasSize;
import org.gwtbootstrap3.client.ui.base.HasValidation;
import org.gwtbootstrap3.client.ui.base.helper.StyleHelper;
import org.gwtbootstrap3.client.ui.base.mixin.IdMixin;
import org.gwtbootstrap3.client.ui.constants.InputSize;
import org.gwtbootstrap3.client.ui.constants.Styles;
import org.gwtbootstrap3.client.ui.constants.Validation;

/**
 * Convenience derivation from GWT's ListBox that can have an ID.
 *
 * @author Sven Jacobs
 * @see com.google.gwt.user.client.ui.ListBox
 */
public class ListBox extends com.google.gwt.user.client.ui.ListBox implements HasId, HasSize<InputSize>, HasValidation<Validation> {

  private final IdMixin<ListBox> idMixin = new IdMixin<>(this);

  /**
   * Creates an empty list box in single selection mode.
   */
  public ListBox() {
    setStyleName(Styles.FORM_SELECT);
  }

  /**
   * Creates an empty list box.
   *
   * @param isMultipleSelect specifies if multiple selection is enabled
   * @deprecated use {@link #setMultipleSelect(boolean)} instead.
   */
  @Deprecated
  public ListBox(boolean isMultipleSelect) {
    this();
    setMultipleSelect(isMultipleSelect);
  }

  @Override
  public void setId(String id) {
    idMixin.setId(id);
  }

  @Override
  public String getId() {
    return idMixin.getId();
  }

  @Override
  public void setSize(InputSize size) {
    StyleHelper.addUniqueEnumStyleName(this, InputSize.class, size);
  }

  @Override
  public InputSize getSize() {
    return InputSize.fromStyleName(getStyleName());
  }

  @Override
  public void setValidation(Validation state) {
    StyleHelper.addUniqueEnumStyleName(this, Validation.class, state);
  }

  @Override
  public Validation getValidation() {
    return Validation.fromStyleName(getStyleName());
  }
}
