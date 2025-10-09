package org.gwtbootstrap3.client.shared.js;

import com.google.gwt.dom.client.Element;
import com.google.gwt.user.client.ui.IsWidget;
import jsinterop.annotations.JsMethod;
import jsinterop.annotations.JsOverlay;
import jsinterop.annotations.JsPackage;
import jsinterop.annotations.JsType;
import jsinterop.base.JsPropertyMap;

@JsType(isNative = true, namespace = JsPackage.GLOBAL)
public class BootstrapJQuery extends JQuery {
  @JsMethod(namespace = JsPackage.GLOBAL, name = "$")
  public static native BootstrapJQuery $(Element element);

  @JsMethod(namespace = JsPackage.GLOBAL, name = "$")
  public static native BootstrapJQuery $(String selector);

  @JsOverlay
  public static BootstrapJQuery $(IsWidget widget) {
    return $(widget.asWidget().getElement());
  }

  public native BootstrapJQuery alert(Object obj);

  public native BootstrapJQuery carousel(String method);

  public native BootstrapJQuery carousel(int slideNumber);

  public native BootstrapJQuery carousel(JsPropertyMap option);

  public native BootstrapJQuery modal(String obj);

  public native BootstrapJQuery button(String method);

  public native BootstrapJQuery collapse(String method);

  public native BootstrapJQuery popover();

  public native BootstrapJQuery popover(String method);

  public native BootstrapJQuery scrollspy(String method);

  public native BootstrapJQuery scrollspy(JsPropertyMap option);

  public native BootstrapJQuery tab(String method);

  public native BootstrapJQuery tooltip();

  public native BootstrapJQuery tooltip(String method);

  public native void affix(JsPropertyMap option);
}