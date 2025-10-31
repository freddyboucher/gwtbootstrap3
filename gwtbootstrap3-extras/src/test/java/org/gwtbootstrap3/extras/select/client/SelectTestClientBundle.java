package org.gwtbootstrap3.extras.select.client;

import com.google.gwt.core.client.GWT;
import com.google.gwt.resources.client.ClientBundle;
import com.google.gwt.resources.client.TextResource;

public interface SelectTestClientBundle extends ClientBundle {

  SelectTestClientBundle INSTANCE = GWT.create(SelectTestClientBundle.class);

  @Source("resource/js/bootstrap-select-" + SelectClientBundle.VERSION + ".min.cache.js")
  TextResource select();
}
