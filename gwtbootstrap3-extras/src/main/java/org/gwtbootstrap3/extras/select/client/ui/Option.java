package org.gwtbootstrap3.extras.select.client.ui;

/*
 * #%L
 * GwtBootstrap3
 * %%
 * Copyright (C) 2013 - 2016 GwtBootstrap3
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

import com.google.gwt.event.logical.shared.ValueChangeEvent;
import com.google.gwt.user.client.TakesValue;
import com.google.gwt.user.client.ui.Widget;
import elemental2.core.JsMap;
import elemental2.dom.DomGlobal;
import elemental2.dom.HTMLOptionElement;
import jsinterop.base.Js;
import jsinterop.base.JsPropertyMap;
import org.gwtbootstrap3.client.ui.DropdownItem;
import org.gwtbootstrap3.client.ui.constants.Styles;
import org.gwtbootstrap3.client.ui.html.Span;

/**
 * Select option widget.
 *
 * @author Xiaodong Sun
 */
public class Option extends DropdownItem implements TakesValue<String> {

  public static final String __OPTION = "__option";
  private String value;
  private boolean valueDefined;
  protected final HTMLOptionElement optionElement;
  protected final Span span = new Span();
  protected JsMap<Integer, Integer> diacriticsMap;

  public Option() {
    optionElement = Js.cast(DomGlobal.document.createElement("option"));
    Js.<JsPropertyMap>cast(optionElement).set(__OPTION, this);
    anchor.addStyleName("text-truncate");
    // Kept out of the tab order: navigation happens via arrow keys on the textBox, which keeps DOM focus there the
    // whole time - Tab always leaves the widget instead of landing inside the dropdown menu.
    anchor.setTabIndex(-1);
    anchor.add(span);
    addClickHandler(event -> {
      if (isEnabled()) {
        SelectBase parent = findParent();
        if (parent instanceof Select) {
          if (!isSelected()) {
            setSelected(true, true);
          }
          parent.hideDropdown();
          parent.restoreFocus();
        } else if (parent instanceof MultipleSelect) {
          setSelected(!isSelected(), true);
          parent.restoreFocus();
          parent.updateTextBoxPlaceholder();
        }
      }
    });
  }

  public Option(String text) {
    this();
    setText(text);
  }

  public Option(String text, String value) {
    this(text);
    setValue(value);
  }

  @Override
  public void setText(String text) {
    span.setText(text);
    optionElement.text = text;
  }

  @Override
  public String getText() {
    return optionElement.text;
  }

  @Override
  public void removeFromParent() {
    super.removeFromParent();
    optionElement.remove();
  }

  /**
   * Returns <code>true</code> if the option is selected.
   *
   * @return <code>true</code> if the option is selected
   */
  public boolean isSelected() {
    return optionElement.selected;
  }

  protected boolean hasDisabledOptGroupParent() {
    Widget widget = getParent();
    while (!(widget instanceof OptGroup && !((OptGroup) widget).isEnabled()) && widget != null && !(widget instanceof SelectBase)) {
      widget = widget.getParent();
    }
    return widget instanceof OptGroup;
  }

  protected SelectBase findParent() {
    Widget widget = getParent();
    while (!(widget instanceof SelectBase) && widget != null) {
      widget = widget.getParent();
    }
    if (widget != null) {
      return (SelectBase) widget;
    }
    return null;
  }

  /**
   * Selects/deselects the option.
   *
   * @param selected
   * @param fireValueChangeEvent
   */
  protected void setSelected(boolean selected, boolean fireValueChangeEvent) {
    setSelected(selected);
    setActive(selected);
    setCurrent(isCurrent(), false);

    if (fireValueChangeEvent) {
      SelectBase parent = findParent();
      if (parent != null) {
        ValueChangeEvent.fire(parent, parent.getValue());
      }
    }
  }

  public void setSelected(boolean selected) {
    if (isDivider() && selected) {
      throw new UnsupportedOperationException("Divider cannot be selected");
    }
    optionElement.selected = selected;
  }

  @Override
  public void setValue(String value) {
    optionElement.value = value;
    this.value = value;
    valueDefined = true;
  }

  /**
   * Returns the value of the option. If no value, fall-back
   * to the displayed option text.
   */
  @Override
  public String getValue() {
    return valueDefined ? value : optionElement.value;
  }

  @Override
  public void setEnabled(boolean enabled) {
    super.setEnabled(enabled);
    optionElement.disabled = !enabled;
  }

  public void refreshEnabled() {
    if (hasDisabledOptGroupParent()) {
      super.setEnabled(false);
    } else {
      super.setEnabled(!optionElement.disabled);
    }
  }

  /**
   * Turns the option into a divider.
   *
   * @param divider
   */
  public void setDivider(boolean divider) {
    setStyleName(Styles.DROPDOWN_ITEM, !divider);
    setStyleName(Styles.DROPDOWN_DIVIDER, divider);
    setEnabled(!divider);
  }

  /**
   * Returns <code>true</code> if the option is a divider.
   *
   * @return <code>true</code> if the option is a divider
   */
  public boolean isDivider() {
    return getStyleName().contains(Styles.DROPDOWN_DIVIDER);
  }

  protected void setCurrent(boolean current, boolean scrollIntoView) {
    if (current) {
      anchor.getElement().getStyle()
          .setProperty("color", isActive() ? "var(--bs-dropdown-link-active-color)" : "var(--bs-dropdown-link-hover-color)");
      anchor.getElement().getStyle()
          .setProperty("backgroundColor", isActive() ? "var(--bs-link-hover-color)" : "var(--bs-dropdown-link-hover-bg)");
      if (scrollIntoView) {
        getElement().scrollIntoView();
      }
    } else {
      anchor.getElement().getStyle().setProperty("color", null);
      anchor.getElement().getStyle().setProperty("backgroundColor", null);
    }
  }

  protected boolean isCurrent() {
    return !anchor.getElement().getStyle().getProperty("color").isEmpty();
  }

  public Span getSpan() {
    return span;
  }

  public void highlight(String text) {
    String highlight = DiacriticUtils.highlight(getText(), text, () -> {
      if (diacriticsMap == null) {
        diacriticsMap = DiacriticUtils.buildCharIndexMap(getText());
      }
      return diacriticsMap;
    });
    setVisible(!highlight.equals(getText()));
    setCurrent(false, false);
    if (isVisible()) {
      getSpan().setHTML(highlight);
    }
  }
}
