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

import com.google.gwt.dom.client.Element;
import com.google.gwt.dom.client.Style;
import com.google.gwt.user.client.DOM;
import com.google.gwt.user.client.ui.ComplexPanel;
import com.google.gwt.user.client.ui.Widget;
import elemental2.dom.HTMLElement;
import jsinterop.base.Js;
import org.gwtbootstrap3.client.ui.base.helper.StyleHelper;
import org.gwtbootstrap3.client.ui.base.mixin.FloatMixin;
import org.gwtbootstrap3.client.ui.base.mixin.IdMixin;
import org.gwtbootstrap3.client.ui.constants.DeviceSize;
import org.gwtbootstrap3.client.ui.constants.Float;
import org.gwtbootstrap3.client.ui.constants.Margin;
import org.gwtbootstrap3.client.ui.constants.Padding;
import org.gwtbootstrap3.client.ui.constants.TextBgColor;
import org.gwtbootstrap3.client.ui.constants.Theme;
import org.gwtbootstrap3.client.ui.html.Text;

/**
 * Base class for widgets that contain further widgets.
 *
 * @author Sven Jacobs
 */
public class ComplexWidget extends ComplexPanel
    implements HasId, HasResponsiveness, HasInlineStyle, HasFloat, HasSpacing, HasTheme, HasTextBgColor {
  private final IdMixin<ComplexWidget> idMixin = new IdMixin<>(this);
  private final FloatMixin<ComplexWidget> floatMixin = new FloatMixin<>(this);

  /**
   * {@inheritDoc}
   */
  @Override
  public void add(Widget child) {
    add(child, (Element) getElement());
  }

  /**
   * Inserts a widget at a specific index
   *
   * @param child       - widget to be inserted
   * @param beforeIndex - index for the widget
   */
  public void insert(Widget child, int beforeIndex) {
    insert(child, (Element) getElement(), beforeIndex, true);
  }

  @Override
  @Deprecated
  protected void insert(Widget child, com.google.gwt.user.client.Element container, int beforeIndex, boolean domInsert) {
    // Validate index; adjust if the widget is already a child of this panel.
    beforeIndex = adjustIndex(child, beforeIndex);

    // Detach new child.
    child.removeFromParent();

    // Logical attach.
    getChildren().insert(child, beforeIndex);

    // Physical attach.
    if (domInsert) {
      // NOTE (issue #477): DO NOT call DOM.insertChild() to correctly handle
      // text nodes insertion according to the logical child widgets order.
      // Calling DOM.insertChild(container, TEXT_NODE, beforeIndex) will
      // always append the text node at the last position.
      //DOM.insertChild(container, child.getElement(), beforeIndex);
      Widget beforeWidget = getChildren().size() > beforeIndex + 1 ? getChildren().get(beforeIndex + 1) : null;
      if (beforeWidget == null) {
        // Append to last position
        DOM.appendChild(container, child.getElement());
      } else {
        // Insert before the node of beforeWidget
        container.insertBefore(child.getElement(), beforeWidget.getElement());
      }
    } else {
      DOM.appendChild(container, child.getElement());
    }

    // Adopt.
    adopt(child);
  }

  /**
   * <p><b>
   * Overrides the remove(Widget) method to avoid potential NPE when
   * removing a {@link Text} node which is not supposed to be a
   * "widget" in GWT.
   * </b></p>
   * {@inheritDoc}
   */
  @Override
  public boolean remove(Widget w) {
    // Validate.
    if (w.getParent() != this) {
      return false;
    }
    // Orphan.
    try {
      orphan(w);
    } finally {
      // Physical detach.
      Element elem = w.getElement();
      // NOTE (issue #486): DO NOT call DOM.getParent() to correctly handle
      // text node removing. Calling DOM.getParent(TEXT_NODE) will throw a
      // NPE exception.
      //DOM.getParent(elem).removeChild(elem);
      elem.removeFromParent();

      // Logical detach.
      getChildren().remove(w);
    }
    return true;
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
  public void setMarginTop(double margin) {
    getElement().getStyle().setMarginTop(margin, Style.Unit.PX);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setMarginLeft(double margin) {
    getElement().getStyle().setMarginLeft(margin, Style.Unit.PX);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setMarginRight(double margin) {
    getElement().getStyle().setMarginRight(margin, Style.Unit.PX);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setMarginBottom(double margin) {
    getElement().getStyle().setMarginBottom(margin, Style.Unit.PX);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setPaddingTop(double padding) {
    getElement().getStyle().setPaddingTop(padding, Style.Unit.PX);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setPaddingLeft(double padding) {
    getElement().getStyle().setPaddingLeft(padding, Style.Unit.PX);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setPaddingRight(double padding) {
    getElement().getStyle().setPaddingRight(padding, Style.Unit.PX);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setPaddingBottom(double padding) {
    getElement().getStyle().setPaddingBottom(padding, Style.Unit.PX);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setColor(String color) {
    getElement().getStyle().setColor(color);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setFloat(Float pull) {
    floatMixin.setFloat(pull);
  }

  /**
   * {@inheritDoc}
   */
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

  public HTMLElement asHTMLElement() {
    return Js.cast(getElement());
  }

  @Override
  public void setTextBgColor(TextBgColor textBgColor) {
    StyleHelper.addUniqueEnumStyleName(this, TextBgColor.class, textBgColor);
  }

  @Override
  public TextBgColor getTextBgColor() {
    return TextBgColor.fromStyleName(getStyleName());
  }
}
