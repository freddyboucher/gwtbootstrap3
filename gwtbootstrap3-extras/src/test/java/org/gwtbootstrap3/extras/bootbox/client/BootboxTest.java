package org.gwtbootstrap3.extras.bootbox.client;

import com.google.gwt.core.client.GWT;
import com.google.gwt.core.client.ScriptInjector;
import com.google.gwt.junit.client.GWTTestCase;
import com.google.gwt.resources.client.ClientBundle;
import com.google.gwt.resources.client.TextResource;
import com.google.gwt.user.client.ui.RootPanel;
import org.gwtbootstrap3.client.GwtBootstrap3EntryPoint;

public class BootboxTest extends GWTTestCase {

  @Override
  public String getModuleName() {
    return "org.gwtbootstrap3.extras.bootbox.BootboxNoResources";
  }

  @Override
  protected void gwtSetUp() throws Exception {
    super.gwtSetUp();
    RootPanel.get().clear();
    new GwtBootstrap3EntryPoint().onModuleLoad();
    // we have to inject a modified version of bootbox-6.0.4.min.cache.js in order to be compatible with htmlunit
    ScriptInjector.fromString(Resources.INSTANCE.bootbox().getText()).setWindow(ScriptInjector.TOP_WINDOW).inject();
  }

  public void testAlert() {
    Bootbox.BootboxJQuery bootbox = Bootbox.alert("test");
    assertNotNull(bootbox);
    assertNotNull(bootbox.get(0));
    assertEquals("bootbox modal fade bootbox-alert in", bootbox.get(0).getClassName());
    bootbox.init(() -> bootbox.addClass("xxx"));
  }

  public interface Resources extends ClientBundle {
    Resources INSTANCE = GWT.create(Resources.class);

    @Source("bootbox-6.0.4.min.cache.js")
    TextResource bootbox();
  }
}