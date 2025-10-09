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

import elemental2.core.JsDate;
import jsinterop.annotations.JsFunction;
import jsinterop.annotations.JsPackage;
import jsinterop.annotations.JsType;
import jsinterop.base.Any;
import jsinterop.base.JsArrayLike;
import jsinterop.base.JsPropertyMap;

@JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "Object")
public class Event implements JsPropertyMap {

  public Object id;
  public Object groupId;
  public boolean allDay;
  public JsDate start;
  public JsDate end;
  public String startStr;
  public String endStr;
  public String title;
  public String url;
  public JsArrayLike<String> classNames;
  public Boolean editable;
  public Boolean startEditable;
  public Boolean durationEditable;
  public Boolean resourceEditable;
  public String display;
  public Any overlap;
  public Any constraint;
  public String backgroundColor;
  public String borderColor;
  public String textColor;
  public Any extendedProps;
  public elemental2.dom.Event source;

  public native void remove();

  public native void setProp(String name, Object value);

  public native void setExtendedProp(String name, Object value);

  public native void setStart(JsDate start);

  public native void setEnd(JsDate date);

  public native void setDates(JsDate start, JsDate date);

  public native void setAllDay(boolean bool);

  public native void moveStart(Object delta);

  public native void moveEnd(Object delta);

  public native void moveDates(Object delta);

  public native void formatRange(FormatRange formatConfig);

  @JsFunction
  public interface FormatRange {
    String on(JsDate arg);
  }
}
