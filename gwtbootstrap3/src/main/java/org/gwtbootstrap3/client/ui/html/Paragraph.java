package org.gwtbootstrap3.client.ui.html;

/*
 * #%L
 * GwtBootstrap3
 * %%
 * Copyright (C) 2017 GwtBootstrap3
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

import com.google.gwt.dom.client.ParagraphElement;
import com.google.gwt.safehtml.shared.SafeHtml;
import org.gwtbootstrap3.client.ui.base.HasAlignment;
import org.gwtbootstrap3.client.ui.base.HasTextColor;
import org.gwtbootstrap3.client.ui.base.helper.StyleHelper;
import org.gwtbootstrap3.client.ui.constants.Alignment;
import org.gwtbootstrap3.client.ui.constants.TextColor;
import org.gwtbootstrap3.client.ui.gwt.HTMLPanel;

/**
 * @author Sven Jacobs
 */
public class Paragraph extends HTMLPanel implements HasAlignment, HasTextColor {

  public Paragraph() {
    this("");
  }

  public Paragraph(String html) {
    super(ParagraphElement.TAG, html);
    // This is needed when embedding a <p> element.
    setHTML(html);
  }

  public Paragraph(SafeHtml safeHtml) {
    this(safeHtml.asString());
  }

  @Override
  public void setAlignment(Alignment alignment) {
    StyleHelper.addUniqueEnumStyleName(this, Alignment.class, alignment);
  }

  @Override
  public Alignment getAlignment() {
    return Alignment.fromStyleName(getStyleName());
  }

  @Override
  public void setTextColor(TextColor textColor) {
    StyleHelper.addUniqueEnumStyleName(this, TextColor.class, textColor);
  }

  @Override
  public TextColor getTextColor() {
    return TextColor.fromStyleName(getStyleName());
  }
}
