package org.gwtbootstrap3.client.ui;

import org.gwtbootstrap3.client.ui.base.HasType;
import org.gwtbootstrap3.client.ui.constants.InputType;
import org.gwtbootstrap3.client.ui.html.Div;

public class InputFormFloating extends FormFloating<Input> implements HasType<InputType> {

  public InputFormFloating() {
    super(new Input(), _input -> _input);
    Div div = new Div();
    div.add(input);
    div.add(label);
    initWidget(div, input);
  }

  @Override
  public void setType(InputType type) {
    input.setType(type);
  }

  @Override
  public InputType getType() {
    return input.getType();
  }

  public void setMin(String min) {
    input.setMin(min);
  }

  public void setMax(String max) {
    input.setMax(max);
  }
}
