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

import com.google.gwt.dom.client.Document;
import com.google.gwt.dom.client.Element;
import com.google.gwt.event.dom.client.ClickHandler;
import org.gwtbootstrap3.client.ui.base.HasType;
import org.gwtbootstrap3.client.ui.base.button.AbstractToggleButton;
import org.gwtbootstrap3.client.ui.base.helper.StyleHelper;
import org.gwtbootstrap3.client.ui.constants.ButtonType;
import org.gwtbootstrap3.client.ui.constants.IconType;
import org.gwtbootstrap3.client.ui.constants.Styles;

/**
 * Button based on {@code <button>} element with different types and sizes.
 * <p/>
 * <h3>UiBinder example</h3>
 * <p/>
 * <pre>
 * {@code
 *     <b:Button type="PRIMARY">Save</b:Button>
 *     <b:Button type="DANGER">Delete</b:Button>
 *     <b:Button type="INFO" block="true>I'm a block level button</b:Button>
 * }
 * </pre>
 *
 * @author Sven Jacobs
 * @see AbstractToggleButton
 * @see SubmitButton
 */
public class Button extends AbstractToggleButton implements HasType<ButtonType> {

  /**
   * Creates button with DEFAULT type.
   */
  public Button() {
    setType(ButtonType.SECONDARY);
  }

  /**
   * Creates button with specified text
   *
   * @param text Text contents of button
   */
  public Button(String text) {
    this();
    setText(text);
  }

  public Button(String text, ClickHandler handler) {
    this(text);
    addClickHandler(handler);
  }

  public Button(String text, IconType iconType, ClickHandler clickHandler) {
    this(text, clickHandler);
    setIcon(iconType);
  }

  @Override
  protected Element createElement() {
    return Document.get().createPushButtonElement().cast();
  }

  @Override
  public void setType(ButtonType type) {
    StyleHelper.addUniqueEnumStyleName(this, ButtonType.class, type);
  }

  @Override
  public ButtonType getType() {
    return ButtonType.fromStyleName(getStyleName());
  }

  public void setToggle(boolean toggle) {
    if (toggle) {
      getElement().setAttribute("data-bs-toggle", "button");
    } else {
      getElement().removeAttribute("data-bs-toggle");
    }
  }

  public boolean isActive() {
    return getStyleName().contains(Styles.ACTIVE);
  }
}
