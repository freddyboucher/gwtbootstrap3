package org.gwtbootstrap3.extras.typeahead.client.ui;

import static org.gwtbootstrap3.extras.typeahead.client.ui.Typeahead.TypeaheadJQuery.$;

import com.google.gwt.dom.client.Element;
import com.google.gwt.event.shared.HandlerRegistration;
import com.google.gwt.user.client.ui.IsWidget;
import elemental2.core.JsArray;
import elemental2.dom.Event;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import jsinterop.annotations.JsFunction;
import jsinterop.annotations.JsMethod;
import jsinterop.annotations.JsOverlay;
import jsinterop.annotations.JsPackage;
import jsinterop.annotations.JsType;
import jsinterop.base.Js;
import jsinterop.base.JsPropertyMap;
import org.gwtbootstrap3.client.shared.js.JQuery;
import org.gwtbootstrap3.client.ui.TextBox;
import org.gwtbootstrap3.extras.typeahead.client.base.CollectionDataset;
import org.gwtbootstrap3.extras.typeahead.client.base.Dataset;
import org.gwtbootstrap3.extras.typeahead.client.base.Suggestion;
import org.gwtbootstrap3.extras.typeahead.client.events.TypeaheadAutoCompletedEvent;
import org.gwtbootstrap3.extras.typeahead.client.events.TypeaheadAutoCompletedHandler;
import org.gwtbootstrap3.extras.typeahead.client.events.TypeaheadClosedEvent;
import org.gwtbootstrap3.extras.typeahead.client.events.TypeaheadClosedHandler;
import org.gwtbootstrap3.extras.typeahead.client.events.TypeaheadCursorChangedEvent;
import org.gwtbootstrap3.extras.typeahead.client.events.TypeaheadCursorChangedHandler;
import org.gwtbootstrap3.extras.typeahead.client.events.TypeaheadOpenedEvent;
import org.gwtbootstrap3.extras.typeahead.client.events.TypeaheadOpenedHandler;
import org.gwtbootstrap3.extras.typeahead.client.events.TypeaheadSelectedEvent;
import org.gwtbootstrap3.extras.typeahead.client.events.TypeaheadSelectedHandler;

/**
 * Twitter typeahead.js
 * <p>
 * https://github.com/twitter/typeahead.js
 *
 * @author Florian Kremser <florian.kremser@sage.com>
 */
public class Typeahead<T> extends TextBox {
  private Collection<? extends Dataset<T>> datasets;
  private boolean highlight;
  private boolean hint = true;
  private int minLength = 1;

  public Typeahead() {
    List<T> empty = Collections.emptyList();
    setDatasets(new CollectionDataset<>(empty));
  }

  /**
   * A typeahead is composed of one or more datasets. When an end-user
   * modifies the value of a typeahead, each dataset will attempt to
   * render suggestions for the new value.
   *
   * @param dataset a dataset for providing suggestions
   */
  public Typeahead(Dataset<T> dataset) {
    setDatasets(dataset);
  }

  public Typeahead(Collection<? extends Dataset<T>> datasets) {
    setDatasets(datasets);
  }

  public Typeahead(Element e, Dataset<T> dataset) {
    super(e);
    setDatasets(dataset);
  }

  public Typeahead(Element e, Collection<? extends Dataset<T>> datasets) {
    super(e);
    setDatasets(datasets);
  }

  public void setDatasets(Dataset<T> dataset) {
    datasets = Arrays.asList(dataset);
  }

  public void setDatasets(Collection<? extends Dataset<T>> datasets) {
    this.datasets = datasets;
  }

  @Override
  public void setValue(String value, boolean fireEvents) {
    $(this).typeahead("val", value);
    super.setValue(value, fireEvents);
  }

  /**
   * If {@code true}, when suggestions are rendered, pattern matches for the
   * current query in text nodes will be wrapped in a {@code strong} element
   * with the {@code tt-highlight} class. Defaults to {@code false}.
   *
   * @param highlight {@code true} to highlight pattern matches in suggestions
   */
  public void setHighlight(boolean highlight) {
    this.highlight = highlight;
  }

  /**
   * If {@code false}, the typeahead will not show a hint. Defaults to {@code true}.
   *
   * @param hint {@code true} to show a hint
   */
  public void setHint(boolean hint) {
    this.hint = hint;
  }

  /**
   * The minimum character length needed before suggestions start getting
   * rendered. Defaults to 1.
   *
   * @param minLength minimum required input length for matching
   */
  public void setMinLength(int minLength) {
    this.minLength = minLength;
  }

  public HandlerRegistration addTypeaheadOpenedHandler(TypeaheadOpenedHandler<T> handler) {
    return addHandler(handler, TypeaheadOpenedEvent.getType());
  }

  public HandlerRegistration addTypeaheadClosedHandler(TypeaheadClosedHandler<T> handler) {
    return addHandler(handler, TypeaheadClosedEvent.getType());
  }

  public HandlerRegistration addTypeaheadCursorChangededHandler(TypeaheadCursorChangedHandler<T> handler) {
    return addHandler(handler, TypeaheadCursorChangedEvent.getType());
  }

  public HandlerRegistration addTypeaheadAutoCompletedHandler(TypeaheadAutoCompletedHandler<T> handler) {
    return addHandler(handler, TypeaheadAutoCompletedEvent.getType());
  }

  public HandlerRegistration addTypeaheadSelectedHandler(TypeaheadSelectedHandler<T> handler) {
    return addHandler(handler, TypeaheadSelectedEvent.getType());
  }

  /**
   * Triggered when the dropdown menu of the typeahead is opened.
   *
   * @param event the event
   */
  private void onOpened(Event event) {
    TypeaheadOpenedEvent.fire(this, event);
  }

  /**
   * Triggered when the dropdown menu of the typeahead is closed.
   *
   * @param event the event
   */
  private void onClosed(Event event) {
    TypeaheadClosedEvent.fire(this, event);
  }

  /**
   * Triggered when the dropdown menu cursor is moved to a different suggestion.
   *
   * @param event      the event
   * @param suggestion the suggestion object
   */
  private void onCursorChanged(Event event, Suggestion<T> suggestion) {
    TypeaheadCursorChangedEvent.fire(this, suggestion, event);
  }

  /**
   * Triggered when the query is autocompleted. Autocompleted means the query was changed to the hint.
   *
   * @param event      the event
   * @param suggestion the suggestion object
   */
  private void onAutoCompleted(Event event, Suggestion<T> suggestion) {
    TypeaheadAutoCompletedEvent.fire(this, suggestion, event);
  }

  /**
   * Triggered when a suggestion from the dropdown menu is selected.
   *
   * @param event      the event
   * @param suggestion the suggestion object
   */
  private void onSelected(Event event, Suggestion<T> suggestion) {
    TypeaheadSelectedEvent.fire(this, suggestion, event);
  }

  public void reconfigure() {
    destroy();
    configure();
  }

  @Override
  protected void onLoad() {
    super.onLoad();
    configure();
  }

  @Override
  protected void onUnload() {
    super.onUnload();
    destroy();
  }

  protected void configure() {
    JsArray<JsPropertyMap> jsArray = new JsArray<>();
    datasets.forEach(dataset -> jsArray.push(toJSO(dataset)));
    configure(highlight, hint, minLength, jsArray);
  }

  @JsFunction
  public interface SyncResults<T> {
    void findMatches(String query, CallbackFn<T> callback);
  }

  @JsFunction
  public interface CallbackFn<T> {
    void execute(JsArray<Suggestion<T>> matches);
  }

  private JsPropertyMap toJSO(Dataset<T> dataset) {
    JsPropertyMap templates = JsPropertyMap.of();
    templates.set("empty", dataset.getEmptyTemplate() != null ? dataset.getEmptyTemplate() : Js.undefined());
    templates.set("header", dataset.getHeaderTemplate() != null ? dataset.getHeaderTemplate() : Js.undefined());
    templates.set("footer", dataset.getFooterTemplate() != null ? dataset.getFooterTemplate() : Js.undefined());
    templates.set("suggestion", dataset.getSuggestionTemplate() != null ? dataset.getSuggestionTemplate() : Js.undefined());

    JsPropertyMap map = JsPropertyMap.of();
    map.set("name", dataset.getName());
    map.set("source", (SyncResults<T>) dataset::findMatches);
    map.set("templates", templates);
    return map;
  }

  private void configure(boolean highlight, boolean hint, int minLength, JsArray<JsPropertyMap> datasets) {
    JsPropertyMap jsPropertyMap = JsPropertyMap.of();
    jsPropertyMap.set("highlight", highlight);
    jsPropertyMap.set("hint", hint);
    jsPropertyMap.set("minLength", minLength);
    $(this).typeahead(jsPropertyMap, datasets).on("typeahead:opened", (event, param1) -> onOpened(event))
        .on("typeahead:closed", (event1, param1) -> onClosed(event1))
        .on("typeahead:cursorchanged", (event, param1) -> onCursorChanged(event, param1.cast()))
        .on("typeahead:autocompleted", (event, param1) -> onAutoCompleted(event, param1.cast()))
        .on("typeahead:selected", (event, param1) -> onSelected(event, param1.cast()));
  }

  private void destroy() {
    $(this).typeahead("destroy");
  }

  @JsType(isNative = true, namespace = JsPackage.GLOBAL)
  public static class TypeaheadJQuery extends JQuery {
    @JsMethod(namespace = JsPackage.GLOBAL, name = "$")
    public static native TypeaheadJQuery $(Element element);

    @JsOverlay
    public static TypeaheadJQuery $(IsWidget widget) {
      return $(widget.asWidget().getElement());
    }

    public native TypeaheadJQuery typeahead(String command);

    public native TypeaheadJQuery typeahead(String command, Object attr);

    public native TypeaheadJQuery typeahead(JsPropertyMap options, JsArray<JsPropertyMap> datasets);
  }
}
