package org.gwtbootstrap3.client.shared.js;

import static org.gwtbootstrap3.client.shared.js.JQuery.Settings;
import static org.gwtbootstrap3.client.shared.js.JQuery.jQuery;

import com.google.gwt.core.client.ScriptInjector;
import com.google.gwt.junit.client.GWTTestCase;
import com.google.gwt.user.client.ui.RootPanel;
import elemental2.core.JsArray;
import java.util.concurrent.atomic.AtomicBoolean;
import jsinterop.base.JsPropertyMap;
import org.gwtbootstrap3.client.GwtBootstrap3ClientBundle;

public class JQueryTest extends GWTTestCase {

  @Override
  public String getModuleName() {
    return "org.gwtbootstrap3.GwtBootstrap3Base";
  }

  @Override
  protected void gwtSetUp() throws Exception {
    super.gwtSetUp();
    RootPanel.get().clear();
    ScriptInjector.fromString(GwtBootstrap3ClientBundle.INSTANCE.jQuery().getText()).setWindow(ScriptInjector.TOP_WINDOW).inject();
    ScriptInjector.fromString(GwtBootstrap3ClientBundle.INSTANCE.bootstrap().getText()).setWindow(ScriptInjector.TOP_WINDOW).inject();
  }

  public void testJquery() {
    assertNotNull(jQuery);
  }

  public void testIsArray() {
    assertTrue(jQuery.isArray(JsArray.of()));
    assertFalse(jQuery.isArray(JsPropertyMap.of()));
  }

  public void testAjaxError() {
    delayTestFinish(1000);
    AtomicBoolean called = new AtomicBoolean();
    Settings settings = new Settings();
    settings.url = "fake";
    settings.error = (jqXHR, textStatus, errorThrown) -> {
      assertEquals(404, jqXHR.status.asInt());
      assertEquals("error", textStatus);
      assertEquals("Not Found", errorThrown);
      called.set(true);
      finishTest();
    };
    jQuery.ajax(settings);
    assertFalse(called.get());
  }

  public void testAjaxSuccess() {
    delayTestFinish(1000);
    AtomicBoolean called = new AtomicBoolean();
    Settings settings = new Settings();
    settings.url = "";
    settings.success = (data, textStatus, jqXHR) -> {
      assertTrue(data.asString().startsWith("<!doctype html>"));
      assertEquals("success", textStatus);
      assertEquals(200, jqXHR.status.asInt());
      called.set(true);
      finishTest();
    };
    jQuery.ajax(settings);
    assertFalse(called.get());
  }
}