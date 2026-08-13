package org.gwtbootstrap3.client.ui;

import com.google.gwt.dom.client.Document;
import com.google.gwt.user.client.ui.ComplexPanel;
import com.google.gwt.user.client.ui.HasEnabled;
import com.google.gwt.user.client.ui.HasWidgets;
import com.google.gwt.user.client.ui.IsWidget;
import com.google.gwt.user.client.ui.Widget;
import java.util.Iterator;
import java.util.function.Function;
import org.gwtbootstrap3.client.ui.base.HasAutoComplete;
import org.gwtbootstrap3.client.ui.base.HasId;
import org.gwtbootstrap3.client.ui.base.HasPlaceholder;
import org.gwtbootstrap3.client.ui.base.HasReadOnly;
import org.gwtbootstrap3.client.ui.base.HasResponsiveness;
import org.gwtbootstrap3.client.ui.base.HasSize;
import org.gwtbootstrap3.client.ui.base.HasValidation;
import org.gwtbootstrap3.client.ui.base.ValueBoxBase;
import org.gwtbootstrap3.client.ui.constants.InputSize;
import org.gwtbootstrap3.client.ui.constants.Styles;
import org.gwtbootstrap3.client.ui.constants.Validation;
import org.gwtbootstrap3.client.ui.form.error.ErrorHandler;
import org.gwtbootstrap3.client.ui.form.error.ErrorHandlerType;
import org.gwtbootstrap3.client.ui.form.error.HasErrorHandler;
import org.gwtbootstrap3.client.ui.gwt.Composite;
import org.gwtbootstrap3.client.ui.html.Div;
import org.gwtbootstrap3.client.ui.html.Label;

public abstract class FormFloating<T extends Widget & HasEnabled & HasValidation<Validation>> extends Composite
    implements HasEnabled, HasValidation<Validation>, HasWidgets.ForIsWidget, HasId, HasReadOnly, HasResponsiveness, HasPlaceholder,
    HasAutoComplete, HasSize<InputSize>, HasErrorHandler {

  protected final T input;
  protected final ValueBoxBase valueBoxBase;
  protected final Label label;

  public FormFloating(T input, Function<T, ValueBoxBase> getValueBoxBase) {
    this.input = input;
    valueBoxBase = getValueBoxBase.apply(input);
    label = new Label();
    initWidget(buildWidget());
    assert asComplexPanel() != null;
    addStyleName(Styles.FORM_FLOATING);
    String uniqueId = Document.get().createUniqueId();
    valueBoxBase.getElement().setId(uniqueId);
    /**
     * A non-empty placeholder attribute is required on each <input> as our CSS-only floating label implementation relies on the
     * :placeholder-shown pseudo-element to detect when the input is empty. The placeholder text itself is not visible; only the <label>
     *   is shown to users.
     */
    valueBoxBase.setPlaceholder("");
    label.setFor(uniqueId);
  }

  protected ComplexPanel buildWidget() {
    Div div = new Div();
    div.add(input);
    div.add(label);
    return div;
  }

  public Label getLabel() {
    return label;
  }

  public T getInput() {
    return input;
  }

  public String getHTML() {
    return label.getHTML();
  }

  public void setHTML(String html) {
    label.setHTML(html);
  }

  public String getText() {
    return label.getText();
  }

  public void setText(String text) {
    label.setText(text);
  }

  public boolean isShowRequiredIndicator() {
    return label.isShowRequiredIndicator();
  }

  public void setShowRequiredIndicator(boolean required) {
    label.setShowRequiredIndicator(required);
  }

  public void setMaxLength(int maxLength) {
    valueBoxBase.setMaxLength(maxLength);
  }

  @Override
  public boolean isEnabled() {
    return input.isEnabled();
  }

  @Override
  public void setEnabled(boolean enabled) {
    input.setEnabled(enabled);
  }

  @Override
  public void setValidation(Validation state) {
    input.setValidation(state);
  }

  @Override
  public Validation getValidation() {
    return input.getValidation();
  }

  private ComplexPanel asComplexPanel() {
    return (ComplexPanel) getWidget();
  }

  @Override
  public void add(Widget w) {
    asComplexPanel().add(w);
  }

  @Override
  public void clear() {
    asComplexPanel().clear();
  }

  @Override
  public Iterator<Widget> iterator() {
    return asComplexPanel().iterator();
  }

  @Override
  public boolean remove(Widget w) {
    return asComplexPanel().remove(w);
  }

  @Override
  public void add(IsWidget w) {
    asComplexPanel().add(w);
  }

  @Override
  public boolean remove(IsWidget w) {
    return asComplexPanel().remove(w);
  }

  @Override
  public void setAutoComplete(boolean autoComplete) {
    valueBoxBase.setAutoComplete(autoComplete);
  }

  @Override
  public String getAutoComplete() {
    return valueBoxBase.getAutoComplete();
  }

  @Override
  public void setPlaceholder(String placeholder) {
    valueBoxBase.setPlaceholder(placeholder);
  }

  @Override
  public String getPlaceholder() {
    return valueBoxBase.getPlaceholder();
  }

  @Override
  public boolean isReadOnly() {
    return valueBoxBase.isReadOnly();
  }

  @Override
  public void setReadOnly(boolean readOnly) {
    valueBoxBase.setReadOnly(readOnly);
  }

  @Override
  public void setSize(InputSize size) {
    valueBoxBase.setSize(size);
  }

  @Override
  public InputSize getSize() {
    return valueBoxBase.getSize();
  }

  @Override
  public ErrorHandler getErrorHandler() {
    return valueBoxBase.getErrorHandler();
  }

  @Override
  public void setErrorHandler(ErrorHandler errorHandler) {
    valueBoxBase.setErrorHandler(errorHandler);
  }

  @Override
  public ErrorHandlerType getErrorHandlerType() {
    return valueBoxBase.getErrorHandlerType();
  }

  @Override
  public void setErrorHandlerType(ErrorHandlerType errorHandlerType) {
    valueBoxBase.setErrorHandlerType(errorHandlerType);
  }
}
