package org.gwtbootstrap3.demo.client;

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

import com.google.gwt.core.client.EntryPoint;
import com.google.gwt.core.client.GWT;
import com.google.gwt.user.client.Window;
import com.google.web.bindery.event.shared.UmbrellaException;
import org.gwtbootstrap3.client.GwtBootstrap3EntryPoint;
import org.gwtbootstrap3.client.shared.js.JQuery;
import org.gwtbootstrap3.demo.client.application.ApplicationModule;

/**
 * @author Sven Jacobs
 */
public class GwtBootstrap3DemoEntryPoint implements EntryPoint {

  public static final JQuery INSTANCE = JQuery.jQuery;

  @Override
  public void onModuleLoad() {
    GWT.setUncaughtExceptionHandler(e -> {
      while (e instanceof UmbrellaException) {
        e = e.getCause();
      }
      GWT.log(e.getMessage(), e);
      Window.alert(e.getMessage());
    });
    GwtBootstrap3EntryPoint.addScript("prettify.js", true);

    GwtBootstrap3EntryPoint.addReadyHandler(event -> new ApplicationModule().setupRootPanel(), true);
  }
}
