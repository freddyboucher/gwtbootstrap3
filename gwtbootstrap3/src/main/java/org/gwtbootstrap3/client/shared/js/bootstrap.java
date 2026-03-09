package org.gwtbootstrap3.client.shared.js;

import com.google.gwt.dom.client.Element;
import com.google.gwt.user.client.ui.IsWidget;
import com.google.gwt.user.client.ui.Widget;
import java.util.Optional;
import jsinterop.annotations.JsOverlay;
import jsinterop.annotations.JsPackage;
import jsinterop.annotations.JsType;
import jsinterop.base.Any;
import jsinterop.base.JsPropertyMap;

public class bootstrap {
  @JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "bootstrap.Alert")
  public static class Alert implements Any {
    public Alert(String id) {
    }

    public Alert(Element elt) {
    }

    public static native Alert getInstance(Element elt);

    public static native Alert getInstance(elemental2.dom.Element elt);

    @JsOverlay
    public static Optional<Alert> getInstance(IsWidget widget) {
      return Optional.ofNullable(getInstance(widget.asWidget().getElement()));
    }

    public static native Alert getOrCreateInstance(Element elt);

    public static native Alert getOrCreateInstance(elemental2.dom.Element elt);

    @JsOverlay
    public static Alert getOrCreateInstance(IsWidget widget) {
      return getOrCreateInstance(widget.asWidget().getElement());
    }

    public native void dispose();

    public native void close();
  }

  @JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "bootstrap.Modal")
  public static class Modal implements Any {
    public Modal(String id) {
    }

    public Modal(Element elt) {
    }

    public static native Modal getInstance(Element elt);

    public static native Modal getInstance(elemental2.dom.Element elt);

    @JsOverlay
    public static Optional<Modal> getInstance(IsWidget widget) {
      return Optional.ofNullable(getInstance(widget.asWidget().getElement()));
    }

    public static native Modal getOrCreateInstance(Element elt);

    public static native Modal getOrCreateInstance(elemental2.dom.Element elt);

    @JsOverlay
    public static Modal getOrCreateInstance(IsWidget widget) {
      return getOrCreateInstance(widget.asWidget().getElement());
    }

    public native void dispose();

    public native void close();

    public native void handleUpdate();

    public native void hide();

    public native void show();

    public native void toggle();
  }

  @JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "bootstrap.Toast")
  public static class Toast implements Any {
    public Toast(String id) {
    }

    public Toast(Element elt) {
    }

    public static native Toast getInstance(Element elt);

    public static native Toast getInstance(elemental2.dom.Element elt);

    @JsOverlay
    public static Optional<Toast> getInstance(IsWidget widget) {
      return Optional.ofNullable(getInstance(widget.asWidget().getElement()));
    }

    public static native Toast getOrCreateInstance(Element elt);

    public static native Toast getOrCreateInstance(elemental2.dom.Element elt);

    @JsOverlay
    public static Toast getOrCreateInstance(IsWidget widget) {
      return getOrCreateInstance(widget.asWidget().getElement());
    }

    public native void hide();

    public native void isShown();

    public native void show();
  }

  @JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "bootstrap.Collapse")
  public static class Collapse implements Any {
    public Collapse(String id) {
    }

    public Collapse(Element elt) {
    }

    public static native Collapse getInstance(Element elt);

    public static native Collapse getInstance(elemental2.dom.Element elt);

    @JsOverlay
    public static Optional<Collapse> getInstance(IsWidget widget) {
      return Optional.ofNullable(getInstance(widget.asWidget().getElement()));
    }

    public static native Collapse getOrCreateInstance(Element elt);

    public static native Collapse getOrCreateInstance(elemental2.dom.Element elt);

    @JsOverlay
    public static Collapse getOrCreateInstance(IsWidget widget) {
      return getOrCreateInstance(widget.asWidget().getElement());
    }

    public native void dispose();

    public native void hide();

    public native void show();

    public native void toggle();
  }

  @JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "bootstrap.Popover")
  public static class Popover implements Any {
    public Popover(String id) {
    }

    public Popover(Element elt) {
    }

    public Popover(Element elt, JsPropertyMap options) {
    }

    public static native Popover getInstance(Element elt);

    public static native Popover getInstance(elemental2.dom.Element elt);

    @JsOverlay
    public static Optional<Popover> getInstance(IsWidget widget) {
      return Optional.ofNullable(getInstance(widget.asWidget().getElement()));
    }

    public static native Popover getOrCreateInstance(Element elt);

    public static native Popover getOrCreateInstance(elemental2.dom.Element elt);

    @JsOverlay
    public static Popover getOrCreateInstance(IsWidget widget) {
      return getOrCreateInstance(widget.asWidget().getElement());
    }

    public native void disable();

    public native void dispose();

    public native void enable();

    public native void hide();

    public native void setContent(JsPropertyMap object);

    public native void show();

    public native void toggle();

    public native void toggleEnabled();

    public native void update();
  }

  @JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "bootstrap.Tooltip")
  public static class Tooltip implements Any {
    public Tooltip(String id) {
    }

    public Tooltip(Element elt) {
    }

    public Tooltip(Element elt, JsPropertyMap options) {
    }

    public static native Tooltip getInstance(Element elt);

    public static native Tooltip getInstance(elemental2.dom.Element elt);

    @JsOverlay
    public static Optional<Tooltip> getInstance(IsWidget widget) {
      return Optional.ofNullable(getInstance(widget.asWidget().getElement()));
    }

    public static native Tooltip getOrCreateInstance(Element elt);

    public static native Tooltip getOrCreateInstance(elemental2.dom.Element elt);

    @JsOverlay
    public static Tooltip getOrCreateInstance(IsWidget widget) {
      return getOrCreateInstance(widget.asWidget().getElement());
    }

    public native void disable();

    public native void dispose();

    public native void enable();

    public native void hide();

    public native void setContent(JsPropertyMap object);

    public native void show();

    public native void toggle();

    public native void toggleEnabled();

    public native void update();
  }

  @JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "bootstrap.Tab")
  public static class Tab implements Any {
    public Tab(String id) {
    }

    public Tab(Element elt) {
    }

    public static native Tab getInstance(Element elt);

    public static native Tab getInstance(elemental2.dom.Element elt);

    @JsOverlay
    public static Optional<Tab> getInstance(Widget widget) {
      return Optional.ofNullable(getInstance(widget.getElement()));
    }

    public static native Tab getOrCreateInstance(Element elt);

    public static native Tab getOrCreateInstance(elemental2.dom.Element elt);

    @JsOverlay
    public static Tab getOrCreateInstance(Widget widget) {
      return getOrCreateInstance(widget.getElement());
    }

    public native void dispose();

    public native void show();
  }

  @JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "bootstrap.Carousel")
  public static class Carousel implements Any {
    public Carousel(String id) {
    }

    public Carousel(Element elt) {
    }

    public static native Carousel getInstance(Element elt);

    public static native Carousel getInstance(elemental2.dom.Element elt);

    @JsOverlay
    public static Optional<Carousel> getInstance(Widget widget) {
      return Optional.ofNullable(getInstance(widget.getElement()));
    }

    public static native Carousel getOrCreateInstance(Element elt);

    public static native Carousel getOrCreateInstance(elemental2.dom.Element elt);

    @JsOverlay
    public static Carousel getOrCreateInstance(Widget widget) {
      return getOrCreateInstance(widget.getElement());
    }

    public native void dispose();

    public native void cycle();

    public native void next();

    public native void nextWhenVisible();

    public native void pause();

    public native void prev();

    public native void to(int slideNumber);
  }

  @JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "bootstrap.Button")
  public static class Button implements Any {
    public Button(String id) {
    }

    public Button(Element elt) {
    }

    public static native Button getInstance(Element elt);

    public static native Button getInstance(elemental2.dom.Element elt);

    @JsOverlay
    public static Optional<Button> getInstance(Widget widget) {
      return Optional.ofNullable(getInstance(widget.getElement()));
    }

    public static native Button getOrCreateInstance(Element elt);

    public static native Button getOrCreateInstance(elemental2.dom.Element elt);

    @JsOverlay
    public static Button getOrCreateInstance(Widget widget) {
      return getOrCreateInstance(widget.getElement());
    }

    public native void dispose();

    public native void toggle();
  }

  @JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "bootstrap.ScrollSpy")
  public static class ScrollSpy implements Any {
    public ScrollSpy(String id) {
    }

    public ScrollSpy(Element elt) {
    }

    public static native ScrollSpy getInstance(Element elt);

    public static native ScrollSpy getInstance(elemental2.dom.Element elt);

    @JsOverlay
    public static Optional<ScrollSpy> getInstance(Widget widget) {
      return Optional.ofNullable(getInstance(widget.getElement()));
    }

    public static native ScrollSpy getOrCreateInstance(Element elt);

    public static native ScrollSpy getOrCreateInstance(elemental2.dom.Element elt);

    @JsOverlay
    public static ScrollSpy getOrCreateInstance(Widget widget) {
      return getOrCreateInstance(widget.getElement());
    }

    public native void dispose();

    public native void refresh();
  }

  @JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "bootstrap.Dropdown")
  public static class Dropdown implements Any {
    public Dropdown(String id) {
    }

    public Dropdown(Element elt) {
    }

    public static native Dropdown getInstance(Element elt);

    public static native Dropdown getInstance(elemental2.dom.Element elt);

    @JsOverlay
    public static Optional<Dropdown> getInstance(IsWidget widget) {
      return Optional.ofNullable(getInstance(widget.asWidget().getElement()));
    }

    public static native Dropdown getOrCreateInstance(Element elt);

    public static native Dropdown getOrCreateInstance(elemental2.dom.Element elt);

    @JsOverlay
    public static Dropdown getOrCreateInstance(IsWidget widget) {
      return getOrCreateInstance(widget.asWidget().getElement());
    }

    public native void dispose();

    public native void close();

    public native void hide();

    public native void show();

    public native void toggle();

    public native void update();
  }
}
