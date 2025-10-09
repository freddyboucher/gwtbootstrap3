package org.gwtbootstrap3.extras.summernote.client.ui;

import com.google.gwt.junit.client.GWTTestCase;
import com.google.gwt.user.client.ui.RootPanel;
import org.gwtbootstrap3.client.GwtBootstrap3EntryPoint;
import org.gwtbootstrap3.extras.summernote.client.SummernoteEntryPoint;
import org.junit.Ignore;

public class SummernoteTest extends GWTTestCase {

  @Override
  public String getModuleName() {
    return "org.gwtbootstrap3.extras.summernote.Summernote";
  }

  @Override
  protected void gwtSetUp() throws Exception {
    super.gwtSetUp();
    RootPanel.get().clear();
    new GwtBootstrap3EntryPoint().onModuleLoad();
    new SummernoteEntryPoint().onModuleLoad();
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