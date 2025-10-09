package org.gwtbootstrap3.extras.summernote.client.ui.base;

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

import elemental2.core.JsArray;
import elemental2.core.JsRegExp;
import elemental2.dom.Node;
import jsinterop.annotations.JsFunction;
import jsinterop.annotations.JsOverlay;
import jsinterop.annotations.JsPackage;
import jsinterop.annotations.JsType;
import jsinterop.base.Any;
import jsinterop.base.JsArrayLike;
import jsinterop.base.JsPropertyMap;

/**
 * This class represents Summernote options, that you can use to
 * customize the editor.
 *
 * @author Xiaodong SUN
 */
@JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "Object")
class SummernoteOptions implements JsPropertyMap {

  /**
   * @see {@link SummernoteBase#setPlaceholder(String)}
   */
  @JsOverlay
  final void setPlaceholder(String placeholder) {
    set("placeholder", placeholder);
  }

  /**
   * @see {@link SummernoteBase#setFontNames(boolean)}
   */
  @JsOverlay
  final void setFontNames(JsArray<String> fontNames) {
    set("fontNames", fontNames);
  }

  /**
   * @see {@link SummernoteBase#setFontNamesIgnoreCheck(boolean)}
   */
  @JsOverlay
  final void setFontNamesIgnoreCheck(JsArray<String> fontNamesIgnoreCheck) {
    set("fontNamesIgnoreCheck", fontNamesIgnoreCheck);
  }

  /**
   * @see {@link SummernoteBase#setDialogsInBody(boolean)}
   */
  @JsOverlay
  final void setDialogsInBody(boolean dialogsInBody) {
    set("dialogsInBody", dialogsInBody);
  }

  /**
   * @see {@link SummernoteBase#setDialogsFade(boolean)}
   */
  @JsOverlay
  final void setDialogsFade(boolean dialogsFade) {
    set("dialogsFade", dialogsFade);
  }

  /**
   * @see {@link SummernoteBase#setDisableDragAndDrop(boolean)}
   */
  @JsOverlay
  final void setDisableDragAndDrop(boolean disableDragAndDrop) {
    set("disableDragAndDrop", disableDragAndDrop);
  }

  /**
   * @see {@link SummernoteBase#setShortcuts(boolean)}
   */
  @JsOverlay
  final void setShortcuts(boolean shortcuts) {
    set("shortcuts", shortcuts);
  }

  /**
   * @see {@link SummernoteBase#setShowToolbar(boolean)}
   */
  @JsOverlay
  final void setShowToolbar(boolean showToolbar) {
    if (!showToolbar) {
      set("toolbar", false);
    } else {
      Any any = getAsAny("toolbar");
      if (any != null && any.asBoolean()) {
        delete("toolbar");
      }
    }
  }

  /**
   * @see {@link SummernoteBase#setToolbar(Toolbar)}
   */
  @JsOverlay
  final void setToolbar(Toolbar toolbar) {
    set("toolbar", toolbar);
  }

  /**
   * @see {@link SummernoteBase#setDefaultHeight(int)}
   */
  @JsOverlay
  final void setHeight(int height) {
    set("height", height);
  }

  /**
   * @see {@link SummernoteBase#setMaxHeight(int)}
   */
  @JsOverlay
  final void setMaxHeight(int maxHeight) {
    set("maxHeight", maxHeight);
  }

  /**
   * @see {@link SummernoteBase#setMinHeight(int)}
   */
  @JsOverlay
  final void setMinHeight(int minHeight) {
    set("minHeight", minHeight);
  }

  /**
   * @see {@link SummernoteBase#setHasFocus(boolean)}
   */
  @JsOverlay
  final void setFocus(boolean focus) {
    set("focus", focus);
  }

  /**
   * @see {@link SummernoteBase#setLanguage(SummernoteLanguage)}
   */
  @JsOverlay
  final void setLanguage(SummernoteLanguage language) {
    set("lang", language.getCode());
  }

  /**
   * @see {@link SummernoteBase#setAirMode(boolean)}
   */
  @JsOverlay
  final void setAirMode(boolean airMode) {
    set("airMode", airMode);
  }

  /**
   * @see {@link SummernoteBase#setHint(String, HintHandler)}
   */
  @JsOverlay
  final void setHint(String match, HintHandler searchHandler) {
    JsPropertyMap hint = JsPropertyMap.of();
    hint.set("match", new JsRegExp(match));
    hint.set("search", (SearchFn) (keyword, callback) -> callback.run(searchHandler.onSearch(keyword)));
    hint.set("template", (TemplateFn) searchHandler::getTemplate);
    hint.set("content", (ContentFn) searchHandler::getContent);

    set("hint", hint);
  }

  @JsFunction
  public interface SearchFn {
    void run(String keyword, CallbackFn callback);
  }

  @JsFunction
  public interface TemplateFn {
    String run(String item);
  }

  @JsFunction
  public interface ContentFn {
    Node run(String item);
  }

  @JsFunction
  public interface CallbackFn {
    void run(JsArrayLike<String> keyword);
  }
}
