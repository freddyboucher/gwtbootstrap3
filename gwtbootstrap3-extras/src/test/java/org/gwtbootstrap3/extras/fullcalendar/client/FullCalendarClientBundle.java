package org.gwtbootstrap3.extras.fullcalendar.client;

import com.google.gwt.core.client.GWT;
import com.google.gwt.resources.client.ClientBundle;
import com.google.gwt.resources.client.TextResource;

public interface FullCalendarClientBundle extends ClientBundle {
  FullCalendarClientBundle INSTANCE = GWT.create(FullCalendarClientBundle.class);

  @Source("resource/js/fullcalendar-6.1.19.min.cache.js")
  TextResource getFullCalendarJS();

  @Source("resource/js/locales-all-6.1.19.global.min.cache.js")
  TextResource localesAllJS();
}
