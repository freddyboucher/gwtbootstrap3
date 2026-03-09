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

import com.google.gwt.dom.client.Style;
import com.google.gwt.user.client.ui.HasText;
import org.gwtbootstrap3.client.ui.base.HasBgColor;
import org.gwtbootstrap3.client.ui.base.helper.StyleHelper;
import org.gwtbootstrap3.client.ui.constants.BgColor;
import org.gwtbootstrap3.client.ui.constants.Styles;
import org.gwtbootstrap3.client.ui.html.Div;

/**
 * @author Joshua Godi
 */
public class ProgressBar extends Div implements HasBgColor, HasText {

  public ProgressBar() {
    // Default style
    setStyleName(Styles.PROGRESS_BAR);
  }

  @Override
  public void setText(String text) {
    getElement().setInnerText(text);
  }

  @Override
  public String getText() {
    return getElement().getInnerText();
  }

  public void setPercent(double percent) {
    getElement().getStyle().setWidth(percent, Style.Unit.PCT);
  }

  public double getPercent() {
    String width = getElement().getStyle().getWidth();
    return width == null ? 0 : Double.parseDouble(width.substring(0, width.indexOf("%")));
  }

  public void setStriped(boolean striped) {
    setStyleName(Styles.PROGRESS_BAR_STRIPED, striped);
  }

  public boolean isStriped() {
    return getStyleName().contains(Styles.PROGRESS_BAR_STRIPED);
  }

  public void setAnimated(boolean striped) {
    setStyleName(Styles.PROGRESS_BAR_ANIMATED, striped);
  }

  public boolean isAnimated() {
    return getStyleName().contains(Styles.PROGRESS_BAR_ANIMATED);
  }

  @Override
  public void setBgColor(BgColor bgColor) {
    StyleHelper.addUniqueEnumStyleName(this, BgColor.class, bgColor);
  }

  @Override
  public BgColor getBgColor() {
    return BgColor.fromStyleName(getStyleName());
  }
}
