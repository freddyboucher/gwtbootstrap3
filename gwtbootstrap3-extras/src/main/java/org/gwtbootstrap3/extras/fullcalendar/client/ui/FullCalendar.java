package org.gwtbootstrap3.extras.fullcalendar.client.ui;

/*
 * #%L
 * GwtBootstrap3
 * %%
 * Copyright (C) 2013 - 2015 GwtBootstrap3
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

import com.google.gwt.dom.client.Document;
import com.google.gwt.dom.client.Element;
import com.google.gwt.user.client.ui.Widget;
import javax.annotation.Nonnull;
import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsOverlay;
import jsinterop.annotations.JsPackage;
import jsinterop.annotations.JsProperty;
import jsinterop.annotations.JsType;
import jsinterop.base.Any;
import jsinterop.base.JsArrayLike;

public class FullCalendar extends Widget {

  protected final Option option;
  protected Calendar calendar;

  public FullCalendar(@Nonnull Option option) {
    setElement(Document.get().createDivElement());
    this.option = option;
  }

  @Override
  protected void onLoad() {
    super.onLoad();
    calendar = Calendar.create(this, option);
    calendar.render();
  }

  @Override
  protected void onUnload() {
    super.onUnload();
    calendar.destroy();
    calendar = null;
  }

  public Calendar getCalendar() {
    return calendar;
  }

  @JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "FullCalendar.Calendar")
  public static class Calendar implements Any {
    @JsProperty
    public View view;

    @JsConstructor()
    public Calendar(Element element, Object option) {
    }

    @JsOverlay
    public static Calendar create(FullCalendar fullCalendar, Object option) {
      return new Calendar(fullCalendar.getElement(), option);
    }

    public native void render();

    public native void destroy();

    public native void changeView(String viewName, Object dateOrRange);

    public native void setOption(String name, Object value);

    public native void addEvent(Event event);

    public native void unselect();

    public native JsArrayLike<Event> getEvents();

    public native Event getEventById(Object id);
  }
}
