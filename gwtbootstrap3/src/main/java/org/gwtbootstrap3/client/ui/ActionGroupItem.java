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

import com.google.gwt.dom.client.AnchorElement;
import com.google.gwt.dom.client.Document;
import com.google.gwt.event.dom.client.ClickEvent;
import com.google.gwt.event.dom.client.ClickHandler;
import com.google.gwt.event.dom.client.DoubleClickEvent;
import com.google.gwt.event.dom.client.DoubleClickHandler;
import com.google.gwt.event.dom.client.HasClickHandlers;
import com.google.gwt.event.dom.client.HasDoubleClickHandlers;
import com.google.gwt.event.shared.HandlerRegistration;
import com.google.gwt.user.client.History;
import com.google.gwt.user.client.ui.HasEnabled;
import com.google.gwt.user.client.ui.HasText;
import com.google.gwt.user.client.ui.HasWidgets;
import org.gwtbootstrap3.client.ui.base.ComplexWidget;
import org.gwtbootstrap3.client.ui.base.HasActive;
import org.gwtbootstrap3.client.ui.base.HasHref;
import org.gwtbootstrap3.client.ui.base.HasTargetHistoryToken;
import org.gwtbootstrap3.client.ui.base.HasType;
import org.gwtbootstrap3.client.ui.base.helper.StyleHelper;
import org.gwtbootstrap3.client.ui.base.mixin.ActiveMixin;
import org.gwtbootstrap3.client.ui.base.mixin.EnabledMixin;
import org.gwtbootstrap3.client.ui.constants.ListGroupItemType;
import org.gwtbootstrap3.client.ui.constants.Styles;
import org.gwtbootstrap3.client.ui.html.Text;

/**
 * @author Joshua Godi
 */
public class ActionGroupItem extends ComplexWidget
    implements HasWidgets, HasText, HasClickHandlers, HasDoubleClickHandlers, HasHref, HasTargetHistoryToken, HasActive,
    HasType<ListGroupItemType>, HasEnabled {

  private final ActiveMixin<ActionGroupItem> activeMixin = new ActiveMixin<>(this);
  private final EnabledMixin<ActionGroupItem> enabledMixin = new EnabledMixin<>(this);

  private final Text text = new Text();

  private String targetHistoryToken;

  public ActionGroupItem(String href) {
    setElement(Document.get().createAnchorElement());
    setStyleName(Styles.LIST_GROUP_ITEM);
    addStyleName(Styles.LIST_GROUP_ITEM_ACTION);
    setHref(href);
    add(text);
  }

  public ActionGroupItem(String text, String href) {
    this(href);
    setText(text);
  }

  public ActionGroupItem() {
    this(EMPTY_HREF);
  }

  @Override
  public HandlerRegistration addClickHandler(ClickHandler handler) {
    return addDomHandler(handler, ClickEvent.getType());
  }

  @Override
  public HandlerRegistration addDoubleClickHandler(DoubleClickHandler handler) {
    return addDomHandler(handler, DoubleClickEvent.getType());
  }

  @Override
  public void setText(String text) {
    this.text.setText(text);
  }

  @Override
  public String getText() {
    return text.getText();
  }

  @Override
  public void setHref(String href) {
    AnchorElement.as(getElement()).setHref(href);
  }

  @Override
  public String getHref() {
    return AnchorElement.as(getElement()).getHref();
  }

  @Override
  public void setTargetHistoryToken(String targetHistoryToken) {
    this.targetHistoryToken = targetHistoryToken;
    String hash = History.encodeHistoryToken(targetHistoryToken);
    setHref("#" + hash);
  }

  @Override
  public String getTargetHistoryToken() {
    return targetHistoryToken;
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
  public void setType(ListGroupItemType type) {
    StyleHelper.addUniqueEnumStyleName(this, ListGroupItemType.class, type);
  }

  @Override
  public ListGroupItemType getType() {
    return ListGroupItemType.fromStyleName(getStyleName());
  }

  @Override
  public boolean isEnabled() {
    return enabledMixin.isEnabled();
  }

  @Override
  public void setEnabled(boolean enabled) {
    enabledMixin.setEnabled(enabled);
  }
}
