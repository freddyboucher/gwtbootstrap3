package org.gwtbootstrap3.extras.bootbox.client;

/*
 * #%L
 * GwtBootstrap3
 * %%
 * Copyright (C) 2016 GwtBootstrap3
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

import jsinterop.annotations.JsFunction;
import jsinterop.annotations.JsOverlay;
import jsinterop.annotations.JsPackage;
import jsinterop.annotations.JsType;
import jsinterop.base.JsPropertyMap;
import org.gwtbootstrap3.client.shared.js.JQuery;
import org.gwtbootstrap3.extras.bootbox.client.callback.ConfirmCallback;
import org.gwtbootstrap3.extras.bootbox.client.callback.PromptCallback;
import org.gwtbootstrap3.extras.bootbox.client.callback.SimpleCallback;
import org.gwtbootstrap3.extras.bootbox.client.options.AlertOptions;
import org.gwtbootstrap3.extras.bootbox.client.options.BootboxLocale;
import org.gwtbootstrap3.extras.bootbox.client.options.ConfirmOptions;
import org.gwtbootstrap3.extras.bootbox.client.options.DialogOptions;
import org.gwtbootstrap3.extras.bootbox.client.options.PromptOptions;

/**
 * Bootbox.js is a small JavaScript library which allows you
 * to create programmatic dialog boxes using Bootstrap modals.
 *
 * @author Xiaodong Sun
 * @see http://bootboxjs.com/
 */
@JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "bootbox")
public class Bootbox implements JsPropertyMap {

  /**
   * Displays a message in a modal dialog box.
   *
   * @param msg the message to be displayed.
   */
  public static native BootboxJQuery alert(String msg);

  /**
   * Displays a message in a modal dialog box.
   * With callback handler.
   *
   * @param msg      the message to be displayed.
   * @param callback the callback handler.
   */
  public static native BootboxJQuery alert(String msg, SimpleCallback callback);

  /**
   * Displays a customized alert with the given {@link AlertOptions}.
   *
   * @param options
   */
  public static native BootboxJQuery alert(AlertOptions options);

  /**
   * Displays a message in a modal dialog box, along with the standard 'OK' and
   * 'Cancel' buttons.
   *
   * @param msg      the message to be displayed.
   * @param callback the callback handler.
   */
  public static native BootboxJQuery confirm(String msg, ConfirmCallback callback);

  /**
   * Displays a customized confirm with the given {@link ConfirmOptions}.
   *
   * @param options
   */
  public static native BootboxJQuery confirm(ConfirmOptions options);

  /**
   * Displays a request for information in a modal dialog box, along with the
   * standard 'OK' and 'Cancel' buttons.
   *
   * @param msg      the message to be displayed.
   * @param callback the callback handler.
   */
  public static native BootboxJQuery prompt(String msg, PromptCallback callback);

  /**
   * Displays a customized prompt with the given {@link PromptOptions}.
   *
   * @param options
   */
  public static native BootboxJQuery prompt(PromptOptions options);

  /**
   * Displays a completely customizable dialog in a modal dialog box.
   *
   * @param options the dialog options.
   */
  public static native BootboxJQuery dialog(DialogOptions options);

  /**
   * Set many of the default options shown in the dialog example.<br>
   * <br>
   * Many of these options are also applied to the basic wrapper methods
   * and can be overridden whenever the wrapper methods are invoked
   * with a single options argument.
   *
   * @param options
   */
  public static native JsPropertyMap setDefaults(DialogOptions options);

  /**
   * Sets a locale.
   *
   * @param locale if <code>null</code>, defaults to {@link BootboxLocale#EN}.
   */
  @JsOverlay
  public static JsPropertyMap setLocale(BootboxLocale locale) {
    BootboxLocale l = (locale != null) ? locale : BootboxLocale.getDefault();
    return setLocale(l.getLocale());
  }

  private static native JsPropertyMap setLocale(String locale);

  /**
   * Hide all currently active bootbox dialogs.
   * <p>Individual dialogs can be closed as per normal Bootstrap dialogs: dialog.modal('hide').
   */
  public static native JsPropertyMap hideAll();

  @JsType(isNative = true, namespace = JsPackage.GLOBAL)
  public static class BootboxJQuery extends JQuery {
    public native BootboxJQuery init(Handler callback);

    @JsFunction
    public interface Handler {
      void run();
    }
  }
}
