package org.gwtbootstrap3.client;

import com.google.gwt.core.client.GWT;
import com.google.gwt.resources.client.ClientBundle;
import com.google.gwt.resources.client.TextResource;

public interface GwtBootstrap3ClientBundle extends ClientBundle {

  GwtBootstrap3ClientBundle INSTANCE = GWT.create(GwtBootstrap3ClientBundle.class);

  @Source("resource/js/jquery-3.7.1.min.cache.js")
  TextResource jQuery();

  @Source("resource/js/bootstrap.bundle-5.3.9.min.cache.js")
  TextResource bootstrap();
}
