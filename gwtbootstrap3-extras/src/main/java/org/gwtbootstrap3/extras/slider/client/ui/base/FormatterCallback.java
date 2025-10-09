package org.gwtbootstrap3.extras.slider.client.ui.base;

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

import jsinterop.annotations.JsFunction;
import jsinterop.base.Any;

/**
 * Formatter callback to display the tool-tip text. Defaults to the slider
 * value.
 *
 * @param <T> slider value type
 * @author Xiaodong SUN
 */
@JsFunction
@FunctionalInterface
public interface FormatterCallback {

  /**
   * Returns the formatted tool-tip text to be displayed.
   *
   * @param value the slider value
   * @return the formatted tool-tip text to be displayed.
   */
  String formatTooltip(Any value);
}
