package org.gwtbootstrap3.client.ui;

import org.gwtbootstrap3.client.ui.html.Div;

public class TextAreaFormFloating extends FormFloating<TextArea> {

  public TextAreaFormFloating() {
    super(new TextArea(), textArea -> textArea);
    Div div = new Div();
    div.add(input);
    div.add(label);
    initWidget(div, input);
  }
}
