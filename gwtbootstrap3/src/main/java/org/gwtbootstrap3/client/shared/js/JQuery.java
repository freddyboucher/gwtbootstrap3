package org.gwtbootstrap3.client.shared.js;

/*
 * #%L
 * GwtBootstrap3
 * %%
 * Copyright (C) 2013 - 2018 GwtBootstrap3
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

import com.google.gwt.dom.client.Element;
import com.google.gwt.user.client.ui.IsWidget;
import elemental2.core.JsNumber;
import elemental2.core.JsObject;
import elemental2.dom.FormData;
import jsinterop.annotations.JsFunction;
import jsinterop.annotations.JsMethod;
import jsinterop.annotations.JsOverlay;
import jsinterop.annotations.JsPackage;
import jsinterop.annotations.JsProperty;
import jsinterop.annotations.JsType;
import jsinterop.base.Any;
import jsinterop.base.JsPropertyMap;

/**
 * jQuery and Bootstrap methods wrapper
 *
 * @author Thiago Ricciardi
 *
 */
@JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "$")
public class JQuery implements Any {

  public int length;

  @JsProperty(namespace = JsPackage.GLOBAL)
  public static JQuery jQuery;

  @JsProperty(namespace = JsPackage.GLOBAL)
  public static JQuery $;

  @JsMethod(namespace = JsPackage.GLOBAL, name = "$")
  public static native JQuery $(Object node);

  @JsOverlay
  public static JQuery $(IsWidget widget) {
    return $(widget.asWidget().getElement());
  }

  @JsMethod(namespace = JsPackage.GLOBAL, name = "$.isArray")
  public static native boolean isArray(Object object);

  @JsMethod(namespace = JsPackage.GLOBAL, name = "$.extend")
  public static native boolean extend(Object target, Object object1);

  public native Element get(int index);

  /**
   * jQuery html() method
   *
   * @param htmlString A string of HTML to set as the content of each matched element
   * @return JQuery object for chaining purposes
   */
  public native JQuery html(String htmlString);

  /**
   * jQuery on() method
   *
   * @param events   One or more space-separated event types and optional namespaces,
   *                 such as "click" or "keydown.myPlugin"
   * @param function A function to execute when the event is triggered
   * @return JQuery object for chaining purposes
   */
  public native JQuery on(String events, EventHandler function);

  public native JQuery on(String events, String selector, EventHandler function);

  public native JQuery on(String events, Object function);

  public native JQuery one(String events, JsPropertyMap data, EventHandler function);

  public native JQuery off(String events);

  public native JQuery off(String events, String selector);

  public native JQuery find(String selector);

  public native JQuery closest(String selector);

  public native void trigger(String event);

  public native String text();

  public native JQuery addClass(String className);

  public native JQuery removeClass(String className);

  public native Any val();

  public native JQuery data(String key, Object value);

  public native Object data(Object obj);

  public native JQuery first();

  public native JsObject ajax(Settings settings);

  public native void focus();

  public native void animate(JsPropertyMap properties, double duration);

  public native JsNumber outerHeight();

  public native JsNumber outerHeight(boolean includeMargin);

  public native boolean is(String selector);

  public native JQuery contents();

  public native void css(String propertyName, String value);

  public native JQuery each(EachFunction function);

  @JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "Object")
  public static class Settings implements JsPropertyMap {
    public String type;
    public String url;
    public Boolean cache;
    public Boolean contentType;
    public Boolean processData;
    public FormData data;
    public Success success;
    public ErrorFn error;
  }

  @JsFunction
  public interface Success {
    void onSuccess(Any success);
  }

  @JsFunction
  public interface ErrorFn {
    void onError(Error error);
  }

  @JsType(isNative = true)
  public static class Error implements JsPropertyMap {
    public JsNumber status;
    public String statusText;
    public String responseText;
  }

  @JsFunction
  public interface EachFunction {
    void exec(int index, Element element);
  }
}