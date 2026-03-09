package org.gwtbootstrap3.demo.client.application;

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

import com.google.gwt.core.client.GWT;
import com.google.gwt.uibinder.client.UiBinder;
import com.google.gwt.uibinder.client.UiField;
import com.google.gwt.user.client.ui.SimplePanel;
import com.google.gwt.user.client.ui.Widget;
import elemental2.dom.DomGlobal;
import elemental2.dom.HTMLStyleElement;
import org.gwtbootstrap3.client.ui.DropdownItem;
import org.gwtbootstrap3.client.ui.NavbarCollapse;
import org.gwtbootstrap3.client.ui.gwt.Composite;

/**
 * @author Joshua Godi
 */
public class ApplicationView extends Composite {
  private static final Binder BINDER = GWT.create(Binder.class);

  @UiField
  SimplePanel contentContainer;
  @UiField
  NavbarCollapse navbarCollapse;
  @UiField
  DropdownItem lightItem;
  @UiField
  DropdownItem darkItem;

  public NavbarCollapse getNavbarCollapse() {
    return navbarCollapse;
  }

  interface Binder extends UiBinder<Widget, ApplicationView> {
  }

  public ApplicationView() {
    initWidget(BINDER.createAndBindUi(this));
    HTMLStyleElement style = (HTMLStyleElement) DomGlobal.document.createElement("style");
    style.type = "text/css";
    style.innerHTML = ".prettyprint{background-color:white;}";

    lightItem.addClickHandler(event -> {
      DomGlobal.document.body.setAttribute("data-bs-theme", "light");
      style.remove();
    });
    darkItem.addClickHandler(event -> {
      DomGlobal.document.body.setAttribute("data-bs-theme", "dark");
      DomGlobal.document.head.appendChild(style);
    });
  }

  public void setView(Widget slot) {
    contentContainer.setWidget(slot);
  }
}