package org.gwtbootstrap3.demo.client.application.extras;

/*
 * #%L
 * GwtBootstrap3
 * %%
 * Copyright (C) 2013 GwtBootstrap3
 * %%
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 * #L%
 */

import com.google.gwt.core.client.GWT;
import com.google.gwt.resources.client.TextResource;
import com.google.gwt.uibinder.client.UiBinder;
import com.google.gwt.uibinder.client.UiField;
import com.google.gwt.user.client.ui.Widget;
import elemental2.dom.DomGlobal;
import java.util.function.Function;
import org.gwtbootstrap3.client.ui.gwt.Composite;
import org.gwtbootstrap3.demo.client.GwtBootstrap3DemoClientBundle;
import org.gwtbootstrap3.demo.client.ui.PrettyPre;
import org.gwtbootstrap3.extras.fullcalendar.client.ui.Event;
import org.gwtbootstrap3.extras.fullcalendar.client.ui.FullCalendar;
import org.gwtbootstrap3.extras.fullcalendar.client.ui.Option;

/**
 * @author Jeff Isenhart
 */
public class FullCalendarView extends Composite {
  private static final Binder BINDER = GWT.create(Binder.class);

  @UiField(provided = true)
  FullCalendar basicCalendar;
  @UiField
  PrettyPre basicJs;
  @UiField(provided = true)
  FullCalendar localizedCalendar;
  @UiField(provided = true)
  FullCalendar backgroundEventsCalendar;
  @UiField
  PrettyPre backgroundEventsJs;
  @UiField(provided = true)
  FullCalendar multimonthViewCalendar;
  @UiField
  PrettyPre multimonthViewJs;

  interface Binder extends UiBinder<Widget, FullCalendarView> {
  }

  public FullCalendarView() {
    {
      Option option = Option.create(readText(GwtBootstrap3DemoClientBundle::calendarSelectable));
      basicCalendar = new FullCalendar(option);
    }
    {
      Option option = new Option();
      option.set("locale", "fr");
      option.set("selectable", true);
      option.setSelect(select -> {
        String prompt = DomGlobal.window.prompt("Event Title:");
        FullCalendar.Calendar calendar = select.getAsAny("view").asPropertyMap().getAsAny("calendar").cast();
        if (prompt != null) {
          Event event = new Event();
          event.title = prompt;
          event.start = select.getAsAny("start").cast();
          event.end = select.getAsAny("end").cast();
          event.allDay = select.getAsAny("allDay").cast();
          calendar.addEvent(event);
        }
        calendar.unselect();
      });
      option.setEventClick(eventClickInfo -> {
        if (DomGlobal.confirm("Are you sure you want to delete this event?")) {
          eventClickInfo.getAsAny("event").<Event>cast().remove();
        }
      });
      localizedCalendar = new FullCalendar(option);
    }
    {
      Option option = Option.create(readText(GwtBootstrap3DemoClientBundle::calendarBackgroundEvents));
      backgroundEventsCalendar = new FullCalendar(option);
    }
    {
      Option option = Option.create(readText(GwtBootstrap3DemoClientBundle::calendarMultimonthView));
      multimonthViewCalendar = new FullCalendar(option);
    }

    initWidget(BINDER.createAndBindUi(this));
    basicJs.setText(readText(GwtBootstrap3DemoClientBundle::calendarSelectable));
    backgroundEventsJs.setText(readText(GwtBootstrap3DemoClientBundle::calendarBackgroundEvents));
    multimonthViewJs.setText(readText(GwtBootstrap3DemoClientBundle::calendarMultimonthView));
  }

  private String readText(Function<GwtBootstrap3DemoClientBundle, TextResource> filename) {
    return filename.apply(GwtBootstrap3DemoClientBundle.INSTANCE).getText().replaceFirst("return ", "");
  }
}
