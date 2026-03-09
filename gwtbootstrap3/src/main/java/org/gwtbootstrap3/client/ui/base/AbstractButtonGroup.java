package org.gwtbootstrap3.client.ui.base;

/*
 * #%L
 * GwtBootstrap3
 * %%
 * Copyright (C) 2013 - 2015 GwtBootstrap3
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

import com.google.gwt.user.client.ui.HasName;
import com.google.gwt.user.client.ui.Widget;
import org.gwtbootstrap3.client.ui.base.helper.StyleHelper;
import org.gwtbootstrap3.client.ui.base.mixin.DataToggleMixin;
import org.gwtbootstrap3.client.ui.constants.ButtonGroupSize;
import org.gwtbootstrap3.client.ui.constants.DeviceSize;
import org.gwtbootstrap3.client.ui.constants.Styles;
import org.gwtbootstrap3.client.ui.constants.Toggle;
import org.gwtbootstrap3.client.ui.gwt.FlowPanel;

/**
 * Abstract base class for button groups.
 *
 * @author Sven Jacobs
 * @author Joshua Godi
 * @see org.gwtbootstrap3.client.ui.ButtonGroup
 * @see org.gwtbootstrap3.client.ui.VerticalButtonGroup
 */
public abstract class AbstractButtonGroup extends FlowPanel
    implements HasName, HasSize<ButtonGroupSize>, HasDataToggle, HasFloat, HasResponsiveness {

  private final DataToggleMixin<AbstractButtonGroup> toggleMixin = new DataToggleMixin<>(this);
  private String name;

  protected AbstractButtonGroup(String styleName) {
    setStyleName(styleName);
  }

  /**
   * Convenience method that will set the name of all child widgets that can have a name
   *
   * @param name Name of group
   * @see #add(Widget)
   */
  @Override
  public void setName(String name) {
    this.name = name;

    if (name == null) {
      return;
    }

    for (Widget w : getChildren()) {
      if (w instanceof HasName) {
        ((HasName) w).setName(name);
      }
    }
  }

  @Override
  public String getName() {
    return name;
  }

  @Override
  public void setSize(ButtonGroupSize size) {
    StyleHelper.addUniqueEnumStyleName(this, ButtonGroupSize.class, size);
  }

  @Override
  public ButtonGroupSize getSize() {
    return ButtonGroupSize.fromStyleName(getStyleName());
  }

  @Override
  public void setDataToggle(Toggle toggle) {
    toggleMixin.setDataToggle(toggle);
  }

  @Override
  public Toggle getDataToggle() {
    return toggleMixin.getDataToggle();
  }

  @Override
  public void setVisibleOn(DeviceSize deviceSize) {
    StyleHelper.setVisibleOn(this, deviceSize);
  }

  @Override
  public void setHiddenOn(DeviceSize deviceSize) {
    StyleHelper.setHiddenOn(this, deviceSize);
  }

  /**
   * Makes this a "drop up" container for dropdown menus where the menu opens upwards.
   *
   * @param dropup display up or not
   */
  public void setDropup(boolean dropup) {
    setStyleName(Styles.DROPUP, dropup);
  }

  @Override
  public void add(Widget w) {
    super.add(w);

    if (name == null) {
      return;
    }

    // Add group's name to child widgets that can have a name
    if (w instanceof HasName) {
      ((HasName) w).setName(name);
    }
  }
}
