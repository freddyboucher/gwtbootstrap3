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

import com.google.gwt.user.client.ui.Widget;
import org.gwtbootstrap3.client.ui.base.AbstractListItem;
import org.gwtbootstrap3.client.ui.constants.Styles;
import org.gwtbootstrap3.client.ui.html.OrderedList;

/**
 * @author Joshua Godi
 */
public class Breadcrumbs extends OrderedList {
  public Breadcrumbs() {
    setStyleName(Styles.BREADCRUMB);
  }

  public Breadcrumbs(AbstractListItem... widgets) {
    super(widgets);
    setStyleName(Styles.BREADCRUMB);
  }

  @Override
  public void add(Widget w) {
    if (w instanceof AbstractListItem) {
      w.addStyleName(Styles.BREADCRUMB_ITEM);
    }
    super.add(w);
  }

  public void setSeparator(String separator) {
    getElement().setAttribute("style", "--bs-breadcrumb-divider: '" + separator + "';");
  }
}
