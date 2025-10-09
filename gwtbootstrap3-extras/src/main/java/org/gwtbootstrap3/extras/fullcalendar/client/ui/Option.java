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

import com.google.gwt.core.client.JsonUtils;
import jsinterop.annotations.JsFunction;
import jsinterop.annotations.JsOverlay;
import jsinterop.annotations.JsPackage;
import jsinterop.annotations.JsType;
import jsinterop.base.Any;
import jsinterop.base.Js;
import jsinterop.base.JsArrayLike;
import jsinterop.base.JsPropertyMap;

@JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "Object")
public class Option implements JsPropertyMap {

  @JsOverlay
  public static Option create(String jsObject) {
    return Js.cast(JsonUtils.unsafeEval(jsObject));
  }

  @JsOverlay
  public final void setWindowResize(WindowResize windowResize) {
    set("windowResize", windowResize);
  }

  @JsFunction
  public interface WindowResize {
    void on(JsPropertyMap arg);
  }

  @JsOverlay
  public final void setEventClick(EventClick eventClick) {
    set("eventClick", eventClick);
  }

  @JsFunction
  public interface EventClick {
    void on(JsPropertyMap eventClickInfo);
  }

  @JsOverlay
  public final void setEventMouseEnter(EventMouseEnter eventMouseEnter) {
    set("eventMouseEnter", eventMouseEnter);
  }

  @JsFunction
  public interface EventMouseEnter {
    void on(JsPropertyMap mouseEnterInfo);
  }

  @JsOverlay
  public final void setEventMouseLeave(EventMouseLeave eventMouseLeave) {
    set("eventMouseLeave", eventMouseLeave);
  }

  @JsFunction
  public interface EventMouseLeave {
    void on(JsPropertyMap mouseEnterInfo);
  }

  @JsOverlay
  public final void setDateClick(DateClick dateClick) {
    set("dateClick", dateClick);
  }

  @JsFunction
  public interface DateClick {
    void on(JsPropertyMap dateClickInfo);
  }

  @JsOverlay
  public final void setSelect(Select select) {
    set("select", select);
  }

  @JsFunction
  public interface Select {
    void on(JsPropertyMap selectionInfo);
  }

  @JsOverlay
  public final void setUnselect(Unselect unselect) {
    set("unselect", unselect);
  }

  @JsFunction
  public interface Unselect {
    void on(elemental2.dom.Event jsEvent, View view);
  }

  @JsOverlay
  public final void setLoading(Loading loading) {
    set("loading", loading);
  }

  @JsFunction
  public interface Loading {
    void on(boolean isLoading);
  }

  @JsOverlay
  public final void setEventAdd(EventAdd eventAdd) {
    set("eventAdd", eventAdd);
  }

  @JsFunction
  public interface EventAdd {
    void on(Event event, JsArrayLike<Event> relatedEvents, Any revert);
  }

  @JsOverlay
  public final void setEventChange(EventChange eventChange) {
    set("eventChange", eventChange);
  }

  @JsFunction
  public interface EventChange {
    void on(Event event, JsArrayLike<Event> relatedEvents, Event oldEvent, Any revert);
  }

  @JsOverlay
  public final void setEventRemove(EventRemove eventRemove) {
    set("eventRemove", eventRemove);
  }

  @JsFunction
  public interface EventRemove {
    void on(Event event, JsArrayLike<Event> relatedEvents, Any revert);
  }

  @JsOverlay
  public final void setEventsSet(EventsSet eventsSet) {
    set("eventsSet", eventsSet);
  }

  @JsFunction
  public interface EventsSet {
    void on(JsArrayLike<Event> events);
  }
}
