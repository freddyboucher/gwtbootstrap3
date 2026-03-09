package org.gwtbootstrap3.client.ui.gwt;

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

import com.google.gwt.dom.client.Style;
import com.google.gwt.safehtml.shared.SafeHtml;
import com.google.gwt.safehtml.shared.SafeHtmlUtils;
import com.google.gwt.safehtml.shared.annotations.IsSafeHtml;
import com.google.gwt.user.client.ui.Widget;
import elemental2.dom.HTMLElement;
import java.util.List;
import jsinterop.base.Js;
import org.gwtbootstrap3.client.ui.base.HasContextualBackground;
import org.gwtbootstrap3.client.ui.base.HasDataSpy;
import org.gwtbootstrap3.client.ui.base.HasDataTarget;
import org.gwtbootstrap3.client.ui.base.HasFloat;
import org.gwtbootstrap3.client.ui.base.HasId;
import org.gwtbootstrap3.client.ui.base.HasInlineStyle;
import org.gwtbootstrap3.client.ui.base.HasResponsiveness;
import org.gwtbootstrap3.client.ui.base.HasSpacing;
import org.gwtbootstrap3.client.ui.base.HasTextBgColor;
import org.gwtbootstrap3.client.ui.base.HasTheme;
import org.gwtbootstrap3.client.ui.base.helper.StyleHelper;
import org.gwtbootstrap3.client.ui.base.mixin.DataSpyMixin;
import org.gwtbootstrap3.client.ui.base.mixin.DataTargetMixin;
import org.gwtbootstrap3.client.ui.base.mixin.FloatMixin;
import org.gwtbootstrap3.client.ui.base.mixin.IdMixin;
import org.gwtbootstrap3.client.ui.constants.ContextualBackground;
import org.gwtbootstrap3.client.ui.constants.DeviceSize;
import org.gwtbootstrap3.client.ui.constants.Float;
import org.gwtbootstrap3.client.ui.constants.Margin;
import org.gwtbootstrap3.client.ui.constants.Padding;
import org.gwtbootstrap3.client.ui.constants.Spy;
import org.gwtbootstrap3.client.ui.constants.TextBgColor;
import org.gwtbootstrap3.client.ui.constants.Theme;

/**
 * @author Sven Jacobs
 * @author Grant Slender
 * @author David Buhler
 */
public class HTMLPanel extends com.google.gwt.user.client.ui.HTMLPanel
    implements HasId, HasDataSpy, HasDataTarget, HasResponsiveness, HasInlineStyle, HasContextualBackground, HasSpacing, HasTextBgColor,
    HasTheme, HasFloat {

  private final DataSpyMixin<HTMLPanel> spyMixin = new DataSpyMixin<>(this);
  private final DataTargetMixin<HTMLPanel> targetMixin = new DataTargetMixin<>(this);
  private final IdMixin<HTMLPanel> idMixin = new IdMixin<>(this);
  private final FloatMixin<HTMLPanel> floatMixin = new FloatMixin<>(this);

  public HTMLPanel(@IsSafeHtml String html) {
    super(html);
  }

  public HTMLPanel(SafeHtml safeHtml) {
    super(safeHtml);
  }

  public HTMLPanel(String tag, @IsSafeHtml String html) {
    super(tag, html);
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
  public void setDataSpy(Spy spy) {
    spyMixin.setDataSpy(spy);
  }

  @Override
  public Spy getDataSpy() {
    return spyMixin.getDataSpy();
  }

  @Override
  public void setDataTargetWidgets(List<Widget> widgets) {
    targetMixin.setDataTargetWidgets(widgets);
  }

  @Override
  public void setDataTargetWidget(Widget widget) {
    targetMixin.setDataTargetWidget(widget);
  }

  @Override
  public void setDataTarget(String dataTarget) {
    targetMixin.setDataTarget(dataTarget);
  }

  @Override
  public String getDataTarget() {
    return targetMixin.getDataTarget();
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
  public void setMarginTop(double margin) {
    getElement().getStyle().setMarginTop(margin, Style.Unit.PX);
  }

  @Override
  public void setMarginLeft(double margin) {
    getElement().getStyle().setMarginLeft(margin, Style.Unit.PX);
  }

  @Override
  public void setMarginRight(double margin) {
    getElement().getStyle().setMarginRight(margin, Style.Unit.PX);
  }

  @Override
  public void setMarginBottom(double margin) {
    getElement().getStyle().setMarginBottom(margin, Style.Unit.PX);
  }

  @Override
  public void setPaddingTop(double padding) {
    getElement().getStyle().setPaddingTop(padding, Style.Unit.PX);
  }

  @Override
  public void setPaddingLeft(double padding) {
    getElement().getStyle().setPaddingLeft(padding, Style.Unit.PX);
  }

  @Override
  public void setPaddingRight(double padding) {
    getElement().getStyle().setPaddingRight(padding, Style.Unit.PX);
  }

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
  public void setContextualBackground(ContextualBackground contextualBackground) {
    StyleHelper.addUniqueEnumStyleName(this, ContextualBackground.class, contextualBackground);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public ContextualBackground getContextualBackground() {
    return ContextualBackground.fromStyleName(getStyleName());
  }

  public void setHTML(String html) {
    clear();
    getElement().setInnerHTML(html);
  }

  public void setHTML(SafeHtml html) {
    setHTML(html.asString());
  }

  public void setText(String text) {
    setHTML(text != null ? SafeHtmlUtils.htmlEscape(text) : null);
  }

  public String getText() {
    return getElement().getInnerText();
  }

  public HTMLElement asHTMLElement() {
    return Js.cast(getElement());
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
  public void setTextBgColor(TextBgColor textBgColor) {
    StyleHelper.addUniqueEnumStyleName(this, TextBgColor.class, textBgColor);
  }

  @Override
  public TextBgColor getTextBgColor() {
    return TextBgColor.fromStyleName(getStyleName());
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
  public void setFloat(Float _float) {
    floatMixin.setFloat(_float);
  }

  @Override
  public Float getFloat() {
    return floatMixin.getFloat();
  }
}
