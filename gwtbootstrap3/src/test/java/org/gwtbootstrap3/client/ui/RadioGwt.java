package org.gwtbootstrap3.client.ui;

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

import com.google.gwt.user.client.ui.RootPanel;
import elemental2.dom.HTMLElement;
import java.util.concurrent.atomic.AtomicBoolean;
import jsinterop.base.Js;

public class RadioGwt extends InputToggleButtonGwt {

  public void testCheckBoxButton0() {
    AtomicBoolean called1 = new AtomicBoolean();
    AtomicBoolean called2 = new AtomicBoolean();
    Radio radio1 = new Radio("name", "label1");
    RootPanel.get().add(radio1);
    Radio radio2 = new Radio("name", "label2");
    RootPanel.get().add(radio2);
    radio1.addValueChangeHandler(event -> {
      assertTrue(event.getValue());
      called1.set(true);
    });
    radio2.addValueChangeHandler(event -> {
      assertTrue(event.getValue());
      called2.set(true);
    });
    Js.<HTMLElement>cast(radio1.getElement().getElementsByTagName("input").getItem(0)).click();
    assertTrue(called1.get());
    assertTrue(radio1.getValue());
    assertFalse(called2.get());
    assertFalse(radio2.getValue());

    Js.<HTMLElement>cast(radio2.getElement().getElementsByTagName("input").getItem(0)).click();
    assertTrue(called1.get());
    assertFalse(radio1.getValue());
    assertTrue(called2.get());
    assertTrue(radio2.getValue());
  }

  public void testCheckBoxButton1() {
    AtomicBoolean called1 = new AtomicBoolean();
    AtomicBoolean called2 = new AtomicBoolean();
    Radio radio1 = new Radio("name", "label1");
    RootPanel.get().add(radio1);
    Radio radio2 = new Radio("name", "label2");
    RootPanel.get().add(radio2);
    radio1.addValueChangeHandler(event -> {
      assertTrue(event.getValue());
      called1.set(true);
    });
    radio2.addValueChangeHandler(event -> {
      assertTrue(event.getValue());
      called2.set(true);
    });
    Js.<HTMLElement>cast(radio1.getElement().getElementsByTagName("span").getItem(0)).click();
    assertTrue(called1.get());
    assertTrue(radio1.getValue());
    assertFalse(called2.get());
    assertFalse(radio2.getValue());

    Js.<HTMLElement>cast(radio2.getElement().getElementsByTagName("span").getItem(0)).click();
    assertTrue(called1.get());
    assertFalse(radio1.getValue());
    assertTrue(called2.get());
    assertTrue(radio2.getValue());
  }
}
