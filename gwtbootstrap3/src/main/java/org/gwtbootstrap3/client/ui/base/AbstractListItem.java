package org.gwtbootstrap3.client.ui.base;

/*
 * #%L
 * GwtBootstrap3
 * %%
 * Copyright (C) 2016 GwtBootstrap3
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
import com.google.gwt.user.client.ui.HasEnabled;
import org.gwtbootstrap3.client.ui.base.helper.StyleHelper;
import org.gwtbootstrap3.client.ui.base.mixin.ActiveMixin;
import org.gwtbootstrap3.client.ui.base.mixin.EnabledMixin;
import org.gwtbootstrap3.client.ui.base.mixin.IdMixin;
import org.gwtbootstrap3.client.ui.constants.DeviceSize;
import org.gwtbootstrap3.client.ui.constants.Styles;

/**
 * Base class for list items.
 *
 * @author Sven Jacobs
 * @author Joshua Godi
 * @see org.gwtbootstrap3.client.ui.ListItem
 * @see org.gwtbootstrap3.client.ui.AnchorListItem
 */
public abstract class AbstractListItem extends ComplexWidget implements HasEnabled, HasFloat, HasActive, HasResponsiveness, HasId {

  protected final ActiveMixin<AbstractListItem> activeMixin = new ActiveMixin<>(this);
  protected final IdMixin<AbstractListItem> idMixin = new IdMixin<>(this);
  protected final EnabledMixin<AbstractListItem> enabledMixin = new EnabledMixin<>(this);

  protected AbstractListItem() {
    setElement(Document.get().createLIElement());
  }

  @Override
  public void setEnabled(boolean enabled) {
    enabledMixin.setEnabled(enabled);
  }

  @Override
  public boolean isEnabled() {
    return enabledMixin.isEnabled();
  }

  @Override
  public void setActive(boolean active) {
    activeMixin.setActive(active);
  }

  @Override
  public boolean isActive() {
    return activeMixin.isActive();
  }

  @Override
  public void setVisibleOn(DeviceSize deviceSize) {
    StyleHelper.setVisibleOn(this, deviceSize);
  }

  @Override
  public void setHiddenOn(DeviceSize deviceSize) {
    StyleHelper.setHiddenOn(this, deviceSize);
  }

  @Override
  public void setId(String id) {
    idMixin.setId(id);
  }

  @Override
  public String getId() {
    return idMixin.getId();
  }

  public void setInline(boolean inline) {
    StyleHelper.toggleStyleName(this, inline, Styles.LIST_INLINE_ITEM);
  }

  public boolean isInline() {
    return StyleHelper.containsStyle(Styles.LIST_INLINE_ITEM, getStyleName());
  }
}
