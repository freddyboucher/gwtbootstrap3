package org.gwtbootstrap3.extras.select.client.ui;

import com.google.gwt.user.client.ui.HasWidgets;
import com.google.gwt.user.client.ui.IsWidget;
import com.google.gwt.user.client.ui.Widget;
import java.util.Iterator;
import org.gwtbootstrap3.client.ui.FormFloating;

public class SelectFormFloating extends FormFloating<Select> implements HasWidgets.ForIsWidget {

  protected SelectFormFloating() {
    super(new Select(), select -> select.textBox);
    input.superAdd(label);
    initWidget(input, input.textBox);
  }

  @Override
  public void add(Widget w) {
    input.add(w);
  }

  @Override
  public void clear() {
    input.clear();
  }

  @Override
  public Iterator<Widget> iterator() {
    return input.iterator();
  }

  @Override
  public boolean remove(Widget w) {
    return input.remove(w);
  }

  @Override
  public void add(IsWidget w) {
    input.add(w);
  }

  @Override
  public boolean remove(IsWidget w) {
    return input.remove(w);
  }
}
