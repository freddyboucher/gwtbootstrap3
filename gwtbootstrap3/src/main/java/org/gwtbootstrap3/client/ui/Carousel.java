package org.gwtbootstrap3.client.ui;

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

import com.google.gwt.event.shared.HandlerRegistration;
import elemental2.dom.Event;
import org.gwtbootstrap3.client.shared.event.CarouselSlidEvent;
import org.gwtbootstrap3.client.shared.event.CarouselSlidHandler;
import org.gwtbootstrap3.client.shared.event.CarouselSlideEvent;
import org.gwtbootstrap3.client.shared.event.CarouselSlideHandler;
import org.gwtbootstrap3.client.shared.js.bootstrap;
import org.gwtbootstrap3.client.ui.constants.Attributes;
import org.gwtbootstrap3.client.ui.constants.Styles;
import org.gwtbootstrap3.client.ui.html.Div;

/**
 * @author Joshua Godi
 */
public class Carousel extends Div {
  public static final String CAROUSEL = "carousel";
  public static final String PREV = "prev";
  public static final String NEXT = "next";

  public Carousel() {
    // Set the default styles
    setStyleName(Styles.CAROUSEL);
    addStyleName(Styles.SLIDE);

    // Set the default attribute
    getElement().setAttribute(Attributes.DATA_RIDE, CAROUSEL);
  }

  @Override
  protected void onLoad() {
    super.onLoad();

    // Bind jquery events
    asHTMLElement().removeEventListener("slide.bs.carousel", this::onSlide);
    asHTMLElement().removeEventListener("slid.bs.carousel", this::onSlid);
  }

  @Override
  protected void onUnload() {
    super.onUnload();

    // Unbind events
    asHTMLElement().removeEventListener("slide.bs.carousel", this::onSlide);
    asHTMLElement().removeEventListener("slid.bs.carousel", this::onSlid);
  }

  public void setInterval(int interval) {
    getElement().setAttribute("data-bs-internal", String.valueOf(interval));
  }

  public void setPause(String pause) {
    getElement().setAttribute("data-bs-pause", pause);
  }

  public void setWrap(boolean wrap) {
    getElement().setAttribute("data-bs-wrap", Boolean.toString(wrap));
  }

  /**
   * Causes the carousel to cycle
   */
  public void cycleCarousel() {
    asBootstrapCarousel().cycle();
  }

  /**
   * Causes the carousel to pause movement
   */
  public void pauseCarousel() {
    asBootstrapCarousel().pause();
  }

  /**
   * Causes the carousel to jump to that slide
   */
  public void jumpToSlide(int slideNumber) {
    asBootstrapCarousel().to(slideNumber);
  }

  /**
   * Causes the carousel to go back
   */
  public void goToPrev() {
    asBootstrapCarousel().prev();
  }

  /**
   * Causes the carousel to go to the next slide
   */
  public void goToNext() {
    asBootstrapCarousel().next();
  }

  public HandlerRegistration addSlideHandler(CarouselSlideHandler carouselSlideHandler) {
    return addHandler(carouselSlideHandler, CarouselSlideEvent.getType());
  }

  public HandlerRegistration addSlidHandler(CarouselSlidHandler slidHandler) {
    return addHandler(slidHandler, CarouselSlidEvent.getType());
  }

  /**
   * Fired when the carousel is starting to change slides
   *
   * @param evt event
   */
  private void onSlide(Event evt) {
    fireEvent(new CarouselSlideEvent(this, evt));
  }

  /**
   * Fired when the carousel is finished changing slides
   *
   * @param evt event
   */
  private void onSlid(Event evt) {
    fireEvent(new CarouselSlidEvent(this, evt));
  }

  public bootstrap.Carousel asBootstrapCarousel() {
    return bootstrap.Carousel.getOrCreateInstance(this);
  }
}
