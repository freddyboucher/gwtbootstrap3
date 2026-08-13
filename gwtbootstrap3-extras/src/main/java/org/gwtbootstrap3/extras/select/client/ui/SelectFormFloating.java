package org.gwtbootstrap3.extras.select.client.ui;

import com.google.gwt.uibinder.client.UiChild;
import com.google.gwt.user.client.ui.ComplexPanel;
import com.google.gwt.user.client.ui.Widget;
import org.gwtbootstrap3.client.ui.FormFloating;

public class SelectFormFloating extends FormFloating<Select> {

  public SelectFormFloating() {
    super(new Select(), select -> select.textBox);
  }

  @Override
  protected ComplexPanel buildWidget() {
    // Select.add() only accepts Option/OptGroup children, so it can't take the label through the normal add() path -
    // and it doesn't need to, since Select is itself a panel that can host the label directly.
    input.superAdd(label);
    return input;
  }

  @UiChild(limit = 0)
  public void addOption(Widget widget) {
    input.add(widget);
  }
}
