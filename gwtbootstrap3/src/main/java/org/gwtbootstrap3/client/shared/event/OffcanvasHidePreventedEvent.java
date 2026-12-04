package org.gwtbootstrap3.client.shared.event;

/*
 * #%L
 * GwtBootstrap3
 * %%
 * Copyright (C) 2013 - 2015 GwtBootstrap3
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

import com.google.gwt.event.shared.GwtEvent;
import elemental2.dom.Event;
import org.gwtbootstrap3.client.ui.Offcanvas;

/**
 * Fired when the offcanvas is shown, its backdrop is {@code static} and a click outside of the
 * offcanvas is performed, or the escape key is pressed while the {@code keyboard} option is
 * set to {@code false}.
 */
public class OffcanvasHidePreventedEvent extends GwtEvent<OffcanvasHidePreventedHandler> implements OffcanvasEvent {

  private static final Type<OffcanvasHidePreventedHandler> TYPE = new Type<>();

  private final Offcanvas offcanvas;
  private final Event nativeEvent;

  public static Type<OffcanvasHidePreventedHandler> getType() {
    return TYPE;
  }

  public OffcanvasHidePreventedEvent(Offcanvas offcanvas, Event nativeEvent) {
    this.offcanvas = offcanvas;
    this.nativeEvent = nativeEvent;
  }

  @Override
  public Offcanvas getOffcanvas() {
    return offcanvas;
  }

  @Override
  public Event getNativeEvent() {
    return nativeEvent;
  }

  @Override
  public Type<OffcanvasHidePreventedHandler> getAssociatedType() {
    return TYPE;
  }

  @Override
  protected void dispatch(OffcanvasHidePreventedHandler handler) {
    handler.onHidePrevented(this);
  }
}
