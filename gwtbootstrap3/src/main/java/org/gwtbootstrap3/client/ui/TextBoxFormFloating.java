package org.gwtbootstrap3.client.ui;

import org.gwtbootstrap3.client.ui.html.Div;

public class TextBoxFormFloating extends FormFloating<TextBox> {

  public TextBoxFormFloating() {
    super(new TextBox(), textBox -> textBox);
    Div div = new Div();
    div.add(input);
    div.add(label);
    initWidget(div, input);
  }
}
