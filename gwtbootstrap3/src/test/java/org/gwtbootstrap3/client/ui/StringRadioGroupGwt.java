package org.gwtbootstrap3.client.ui;

import java.util.concurrent.atomic.AtomicReference;
import org.gwtbootstrap3.client.ui.html.Div;

public class StringRadioGroupGwt extends BaseGwt {
  public void testGetValue() {
    StringRadioGroup stringRadioGroup = new StringRadioGroup("test");
    RadioFormCheck radio1 = new RadioFormCheck("test");
    radio1.setFormValue("radio1");
    stringRadioGroup.add(radio1);
    assertNull(stringRadioGroup.getValue());
    radio1.setValue(true);
    assertEquals("radio1", stringRadioGroup.getValue());
    radio1.setValue(false);
    assertNull(stringRadioGroup.getValue());
  }

  public void testAddValueChangeHandler() {
    AtomicReference<String> atomicReference = new AtomicReference<>();
    StringRadioGroup stringRadioGroup = new StringRadioGroup("test");
    stringRadioGroup.addValueChangeHandler(event -> atomicReference.set(event.getValue()));
    RadioFormCheck radio1 = new RadioFormCheck("test");
    radio1.setFormValue("radio1");
    stringRadioGroup.add(radio1);
    radio1.setValue(true, true);
    assertEquals("radio1", atomicReference.get());
    radio1.setValue(false, true);
    assertNull(stringRadioGroup.getValue());
  }

  public void testAddValueChangeHandler2() {
    AtomicReference<String> atomicReference = new AtomicReference<>();
    StringRadioGroup stringRadioGroup = new StringRadioGroup("test");
    stringRadioGroup.addValueChangeHandler(event -> atomicReference.set(event.getValue()));
    Div div = new Div();
    stringRadioGroup.add(div);
    RadioFormCheck radio1 = new RadioFormCheck("test");
    radio1.setFormValue("radio1");
    div.add(radio1);
    radio1.setValue(true, true);
    // Known limitation: adding a RadioFormCheck to a Widget already added to a StringRadioGroup does not trigger a ValueChangeEvent.
    assertNull(atomicReference.get());
  }
}