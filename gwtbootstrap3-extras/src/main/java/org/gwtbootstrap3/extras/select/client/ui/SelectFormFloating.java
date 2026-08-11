package org.gwtbootstrap3.extras.select.client.ui;

import com.google.gwt.uibinder.client.UiChild;
import com.google.gwt.user.client.ui.Widget;
import org.gwtbootstrap3.client.ui.FormFloating;

public class SelectFormFloating extends FormFloating<Select> {

  public SelectFormFloating() {
    super(new Select(), select -> select.textBox);
    input.superAdd(label);
    initWidget(input, input.textBox);
  }

  @UiChild(limit = 0)
  public void addOption(Widget widget) {
    input.add(widget);
  }
}
