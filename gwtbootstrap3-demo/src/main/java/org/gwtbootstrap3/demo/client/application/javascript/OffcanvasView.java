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
import com.google.gwt.uibinder.client.UiBinder;
import com.google.gwt.uibinder.client.UiField;
import com.google.gwt.user.client.ui.FlowPanel;
import com.google.gwt.user.client.ui.Widget;
import org.gwtbootstrap3.client.ui.Button;
import org.gwtbootstrap3.client.ui.Offcanvas;
import org.gwtbootstrap3.client.ui.OffcanvasBody;
import org.gwtbootstrap3.client.ui.constants.OffcanvasPlacement;
import org.gwtbootstrap3.client.ui.gwt.Composite;
import org.gwtbootstrap3.client.ui.html.Paragraph;
import org.gwtbootstrap3.client.ui.html.Span;

public class OffcanvasView extends Composite {
  private static final Binder BINDER = GWT.create(Binder.class);
  @UiField
  Offcanvas eventOffcanvas;
  @UiField
  Button clearLogButton;
  @UiField
  FlowPanel logRow;
  @UiField
  Button createOffcanvas;

  interface Binder extends UiBinder<Widget, OffcanvasView> {
  }

  public OffcanvasView() {
    initWidget(BINDER.createAndBindUi(this));

    clearLogButton.addClickHandler(event -> logRow.clear());

    eventOffcanvas.addHideHandler(evt -> {
      Paragraph logEntry = new Paragraph();
      logEntry.setText("Hide event fired! (UiBinder Offcanvas)");
      logRow.add(logEntry);
    });

    eventOffcanvas.addHiddenHandler(evt -> {
      Paragraph logEntry = new Paragraph();
      logEntry.setText("Hidden event fired! (UiBinder Offcanvas)");
      logRow.add(logEntry);
    });

    eventOffcanvas.addShowHandler(evt -> {
      Paragraph logEntry = new Paragraph();
      logEntry.setText("Show event fired! (UiBinder Offcanvas)");
      logRow.add(logEntry);
    });

    eventOffcanvas.addShownHandler(evt -> {
      Paragraph logEntry = new Paragraph();
      logEntry.setText("Shown event fired! (UiBinder Offcanvas)");
      logRow.add(logEntry);
    });

    createOffcanvas.addClickHandler(event -> {
      Offcanvas offcanvas = new Offcanvas();
      offcanvas.setPlacement(OffcanvasPlacement.END);
      offcanvas.setTitle("Java Created Offcanvas");
      offcanvas.setClosable(true);
      offcanvas.setRemoveOnHide(true);

      offcanvas.addHideHandler(evt -> {
        Paragraph logEntry = new Paragraph();
        logEntry.setText("Hide event fired! (Java Created Offcanvas)");
        logRow.add(logEntry);
      });

      offcanvas.addHiddenHandler(evt -> {
        Paragraph logEntry = new Paragraph();
        logEntry.setText("Hidden event fired! (Java Created Offcanvas)");
        logRow.add(logEntry);
      });

      offcanvas.addShowHandler(evt -> {
        Paragraph logEntry = new Paragraph();
        logEntry.setText("Show event fired! (Java Created Offcanvas)");
        logRow.add(logEntry);
      });

      offcanvas.addShownHandler(evt -> {
        Paragraph logEntry = new Paragraph();
        logEntry.setText("Shown event fired! (Java Created Offcanvas)");
        logRow.add(logEntry);
      });

      OffcanvasBody offcanvasBody = new OffcanvasBody();
      offcanvasBody.add(new Span("Create in Java Code!"));

      offcanvas.add(offcanvasBody);

      offcanvas.show();
    });
  }
}
