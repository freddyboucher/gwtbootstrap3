package org.gwtbootstrap3.client.ui;

import com.google.gwt.dom.client.Document;
import com.google.gwt.user.client.ui.HasText;
import org.gwtbootstrap3.client.ui.base.HasValidation;
import org.gwtbootstrap3.client.ui.base.helper.StyleHelper;
import org.gwtbootstrap3.client.ui.base.mixin.HTMLMixin;
import org.gwtbootstrap3.client.ui.constants.FeedbackValidation;
import org.gwtbootstrap3.client.ui.gwt.Widget;

public class Feedback extends Widget implements HasValidation<FeedbackValidation>, HasText {

  private final HTMLMixin<Feedback> textMixin = new HTMLMixin<>(this);

  public Feedback() {
    this(FeedbackValidation.INVALID);
  }

  public Feedback(FeedbackValidation validation) {
    setElement(Document.get().createDivElement());
    setValidation(validation);
  }

  @Override
  public void setText(String text) {
    textMixin.setText(text);
  }

  @Override
  public String getText() {
    return textMixin.getText();
  }

  public String getHTML() {
    return textMixin.getHTML();
  }

  public void setHTML(String html) {
    textMixin.setHTML(html);
  }

  @Override
  public void setValidation(FeedbackValidation validation) {
    StyleHelper.addUniqueEnumStyleName(this, FeedbackValidation.class, validation);
  }

  @Override
  public FeedbackValidation getValidation() {
    return FeedbackValidation.fromStyleName(getStyleName());
  }
}
