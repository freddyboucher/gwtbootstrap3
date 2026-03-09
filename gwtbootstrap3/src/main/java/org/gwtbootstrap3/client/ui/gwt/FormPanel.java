package org.gwtbootstrap3.client.ui.gwt;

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

import com.google.gwt.dom.client.Element;
import com.google.gwt.user.client.ui.NamedFrame;
import org.gwtbootstrap3.client.ui.base.HasFloat;
import org.gwtbootstrap3.client.ui.base.HasId;
import org.gwtbootstrap3.client.ui.base.HasResponsiveness;
import org.gwtbootstrap3.client.ui.base.HasSpacing;
import org.gwtbootstrap3.client.ui.base.HasTextBgColor;
import org.gwtbootstrap3.client.ui.base.HasTheme;
import org.gwtbootstrap3.client.ui.base.helper.StyleHelper;
import org.gwtbootstrap3.client.ui.base.mixin.FloatMixin;
import org.gwtbootstrap3.client.ui.base.mixin.IdMixin;
import org.gwtbootstrap3.client.ui.constants.DeviceSize;
import org.gwtbootstrap3.client.ui.constants.Float;
import org.gwtbootstrap3.client.ui.constants.Margin;
import org.gwtbootstrap3.client.ui.constants.Padding;
import org.gwtbootstrap3.client.ui.constants.TextBgColor;
import org.gwtbootstrap3.client.ui.constants.Theme;

public class FormPanel extends com.google.gwt.user.client.ui.FormPanel
    implements HasResponsiveness, HasId, HasFloat, HasSpacing, HasTheme, HasTextBgColor {

  private final IdMixin<FormPanel> idMixin = new IdMixin<>(this);
  private final FloatMixin<FormPanel> floatMixin = new FloatMixin<>(this);

  public FormPanel() {
  }

  public FormPanel(Element element, boolean createIFrame) {
    super(element, createIFrame);
  }

  public FormPanel(Element element) {
    super(element);
  }

  public FormPanel(NamedFrame frameTarget) {
    super(frameTarget);
  }

  public FormPanel(String target) {
    super(target);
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
  public void setVisibleOn(DeviceSize deviceSize) {
    StyleHelper.setVisibleOn(this, deviceSize);
  }

  @Override
  public void setHiddenOn(DeviceSize deviceSize) {
    StyleHelper.setHiddenOn(this, deviceSize);
  }

  @Override
  public void setMargin(Margin margin) {
    StyleHelper.addEnumStyleName(this, margin);
  }

  @Override
  public void setPadding(Padding padding) {
    StyleHelper.addEnumStyleName(this, padding);
  }

  @Override
  public void setTheme(Theme theme) {
    if (theme != null) {
      getElement().setAttribute("data-bs-theme", theme.getValue());
    } else {
      getElement().removeAttribute("data-bs-theme");
    }
  }

  @Override
  public void setTextBgColor(TextBgColor textBgColor) {
    StyleHelper.addUniqueEnumStyleName(this, TextBgColor.class, textBgColor);
  }

  @Override
  public TextBgColor getTextBgColor() {
    return TextBgColor.fromStyleName(getStyleName());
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
