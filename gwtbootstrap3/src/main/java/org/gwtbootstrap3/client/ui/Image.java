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

import com.google.gwt.resources.client.ImageResource;
import com.google.gwt.safehtml.shared.SafeUri;
import org.gwtbootstrap3.client.ui.base.HasFloat;
import org.gwtbootstrap3.client.ui.base.HasResponsiveness;
import org.gwtbootstrap3.client.ui.base.HasSpacing;
import org.gwtbootstrap3.client.ui.base.HasTheme;
import org.gwtbootstrap3.client.ui.base.HasType;
import org.gwtbootstrap3.client.ui.base.helper.StyleHelper;
import org.gwtbootstrap3.client.ui.base.mixin.FloatMixin;
import org.gwtbootstrap3.client.ui.constants.DeviceSize;
import org.gwtbootstrap3.client.ui.constants.Float;
import org.gwtbootstrap3.client.ui.constants.ImageType;
import org.gwtbootstrap3.client.ui.constants.Margin;
import org.gwtbootstrap3.client.ui.constants.Padding;
import org.gwtbootstrap3.client.ui.constants.Styles;
import org.gwtbootstrap3.client.ui.constants.Theme;

/**
 * @author Joshua Godi
 */
public class Image extends com.google.gwt.user.client.ui.Image
    implements HasType<ImageType>, HasResponsiveness, HasFloat, HasSpacing, HasTheme {

  private final FloatMixin<Image> floatMixin = new FloatMixin<>(this);

  public Image() {
    setStyleName("");
  }

  public Image(ImageResource resource) {
    super(resource);
    setStyleName("");
  }

  public Image(SafeUri url, int left, int top, int width, int height) {
    super(url, left, top, width, height);
    setStyleName("");
  }

  public Image(SafeUri url) {
    super(url);
    setStyleName("");
  }

  public Image(String url, int left, int top, int width, int height) {
    super(url, left, top, width, height);
    setStyleName("");
  }

  public Image(String url) {
    super(url);
    setStyleName("");
  }

  @Override
  public void setType(ImageType type) {
    StyleHelper.addEnumStyleName(this, type);
  }

  @Override
  public ImageType getType() {
    return ImageType.fromStyleName(getStyleName());
  }

  @Override
  public void setVisibleOn(DeviceSize deviceSize) {
    StyleHelper.setVisibleOn(this, deviceSize);
  }

  @Override
  public void setHiddenOn(DeviceSize deviceSize) {
    StyleHelper.setHiddenOn(this, deviceSize);
  }

  public void setFluid(boolean fluid) {
    StyleHelper.toggleStyleName(this, fluid, Styles.IMG_FLUID);
  }

  @Override
  public void setFloat(Float pull) {
    floatMixin.setFloat(pull);
  }

  @Override
  public Float getFloat() {
    return floatMixin.getFloat();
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
}
