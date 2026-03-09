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

import com.google.gwt.user.client.ui.Widget;
import elemental2.dom.DomGlobal;
import elemental2.dom.HTMLOptGroupElement;
import jsinterop.base.Js;
import org.gwtbootstrap3.client.ui.DropDownHeader;
import org.gwtbootstrap3.client.ui.FieldSet;

/**
 * Select option group widget.
 *
 * @author Xiaodong Sun
 */
public class OptGroup extends FieldSet {

  private DropDownHeader dropDownHeader;
  protected HTMLOptGroupElement optGroupElement;

  public OptGroup() {
    optGroupElement = Js.cast(DomGlobal.document.createElement("optgroup"));
  }

  /**
   * Set the label of the option group.
   *
   * @param label
   */
  public void setLabel(String label) {
    optGroupElement.label = label;
    if (label != null) {
      if (dropDownHeader == null) {
        dropDownHeader = new DropDownHeader();
      }
      dropDownHeader.setText(label);
      super.insert(dropDownHeader, 0);
    } else {
      dropDownHeader.removeFromParent();
    }
  }

  /**
   * Returns the label of the option group; may be <code>null</code>.
   *
   * @return the label of the option group
   */
  public String getLabel() {
    String label = optGroupElement.label;
    return label.isEmpty() ? null : label;
  }

  @Override
  public void setEnabled(boolean enabled) {
    super.setEnabled(enabled);
    optGroupElement.disabled = !enabled;
  }

  @Override
  public void add(Widget child) {
    if (!(child instanceof Option) && !(child instanceof OptGroup)) {
      throw new IllegalArgumentException("Only Option or OptGroup widgets can be added");
    }
    super.add(child);
    if (child instanceof Option) {
      optGroupElement.appendChild(((Option) child).optionElement);
    } else {
      optGroupElement.appendChild(((OptGroup) child).optGroupElement);
    }
  }

  @Override
  public void insert(Widget child, int beforeIndex) {
    if (!(child instanceof Option) && !(child instanceof OptGroup)) {
      throw new IllegalArgumentException("Only Option or OptGroup widgets can be added");
    }
    super.insert(child, beforeIndex);
    if (child instanceof Option) {
      optGroupElement.appendChild(((Option) child).optionElement);
    } else {
      optGroupElement.appendChild(((OptGroup) child).optGroupElement);
    }
  }

  @Override
  public void removeFromParent() {
    super.removeFromParent();
    optGroupElement.remove();
  }
}
