package org.gwtbootstrap3.client.ui;

import com.google.gwt.dom.client.Document;
import com.google.gwt.event.logical.shared.ValueChangeEvent;
import com.google.gwt.i18n.client.HasDirection.Direction;
import com.google.gwt.i18n.shared.DirectionEstimator;
import com.google.gwt.safehtml.shared.SafeHtml;
import com.google.gwt.user.client.Event;

public class CheckBoxFormCheck extends FormCheck {

  /**
   * Creates a check box with the specified text label.
   *
   * @param label the check box's label
   */
  public CheckBoxFormCheck(SafeHtml label) {
    this(label.asString(), true);
  }

  /**
   * Creates a check box with the specified text label.
   *
   * @param label the check box's label
   * @param dir   the text's direction. Note that {@code DEFAULT} means
   *              direction should be inherited from the widget's parent
   *              element.
   */
  public CheckBoxFormCheck(SafeHtml label, Direction dir) {
    this();
    setHTML(label, dir);
  }

  /**
   * Creates a check box with the specified text label.
   *
   * @param label              the check box's label
   * @param directionEstimator A DirectionEstimator object used for automatic direction
   *                           adjustment. For convenience,
   *                           {@link #DEFAULT_DIRECTION_ESTIMATOR} can be used.
   */
  public CheckBoxFormCheck(SafeHtml label, DirectionEstimator directionEstimator) {
    this();
    setDirectionEstimator(directionEstimator);
    setHTML(label.asString());
  }

  /**
   * Creates a check box with the specified text label.
   *
   * @param label the check box's label
   */
  public CheckBoxFormCheck(String label) {
    this();
    setText(label);
  }

  /**
   * Creates a check box with the specified text label.
   *
   * @param label the check box's label
   * @param dir   the text's direction. Note that {@code DEFAULT} means
   *              direction should be inherited from the widget's parent
   *              element.
   */
  public CheckBoxFormCheck(String label, Direction dir) {
    this();
    setText(label, dir);
  }

  /**
   * Creates a label with the specified text and a default direction
   * estimator.
   *
   * @param label              the check box's label
   * @param directionEstimator A DirectionEstimator object used for automatic direction
   *                           adjustment. For convenience,
   *                           {@link #DEFAULT_DIRECTION_ESTIMATOR} can be used.
   */
  public CheckBoxFormCheck(String label, DirectionEstimator directionEstimator) {
    this();
    setDirectionEstimator(directionEstimator);
    setText(label);
  }

  /**
   * Creates a check box with the specified text label.
   *
   * @param label  the check box's label
   * @param asHTML <code>true</code> to treat the specified label as html
   */
  public CheckBoxFormCheck(String label, boolean asHTML) {
    this();
    if (asHTML) {
      setHTML(label);
    } else {
      setText(label);
    }
  }

  public CheckBoxFormCheck() {
    super(Document.get().createCheckInputElement());
  }

  // Unlike other widgets the FormCheck sinks on its inputElement, not
  // its wrapper
  @Override
  public void sinkEvents(int eventBitsToAdd) {
    if (isOrWasAttached()) {
      Event.sinkEvents(inputElem, eventBitsToAdd | Event.getEventsSunk(inputElem));
    } else {
      super.sinkEvents(eventBitsToAdd);
    }
  }

  protected void ensureDomEventHandlers() {
    addClickHandler(event -> {
      // Checkboxes always toggle their value, no need to compare
      // with old value. RadioFormCheck buttons are not so lucky, see
      // overrides in RadioButton
      ValueChangeEvent.fire(this, getValue());
    });
  }
}
