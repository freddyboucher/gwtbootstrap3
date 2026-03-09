package org.gwtbootstrap3.demo.client.application.javascript;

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
import com.google.gwt.dom.client.Document;
import com.google.gwt.uibinder.client.UiBinder;
import com.google.gwt.uibinder.client.UiField;
import com.google.gwt.user.client.ui.Widget;
import org.gwtbootstrap3.client.ui.Button;
import org.gwtbootstrap3.client.ui.Popover;
import org.gwtbootstrap3.client.ui.gwt.Composite;

/**
 * @author Joshua Godi
 */
public class PopoverView extends Composite {
  private static final Binder BINDER = GWT.create(Binder.class);

  @UiField
  Popover forcePopover;
  @UiField
  Button forceShowButton;
  @UiField
  Button forceHideButton;
  @UiField
  Button forceUpdateContentButton;
  @UiField
  Button forceUpdateTitleButton;

  interface Binder extends UiBinder<Widget, PopoverView> {
  }

  public PopoverView() {
    initWidget(BINDER.createAndBindUi(this));

    forceHideButton.addClickHandler(event -> forcePopover.hide());
    forceShowButton.addClickHandler(event -> forcePopover.show());
    forceUpdateContentButton.addClickHandler(event -> forcePopover.setContent(Document.get().createUniqueId()));
    forceUpdateTitleButton.addClickHandler(event -> forcePopover.setTitle(Document.get().createUniqueId()));
  }
}
