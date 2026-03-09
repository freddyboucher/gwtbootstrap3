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

import com.google.gwt.user.client.ui.Widget;
import java.util.List;
import org.gwtbootstrap3.client.ui.base.HasDataTarget;
import org.gwtbootstrap3.client.ui.base.HasFloat;
import org.gwtbootstrap3.client.ui.base.HasResponsiveness;
import org.gwtbootstrap3.client.ui.base.helper.StyleHelper;
import org.gwtbootstrap3.client.ui.constants.DeviceSize;
import org.gwtbootstrap3.client.ui.constants.Styles;
import org.gwtbootstrap3.client.ui.constants.Toggle;
import org.gwtbootstrap3.client.ui.gwt.Composite;
import org.gwtbootstrap3.client.ui.html.Span;

/**
 * Special button to toggle collapsible area of {@link Navbar}.
 *
 * @author Sven Jacobs
 * @author Joshua Godi
 * @see NavbarCollapse
 */
public class NavbarToggler extends Composite implements HasDataTarget, HasResponsiveness, HasFloat {

  private final Button button;

  public NavbarToggler() {
    button = new Button();
    button.setStyleName(Styles.NAVBAR_TOGGLER);
    button.setDataToggle(Toggle.COLLAPSE);
    button.removeStyleName(Styles.DROPDOWN_TOGGLE);

    Span span = new Span();
    span.setStyleName(Styles.NAVBAR_TOGGLER_ICON);
    button.add(span);

    initWidget(button);
  }

  @Override
  public void setDataTargetWidgets(List<Widget> widgets) {
    button.setDataTargetWidgets(widgets);
  }

  @Override
  public void setDataTargetWidget(Widget widget) {
    button.setDataTargetWidget(widget);
  }

  @Override
  public void setDataTarget(String dataTarget) {
    button.setDataTarget(dataTarget);
  }

  @Override
  public String getDataTarget() {
    return button.getDataTarget();
  }

  @Override
  public void setVisibleOn(DeviceSize deviceSize) {
    StyleHelper.setVisibleOn(this, deviceSize);
  }

  @Override
  public void setHiddenOn(DeviceSize deviceSize) {
    StyleHelper.setHiddenOn(this, deviceSize);
  }
}
