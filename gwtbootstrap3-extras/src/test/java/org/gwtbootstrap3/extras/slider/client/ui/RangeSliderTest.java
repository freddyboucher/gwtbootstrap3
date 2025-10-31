package org.gwtbootstrap3.extras.slider.client.ui;

import static org.gwtbootstrap3.client.shared.js.BootstrapJQuery.$;

import com.google.gwt.core.client.ScriptInjector;
import com.google.gwt.user.client.ui.RootPanel;
import org.gwtbootstrap3.extras.CommonGWTTestCase;
import org.gwtbootstrap3.extras.slider.client.SliderClientBundle;
import org.junit.Ignore;

public class RangeSliderTest extends CommonGWTTestCase {

  @Override
  protected void gwtSetUp() throws Exception {
    super.gwtSetUp();
    ScriptInjector.fromString(SliderClientBundle.INSTANCE.slider().getText()).setWindow(ScriptInjector.TOP_WINDOW).inject();
  }

  public void testSliderNotAttached() {
    RangeSlider slider = new RangeSlider();
    Range value = Range.create(1d, 2d);
    slider.setValue(value);
    assertEquals(value.toString(), slider.getValue().toString());
  }

  public void testSliderAttached() {
    RangeSlider slider = new RangeSlider();
    RootPanel.get().add(slider);
    Range value = Range.create(1d, 2d);
    slider.setValue(value);
    assertEquals(value.toString(), slider.getValue().toString());
  }

  @Ignore
  public void testFormatter() {
    RangeSlider slider = new RangeSlider();
    RootPanel.get().add(slider);
    slider.setFormatter(any -> {
      if (any instanceof Range) {
        Range range = (Range) any;
        return "Range: [" + range.getMinValue() + "," + range.getMaxValue() + "]";
      }
      return null;
    });
    slider.setValue(Range.create(1d, 2d));
    assertEquals("Range: [1,2]", $(slider.getParent()).find(".tooltip-main .tooltip-inner").text());
  }
}