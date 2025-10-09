package org.gwtbootstrap3.demo.client.ui;

import jsinterop.annotations.JsMethod;
import jsinterop.annotations.JsPackage;

public class PrettyPrint {
  @JsMethod(namespace = JsPackage.GLOBAL)
  public static final native void prettyPrint();
}
