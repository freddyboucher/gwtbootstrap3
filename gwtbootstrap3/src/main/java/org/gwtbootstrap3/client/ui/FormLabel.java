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

import org.gwtbootstrap3.client.ui.constants.Styles;
import org.gwtbootstrap3.client.ui.html.Label;

/**
 * @author Sven Jacobs
 * @author Steven Jardine
 */
public class FormLabel extends Label {

  public FormLabel() {
    this(null);
  }

  public FormLabel(String text) {
    this(text, Styles.FORM_LABEL);
  }

  protected FormLabel(String text, String styleName) {
    super(text);
    setStyleName(styleName);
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
