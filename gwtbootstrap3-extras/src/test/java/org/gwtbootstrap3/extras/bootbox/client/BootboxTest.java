package org.gwtbootstrap3.extras.bootbox.client;

import com.google.gwt.core.client.ScriptInjector;
import org.gwtbootstrap3.extras.CommonGWTTestCase;

public class BootboxTest extends CommonGWTTestCase {

  @Override
  protected void gwtSetUp() throws Exception {
    super.gwtSetUp();
    // we have to inject a modified version of bootbox-6.0.4.min.cache.js in order to be compatible with htmlunit
    ScriptInjector.fromString(BootboxClientBundle.INSTANCE.bootbox().getText()).setWindow(ScriptInjector.TOP_WINDOW).inject();
  }

  public void testAlert() {
    Bootbox.BootboxJQuery bootbox = Bootbox.alert("test");
    assertNotNull(bootbox);
    assertNotNull(bootbox.get(0));
    assertEquals("bootbox modal fade bootbox-alert in", bootbox.get(0).getClassName());
    bootbox.init(() -> bootbox.addClass("xxx"));
  }
}