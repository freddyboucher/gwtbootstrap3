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

public class CheckBoxFormCheckGwt extends InputToggleButtonGwt {

  public void testCheckBoxButton0() {
    AtomicBoolean called = new AtomicBoolean();
    CheckBoxFormCheck formCheck = new CheckBoxFormCheck("label");
    RootPanel.get().add(formCheck);
    formCheck.addValueChangeHandler(event -> {
      assertTrue(event.getValue());
      called.set(true);
    });
    Js.<HTMLElement>cast(formCheck.getInputElem()).click();
    assertTrue(called.get());
  }

  public void testCheckBoxButton1() {
    AtomicBoolean called = new AtomicBoolean();
    CheckBoxFormCheck formCheck = new CheckBoxFormCheck("label");
    formCheck.setValue(true);
    RootPanel.get().add(formCheck);
    formCheck.addValueChangeHandler(event -> {
      assertFalse(event.getValue());
      called.set(true);
    });
    Js.<HTMLElement>cast(formCheck.getInputElem()).click();
    assertTrue(called.get());
  }

  public void testCheckBoxButton2() {
    AtomicBoolean called = new AtomicBoolean();
    CheckBoxFormCheck formCheck = new CheckBoxFormCheck("label");
    RootPanel.get().add(formCheck);
    formCheck.addValueChangeHandler(event -> {
      assertTrue(event.getValue());
      called.set(true);
    });
    Js.<HTMLElement>cast(formCheck.getLabelElem()).click();
    assertTrue(called.get());
  }

  public void testCheckBoxButton3() {
    AtomicBoolean called = new AtomicBoolean();
    CheckBoxFormCheck formCheck = new CheckBoxFormCheck("label");
    formCheck.setValue(true);
    RootPanel.get().add(formCheck);
    formCheck.addValueChangeHandler(event -> {
      assertFalse(event.getValue());
      called.set(true);
    });
    Js.<HTMLElement>cast(formCheck.getLabelElem()).click();
    assertTrue(called.get());
  }
}
