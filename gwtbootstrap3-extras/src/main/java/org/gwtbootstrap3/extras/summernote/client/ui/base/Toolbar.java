package org.gwtbootstrap3.extras.summernote.client.ui.base;

/*
 * #%L
 * GwtBootstrap3
 * %%
 * Copyright (C) 2015 GwtBootstrap3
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

import elemental2.core.JsArray;
import java.util.Arrays;
import jsinterop.annotations.JsOverlay;
import jsinterop.annotations.JsPackage;
import jsinterop.annotations.JsType;

/**
 * Wrapper for the Summernote WYSIWYG Editor
 * <p/>
 * See: http://summernote.org/
 *
 * @author Xiaodong Sun
 */
@JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "Array")
public class Toolbar extends JsArray<JsArray<String>> {

  /**
   * Add a new toolbar group with the specified buttons.
   *
   * @param buttons the toolbar buttons to be added
   * @return {@link Toolbar}
   */
  @JsOverlay
  public final Toolbar addGroup(ToolbarButton... buttons) {
    JsArray nameJsArray = new JsArray();
    nameJsArray.push(String.valueOf(getLength()));
    JsArray<String> array = new JsArray<>();
    Arrays.stream(buttons).map(ToolbarButton::getId).forEach(array::push);
    nameJsArray.push(array);
    push(nameJsArray);
    return this;
  }
}

