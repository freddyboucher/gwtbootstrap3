package org.gwtbootstrap3.extras.select.client.ui;

/*
 * #%L
 * GwtBootstrap3
 * %%
 * Copyright (C) 2016 GwtBootstrap3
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

import com.google.gwt.core.client.Scheduler;
import com.google.gwt.dom.client.Element;
import com.google.gwt.dom.client.StyleInjector;
import com.google.gwt.editor.client.IsEditor;
import com.google.gwt.editor.client.LeafValueEditor;
import com.google.gwt.editor.client.adapters.TakesValueEditor;
import com.google.gwt.event.dom.client.KeyCodes;
import com.google.gwt.event.logical.shared.ValueChangeEvent;
import com.google.gwt.event.logical.shared.ValueChangeHandler;
import com.google.gwt.event.shared.HandlerRegistration;
import com.google.gwt.user.client.ui.Focusable;
import com.google.gwt.user.client.ui.HasEnabled;
import com.google.gwt.user.client.ui.HasValue;
import com.google.gwt.user.client.ui.Widget;
import elemental2.dom.DOMRect;
import elemental2.dom.DomGlobal;
import elemental2.dom.EventListener;
import elemental2.dom.HTMLInputElement;
import elemental2.dom.HTMLSelectElement;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import jsinterop.base.Js;
import jsinterop.base.JsPropertyMap;
import org.gwtbootstrap3.client.shared.js.bootstrap;
import org.gwtbootstrap3.client.ui.DropDown;
import org.gwtbootstrap3.client.ui.DropDownMenu;
import org.gwtbootstrap3.client.ui.TextBox;
import org.gwtbootstrap3.client.ui.base.HasPlaceholder;
import org.gwtbootstrap3.client.ui.base.HasSize;
import org.gwtbootstrap3.client.ui.base.HasValidation;
import org.gwtbootstrap3.client.ui.base.helper.StyleHelper;
import org.gwtbootstrap3.client.ui.constants.InputSize;
import org.gwtbootstrap3.client.ui.constants.Styles;
import org.gwtbootstrap3.client.ui.constants.Validation;

/**
 * Select widget base
 *
 * @param <T> select value type
 * @author Xiaodong Sun
 */
public abstract class SelectBase<T> extends DropDown
    implements HasValue<T>, HasEnabled, Focusable, HasSize<InputSize>, IsEditor<LeafValueEditor<T>>, HasPlaceholder,
    HasValidation<Validation> {

  public static final String SELECT_HAS_VALUE = "select-has-value";
  private LeafValueEditor<T> editor;
  protected final HTMLSelectElement selectElement;
  protected final TextBox textBox;
  protected final DropDownMenu dropDownMenu;
  protected final EventListener onresizeFn;
  private boolean selfInitiatedHide;

  static {
    StyleInjector.inject("." + SELECT_HAS_VALUE + "::placeholder{color:var(--bs-body-color);}");
  }

  protected SelectBase() {
    selectElement = Js.cast(DomGlobal.document.createElement("select"));
    selectElement.multiple = isMultiple();
    textBox = new TextBox() {
      protected String initialPlaceholder;

      @Override
      public void setPlaceholder(String placeHolder) {
        super.setPlaceholder(placeHolder);
        initialPlaceholder = placeHolder;
      }

      @Override
      public String getPlaceholder() {
        return initialPlaceholder;
      }
    };
    textBox.setAutoComplete(false);
    textBox.getElement().setAttribute("data-bs-toggle", "dropdown");
    textBox.setStyleName(Styles.FORM_SELECT);
    textBox.addStyleName(Styles.DROPDOWN_TOGGLE);
    dropDownMenu = new DropDownMenu();
    dropDownMenu.addStyleName("overflow-y-auto");
    dropDownMenu.getElement().getStyle().setProperty("minWidth", "100%");
    // 1030 matches .fixed-top z-index
    dropDownMenu.getElement().getStyle().setZIndex(1030);
    onresizeFn = evt -> {
      DOMRect boundingClientRect = Js.<HTMLInputElement>cast(textBox.getElement()).getBoundingClientRect();
      dropDownMenu.getElement().getStyle().setPropertyPx("maxWidth", (int) (DomGlobal.window.innerWidth - boundingClientRect.left - 1));
      int bottomMaxHeight = (int) (DomGlobal.window.innerHeight - 1 - boundingClientRect.bottom);
      int topMaxHeight = (int) boundingClientRect.top - 1;
      dropDownMenu.getElement().getStyle().setPropertyPx("maxHeight", Math.max(bottomMaxHeight, topMaxHeight));
      setStyleName(Styles.DROPUP, topMaxHeight > bottomMaxHeight);
      asBootstrapDropdown().update();
    };
    superAdd(textBox);
    superAdd(dropDownMenu);
    textBox.asHTMLElement().addEventListener("hide.bs.dropdown", evt -> {
      // Bootstrap's own click-to-toggle (bound to [data-bs-toggle="dropdown"], i.e. textBox) fires a hide whenever the
      // textBox is clicked while the dropdown is open - e.g. just to move the text cursor. That should NOT close the
      // dropdown; only our own explicit hideDropdown() calls should. selfInitiatedHide is how we tell them apart, since
      // both now go through the same Dropdown instance and both have textBox as the event target.
      if (DomGlobal.document.activeElement == Js.cast(textBox.getElement()) && !selfInitiatedHide) {
        evt.preventDefault();
      } else {
        Scheduler.get().scheduleDeferred(() -> {
          // when we type inside the textBox, in order to refresh the Dropdown menu options, we hide the Dropdown but instantly show it
          // again so since we are in a deferred ScheduledCommand, the Dropdown will already be shown. In the other cases we want to
          // execute the ScheduledCommand to reset the textBox
          if (!dropDownMenu.isShow()) {
            textBox.setText("");
            updateTextBoxPlaceholder();
          }
        });
      }
    });
    textBox.asHTMLElement().addEventListener("show.bs.dropdown", evt -> {
      onresizeFn.handleEvent(null);
      if (textBox.getText().isEmpty()) {
        optionStream(false).forEach(option -> {
          option.setSelected(option.isSelected(), false);
          option.setCurrent(false, false);
          option.setVisible(true);
          option.getSpan().setText(option.getText());
        });
      } else {
        optionStream(false).forEach(option -> {
          option.setSelected(option.isSelected(), false);
          option.setCurrent(false, false);
          option.refreshEnabled();
          option.highlight(textBox.getText());
        });
      }
      setCurrentFirstOption();
    });
    textBox.addKeyUpHandler(event -> {
      switch (event.getNativeKeyCode()) {
        case KeyCodes.KEY_LEFT:
        case KeyCodes.KEY_RIGHT:
        case KeyCodes.KEY_ALT:
        case KeyCodes.KEY_CTRL:
        case KeyCodes.KEY_END:
        case KeyCodes.KEY_ESCAPE:
        case KeyCodes.KEY_PAGEDOWN:
        case KeyCodes.KEY_PAGEUP:
        case KeyCodes.KEY_SHIFT:
        case KeyCodes.KEY_HOME:
        case KeyCodes.KEY_TAB:
          break;
        case KeyCodes.KEY_ENTER:
          findCurrentOption().ifPresent(option -> {
            option.setSelected(!isMultiple() || !option.isSelected(), true);
            option.setCurrent(option.isSelected(), dropDownMenu.getElement().getOffsetHeight() != 0);
            if (!isMultiple()) {
              hideDropdown();
            }
          });
          break;
        case KeyCodes.KEY_UP: {
          if (dropDownMenu.isShow()) {
            Optional<Option> activeOption = findCurrentOption();
            if (activeOption.isPresent()) {
              setCurrentPreviousOption();
            } else {
              setCurrentFirstOption();
            }
          } else {
            asBootstrapDropdown().show();
          }
        }
        break;
        case KeyCodes.KEY_DOWN: {
          if (dropDownMenu.isShow()) {
            Optional<Option> activeOption = findCurrentOption();
            if (activeOption.isPresent()) {
              setCurrentNextOption();
            } else {
              setCurrentFirstOption();
            }
          } else {
            asBootstrapDropdown().show();
          }
        }
        break;
        default:
          // due to popper performance issue we cannot update the dropDownMenu while it's being shown
          hideDropdown();
          asBootstrapDropdown().show();
          break;
      }
    });
    textBox.addKeyDownHandler(e -> {
      switch (e.getNativeKeyCode()) {
        case KeyCodes.KEY_TAB:
          hideDropdown();
          break;
        case KeyCodes.KEY_DOWN:
        case KeyCodes.KEY_UP:
          e.preventDefault();
          break;
      }
    });
    // Needed for tab navigation
    textBox.addFocusHandler(event -> {
      if (!hasDropdownMenuAsParent(event.getNativeEvent().getRelatedEventTarget())) {
        Scheduler.get().scheduleDeferred(() -> {
          if (!dropDownMenu.isShow()) {
            asBootstrapDropdown().show();
          }
        });
      }
    });
    textBox.addBlurHandler(event -> {
      if (!hasDropdownMenuAsParent(event.getNativeEvent().getRelatedEventTarget())) {
        Scheduler.get().scheduleDeferred(() -> {
          if (dropDownMenu.isShow()) {
            hideDropdown();
          }
        });
      }
    });
  }

  private void hideDropdown() {
    selfInitiatedHide = true;
    asBootstrapDropdown().hide();
    selfInitiatedHide = false;
  }

  private boolean hasDropdownMenuAsParent(Object obj) {
    return dropDownMenu.getElement().equals(obj) || obj instanceof Element && hasDropdownMenuAsParent(((Element) obj).getParentElement());
  }

  private void setCurrentFirstOption() {
    optionStream(true).findFirst().ifPresent(option -> option.setCurrent(true, dropDownMenu.getElement().getOffsetHeight() != 0));
  }

  private Optional<Option> findCurrentOption() {
    return optionStream(true).filter(Option::isCurrent).findFirst();
  }

  private void setCurrentNextOption(Iterator<Option> iterator) {
    while (iterator.hasNext()) {
      Option option = iterator.next();
      if (option.isCurrent() && iterator.hasNext()) {
        option.setCurrent(false, false);
        iterator.next().setCurrent(true, dropDownMenu.getElement().getOffsetHeight() != 0);
        return;
      }
    }
  }

  private void setCurrentNextOption() {
    setCurrentNextOption(optionStream(true).iterator());
  }

  private void setCurrentPreviousOption() {
    setCurrentNextOption(options(true).descendingIterator());
  }

  /**
   * Returns <code>true</code> if multiple selection is allowed.
   *
   * @return <code>true</code> if multiple selection is allowed
   */
  public abstract boolean isMultiple();

  protected Scheduler.ScheduledCommand scheduledCommand;

  @Override
  public void add(Widget child) {
    if (!(child instanceof Option) && !(child instanceof OptGroup)) {
      throw new IllegalArgumentException("Only Option or OptGroup widgets can be added");
    }
    dropDownMenu.add(child);
    if (child instanceof Option) {
      selectElement.appendChild(((Option) child).optionElement);
    } else {
      selectElement.appendChild(((OptGroup) child).optGroupElement);
    }
    // populateTextBox only once after adding all Options
    if (scheduledCommand == null) {
      scheduledCommand = () -> {
        updateTextBoxPlaceholder();
        scheduledCommand = null;
      };
      Scheduler.get().scheduleDeferred(scheduledCommand);
    }
  }

  protected void superAdd(Widget child) {
    super.add(child);
  }

  @Override
  public void insert(Widget child, int beforeIndex) {
    if (!(child instanceof Option) && !(child instanceof OptGroup)) {
      throw new IllegalArgumentException("Only Option or OptGroup widgets can be added");
    }
    dropDownMenu.insert(child, beforeIndex);
    if (child instanceof Option) {
      selectElement.insertBefore(((Option) child).optionElement, selectElement.childNodes.getAt(beforeIndex));
    } else {
      selectElement.append(((OptGroup) child).optGroupElement, selectElement.childNodes.getAt(beforeIndex));
    }
    // populateTextBox only once after adding all Options
    if (scheduledCommand == null) {
      scheduledCommand = () -> {
        updateTextBoxPlaceholder();
        scheduledCommand = null;
      };
      Scheduler.get().scheduleDeferred(scheduledCommand);
    }
  }

  protected void updateTextBoxPlaceholder() {
    String placeholder;
    List<Option> options = optionStream(false).filter(Option::isSelected).collect(Collectors.toList());
    if (options.isEmpty()) {
      placeholder = textBox.getPlaceholder() != null ? textBox.getPlaceholder() : "";
      textBox.removeStyleName(SELECT_HAS_VALUE);
    } else {
      placeholder = options.stream().map(Option::getText).collect(Collectors.joining(", "));
      textBox.addStyleName(SELECT_HAS_VALUE);
    }
    textBox.getElement().setAttribute(PLACEHOLDER, placeholder);
  }

  @Override
  public boolean remove(Widget child) {
    boolean removed = dropDownMenu.remove(child);
    if (removed) {
      if (child instanceof Option) {
        selectElement.removeChild(((Option) child).optionElement);
      } else if (child instanceof OptGroup) {
        selectElement.removeChild(((OptGroup) child).optGroupElement);
      }
    }
    return removed;
  }

  @Override
  public void setSize(InputSize size) {
    textBox.setSize(size);
  }

  @Override
  public InputSize getSize() {
    return textBox.getSize();
  }

  @Override
  public LeafValueEditor<T> asEditor() {
    if (editor == null) {
      editor = TakesValueEditor.of(this);
    }
    return editor;
  }

  @Override
  public void setValue(T value) {
    setValue(value, false);
  }

  @Override
  public void setValue(T value, boolean fireEvents) {
    T oldValue = fireEvents ? getValue() : null;
    setSelectedValue(value);

    if (fireEvents) {
      T newValue = getValue();
      ValueChangeEvent.fireIfNotEqual(this, oldValue, newValue);
    }
  }

  /**
   * Selects the given value. If the value is <code>null</code>
   * or does not match any option, no option will be selected.
   *
   * @param value
   */
  protected abstract void setSelectedValue(T value);

  @Override
  public void setEnabled(boolean enabled) {
    textBox.setEnabled(enabled);
  }

  @Override
  public boolean isEnabled() {
    return textBox.isEnabled();
  }

  @Override
  public int getTabIndex() {
    return textBox.getTabIndex();
  }

  @Override
  public void setAccessKey(char key) {
    textBox.setAccessKey(key);
  }

  @Override
  public void setFocus(boolean focused) {
    textBox.setFocus(focused);
  }

  @Override
  public void setTabIndex(int index) {
    textBox.setTabIndex(index);
  }

  public LinkedList<Option> options() {
    return options(false);
  }

  public LinkedList<Option> options(boolean onlyVisible) {
    return optionStream(onlyVisible).collect(Collectors.toCollection(LinkedList::new));
  }

  public Stream<Option> optionStream(boolean onlyVisible) {
    return selectElement.getElementsByTagName("option").asList().stream()
        .map(option -> (Option) Js.<JsPropertyMap>cast(option).getAsAny(Option.__OPTION).cast())
        .filter(option -> !onlyVisible || option.isVisible() && option.isEnabled());
  }

  @Override
  public HandlerRegistration addValueChangeHandler(ValueChangeHandler<T> handler) {
    return addHandler(handler, ValueChangeEvent.getType());
  }

  public TextBox getTextBox() {
    return textBox;
  }

  public DropDownMenu getDropDownMenu() {
    return dropDownMenu;
  }

  @Override
  public void setPlaceholder(String placeholder) {
    textBox.setPlaceholder(placeholder);
  }

  @Override
  public String getPlaceholder() {
    return textBox.getPlaceholder();
  }

  @Override
  public void clear() {
    dropDownMenu.clear();
    selectElement.innerHTML = "";
    updateTextBoxPlaceholder();
  }

  @Override
  public void setValidation(Validation state) {
    StyleHelper.addUniqueEnumStyleName(textBox, Validation.class, state);
  }

  @Override
  public Validation getValidation() {
    return Validation.fromStyleName(textBox.getStyleName());
  }

  @Override
  protected void onUnload() {
    super.onUnload();
    onresizeFn.handleEvent(null);
    DomGlobal.window.removeEventListener("resize", onresizeFn);
  }

  @Override
  protected void onLoad() {
    super.onLoad();
    DomGlobal.window.addEventListener("resize", onresizeFn);
  }

  public bootstrap.Dropdown asBootstrapDropdown() {
    return bootstrap.Dropdown.getOrCreateInstance(textBox);
  }
}
