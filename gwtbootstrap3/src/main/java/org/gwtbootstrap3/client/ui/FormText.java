package org.gwtbootstrap3.client.ui;

import com.google.gwt.dom.client.Document;
import org.gwtbootstrap3.client.ui.base.AbstractTextWidget;
import org.gwtbootstrap3.client.ui.constants.Styles;

public class FormText extends AbstractTextWidget {

  public FormText() {
    super(Document.get().createDivElement());
    setStyleName(Styles.FORM_TEXT);
  }

  public FormText(String text) {
    this();
    setText(text);
  }
}
