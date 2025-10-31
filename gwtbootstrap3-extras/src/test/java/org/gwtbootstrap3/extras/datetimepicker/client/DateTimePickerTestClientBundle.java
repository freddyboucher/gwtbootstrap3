package org.gwtbootstrap3.extras.datetimepicker.client;

import com.google.gwt.core.client.GWT;
import com.google.gwt.resources.client.ClientBundle;
import com.google.gwt.resources.client.TextResource;

public interface DateTimePickerTestClientBundle extends ClientBundle {

  DateTimePickerTestClientBundle INSTANCE = GWT.create(DateTimePickerTestClientBundle.class);

  @Source("resource/js/bootstrap-datetimepicker-" + DateTimePickerClientBundle.VERSION + ".min.cache.js")
  TextResource dateTimePicker();
}
