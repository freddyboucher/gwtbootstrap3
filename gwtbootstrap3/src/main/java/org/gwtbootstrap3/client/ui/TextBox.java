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
import com.google.gwt.text.shared.Parser;
import com.google.gwt.text.shared.Renderer;
import com.google.gwt.text.shared.testing.PassthroughParser;
import com.google.gwt.text.shared.testing.PassthroughRenderer;
import elemental2.dom.HTMLInputElement;
import jsinterop.base.Js;
import org.gwtbootstrap3.client.ui.base.TextBoxBase;
import org.gwtbootstrap3.client.ui.constants.Styles;

/**
 * @author Sven Jacobs
 * @author Joshua Godi
 * @author Pontus Enmark
 * @author Steven Jardine
 */
public class TextBox extends TextBoxBase {

  public TextBox() {
    this(Document.get().createTextInputElement());
  }

  public TextBox(Element element) {
    this(element, PassthroughRenderer.instance(), PassthroughParser.instance());
  }

  public TextBox(Element element, Renderer<String> renderer, Parser<String> parser) {
    super(element, renderer, parser);
    setStyleName(Styles.FORM_CONTROL);
  }

  public void clear() {
    setValue(null);
  }

  @Override
  public HTMLInputElement asHTMLElement() {
    return Js.cast(getElement());
  }
}
