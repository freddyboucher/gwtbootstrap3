package org.gwtbootstrap3.demo.client.application.javascript;

/*
 * #%L
 * GwtBootstrap3
 * %%
 * Copyright (C) 2013 - 2014 GwtBootstrap3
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

import com.google.gwt.core.client.GWT;
import com.google.gwt.uibinder.client.UiBinder;
import com.google.gwt.uibinder.client.UiField;
import com.google.gwt.user.client.ui.Widget;
import org.gwtbootstrap3.client.ui.Button;
import org.gwtbootstrap3.client.ui.ButtonNavItem;
import org.gwtbootstrap3.client.ui.gwt.Composite;

/**
 * @author godi
 */
public class TabView extends Composite {
  private static final Binder BINDER = GWT.create(Binder.class);

  @UiField
  ButtonNavItem tab7NavItem;
  @UiField
  ButtonNavItem tab8NavItem;
  @UiField
  ButtonNavItem tab9NavItem;
  @UiField
  Button tab7Button;
  @UiField
  Button tab8Button;
  @UiField
  Button tab9Button;

  interface Binder extends UiBinder<Widget, TabView> {
  }

  public TabView() {
    initWidget(BINDER.createAndBindUi(this));
    tab7Button.addClickHandler(event -> tab7NavItem.showTab());
    tab8Button.addClickHandler(event -> tab8NavItem.showTab());
    tab9Button.addClickHandler(event -> tab9NavItem.showTab());
  }
}
