package org.gwtbootstrap3.extras.bootbox.client;

import com.google.gwt.core.client.GWT;
import com.google.gwt.resources.client.ClientBundle;
import com.google.gwt.resources.client.TextResource;

public interface BootboxClientBundle extends ClientBundle {

  BootboxClientBundle INSTANCE = GWT.create(BootboxClientBundle.class);

  @Source("resource/js/bootbox-6.0.4.min.cache.js")
  TextResource bootbox();
}