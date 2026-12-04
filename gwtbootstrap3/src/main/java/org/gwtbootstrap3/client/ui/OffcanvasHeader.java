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

import com.google.gwt.user.client.Element;
import com.google.gwt.user.client.ui.Widget;
import org.gwtbootstrap3.client.ui.base.button.CloseButton;
import org.gwtbootstrap3.client.ui.constants.ButtonDismiss;
import org.gwtbootstrap3.client.ui.constants.HeadingSize;
import org.gwtbootstrap3.client.ui.constants.Styles;
import org.gwtbootstrap3.client.ui.gwt.FlowPanel;

/**
 * @see Offcanvas
 */
public class OffcanvasHeader extends FlowPanel implements OffcanvasComponent, IsClosable {

  private final Heading heading = new Heading(HeadingSize.H5);
  private final CloseButton closeButton = new CloseButton();

  public OffcanvasHeader() {
    setStyleName(Styles.OFFCANVAS_HEADER);
    closeButton.setDataDismiss(ButtonDismiss.OFFCANVAS);
    add(closeButton);
  }

  public void setTitle(String title) {
    heading.setText(title);

    if (heading.getParent() == null) {
      insert(heading, 0);
    }
  }

  @Override
  public void setClosable(boolean closable) {
    if (closable) {
      add(closeButton);
    } else {
      closeButton.removeFromParent();
    }
  }

  @Override
  public boolean isClosable() {
    return closeButton.getParent() != null;
  }

  @Override
  protected void add(Widget child, Element container) {
    super.add(child, container);
    if (child instanceof Heading) {
      child.addStyleName(Styles.OFFCANVAS_TITLE);
    }
  }

  @Override
  protected void insert(Widget child, Element container, int beforeIndex, boolean domInsert) {
    super.insert(child, container, beforeIndex, domInsert);
    if (child instanceof Heading) {
      child.addStyleName(Styles.OFFCANVAS_TITLE);
    }
  }
}
