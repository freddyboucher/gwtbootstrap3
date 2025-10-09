package org.gwtbootstrap3.extras.fullcalendar.client.ui;

import com.google.gwt.core.client.GWT;
import com.google.gwt.core.client.ScriptInjector;
import com.google.gwt.junit.client.GWTTestCase;
import com.google.gwt.resources.client.ClientBundle;
import com.google.gwt.resources.client.TextResource;
import com.google.gwt.user.client.ui.RootPanel;
import elemental2.core.JsDate;
import java.util.concurrent.atomic.AtomicBoolean;
import org.gwtbootstrap3.client.GwtBootstrap3EntryPoint;

public class FullCalendarTest extends GWTTestCase {

  @Override
  public String getModuleName() {
    return "org.gwtbootstrap3.extras.fullcalendar.FullCalendarNoResources";
  }

  @Override
  protected void gwtSetUp() throws Exception {
    super.gwtSetUp();
    RootPanel.get().clear();
    new GwtBootstrap3EntryPoint().onModuleLoad();
    // we have to inject a babel modified version of fullcalendar-6.1.19.min.cache.js in order to be compatible with htmlunit
    ScriptInjector.fromString(Resources.INSTANCE.fullcalendar().getText()).setWindow(ScriptInjector.TOP_WINDOW).inject();
  }

  public void testFullCalendar() {
    AtomicBoolean eventAddCalled = new AtomicBoolean(false);
    AtomicBoolean eventChangeCalled = new AtomicBoolean(false);
    AtomicBoolean eventRemoveCalled = new AtomicBoolean(false);
    Option option = new Option();
    option.setEventAdd((event, relatedEvents, revert) -> eventAddCalled.set(true));
    option.setEventChange((event, relatedEvents, oldEvent, revert) -> eventChangeCalled.set(true));
    option.setEventRemove((event, relatedEvents, revert) -> eventRemoveCalled.set(true));
    FullCalendar fullCalendar = new FullCalendar(option);
    RootPanel.get().add(fullCalendar);
    assertNotNull(fullCalendar.getCalendar());
    assertEquals(0, fullCalendar.getCalendar().getEvents().getLength());
    Event event = new Event();
    event.start = new JsDate();
    event.title = "Title";
    fullCalendar.calendar.addEvent(event);
    assertEquals(1, fullCalendar.getCalendar().getEvents().getLength());
    assertTrue(eventAddCalled.get());
    event = fullCalendar.getCalendar().getEvents().getAt(0);
    event.setEnd(new JsDate());
    assertTrue(eventChangeCalled.get());
    event.remove();
    assertTrue(eventRemoveCalled.get());
  }

  public interface Resources extends ClientBundle {
    Resources INSTANCE = GWT.create(Resources.class);

    @Source("fullcalendar-6.1.19.min.cache.js")
    TextResource fullcalendar();
  }
}