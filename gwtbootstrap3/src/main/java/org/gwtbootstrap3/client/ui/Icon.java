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

import com.google.gwt.dom.client.Document;
import com.google.gwt.event.dom.client.ClickEvent;
import com.google.gwt.event.dom.client.ClickHandler;
import com.google.gwt.event.dom.client.HasClickHandlers;
import com.google.gwt.event.shared.HandlerRegistration;
import com.google.gwt.uibinder.client.UiConstructor;
import org.gwtbootstrap3.client.ui.base.ComplexWidget;
import org.gwtbootstrap3.client.ui.base.HasSize;
import org.gwtbootstrap3.client.ui.base.HasTextColor;
import org.gwtbootstrap3.client.ui.base.HasType;
import org.gwtbootstrap3.client.ui.base.helper.StyleHelper;
import org.gwtbootstrap3.client.ui.constants.ElementTags;
import org.gwtbootstrap3.client.ui.constants.IconFlip;
import org.gwtbootstrap3.client.ui.constants.IconSize;
import org.gwtbootstrap3.client.ui.constants.IconType;
import org.gwtbootstrap3.client.ui.constants.Styles;
import org.gwtbootstrap3.client.ui.constants.TextColor;

/**
 * Simple put, an icon.
 *
 * @author Sven Jacobs
 * @see IconType
 * @see IconSize
 */
public class Icon extends ComplexWidget implements HasType<IconType>, HasSize<IconSize>, HasTextColor, HasClickHandlers {

  public Icon() {
    setElement(Document.get().createElement(ElementTags.I));
    addStyleName(Styles.BOOTSTRAP_ICON_BASE);
  }

  @UiConstructor
  public Icon(IconType type) {
    this();
    setType(type);
  }

  @Override
  public void setType(IconType type) {
    StyleHelper.addUniqueEnumStyleName(this, IconType.class, type);
  }

  @Override
  public IconType getType() {
    return IconType.fromStyleName(getStyleName());
  }

  public void setFlip(IconFlip iconFlip) {
    if (iconFlip == null) {
      return;
    }

    StyleHelper.addUniqueEnumStyleName(this, IconFlip.class, iconFlip);
  }

  public IconFlip getFlip() {
    return IconFlip.fromStyleName(getStyleName());
  }

  @Override
  public void setSize(IconSize iconSize) {
    StyleHelper.addUniqueEnumStyleName(this, IconSize.class, iconSize);
  }

  @Override
  public IconSize getSize() {
    return IconSize.fromStyleName(getStyleName());
  }

  @Override
  public void setTextColor(TextColor textColor) {
    StyleHelper.addUniqueEnumStyleName(this, TextColor.class, textColor);
  }

  @Override
  public TextColor getTextColor() {
    return TextColor.fromStyleName(getStyleName());
  }

  @Override
  public HandlerRegistration addClickHandler(ClickHandler handler) {
    return addDomHandler(handler, ClickEvent.getType());
  }
}
