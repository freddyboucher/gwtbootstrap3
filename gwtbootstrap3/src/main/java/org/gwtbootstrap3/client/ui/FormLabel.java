package org.gwtbootstrap3.client.ui;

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

import com.google.gwt.dom.client.Document;
import com.google.gwt.dom.client.Element;
import org.gwtbootstrap3.client.ui.base.AbstractTextWidget;
import org.gwtbootstrap3.client.ui.constants.Attributes;
import org.gwtbootstrap3.client.ui.constants.Styles;
import org.gwtbootstrap3.client.ui.constants.TextColor;

/**
 * @author Sven Jacobs
 * @author Steven Jardine
 */
public class FormLabel extends AbstractTextWidget {

  private Element iconElement;
  private boolean showRequiredIndicator;

  /**
   * Constructor.
   */
  public FormLabel() {
    this(null);
  }

  public FormLabel(String text) {
    this(text, Styles.FORM_LABEL);
  }

  protected FormLabel(String text, String styleName) {
    super(Document.get().createLabelElement());
    setStyleName(styleName);
    if (text != null) {
      setText(text);
    }
  }

  protected void onChange() {
    if (iconElement != null) {
      iconElement.removeFromParent();
    }
    String html = getHTML();
    if (showRequiredIndicator && html != null && !"".equals(html)) {
      iconElement = createRequiredElement();
      getElement().appendChild(iconElement);
    }
  }

  /**
   * @return a new icon element. We only create this when {@link #iconElement} is null or the
   * {@link #showRequiredIndicator} has changed.
   */
  protected Element createRequiredElement() {
    Element sup = Document.get().createElement("sup");
    sup.addClassName(TextColor.DANGER.getCssName());
    sup.setInnerText("*");
    return sup;
  }

  /**
   * @return does this label show required?
   */
  public boolean getShowRequiredIndicator() {
    return showRequiredIndicator;
  }

  public void setFor(String f) {
    if (f != null) {
      getElement().setAttribute(Attributes.FOR, f);
    } else {
      getElement().removeAttribute(Attributes.FOR);
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setHTML(String html) {
    super.setHTML(html);
    onChange();
  }

  /**
   * @param should this label show as required?
   */
  public void setShowRequiredIndicator(boolean required) {
    showRequiredIndicator = required;
    onChange();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setText(String text) {
    super.setText(text);
    onChange();
  }

  @Override
  protected void onLoad() {
    super.onLoad();
    if (getParent().getStyleName().contains(Styles.ROW)) {
      removeStyleName(Styles.FORM_LABEL);
      addStyleName(Styles.COL_FORM_LABEL);
    }
  }
}
