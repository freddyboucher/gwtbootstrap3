package org.gwtbootstrap3.extras.slider.client.ui;

import com.google.gwt.core.client.ScriptInjector;
import com.google.gwt.user.client.ui.RootPanel;
import java.util.Arrays;
import java.util.List;
import org.gwtbootstrap3.extras.CommonGWTTestCase;
import org.gwtbootstrap3.extras.slider.client.SliderClientBundle;

public class SliderTest extends CommonGWTTestCase {

  @Override
  protected void gwtSetUp() throws Exception {
    super.gwtSetUp();
    ScriptInjector.fromString(SliderClientBundle.INSTANCE.slider().getText()).setWindow(ScriptInjector.TOP_WINDOW).inject();
  }

  public void testSliderNotAttached() {
    Slider slider = new Slider();
    slider.setValue(2d);
    assertEquals(2d, slider.getValue());
  }

  public void testSliderAttached() {
    Slider slider = new Slider();
    RootPanel.get().add(slider);
    slider.setValue(2d);
    assertEquals(2d, slider.getValue());
  }

  public void testSetTicksNotAttached() {
    Slider slider = new Slider();
    List<Double> doubles = Arrays.asList(2d, 3d, 4d);
    slider.setTicks(doubles);
    assertEquals(doubles, slider.getTicks());
  }

  public void testSetTicksAttached() {
    Slider slider = new Slider();
    List<Double> doubles = Arrays.asList(2d, 3d, 4d);
    slider.setTicks(doubles);
    RootPanel.get().add(slider);
    assertEquals(doubles, slider.getTicks());
  }
}