package org.gwtbootstrap3.extras.slider.client.ui.base.event;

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
import javax.annotation.Nonnull;

/**
 * The slide disabled event is fired when the slider is disabled.
 */
public class SlideDisabledEvent extends GwtEvent<SlideDisabledHandler> {

  private static final Type<SlideDisabledHandler> TYPE = new Type<>();
  private final Event nativeEvent;

  public SlideDisabledEvent(@Nonnull Event nativeEvent) {
    this.nativeEvent = nativeEvent;
  }

  public static Type<SlideDisabledHandler> getType() {
    return TYPE;
  }

  @Override
  public Type<SlideDisabledHandler> getAssociatedType() {
    return TYPE;
  }

  @Override
  protected void dispatch(SlideDisabledHandler handler) {
    handler.onSlideDisabled(this);
  }
}
