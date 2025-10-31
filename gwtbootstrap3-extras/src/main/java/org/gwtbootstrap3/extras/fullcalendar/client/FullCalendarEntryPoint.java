package org.gwtbootstrap3.extras.fullcalendar.client;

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

import com.google.gwt.core.client.EntryPoint;
import elemental2.dom.DomGlobal;
import jsinterop.base.Js;
import org.gwtbootstrap3.client.GwtBootstrap3EntryPoint;

public class FullCalendarEntryPoint implements EntryPoint {

  @Override
  public void onModuleLoad() {
    if (Js.asPropertyMap(DomGlobal.window).get("FullCalendar") == null) {
      GwtBootstrap3EntryPoint.addScript("fullcalendar-6.1.19.min.cache.js", false);
      GwtBootstrap3EntryPoint.addScript("locales-all-6.1.19.global.min.cache.js", true);
    }
  }
}
