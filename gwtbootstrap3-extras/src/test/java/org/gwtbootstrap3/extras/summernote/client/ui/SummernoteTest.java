package org.gwtbootstrap3.extras.summernote.client.ui;

import com.google.gwt.core.client.ScriptInjector;
import com.google.gwt.user.client.ui.RootPanel;
import org.gwtbootstrap3.extras.CommonGWTTestCase;
import org.gwtbootstrap3.extras.summernote.client.SummernoteEntryPoint;
import org.gwtbootstrap3.extras.summernote.client.SummernoteTestClientBundle;
import org.junit.Ignore;

public class SummernoteTest extends CommonGWTTestCase {

  @Override
  protected void gwtSetUp() throws Exception {
    super.gwtSetUp();
    new SummernoteEntryPoint().onModuleLoad();
    ScriptInjector.fromString(SummernoteTestClientBundle.INSTANCE.summernote().getText()).setWindow(ScriptInjector.TOP_WINDOW).inject();
  }

  public void testNotAttached() {
    Summernote summernote = new Summernote();
    summernote.setCode("test");
    assertEquals("test", summernote.getCode());
  }

  @Ignore("summernote-0.9.1.min.cache.js is not compatible with htmlunit even with babel conversion")
  public void _testAttached() {
    Summernote summernote = new Summernote();
    RootPanel.get().add(summernote);
    summernote.setCode("test");
    assertEquals("test", summernote.getCode());
  }
}