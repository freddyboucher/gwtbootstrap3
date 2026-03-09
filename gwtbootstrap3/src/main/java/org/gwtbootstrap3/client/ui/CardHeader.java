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

import com.google.gwt.uibinder.client.UiConstructor;
import com.google.gwt.user.client.ui.HasText;
import com.google.gwt.user.client.ui.HasWidgets;
import com.google.gwt.user.client.ui.Widget;
import java.util.List;
import org.gwtbootstrap3.client.ui.base.ComplexWidget;
import org.gwtbootstrap3.client.ui.base.HasDataParent;
import org.gwtbootstrap3.client.ui.base.HasDataTarget;
import org.gwtbootstrap3.client.ui.base.HasDataToggle;
import org.gwtbootstrap3.client.ui.base.mixin.DataParentMixin;
import org.gwtbootstrap3.client.ui.base.mixin.DataTargetMixin;
import org.gwtbootstrap3.client.ui.base.mixin.DataToggleMixin;
import org.gwtbootstrap3.client.ui.constants.HeadingSize;
import org.gwtbootstrap3.client.ui.constants.Styles;
import org.gwtbootstrap3.client.ui.constants.Toggle;
import org.gwtbootstrap3.client.ui.html.Text;

/**
 * @author Joshua Godi
 */
public class CardHeader extends ComplexWidget implements HasWidgets, HasText, HasDataToggle, HasDataTarget, HasDataParent {
  private final DataParentMixin<CardHeader> parentMixin = new DataParentMixin<>(this);
  private final DataTargetMixin<CardHeader> targetMixin = new DataTargetMixin<>(this);
  private final DataToggleMixin<CardHeader> toggleMixin = new DataToggleMixin<>(this);
  private final Text text = new Text();

  @UiConstructor
  public CardHeader(HeadingSize size) {
    setElement(size.createElement());
    setStyleName(Styles.CARD_HEADER);
  }

  public CardHeader() {
    this(HeadingSize.DIV);
  }

  public CardHeader(HeadingSize size, String text) {
    this(size);
    setText(text);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getText() {
    return text.getText();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setText(String text) {
    this.text.setText(text);
    insert(this.text, 0);
  }

  @Override
  public void setDataTargetWidgets(List<Widget> widgets) {
    targetMixin.setDataTargetWidgets(widgets);
  }

  @Override
  public void setDataTargetWidget(Widget widget) {
    targetMixin.setDataTargetWidget(widget);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setDataTarget(String dataTarget) {
    targetMixin.setDataTarget(dataTarget);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getDataTarget() {
    return targetMixin.getDataTarget();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setDataToggle(Toggle toggle) {
    toggleMixin.setDataToggle(toggle);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public Toggle getDataToggle() {
    return toggleMixin.getDataToggle();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setDataParent(String dataParent) {
    parentMixin.setDataParent(dataParent);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getDataParent() {
    return parentMixin.getDataParent();
  }
}
