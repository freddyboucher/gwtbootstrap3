package org.gwtbootstrap3.client.ui.gwt;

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

import com.google.gwt.dom.client.Element;
import org.gwtbootstrap3.client.ui.base.HasFloat;
import org.gwtbootstrap3.client.ui.base.HasId;
import org.gwtbootstrap3.client.ui.base.HasResponsiveness;
import org.gwtbootstrap3.client.ui.base.helper.StyleHelper;
import org.gwtbootstrap3.client.ui.base.mixin.EnabledMixin;
import org.gwtbootstrap3.client.ui.base.mixin.FloatMixin;
import org.gwtbootstrap3.client.ui.base.mixin.IdMixin;
import org.gwtbootstrap3.client.ui.constants.DeviceSize;
import org.gwtbootstrap3.client.ui.constants.Float;

public abstract class ButtonBase extends com.google.gwt.user.client.ui.ButtonBase implements HasResponsiveness, HasId, HasFloat {

  private final IdMixin<ButtonBase> idMixin = new IdMixin<>(this);
  private final EnabledMixin<ButtonBase> enabledMixin = new EnabledMixin<>(this);
  private final FloatMixin<ButtonBase> floatMixin = new FloatMixin<>(this);

  protected ButtonBase(Element elem) {
    super(elem);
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

  @Override
  public void setFloat(Float _float) {
    floatMixin.setFloat(_float);
  }

  @Override
  public Float getFloat() {
    return floatMixin.getFloat();
  }
}
