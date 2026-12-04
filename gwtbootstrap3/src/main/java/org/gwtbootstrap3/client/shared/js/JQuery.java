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

import com.google.gwt.user.client.ui.IsWidget;
import elemental2.core.JsNumber;
import elemental2.core.JsObject;
import elemental2.dom.Element;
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
 * jQuery and Bootstrap methods wrapper.
 *
 * <p>Only a subset of the real jQuery API is mapped here (whatever GwtBootstrap3 and its
 * extras actually use); see <a href="https://api.jquery.com/">api.jquery.com</a> for the
 * full jQuery API that these methods are modeled after.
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

  /**
   * jQuery's core <code>$( selector )</code> / <code>$( element )</code> function: returns a
   * jQuery collection of matched elements, found in the DOM from the given argument, or
   * created from an HTML string.
   *
   * @param node a CSS selector string used to match a set of elements, an HTML string to
   *             create new element(s) from, or a DOM element to wrap in a jQuery object
   * @return the jQuery object wrapping the matched (or created) element(s)
   * @see <a href="https://api.jquery.com/jQuery/">jQuery()</a>
   */
  @JsMethod(namespace = JsPackage.GLOBAL, name = "$")
  public static native JQuery $(Object node);

  @JsOverlay
  public static JQuery $(IsWidget widget) {
    return $(widget.asWidget().getElement());
  }

  /**
   * jQuery's <code>jQuery.isArray()</code> utility: determines whether its argument is a
   * JavaScript Array.
   *
   * @deprecated jQuery deprecated this method in 3.2 (and removed it in 4.0) in favor of the
   *             native <code>Array.isArray()</code>.
   * @param object the object to test
   * @return <code>true</code> only if the object is a genuine array (array-like objects,
   *         such as a jQuery object itself, return <code>false</code>)
   * @see <a href="https://api.jquery.com/jQuery.isArray/">jQuery.isArray()</a>
   */
  @Deprecated
  public native boolean isArray(Object object);

  /**
   * jQuery's <code>jQuery.extend( target, object1 )</code>: merges the contents of one or
   * more objects into the target object.
   *
   * @param target the object that will receive the new properties, and that is returned
   * @param object1 an object containing the additional properties to merge in; the merge is
   *                shallow, and <code>null</code>/<code>undefined</code> values are skipped
   * @return the (mutated) target object
   * @see <a href="https://api.jquery.com/jQuery.extend/">jQuery.extend()</a>
   */
  public native boolean extend(Object target, Object object1);

  /**
   * jQuery's <code>.get( index )</code>: retrieves one of the DOM elements matched by this
   * jQuery object, as a plain DOM element rather than a jQuery-wrapped one.
   *
   * @param index a zero-based integer indicating which element to retrieve; a negative index
   *              counts back from the end of the matched set
   * @return the DOM element at that position, or <code>undefined</code> if the index is out
   *         of range
   * @see <a href="https://api.jquery.com/get/">.get()</a>
   */
  public native Element get(int index);

  /**
   * jQuery's <code>.html( htmlString )</code> setter: sets the HTML contents of each element
   * in the set of matched elements, replacing any existing content (and removing the data and
   * event handlers of any replaced child elements). Not available on XML documents. Never
   * pass an untrusted string here, since it is parsed as HTML (XSS risk).
   *
   * @param htmlString a string of HTML to set as the content of each matched element
   * @return the jQuery object, for chaining purposes
   * @see <a href="https://api.jquery.com/html/">.html()</a>
   */
  public native JQuery html(String htmlString);

  /**
   * jQuery's <code>.on( events, handler )</code>: attaches an event handler function for one
   * or more events to the selected elements.
   *
   * @param events   one or more space-separated event types and optional namespaces, such as
   *                 "click" or "keydown.myPlugin"
   * @param function the function to execute when the event is triggered; <code>false</code>
   *                 is allowed as shorthand for a handler that calls
   *                 <code>event.preventDefault()</code> and <code>event.stopPropagation()</code>
   * @return the jQuery object, for chaining purposes
   * @see <a href="https://api.jquery.com/on/">.on()</a>
   */
  public native JQuery on(String events, EventHandler function);

  /**
   * jQuery's delegated-event form, <code>.on( events, selector, handler )</code>: attaches a
   * handler to the selected elements that only fires when the event occurs on a descendant
   * matching the given selector.
   *
   * @param events   one or more space-separated event types and optional namespaces, such as
   *                 "click" or "keydown.myPlugin"
   * @param selector a selector string to filter the descendants that trigger the event; if
   *                 <code>null</code>, the handler is always called when the event reaches
   *                 the selected element
   * @param function a function to execute when the event is triggered
   * @return the jQuery object, for chaining purposes
   * @see <a href="https://api.jquery.com/on/">.on()</a>
   */
  public native JQuery on(String events, String selector, EventHandler function);

  /**
   * jQuery's <code>.on( events, handler )</code>, where the handler is passed through as a
   * generic JavaScript function (or <code>false</code>, a shorthand for a handler that calls
   * <code>event.preventDefault()</code> and <code>event.stopPropagation()</code>).
   *
   * @param events   one or more space-separated event types and optional namespaces, such as
   *                 "click" or "keydown.myPlugin"
   * @param function the function to execute when the event is triggered, or <code>false</code>
   * @return the jQuery object, for chaining purposes
   * @see <a href="https://api.jquery.com/on/">.on()</a>
   */
  public native JQuery on(String events, Object function);

  /**
   * jQuery's <code>.one( events, data, handler )</code>: attaches a handler to an event for
   * the elements that runs at most once per element, per event type.
   *
   * @param events   a string containing one or more JavaScript event types, such as "click"
   *                 or "submit", or custom event names
   * @param data     data to be passed to the handler in <code>event.data</code> when an event
   *                 is triggered
   * @param function a function to execute when the event is triggered; with several
   *                 space-separated event types, the handler is still only triggered once per
   *                 type
   * @return the jQuery object, for chaining purposes
   * @see <a href="https://api.jquery.com/one/">.one()</a>
   */
  public native JQuery one(String events, JsPropertyMap data, EventHandler function);

  /**
   * jQuery's <code>.off( events )</code>: removes an event handler previously attached with
   * <code>.on()</code>. Removes both directly and delegated bound handlers for the given
   * event type(s).
   *
   * @param events one or more space-separated event types and optional namespaces, or just
   *               namespaces, such as ".myPlugin"
   * @return the jQuery object, for chaining purposes
   * @see <a href="https://api.jquery.com/off/">.off()</a>
   */
  public native JQuery off(String events);

  /**
   * jQuery's <code>.off( events, selector )</code>: removes a delegated event handler
   * previously attached with <code>.on( events, selector, handler )</code>.
   *
   * @param events   one or more space-separated event types and optional namespaces
   * @param selector a selector which should match the one originally passed to
   *                 <code>.on()</code> when attaching the handler(s); the special selector
   *                 value <code>"**"</code> removes only delegated handlers
   * @return the jQuery object, for chaining purposes
   * @see <a href="https://api.jquery.com/off/">.off()</a>
   */
  public native JQuery off(String events, String selector);

  /**
   * jQuery's <code>.find( selector )</code>: gets the descendants of each element in the
   * current set of matched elements, filtered by a selector.
   *
   * @param selector a string containing a selector expression to match elements against
   * @return a new jQuery object containing the matching descendant elements
   * @see <a href="https://api.jquery.com/find/">.find()</a>
   */
  public native JQuery find(String selector);

  /**
   * jQuery's <code>.closest( selector )</code>: for each element in the set, gets the first
   * element that matches the selector by testing the element itself and then traversing up
   * through its ancestors in the DOM tree.
   *
   * @param selector a string containing a selector expression to match elements against
   * @return a jQuery object containing zero or one element for each element in the original
   *         set, in document order
   * @see <a href="https://api.jquery.com/closest/">.closest()</a>
   */
  public native JQuery closest(String selector);

  /**
   * jQuery's <code>.trigger( eventType )</code>: executes all handlers and behaviors attached
   * to the matched elements for the given event type. The triggered event bubbles up the DOM
   * tree, triggering handlers on parents along the way.
   *
   * @param event a string containing a JavaScript event type, such as "click" or "submit"
   * @see <a href="https://api.jquery.com/trigger/">.trigger()</a>
   */
  public native void trigger(String event);

  /**
   * jQuery's <code>.text()</code> getter: gets the combined text contents of each element in
   * the set of matched elements, including their descendants. Works on both HTML and XML
   * documents.
   *
   * @return the combined text content
   * @see <a href="https://api.jquery.com/text/">.text()</a>
   */
  public native String text();

  /**
   * jQuery's <code>.addClass( className )</code>: adds the specified class(es) to each
   * element in the set of matched elements. This appends to any existing classes, it does
   * not replace them.
   *
   * @param className one or more space-separated classes to be added to the class attribute
   *                  of each matched element
   * @return the jQuery object, for chaining purposes
   * @see <a href="https://api.jquery.com/addClass/">.addClass()</a>
   */
  public native JQuery addClass(String className);

  /**
   * jQuery's <code>.removeClass( className )</code>: removes a single class, or multiple
   * space-separated classes, from each element in the set of matched elements.
   *
   * @param className one or more space-separated classes to be removed from the class
   *                  attribute of each matched element
   * @return the jQuery object, for chaining purposes
   * @see <a href="https://api.jquery.com/removeClass/">.removeClass()</a>
   */
  public native JQuery removeClass(String className);

  /**
   * jQuery's <code>.val()</code> getter: gets the current value of the first element in the
   * set of matched elements. Returns a String for most input types, or an Array for a
   * multiple-select (since jQuery 3.0, an empty array when nothing is selected, instead of
   * <code>null</code>).
   *
   * @return the current value, or <code>undefined</code> if the matched set is empty
   * @see <a href="https://api.jquery.com/val/">.val()</a>
   */
  public native Any val();

  /**
   * jQuery's <code>.data( key, value )</code> setter: stores an arbitrary value associated
   * with the matched elements, under the given key. (Since jQuery 3, dash-separated keys are
   * automatically camel-cased, e.g. <code>"my-name"</code> becomes <code>myName</code>.)
   *
   * @param key   a string naming the piece of data to set
   * @param value the new data value; this can be any JavaScript type except
   *              <code>undefined</code>
   * @return the jQuery object, for chaining purposes
   * @see <a href="https://api.jquery.com/data/">.data()</a>
   */
  public native JQuery data(String key, Object value);

  /**
   * jQuery's <code>.data( obj )</code> setter: sets multiple values at once via an object of
   * key-value pairs, shallow-merging them into the element's existing data rather than
   * replacing it.
   *
   * @param obj an object of key-value pairs of data to update
   * @return the jQuery object, for chaining purposes
   * @see <a href="https://api.jquery.com/data/">.data()</a>
   */
  public native Object data(Object obj);

  /**
   * jQuery's <code>.first()</code>: reduces the set of matched elements to the first one in
   * the set.
   *
   * @return a new jQuery object containing only the first element (or none, if the original
   *         set was empty)
   * @see <a href="https://api.jquery.com/first/">.first()</a>
   */
  public native JQuery first();

  /**
   * jQuery's <code>jQuery.ajax( settings )</code>: performs an asynchronous HTTP (Ajax)
   * request.
   *
   * @param settings a set of key/value pairs that configure the request; see {@link Settings}
   * @return the jqXHR object for the request (a superset of the native
   *         <code>XMLHttpRequest</code> that also implements the Promise interface)
   * @see <a href="https://api.jquery.com/jQuery.ajax/">jQuery.ajax()</a>
   */
  public native JsObject ajax(Settings settings);

  /**
   * jQuery's deprecated no-argument <code>.focus()</code> shorthand, which binds to / fires
   * the "focus" event on the matched elements.
   *
   * @deprecated jQuery deprecated the event-shorthand methods (including this one) in 3.3;
   *             use <code>.trigger("focus")</code> instead.
   * @see <a href="https://api.jquery.com/focus-shorthand/">.focus()</a>
   * @see <a href="https://api.jquery.com/focus/">.trigger( "focus" )</a>
   */
  @Deprecated
  public native void focus();

  /**
   * jQuery's <code>.animate( properties, duration )</code>: performs a custom animation of a
   * set of CSS properties.
   *
   * @param properties an object of CSS properties and values that the animation will move
   *                    toward
   * @param duration    how long the animation runs, in milliseconds (jQuery's default is 400
   *                    when this parameter is omitted)
   * @see <a href="https://api.jquery.com/animate/">.animate()</a>
   */
  public native void animate(JsPropertyMap properties, double duration);

  /**
   * jQuery's <code>.outerHeight()</code> getter: gets the current computed outer height
   * (including padding and border, but not margin) for the first element in the set of
   * matched elements. Not meaningful for <code>window</code>/<code>document</code> (use
   * <code>.height()</code> there instead); returns <code>undefined</code> for an empty set.
   *
   * @return the outer height in pixels (may be a fractional number)
   * @see <a href="https://api.jquery.com/outerHeight/">.outerHeight()</a>
   */
  public native JsNumber outerHeight();

  /**
   * jQuery's <code>.outerHeight( includeMargin )</code> getter: gets the current computed
   * outer height for the first element in the set of matched elements, optionally including
   * its margin.
   *
   * @param includeMargin whether to include the element's margin in the calculation
   * @return the outer height in pixels
   * @see <a href="https://api.jquery.com/outerHeight/">.outerHeight()</a>
   */
  public native JsNumber outerHeight(boolean includeMargin);

  /**
   * jQuery's <code>.is( selector )</code>: checks the current matched set of elements against
   * a selector, and returns <code>true</code> if at least one of these elements matches.
   * Unlike <code>.filter()</code>, this never produces a new jQuery object.
   *
   * @param selector a string containing a selector expression to match elements against
   * @return <code>true</code> if at least one element in the set matches the selector
   * @see <a href="https://api.jquery.com/is/">.is()</a>
   */
  public native boolean is(String selector);

  /**
   * jQuery's <code>.contents()</code>: gets the children of each element in the set of
   * matched elements, including text and comment nodes (and, for an iframe, its
   * same-origin document).
   *
   * @return a new jQuery object containing those children
   * @see <a href="https://api.jquery.com/contents/">.contents()</a>
   */
  public native JQuery contents();

  /**
   * jQuery's <code>.css( propertyName, value )</code> setter: sets one CSS property on every
   * element in the set of matched elements. A plain number is converted to a pixel value
   * unless the property is one of jQuery's unitless ("cssNumber") properties.
   *
   * @param propertyName a CSS property name
   * @param value        the value to set for that property
   * @see <a href="https://api.jquery.com/css/">.css()</a>
   */
  public native void css(String propertyName, String value);

  /**
   * jQuery's <code>.each( function )</code>: iterates over the jQuery object, executing the
   * given function once for each matched element.
   *
   * @param function the function to execute for each matched element; returning
   *                 <code>false</code> from it stops the loop early
   * @return the jQuery object, for chaining purposes
   * @see <a href="https://api.jquery.com/each/">.each()</a>
   */
  public native JQuery each(EachFunction function);

  /**
   * The settings object accepted by {@link JQuery#ajax(Settings)}, mirroring a subset of the
   * options documented for <code>jQuery.ajax()</code>.
   *
   * @see <a href="https://api.jquery.com/jQuery.ajax/">jQuery.ajax()</a>
   */
  @JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "Object")
  public static class Settings implements JsPropertyMap {
    /** An alias for {@code method}; the HTTP method to use for the request (default "GET"). */
    public String type;
    /** The URL to which the request is sent (defaults to the current page). */
    public String url;
    /** If {@code false}, forces the requested page not to be cached by the browser. */
    public Boolean cache;
    /** The content-type sent to the server when sending data (default is form-urlencoded). */
    public Boolean contentType;
    /**
     * Whether {@code data} (when it's a plain object) should be serialized to a query string
     * before being sent (default {@code true}).
     */
    public Boolean processData;
    /** Data to be sent to the server. */
    public FormData data;
    /** Called if the request succeeds, with the parsed response, a status string, and the jqXHR. */
    public Success success;
    /** Called if the request fails, with the jqXHR, a status string, and the HTTP status text. */
    public ErrorFn error;
  }

  @JsFunction
  public interface Success {
    void onSuccess(Any data, String textStatus, JqXHR jqXHR);
  }

  @JsFunction
  public interface ErrorFn {
    void onError(JqXHR jqXHR, String textStatus, String errorThrown);
  }

  /**
   * The jqXHR object returned by (and passed to the callbacks of) {@link
   * JQuery#ajax(Settings)}: a superset of the native <code>XMLHttpRequest</code> that also
   * implements the Promise interface.
   *
   * @see <a href="https://api.jquery.com/jQuery.ajax/#jqXHR">jqXHR Object</a>
   */
  @JsType(isNative = true)
  public static class JqXHR implements JsPropertyMap {
    /** The response's HTTP status code. */
    public Any status;
    /** The response's HTTP status text (may be empty under HTTP/2). */
    public String statusText;
    /** The raw response body, for requests with a text/html response. */
    public String responseText;
    /** The response parsed as an XML document, for requests with an XML response. */
    public String responseXML;
  }

  @JsFunction
  public interface EachFunction {
    void exec(int index, Element element);
  }
}
