package org.gwtbootstrap3.extras.datepicker.client;

import com.google.gwt.core.client.GWT;
import com.google.gwt.resources.client.ClientBundle;
import com.google.gwt.resources.client.TextResource;

public interface DatePickerTestClientBundle extends ClientBundle {

  DatePickerTestClientBundle INSTANCE = GWT.create(DatePickerTestClientBundle.class);

  @Source("resource/js/bootstrap-datepicker-" + DatePickerClientBundle.VERSION + ".min.cache.js")
  TextResource datePicker();
}
