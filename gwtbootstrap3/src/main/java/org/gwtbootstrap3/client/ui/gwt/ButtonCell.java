package org.gwtbootstrap3.client.ui.gwt;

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

import com.google.gwt.cell.client.Cell;
import com.google.gwt.dom.builder.shared.ElementBuilder;
import com.google.gwt.dom.builder.shared.HtmlBuilderFactory;
import com.google.gwt.dom.builder.shared.HtmlButtonBuilder;
import com.google.gwt.safehtml.shared.SafeHtml;
import com.google.gwt.safehtml.shared.SafeHtmlBuilder;
import com.google.gwt.text.shared.SimpleSafeHtmlRenderer;
import com.google.gwt.user.client.ui.HasEnabled;
import org.gwtbootstrap3.client.ui.constants.ButtonSize;
import org.gwtbootstrap3.client.ui.constants.ButtonType;
import org.gwtbootstrap3.client.ui.constants.IconType;
import org.gwtbootstrap3.client.ui.constants.Margin;
import org.gwtbootstrap3.client.ui.constants.Styles;

public class ButtonCell extends com.google.gwt.cell.client.ButtonCell implements HasEnabled {

  protected IconType icon;
  protected ButtonType type = ButtonType.SECONDARY;
  protected ButtonSize size = ButtonSize.DEFAULT;
  protected boolean enabled = true;
  protected Margin iconMargin;

  public ButtonCell() {
    super(SimpleSafeHtmlRenderer.getInstance());
  }

  public ButtonCell(ButtonType type) {
    this();
    this.type = type;
  }

  public ButtonCell(IconType icon) {
    this();
    this.icon = icon;
  }

  public ButtonCell(ButtonSize size) {
    this();
    this.size = size;
  }

  public ButtonCell(ButtonType type, IconType icon) {
    this();
    this.type = type;
    this.icon = icon;
  }

  public ButtonCell(ButtonType type, ButtonSize size) {
    this();
    this.type = type;
    this.size = size;
  }

  public ButtonCell(IconType icon, ButtonSize size) {
    this();
    this.icon = icon;
    this.size = size;
  }

  public ButtonCell(IconType icon, ButtonType type, ButtonSize size) {
    this();
    this.icon = icon;
    this.type = type;
    this.size = size;
  }

  @Override
  public boolean isEnabled() {
    return enabled;
  }

  @Override
  public void setEnabled(boolean enabled) {
    this.enabled = enabled;
  }

  @Override
  public void render(Cell.Context context, SafeHtml data, SafeHtmlBuilder sb) {
    HtmlButtonBuilder builder = HtmlBuilderFactory.get().createPushButtonBuilder();
    builder.className(Styles.BTN + " " + type.getCssName() + " " + size.getCssName());
    if (!enabled) {
      builder.disabled();
    }
    builder.tabIndex(-1);
    if (icon != null) {
      ElementBuilder i = builder.trustedStart("i");
      i.className(Styles.BOOTSTRAP_ICON_BASE + " " + icon.getCssName() + (iconMargin != null ? " " + iconMargin.getCssName() : ""))
          .end("i");
      if (data != null) {
        builder.startSpan().html(data).endSpan();
      }
    } else if (data != null) {
      builder.html(data);
    }
    sb.append(builder.asSafeHtml());
  }

  public void setIcon(IconType icon) {
    this.icon = icon;
  }

  public void setType(ButtonType type) {
    this.type = type;
  }

  public void setSize(ButtonSize size) {
    this.size = size;
  }

  public void setIconMargin(Margin iconMargin) {
    this.iconMargin = iconMargin;
  }
}
