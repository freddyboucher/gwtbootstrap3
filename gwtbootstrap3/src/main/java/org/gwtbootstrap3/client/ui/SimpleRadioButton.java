package org.gwtbootstrap3.client.ui;

/*
 * #%L
 * GwtBootstrap3
 * %%
 * Copyright (C) 2013 - 2014 GwtBootstrap3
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

import com.google.gwt.dom.client.Document;
import com.google.gwt.dom.client.InputElement;
import com.google.gwt.uibinder.client.UiConstructor;
import org.gwtbootstrap3.client.ui.base.HasFloat;
import org.gwtbootstrap3.client.ui.base.HasId;
import org.gwtbootstrap3.client.ui.base.HasResponsiveness;
import org.gwtbootstrap3.client.ui.base.helper.StyleHelper;
import org.gwtbootstrap3.client.ui.base.mixin.EnabledMixin;
import org.gwtbootstrap3.client.ui.base.mixin.FloatMixin;
import org.gwtbootstrap3.client.ui.base.mixin.IdMixin;
import org.gwtbootstrap3.client.ui.constants.DeviceSize;
import org.gwtbootstrap3.client.ui.constants.Float;

/**
 * A simple radio button widget, with no label.
 */
public class SimpleRadioButton extends com.google.gwt.user.client.ui.SimpleRadioButton implements HasResponsiveness, HasId, HasFloat {

  private final IdMixin<SimpleRadioButton> idMixin = new IdMixin<>(this);
  private final FloatMixin<SimpleRadioButton> pullMixin = new FloatMixin<>(this);
  private final EnabledMixin<SimpleRadioButton> enabledMixin = new EnabledMixin<>(this);

  /**
   * Creates a new radio associated with a particular group name. All radio
   * buttons associated with the same group name belong to a
   * mutually-exclusive set.
   * <p>
   * RadioFormCheck buttons are grouped by their name attribute, so changing their name
   * using the setName() method will also change their associated group.
   *
   * @param name the group name with which to associate the radio button
   */
  @UiConstructor
  public SimpleRadioButton(String name) {
    this(Document.get().createRadioInputElement(name));
  }

  /**
   * This constructor may be used by subclasses to explicitly use an existing
   * element. This element must be an &lt;input&gt; element whose type is
   * 'radio'.
   *
   * @param element the element to be used
   */
  protected SimpleRadioButton(InputElement element) {
    super(element);
  }

  @Override
  public void setEnabled(boolean enabled) {
    enabledMixin.setEnabled(enabled);
  }

  @Override
  public boolean isEnabled() {
    return enabledMixin.isEnabled();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setId(String id) {
    idMixin.setId(id);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getId() {
    return idMixin.getId();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setVisibleOn(DeviceSize deviceSize) {
    StyleHelper.setVisibleOn(this, deviceSize);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setHiddenOn(DeviceSize deviceSize) {
    StyleHelper.setHiddenOn(this, deviceSize);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setFloat(Float pull) {
    pullMixin.setFloat(pull);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public Float getFloat() {
    return pullMixin.getFloat();
  }
}
