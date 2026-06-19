package org.gwtbootstrap3.client.ui;

import com.google.gwt.dom.client.Document;
import com.google.gwt.user.client.ui.HasEnabled;
import com.google.gwt.user.client.ui.HasHTML;
import com.google.gwt.user.client.ui.Widget;
import java.util.function.Function;
import org.gwtbootstrap3.client.ui.base.TextBoxBase;
import org.gwtbootstrap3.client.ui.constants.Styles;
import org.gwtbootstrap3.client.ui.gwt.Composite;
import org.gwtbootstrap3.client.ui.html.Label;

public abstract class FormFloating<T extends Widget & HasEnabled> extends Composite implements HasHTML, HasEnabled {

  protected final T input;
  protected final TextBoxBase textBoxBase;
  protected final Label label;

  public FormFloating(T input, Function<T, TextBoxBase> getTextBoxBase) {
    this.input = input;
    textBoxBase = getTextBoxBase.apply(input);
    label = new Label();
  }

  protected void initWidget(Widget widget, TextBoxBase textBoxBase) {
    initWidget(widget);
    addStyleName(Styles.FORM_FLOATING);
    String uniqueId = Document.get().createUniqueId();
    textBoxBase.getElement().setId(uniqueId);
    /**
     * A non-empty placeholder attribute is required on each <input> as our CSS-only floating label implementation relies on the
     * :placeholder-shown pseudo-element to detect when the input is empty. The placeholder text itself is not visible; only the <label>
     *   is shown to users.
     */
    textBoxBase.setPlaceholder("");
    label.setFor(uniqueId);
  }

  public Label getLabel() {
    return label;
  }

  public T getInput() {
    return input;
  }

  @Override
  public String getHTML() {
    return label.getHTML();
  }

  @Override
  public void setHTML(String html) {
    label.setHTML(html);
  }

  @Override
  public String getText() {
    return label.getText();
  }

  @Override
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
    textBoxBase.setMaxLength(maxLength);
  }

  @Override
  public boolean isEnabled() {
    return input.isEnabled();
  }

  @Override
  public void setEnabled(boolean enabled) {
    input.setEnabled(enabled);
  }
}
