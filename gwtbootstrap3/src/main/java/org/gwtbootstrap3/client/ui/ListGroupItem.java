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

import com.google.gwt.safehtml.shared.SafeHtml;
import org.gwtbootstrap3.client.ui.base.HasActive;
import org.gwtbootstrap3.client.ui.base.HasType;
import org.gwtbootstrap3.client.ui.base.helper.StyleHelper;
import org.gwtbootstrap3.client.ui.base.mixin.ActiveMixin;
import org.gwtbootstrap3.client.ui.constants.ListGroupItemType;
import org.gwtbootstrap3.client.ui.constants.Styles;
import org.gwtbootstrap3.client.ui.gwt.HTMLPanel;

/**
 * @author Joshua Godi
 */
public class ListGroupItem extends HTMLPanel implements HasType<ListGroupItemType>, HasActive {

  private final ActiveMixin<ListGroupItem> activeMixin = new ActiveMixin<>(this);

  public ListGroupItem() {
    this("");
  }

  public ListGroupItem(String html) {
    super("LI", html);
    setStyleName(Styles.LIST_GROUP_ITEM);
  }

  public ListGroupItem(SafeHtml safeHtml) {
    this(safeHtml.asString());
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
  public void setActive(boolean active) {
    activeMixin.setActive(active);
  }

  @Override
  public boolean isActive() {
    return activeMixin.isActive();
  }
}
