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

/**
 * Wrapper around Bootstrap's global <code>bootstrap</code> namespace, exposing the native JS
 * API object of each Bootstrap component (<code>bootstrap.Alert</code>,
 * <code>bootstrap.Modal</code>, etc.) that GwtBootstrap3 needs to drive.
 *
 * <p>Every component type mirrors the real <code>getInstance</code> /
 * <code>getOrCreateInstance</code> / <code>dispose</code> plus per-component methods; see
 * <a href="https://getbootstrap.com/docs/5.3/components/">getbootstrap.com</a> for the full
 * component JS API these types are modeled after.
 */
public class bootstrap {
  /**
   * Wraps Bootstrap's <a href="https://getbootstrap.com/docs/5.3/components/alerts/">Alert</a>
   * component.
   */
  @JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "bootstrap.Alert")
  public static class Alert implements Any {
    /**
     * Creates an alert instance for the element with the given id.
     *
     * @param id the id of the alert element, without the leading <code>#</code>
     */
    public Alert(String id) {
    }

    /**
     * Creates an alert instance for the given element.
     *
     * @param elt the alert element
     */
    public Alert(Element elt) {
    }

    /**
     * Static method which allows you to get the alert instance associated to a DOM element.
     *
     * @param elt the DOM element
     * @return the alert instance associated with {@code elt}, or {@code null} if none exists
     */
    public static native Alert getInstance(Element elt);

    /**
     * As {@link #getInstance(Element)}, for an Elemental2 DOM element.
     *
     * @param elt the DOM element
     * @return the alert instance associated with {@code elt}, or {@code null} if none exists
     */
    public static native Alert getInstance(elemental2.dom.Element elt);

    /**
     * Convenience overlay of {@link #getInstance(Element)} for a widget.
     *
     * @param widget the widget whose element to look up
     * @return the alert instance associated with the widget's element, or an empty
     *         {@code Optional} if none exists
     */
    @JsOverlay
    public static Optional<Alert> getInstance(IsWidget widget) {
      return Optional.ofNullable(getInstance(widget.asWidget().getElement()));
    }

    /**
     * Static method which returns an alert instance associated to a DOM element, or creates a
     * new one in case it wasn't initialized.
     *
     * @param elt the DOM element
     * @return the (possibly newly created) alert instance associated with {@code elt}
     */
    public static native Alert getOrCreateInstance(Element elt);

    /**
     * As {@link #getOrCreateInstance(Element)}, for an Elemental2 DOM element.
     *
     * @param elt the DOM element
     * @return the (possibly newly created) alert instance associated with {@code elt}
     */
    public static native Alert getOrCreateInstance(elemental2.dom.Element elt);

    /**
     * Convenience overlay of {@link #getOrCreateInstance(Element)} for a widget.
     *
     * @param widget the widget whose element to look up or initialize
     * @return the (possibly newly created) alert instance associated with the widget's element
     */
    @JsOverlay
    public static Alert getOrCreateInstance(IsWidget widget) {
      return getOrCreateInstance(widget.asWidget().getElement());
    }

    /**
     * Destroys an element's alert. (Removes stored data on the DOM element.)
     */
    public native void dispose();

    /**
     * Closes an alert by removing it from the DOM. If the {@code .fade} and {@code .show}
     * classes are present on the element, the alert will fade out before it is removed.
     */
    public native void close();
  }

  /**
   * Wraps Bootstrap's <a href="https://getbootstrap.com/docs/5.3/components/modal/">Modal</a>
   * component. As with all Bootstrap API methods, {@link #hide()}, {@link #show()} and
   * {@link #toggle()} are asynchronous and start a transition: they return to the caller as
   * soon as the transition is started, but before it ends.
   */
  @JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "bootstrap.Modal")
  public static class Modal implements Any {
    /**
     * Creates a modal instance for the element with the given id.
     *
     * @param id the id of the modal element, without the leading <code>#</code>
     */
    public Modal(String id) {
    }

    /**
     * Creates a modal instance for the given element.
     *
     * @param elt the modal element
     */
    public Modal(Element elt) {
    }

    /**
     * Static method which allows you to get the modal instance associated with a DOM element.
     *
     * @param elt the DOM element
     * @return the modal instance associated with {@code elt}, or {@code null} if none exists
     */
    public static native Modal getInstance(Element elt);

    /**
     * As {@link #getInstance(Element)}, for an Elemental2 DOM element.
     *
     * @param elt the DOM element
     * @return the modal instance associated with {@code elt}, or {@code null} if none exists
     */
    public static native Modal getInstance(elemental2.dom.Element elt);

    /**
     * Convenience overlay of {@link #getInstance(Element)} for a widget.
     *
     * @param widget the widget whose element to look up
     * @return the modal instance associated with the widget's element, or an empty
     *         {@code Optional} if none exists
     */
    @JsOverlay
    public static Optional<Modal> getInstance(IsWidget widget) {
      return Optional.ofNullable(getInstance(widget.asWidget().getElement()));
    }

    /**
     * Static method which allows you to get the modal instance associated with a DOM element,
     * or create a new one in case it wasn't initialized.
     *
     * @param elt the DOM element
     * @return the (possibly newly created) modal instance associated with {@code elt}
     */
    public static native Modal getOrCreateInstance(Element elt);

    /**
     * As {@link #getOrCreateInstance(Element)}, for an Elemental2 DOM element.
     *
     * @param elt the DOM element
     * @return the (possibly newly created) modal instance associated with {@code elt}
     */
    public static native Modal getOrCreateInstance(elemental2.dom.Element elt);

    /**
     * Convenience overlay of {@link #getOrCreateInstance(Element)} for a widget.
     *
     * @param widget the widget whose element to look up or initialize
     * @return the (possibly newly created) modal instance associated with the widget's element
     */
    @JsOverlay
    public static Modal getOrCreateInstance(IsWidget widget) {
      return getOrCreateInstance(widget.asWidget().getElement());
    }

    /**
     * Destroys an element's modal. (Removes stored data on the DOM element.)
     */
    public native void dispose();

    /**
     * No such method is published in Bootstrap's Modal JS API (only {@link #hide()},
     * {@link #show()} and {@link #toggle()} are); calling this throws unless the underlying
     * <code>bootstrap.Modal</code> happens to expose a <code>close</code> function.
     */
    public native void close();

    /**
     * Manually readjusts the modal's position if the height of a modal changes while it is
     * open (i.e. in case a scrollbar appears).
     */
    public native void handleUpdate();

    /**
     * Manually hides a modal. Returns to the caller before the modal has actually been hidden
     * (i.e. before the <code>hidden.bs.modal</code> event occurs).
     */
    public native void hide();

    /**
     * Manually opens a modal. Returns to the caller before the modal has actually been shown
     * (i.e. before the <code>shown.bs.modal</code> event occurs).
     */
    public native void show();

    /**
     * Manually toggles a modal. Returns to the caller before the modal has actually been
     * shown or hidden (i.e. before the <code>shown.bs.modal</code> or
     * <code>hidden.bs.modal</code> event occurs).
     */
    public native void toggle();
  }

  /**
   * Wraps Bootstrap's <a href="https://getbootstrap.com/docs/5.3/components/toasts/">Toast</a>
   * component.
   */
  @JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "bootstrap.Toast")
  public static class Toast implements Any {
    /**
     * Creates a toast instance for the element with the given id.
     *
     * @param id the id of the toast element, without the leading <code>#</code>
     */
    public Toast(String id) {
    }

    /**
     * Creates a toast instance for the given element.
     *
     * @param elt the toast element
     */
    public Toast(Element elt) {
    }

    /**
     * Static method which allows you to get the toast instance associated with a DOM element.
     *
     * @param elt the DOM element
     * @return the toast instance associated with {@code elt}, or {@code null} if none exists
     */
    public static native Toast getInstance(Element elt);

    /**
     * As {@link #getInstance(Element)}, for an Elemental2 DOM element.
     *
     * @param elt the DOM element
     * @return the toast instance associated with {@code elt}, or {@code null} if none exists
     */
    public static native Toast getInstance(elemental2.dom.Element elt);

    /**
     * Convenience overlay of {@link #getInstance(Element)} for a widget.
     *
     * @param widget the widget whose element to look up
     * @return the toast instance associated with the widget's element, or an empty
     *         {@code Optional} if none exists
     */
    @JsOverlay
    public static Optional<Toast> getInstance(IsWidget widget) {
      return Optional.ofNullable(getInstance(widget.asWidget().getElement()));
    }

    /**
     * Static method which allows you to get the toast instance associated with a DOM element,
     * or create a new one in case it wasn't initialized.
     *
     * @param elt the DOM element
     * @return the (possibly newly created) toast instance associated with {@code elt}
     */
    public static native Toast getOrCreateInstance(Element elt);

    /**
     * As {@link #getOrCreateInstance(Element)}, for an Elemental2 DOM element.
     *
     * @param elt the DOM element
     * @return the (possibly newly created) toast instance associated with {@code elt}
     */
    public static native Toast getOrCreateInstance(elemental2.dom.Element elt);

    /**
     * Convenience overlay of {@link #getOrCreateInstance(Element)} for a widget.
     *
     * @param widget the widget whose element to look up or initialize
     * @return the (possibly newly created) toast instance associated with the widget's element
     */
    @JsOverlay
    public static Toast getOrCreateInstance(IsWidget widget) {
      return getOrCreateInstance(widget.asWidget().getElement());
    }

    /**
     * Hides an element's toast. Your toast will remain on the DOM but won't show anymore.
     */
    public native void dispose();

    /**
     * Hides an element's toast. Returns to the caller before the toast has actually been
     * hidden (i.e. before the <code>hidden.bs.toast</code> event occurs). You have to
     * manually call this method if you set <code>autohide</code> to {@code false}.
     */
    public native void hide();

    /**
     * Returns whether the toast is currently shown.
     *
     * <p>Note: the official Bootstrap API documents this method as returning a
     * {@code boolean}, but this binding declares a {@code void} return type, so the result is
     * discarded; callers cannot currently read the toast's visibility through this method.
     */
    public native void isShown();

    /**
     * Reveals an element's toast. Returns to the caller before the toast has actually been
     * shown (i.e. before the <code>shown.bs.toast</code> event occurs). You have to manually
     * call this method, or your toast won't show.
     */
    public native void show();
  }

  /**
   * Wraps Bootstrap's
   * <a href="https://getbootstrap.com/docs/5.3/components/collapse/">Collapse</a> component.
   */
  @JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "bootstrap.Collapse")
  public static class Collapse implements Any {
    /**
     * Creates a collapse instance for the element with the given id.
     *
     * @param id the id of the collapsible element, without the leading <code>#</code>
     */
    public Collapse(String id) {
    }

    /**
     * Creates a collapse instance for the given element.
     *
     * @param elt the collapsible element
     */
    public Collapse(Element elt) {
    }

    /**
     * Static method which allows you to get the collapse instance associated to a DOM
     * element.
     *
     * @param elt the DOM element
     * @return the collapse instance associated with {@code elt}, or {@code null} if none
     *         exists
     */
    public static native Collapse getInstance(Element elt);

    /**
     * As {@link #getInstance(Element)}, for an Elemental2 DOM element.
     *
     * @param elt the DOM element
     * @return the collapse instance associated with {@code elt}, or {@code null} if none
     *         exists
     */
    public static native Collapse getInstance(elemental2.dom.Element elt);

    /**
     * Convenience overlay of {@link #getInstance(Element)} for a widget.
     *
     * @param widget the widget whose element to look up
     * @return the collapse instance associated with the widget's element, or an empty
     *         {@code Optional} if none exists
     */
    @JsOverlay
    public static Optional<Collapse> getInstance(IsWidget widget) {
      return Optional.ofNullable(getInstance(widget.asWidget().getElement()));
    }

    /**
     * Static method which returns a collapse instance associated to a DOM element, or creates
     * a new one in case it wasn't initialized.
     *
     * @param elt the DOM element
     * @return the (possibly newly created) collapse instance associated with {@code elt}
     */
    public static native Collapse getOrCreateInstance(Element elt);

    /**
     * As {@link #getOrCreateInstance(Element)}, for an Elemental2 DOM element.
     *
     * @param elt the DOM element
     * @return the (possibly newly created) collapse instance associated with {@code elt}
     */
    public static native Collapse getOrCreateInstance(elemental2.dom.Element elt);

    /**
     * Convenience overlay of {@link #getOrCreateInstance(Element)} for a widget.
     *
     * @param widget the widget whose element to look up or initialize
     * @return the (possibly newly created) collapse instance associated with the widget's
     *         element
     */
    @JsOverlay
    public static Collapse getOrCreateInstance(IsWidget widget) {
      return getOrCreateInstance(widget.asWidget().getElement());
    }

    /**
     * Destroys an element's collapse. (Removes stored data on the DOM element.)
     */
    public native void dispose();

    /**
     * Hides a collapsible element. Returns to the caller before the collapsible element has
     * actually been hidden (e.g., before the <code>hidden.bs.collapse</code> event occurs).
     */
    public native void hide();

    /**
     * Shows a collapsible element. Returns to the caller before the collapsible element has
     * actually been shown (e.g., before the <code>shown.bs.collapse</code> event occurs).
     */
    public native void show();

    /**
     * Toggles a collapsible element to shown or hidden. Returns to the caller before the
     * collapsible element has actually been shown or hidden (i.e. before the
     * <code>shown.bs.collapse</code> or <code>hidden.bs.collapse</code> event occurs).
     */
    public native void toggle();
  }

  /**
   * Wraps Bootstrap's
   * <a href="https://getbootstrap.com/docs/5.3/components/popovers/">Popover</a> component.
   */
  @JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "bootstrap.Popover")
  public static class Popover implements Any {
    /**
     * Creates a popover instance for the element with the given id.
     *
     * @param id the id of the element the popover is attached to, without the leading
     *           <code>#</code>
     */
    public Popover(String id) {
    }

    /**
     * Creates a popover instance for the given element.
     *
     * @param elt the element the popover is attached to
     */
    public Popover(Element elt) {
    }

    /**
     * Creates a popover instance for the given element, with the given options.
     *
     * @param elt     the element the popover is attached to
     * @param options a map of popover options, as documented at
     *                <a href="https://getbootstrap.com/docs/5.3/components/popovers/#options">
     *                Popover options</a>
     */
    public Popover(Element elt, JsPropertyMap options) {
    }

    /**
     * Static method which allows you to get the popover instance associated with a DOM
     * element.
     *
     * @param elt the DOM element
     * @return the popover instance associated with {@code elt}, or {@code null} if none
     *         exists
     */
    public static native Popover getInstance(Element elt);

    /**
     * As {@link #getInstance(Element)}, for an Elemental2 DOM element.
     *
     * @param elt the DOM element
     * @return the popover instance associated with {@code elt}, or {@code null} if none
     *         exists
     */
    public static native Popover getInstance(elemental2.dom.Element elt);

    /**
     * Convenience overlay of {@link #getInstance(Element)} for a widget.
     *
     * @param widget the widget whose element to look up
     * @return the popover instance associated with the widget's element, or an empty
     *         {@code Optional} if none exists
     */
    @JsOverlay
    public static Optional<Popover> getInstance(IsWidget widget) {
      return Optional.ofNullable(getInstance(widget.asWidget().getElement()));
    }

    /**
     * Static method which allows you to get the popover instance associated with a DOM
     * element, or create a new one in case it wasn't initialized.
     *
     * @param elt the DOM element
     * @return the (possibly newly created) popover instance associated with {@code elt}
     */
    public static native Popover getOrCreateInstance(Element elt);

    /**
     * As {@link #getOrCreateInstance(Element)}, for an Elemental2 DOM element.
     *
     * @param elt the DOM element
     * @return the (possibly newly created) popover instance associated with {@code elt}
     */
    public static native Popover getOrCreateInstance(elemental2.dom.Element elt);

    /**
     * Convenience overlay of {@link #getOrCreateInstance(Element)} for a widget.
     *
     * @param widget the widget whose element to look up or initialize
     * @return the (possibly newly created) popover instance associated with the widget's
     *         element
     */
    @JsOverlay
    public static Popover getOrCreateInstance(IsWidget widget) {
      return getOrCreateInstance(widget.asWidget().getElement());
    }

    /**
     * Removes the ability for an element's popover to be shown. The popover will only be able
     * to be shown if it is re-enabled.
     */
    public native void disable();

    /**
     * Hides and destroys an element's popover. (Removes stored data on the DOM element.)
     * Popovers that use delegation (created using the <code>selector</code> option) cannot be
     * individually destroyed on descendant trigger elements.
     */
    public native void dispose();

    /**
     * Gives an element's popover the ability to be shown. Popovers are enabled by default.
     */
    public native void enable();

    /**
     * Hides an element's popover. Returns to the caller before the popover has actually been
     * hidden (i.e. before the <code>hidden.bs.popover</code> event occurs). This is
     * considered a "manual" triggering of the popover.
     */
    public native void hide();

    /**
     * Changes the popover's content after its initialization.
     *
     * @param object the new content, as a map with <code>.content</code> and/or
     *               <code>.title</code> keys
     */
    public native void setContent(JsPropertyMap object);

    /**
     * Reveals an element's popover. Returns to the caller before the popover has actually
     * been shown (i.e. before the <code>shown.bs.popover</code> event occurs). This is
     * considered a "manual" triggering of the popover. Popovers whose title and content are
     * both zero-length are never displayed.
     */
    public native void show();

    /**
     * Toggles an element's popover. Returns to the caller before the popover has actually
     * been shown or hidden (i.e. before the <code>shown.bs.popover</code> or
     * <code>hidden.bs.popover</code> event occurs). This is considered a "manual" triggering
     * of the popover.
     */
    public native void toggle();

    /**
     * Toggles the ability for an element's popover to be shown or hidden.
     */
    public native void toggleEnabled();

    /**
     * Updates the position of an element's popover.
     */
    public native void update();
  }

  /**
   * Wraps Bootstrap's
   * <a href="https://getbootstrap.com/docs/5.3/components/tooltips/">Tooltip</a> component.
   */
  @JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "bootstrap.Tooltip")
  public static class Tooltip implements Any {
    /**
     * Creates a tooltip instance for the element with the given id.
     *
     * @param id the id of the element the tooltip is attached to, without the leading
     *           <code>#</code>
     */
    public Tooltip(String id) {
    }

    /**
     * Creates a tooltip instance for the given element.
     *
     * @param elt the element the tooltip is attached to
     */
    public Tooltip(Element elt) {
    }

    /**
     * Creates a tooltip instance for the given element, with the given options.
     *
     * @param elt     the element the tooltip is attached to
     * @param options a map of tooltip options, as documented at
     *                <a href="https://getbootstrap.com/docs/5.3/components/tooltips/#options">
     *                Tooltip options</a>
     */
    public Tooltip(Element elt, JsPropertyMap options) {
    }

    /**
     * Static method which allows you to get the tooltip instance associated with a DOM
     * element.
     *
     * @param elt the DOM element
     * @return the tooltip instance associated with {@code elt}, or {@code null} if none
     *         exists
     */
    public static native Tooltip getInstance(Element elt);

    /**
     * As {@link #getInstance(Element)}, for an Elemental2 DOM element.
     *
     * @param elt the DOM element
     * @return the tooltip instance associated with {@code elt}, or {@code null} if none
     *         exists
     */
    public static native Tooltip getInstance(elemental2.dom.Element elt);

    /**
     * Convenience overlay of {@link #getInstance(Element)} for a widget.
     *
     * @param widget the widget whose element to look up
     * @return the tooltip instance associated with the widget's element, or an empty
     *         {@code Optional} if none exists
     */
    @JsOverlay
    public static Optional<Tooltip> getInstance(IsWidget widget) {
      return Optional.ofNullable(getInstance(widget.asWidget().getElement()));
    }

    /**
     * Static method which allows you to get the tooltip instance associated with a DOM
     * element, or create a new one in case it wasn't initialized.
     *
     * @param elt the DOM element
     * @return the (possibly newly created) tooltip instance associated with {@code elt}
     */
    public static native Tooltip getOrCreateInstance(Element elt);

    /**
     * As {@link #getOrCreateInstance(Element)}, for an Elemental2 DOM element.
     *
     * @param elt the DOM element
     * @return the (possibly newly created) tooltip instance associated with {@code elt}
     */
    public static native Tooltip getOrCreateInstance(elemental2.dom.Element elt);

    /**
     * Convenience overlay of {@link #getOrCreateInstance(Element)} for a widget.
     *
     * @param widget the widget whose element to look up or initialize
     * @return the (possibly newly created) tooltip instance associated with the widget's
     *         element
     */
    @JsOverlay
    public static Tooltip getOrCreateInstance(IsWidget widget) {
      return getOrCreateInstance(widget.asWidget().getElement());
    }

    /**
     * Removes the ability for an element's tooltip to be shown. The tooltip will only be
     * able to be shown if it is re-enabled.
     */
    public native void disable();

    /**
     * Hides and destroys an element's tooltip. (Removes stored data on the DOM element.)
     * Tooltips that use delegation (created using the <code>selector</code> option) cannot
     * be individually destroyed on descendant trigger elements.
     */
    public native void dispose();

    /**
     * Gives an element's tooltip the ability to be shown. Tooltips are enabled by default.
     */
    public native void enable();

    /**
     * Hides an element's tooltip. Returns to the caller before the tooltip has actually been
     * hidden (i.e. before the <code>hidden.bs.tooltip</code> event occurs). This is
     * considered a "manual" triggering of the tooltip.
     */
    public native void hide();

    /**
     * Changes the tooltip's content after its initialization.
     *
     * @param object the new content, as a map with a <code>.default</code> key
     */
    public native void setContent(JsPropertyMap object);

    /**
     * Reveals an element's tooltip. Returns to the caller before the tooltip has actually
     * been shown (i.e. before the <code>shown.bs.tooltip</code> event occurs). This is
     * considered a "manual" triggering of the tooltip. Tooltips with zero-length titles are
     * never displayed.
     */
    public native void show();

    /**
     * Toggles an element's tooltip. Returns to the caller before the tooltip has actually
     * been shown or hidden (i.e. before the <code>shown.bs.tooltip</code> or
     * <code>hidden.bs.tooltip</code> event occurs). This is considered a "manual" triggering
     * of the tooltip.
     */
    public native void toggle();

    /**
     * Toggles the ability for an element's tooltip to be shown or hidden.
     */
    public native void toggleEnabled();

    /**
     * Updates the position of an element's tooltip.
     */
    public native void update();
  }

  /**
   * Wraps Bootstrap's <a href="https://getbootstrap.com/docs/5.3/components/navs-tabs/">Tab</a>
   * component.
   */
  @JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "bootstrap.Tab")
  public static class Tab implements Any {
    /**
     * Creates a tab instance for the element with the given id.
     *
     * @param id the id of the tab-triggering element, without the leading <code>#</code>
     */
    public Tab(String id) {
    }

    /**
     * Creates a tab instance for the given element.
     *
     * @param elt the tab-triggering element
     */
    public Tab(Element elt) {
    }

    /**
     * Static method which allows you to get the tab instance associated with a DOM element.
     *
     * @param elt the DOM element
     * @return the tab instance associated with {@code elt}, or {@code null} if none exists
     */
    public static native Tab getInstance(Element elt);

    /**
     * As {@link #getInstance(Element)}, for an Elemental2 DOM element.
     *
     * @param elt the DOM element
     * @return the tab instance associated with {@code elt}, or {@code null} if none exists
     */
    public static native Tab getInstance(elemental2.dom.Element elt);

    /**
     * Convenience overlay of {@link #getInstance(Element)} for a widget.
     *
     * @param widget the widget whose element to look up
     * @return the tab instance associated with the widget's element, or an empty
     *         {@code Optional} if none exists
     */
    @JsOverlay
    public static Optional<Tab> getInstance(Widget widget) {
      return Optional.ofNullable(getInstance(widget.getElement()));
    }

    /**
     * Static method which returns a tab instance associated to a DOM element, or creates a
     * new one in case it wasn't initialized.
     *
     * @param elt the DOM element
     * @return the (possibly newly created) tab instance associated with {@code elt}
     */
    public static native Tab getOrCreateInstance(Element elt);

    /**
     * As {@link #getOrCreateInstance(Element)}, for an Elemental2 DOM element.
     *
     * @param elt the DOM element
     * @return the (possibly newly created) tab instance associated with {@code elt}
     */
    public static native Tab getOrCreateInstance(elemental2.dom.Element elt);

    /**
     * Convenience overlay of {@link #getOrCreateInstance(Element)} for a widget.
     *
     * @param widget the widget whose element to look up or initialize
     * @return the (possibly newly created) tab instance associated with the widget's element
     */
    @JsOverlay
    public static Tab getOrCreateInstance(Widget widget) {
      return getOrCreateInstance(widget.getElement());
    }

    /**
     * Destroys an element's tab.
     */
    public native void dispose();

    /**
     * Selects the given tab and shows its associated pane. Any other tab that was previously
     * selected becomes unselected and its associated pane is hidden. Returns to the caller
     * before the tab pane has actually been shown (i.e. before the <code>shown.bs.tab</code>
     * event occurs).
     */
    public native void show();
  }

  /**
   * Wraps Bootstrap's
   * <a href="https://getbootstrap.com/docs/5.3/components/carousel/">Carousel</a> component.
   */
  @JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "bootstrap.Carousel")
  public static class Carousel implements Any {
    /**
     * Creates a carousel instance for the element with the given id.
     *
     * @param id the id of the carousel element, without the leading <code>#</code>
     */
    public Carousel(String id) {
    }

    /**
     * Creates a carousel instance for the given element.
     *
     * @param elt the carousel element
     */
    public Carousel(Element elt) {
    }

    /**
     * Static method which allows you to get the carousel instance associated to a DOM
     * element.
     *
     * @param elt the DOM element
     * @return the carousel instance associated with {@code elt}, or {@code null} if none
     *         exists
     */
    public static native Carousel getInstance(Element elt);

    /**
     * As {@link #getInstance(Element)}, for an Elemental2 DOM element.
     *
     * @param elt the DOM element
     * @return the carousel instance associated with {@code elt}, or {@code null} if none
     *         exists
     */
    public static native Carousel getInstance(elemental2.dom.Element elt);

    /**
     * Convenience overlay of {@link #getInstance(Element)} for a widget.
     *
     * @param widget the widget whose element to look up
     * @return the carousel instance associated with the widget's element, or an empty
     *         {@code Optional} if none exists
     */
    @JsOverlay
    public static Optional<Carousel> getInstance(Widget widget) {
      return Optional.ofNullable(getInstance(widget.getElement()));
    }

    /**
     * Static method which returns a carousel instance associated to a DOM element, or creates
     * a new one in case it wasn't initialized.
     *
     * @param elt the DOM element
     * @return the (possibly newly created) carousel instance associated with {@code elt}
     */
    public static native Carousel getOrCreateInstance(Element elt);

    /**
     * As {@link #getOrCreateInstance(Element)}, for an Elemental2 DOM element.
     *
     * @param elt the DOM element
     * @return the (possibly newly created) carousel instance associated with {@code elt}
     */
    public static native Carousel getOrCreateInstance(elemental2.dom.Element elt);

    /**
     * Convenience overlay of {@link #getOrCreateInstance(Element)} for a widget.
     *
     * @param widget the widget whose element to look up or initialize
     * @return the (possibly newly created) carousel instance associated with the widget's
     *         element
     */
    @JsOverlay
    public static Carousel getOrCreateInstance(Widget widget) {
      return getOrCreateInstance(widget.getElement());
    }

    /**
     * Destroys an element's carousel. (Removes stored data on the DOM element.)
     */
    public native void dispose();

    /**
     * Starts cycling through the carousel items from left to right.
     */
    public native void cycle();

    /**
     * Cycles to the next item. Returns to the caller before the next item has been shown
     * (e.g., before the <code>slid.bs.carousel</code> event occurs).
     */
    public native void next();

    /**
     * Doesn't cycle the carousel to the next item when the page, the carousel, or the
     * carousel's parent aren't visible. Returns to the caller before the target item has been
     * shown.
     */
    public native void nextWhenVisible();

    /**
     * Stops the carousel from cycling through items.
     */
    public native void pause();

    /**
     * Cycles to the previous item. Returns to the caller before the previous item has been
     * shown (e.g., before the <code>slid.bs.carousel</code> event occurs).
     */
    public native void prev();

    /**
     * Cycles the carousel to a particular frame. Returns to the caller before the target
     * item has been shown (e.g., before the <code>slid.bs.carousel</code> event occurs).
     *
     * @param slideNumber the zero-based index of the item to cycle to, similar to an array
     */
    public native void to(int slideNumber);
  }

  /**
   * Wraps Bootstrap's
   * <a href="https://getbootstrap.com/docs/5.3/components/buttons/">Button</a> component.
   */
  @JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "bootstrap.Button")
  public static class Button implements Any {
    /**
     * Creates a button instance for the element with the given id.
     *
     * @param id the id of the button element, without the leading <code>#</code>
     */
    public Button(String id) {
    }

    /**
     * Creates a button instance for the given element.
     *
     * @param elt the button element
     */
    public Button(Element elt) {
    }

    /**
     * Static method which allows you to get the button instance associated with a DOM
     * element.
     *
     * @param elt the DOM element
     * @return the button instance associated with {@code elt}, or {@code null} if none
     *         exists
     */
    public static native Button getInstance(Element elt);

    /**
     * As {@link #getInstance(Element)}, for an Elemental2 DOM element.
     *
     * @param elt the DOM element
     * @return the button instance associated with {@code elt}, or {@code null} if none
     *         exists
     */
    public static native Button getInstance(elemental2.dom.Element elt);

    /**
     * Convenience overlay of {@link #getInstance(Element)} for a widget.
     *
     * @param widget the widget whose element to look up
     * @return the button instance associated with the widget's element, or an empty
     *         {@code Optional} if none exists
     */
    @JsOverlay
    public static Optional<Button> getInstance(Widget widget) {
      return Optional.ofNullable(getInstance(widget.getElement()));
    }

    /**
     * Static method which returns a button instance associated with a DOM element, or
     * creates a new one in case it wasn't initialized.
     *
     * @param elt the DOM element
     * @return the (possibly newly created) button instance associated with {@code elt}
     */
    public static native Button getOrCreateInstance(Element elt);

    /**
     * As {@link #getOrCreateInstance(Element)}, for an Elemental2 DOM element.
     *
     * @param elt the DOM element
     * @return the (possibly newly created) button instance associated with {@code elt}
     */
    public static native Button getOrCreateInstance(elemental2.dom.Element elt);

    /**
     * Convenience overlay of {@link #getOrCreateInstance(Element)} for a widget.
     *
     * @param widget the widget whose element to look up or initialize
     * @return the (possibly newly created) button instance associated with the widget's
     *         element
     */
    @JsOverlay
    public static Button getOrCreateInstance(Widget widget) {
      return getOrCreateInstance(widget.getElement());
    }

    /**
     * Destroys an element's button. (Removes stored data on the DOM element.)
     */
    public native void dispose();

    /**
     * Toggles push state. Gives the button the appearance that it has been activated.
     */
    public native void toggle();
  }

  /**
   * Wraps Bootstrap's
   * <a href="https://getbootstrap.com/docs/5.3/components/scrollspy/">ScrollSpy</a> component.
   */
  @JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "bootstrap.ScrollSpy")
  public static class ScrollSpy implements Any {
    /**
     * Creates a scrollspy instance for the element with the given id.
     *
     * @param id the id of the scrollspy element, without the leading <code>#</code>
     */
    public ScrollSpy(String id) {
    }

    /**
     * Creates a scrollspy instance for the given element.
     *
     * @param elt the scrollspy element
     */
    public ScrollSpy(Element elt) {
    }

    /**
     * Static method to get the scrollspy instance associated with a DOM element.
     *
     * @param elt the DOM element
     * @return the scrollspy instance associated with {@code elt}, or {@code null} if none
     *         exists
     */
    public static native ScrollSpy getInstance(Element elt);

    /**
     * As {@link #getInstance(Element)}, for an Elemental2 DOM element.
     *
     * @param elt the DOM element
     * @return the scrollspy instance associated with {@code elt}, or {@code null} if none
     *         exists
     */
    public static native ScrollSpy getInstance(elemental2.dom.Element elt);

    /**
     * Convenience overlay of {@link #getInstance(Element)} for a widget.
     *
     * @param widget the widget whose element to look up
     * @return the scrollspy instance associated with the widget's element, or an empty
     *         {@code Optional} if none exists
     */
    @JsOverlay
    public static Optional<ScrollSpy> getInstance(Widget widget) {
      return Optional.ofNullable(getInstance(widget.getElement()));
    }

    /**
     * Static method to get the scrollspy instance associated with a DOM element, or to create
     * a new one in case it wasn't initialized.
     *
     * @param elt the DOM element
     * @return the (possibly newly created) scrollspy instance associated with {@code elt}
     */
    public static native ScrollSpy getOrCreateInstance(Element elt);

    /**
     * As {@link #getOrCreateInstance(Element)}, for an Elemental2 DOM element.
     *
     * @param elt the DOM element
     * @return the (possibly newly created) scrollspy instance associated with {@code elt}
     */
    public static native ScrollSpy getOrCreateInstance(elemental2.dom.Element elt);

    /**
     * Convenience overlay of {@link #getOrCreateInstance(Element)} for a widget.
     *
     * @param widget the widget whose element to look up or initialize
     * @return the (possibly newly created) scrollspy instance associated with the widget's
     *         element
     */
    @JsOverlay
    public static ScrollSpy getOrCreateInstance(Widget widget) {
      return getOrCreateInstance(widget.getElement());
    }

    /**
     * Destroys an element's scrollspy. (Removes stored data on the DOM element.)
     */
    public native void dispose();

    /**
     * Recalculates scrollspy targets and offsets. You need to call this whenever elements are
     * added or removed from the DOM.
     */
    public native void refresh();
  }

  /**
   * Wraps Bootstrap's
   * <a href="https://getbootstrap.com/docs/5.3/components/dropdowns/">Dropdown</a> component.
   */
  @JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "bootstrap.Dropdown")
  public static class Dropdown implements Any {
    /**
     * Creates a dropdown instance for the element with the given id.
     *
     * @param id the id of the dropdown-toggling element, without the leading <code>#</code>
     */
    public Dropdown(String id) {
    }

    /**
     * Creates a dropdown instance for the given element.
     *
     * @param elt the dropdown-toggling element
     */
    public Dropdown(Element elt) {
    }

    /**
     * Static method which allows you to get the dropdown instance associated to a DOM
     * element.
     *
     * @param elt the DOM element
     * @return the dropdown instance associated with {@code elt}, or {@code null} if none
     *         exists
     */
    public static native Dropdown getInstance(Element elt);

    /**
     * As {@link #getInstance(Element)}, for an Elemental2 DOM element.
     *
     * @param elt the DOM element
     * @return the dropdown instance associated with {@code elt}, or {@code null} if none
     *         exists
     */
    public static native Dropdown getInstance(elemental2.dom.Element elt);

    /**
     * Convenience overlay of {@link #getInstance(Element)} for a widget.
     *
     * @param widget the widget whose element to look up
     * @return the dropdown instance associated with the widget's element, or an empty
     *         {@code Optional} if none exists
     */
    @JsOverlay
    public static Optional<Dropdown> getInstance(IsWidget widget) {
      return Optional.ofNullable(getInstance(widget.asWidget().getElement()));
    }

    /**
     * Static method which returns a dropdown instance associated to a DOM element, or creates
     * a new one in case it wasn't initialized.
     *
     * @param elt the DOM element
     * @return the (possibly newly created) dropdown instance associated with {@code elt}
     */
    public static native Dropdown getOrCreateInstance(Element elt);

    /**
     * As {@link #getOrCreateInstance(Element)}, for an Elemental2 DOM element.
     *
     * @param elt the DOM element
     * @return the (possibly newly created) dropdown instance associated with {@code elt}
     */
    public static native Dropdown getOrCreateInstance(elemental2.dom.Element elt);

    /**
     * Convenience overlay of {@link #getOrCreateInstance(Element)} for a widget.
     *
     * @param widget the widget whose element to look up or initialize
     * @return the (possibly newly created) dropdown instance associated with the widget's
     *         element
     */
    @JsOverlay
    public static Dropdown getOrCreateInstance(IsWidget widget) {
      return getOrCreateInstance(widget.asWidget().getElement());
    }

    /**
     * Destroys an element's dropdown. (Removes stored data on the DOM element.)
     */
    public native void dispose();

    /**
     * No such method is published in Bootstrap's Dropdown JS API (only {@link #hide()},
     * {@link #show()} and {@link #toggle()} are); calling this throws unless the underlying
     * <code>bootstrap.Dropdown</code> happens to expose a <code>close</code> function.
     * Dropdown auto-close behavior is instead configured through the <code>autoClose</code>
     * option, or driven by calling {@link #hide()} or {@link #toggle()} directly.
     */
    public native void close();

    /**
     * Hides the dropdown menu of a given navbar or tabbed navigation.
     */
    public native void hide();

    /**
     * Shows the dropdown menu of a given navbar or tabbed navigation.
     */
    public native void show();

    /**
     * Toggles the dropdown menu of a given navbar or tabbed navigation.
     */
    public native void toggle();

    /**
     * Updates the position of an element's dropdown.
     */
    public native void update();
  }

  /**
   * Wraps Bootstrap's
   * <a href="https://getbootstrap.com/docs/5.3/components/offcanvas/">Offcanvas</a> component.
   */
  @JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "bootstrap.Offcanvas")
  public static class Offcanvas implements Any {
    /**
     * Creates an offcanvas instance for the element with the given id.
     *
     * @param id the id of the offcanvas element, without the leading <code>#</code>
     */
    public Offcanvas(String id) {
    }

    /**
     * Creates an offcanvas instance for the given element.
     *
     * @param elt the offcanvas element
     */
    public Offcanvas(Element elt) {
    }

    /**
     * Static method which allows you to get the offcanvas instance associated with a DOM
     * element.
     *
     * @param elt the DOM element
     * @return the offcanvas instance associated with {@code elt}, or {@code null} if none
     *         exists
     */
    public static native Offcanvas getInstance(Element elt);

    /**
     * As {@link #getInstance(Element)}, for an Elemental2 DOM element.
     *
     * @param elt the DOM element
     * @return the offcanvas instance associated with {@code elt}, or {@code null} if none
     *         exists
     */
    public static native Offcanvas getInstance(elemental2.dom.Element elt);

    /**
     * Convenience overlay of {@link #getInstance(Element)} for a widget.
     *
     * @param widget the widget whose element to look up
     * @return the offcanvas instance associated with the widget's element, or an empty
     *         {@code Optional} if none exists
     */
    @JsOverlay
    public static Optional<Offcanvas> getInstance(IsWidget widget) {
      return Optional.ofNullable(getInstance(widget.asWidget().getElement()));
    }

    /**
     * Static method which allows you to get the offcanvas instance associated with a DOM
     * element, or create a new one in case it wasn't initialized.
     *
     * @param elt the DOM element
     * @return the (possibly newly created) offcanvas instance associated with {@code elt}
     */
    public static native Offcanvas getOrCreateInstance(Element elt);

    /**
     * As {@link #getOrCreateInstance(Element)}, for an Elemental2 DOM element.
     *
     * @param elt the DOM element
     * @return the (possibly newly created) offcanvas instance associated with {@code elt}
     */
    public static native Offcanvas getOrCreateInstance(elemental2.dom.Element elt);

    /**
     * Convenience overlay of {@link #getOrCreateInstance(Element)} for a widget.
     *
     * @param widget the widget whose element to look up or initialize
     * @return the (possibly newly created) offcanvas instance associated with the widget's
     *         element
     */
    @JsOverlay
    public static Offcanvas getOrCreateInstance(IsWidget widget) {
      return getOrCreateInstance(widget.asWidget().getElement());
    }

    /**
     * Destroys an element's offcanvas.
     */
    public native void dispose();

    /**
     * Hides an offcanvas element. Returns to the caller before the offcanvas element has
     * actually been hidden (i.e. before the <code>hidden.bs.offcanvas</code> event occurs).
     */
    public native void hide();

    /**
     * Shows an offcanvas element. Returns to the caller before the offcanvas element has
     * actually been shown (i.e. before the <code>shown.bs.offcanvas</code> event occurs).
     */
    public native void show();

    /**
     * Toggles an offcanvas element to shown or hidden. Returns to the caller before the
     * offcanvas element has actually been shown or hidden (i.e. before the
     * <code>shown.bs.offcanvas</code> or <code>hidden.bs.offcanvas</code> event occurs).
     */
    public native void toggle();
  }
}
