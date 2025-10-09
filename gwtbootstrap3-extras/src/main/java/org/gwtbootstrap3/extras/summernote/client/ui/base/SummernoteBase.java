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

import static org.gwtbootstrap3.extras.summernote.client.ui.base.SummernoteBase.SummernoteJQuery.$;

import com.google.gwt.core.client.ScriptInjector;
import com.google.gwt.dom.client.Element;
import com.google.gwt.user.client.ui.HasEnabled;
import com.google.gwt.user.client.ui.IsWidget;
import com.google.gwt.user.client.ui.UIObject;
import elemental2.core.JsArray;
import elemental2.dom.Event;
import elemental2.dom.File;
import jsinterop.annotations.JsFunction;
import jsinterop.annotations.JsMethod;
import jsinterop.annotations.JsOverlay;
import jsinterop.annotations.JsPackage;
import jsinterop.annotations.JsType;
import jsinterop.base.Any;
import jsinterop.base.JsPropertyMap;
import org.gwtbootstrap3.client.shared.js.JQuery;
import org.gwtbootstrap3.client.ui.html.Div;

/**
 * Wrapper for the Summernote WYSIWYG Editor
 * <p/>
 * See: http://summernote.org/
 *
 * @author Xiaodong Sun
 */
public class SummernoteBase extends Div implements SummernoteEvents, HasEnabled {

  /**
   * Language; defaults to {@link SummernoteLanguage#EN_US}
   */
  private SummernoteLanguage language = SummernoteLanguage.EN_US;

  /**
   * Initialize options
   */
  private SummernoteOptions options = new SummernoteOptions();

  /**
   * Enabled/Disabled state
   */
  private boolean enabled = true;

  /**
   *
   */
  public SummernoteBase() {
  }

  /**
   * Sets the default height of the editor (in pixel).<br>
   * <br>
   * <b>Note</b>: DO NOT renamed this method to <em>setHeight</em>
   * to avoid UiBinder name clash with {@link UIObject#setHeight(String)}.
   *
   * @param height
   */
  public void setDefaultHeight(int height) {
    options.setHeight(height);
  }

  /**
   * Sets the maximum height of the editor (in pixel).
   *
   * @param maxHeight
   */
  public void setMaxHeight(int maxHeight) {
    options.setMaxHeight(maxHeight);
  }

  /**
   * Sets the minimum height of the editor (in pixel).
   *
   * @param minHeight
   */
  public void setMinHeight(int minHeight) {
    options.setMinHeight(minHeight);
  }

  /**
   * If <code>false</code> the toolbar will be hidden.<br>
   * <br>
   * Defaults to <code>true</code>.
   *
   * @param showToolbar
   */
  public void setShowToolbar(boolean showToolbar) {
    options.setShowToolbar(showToolbar);
  }

  /**
   * Customizes the toolbar.<br>
   * <br>
   * Example:
   * <pre>
   * summernote.setToolbar(new Toolbar()
   *     .addGroup(ToolbarButton.OL, ToolbarButton.BOLD)
   *     .addGroup(ToolbarButton.HELP));
   * </pre>
   *
   * @param toolbar
   */
  public void setToolbar(Toolbar toolbar) {
    options.setToolbar(toolbar);
  }

  /**
   * Set the focus of the editor.
   *
   * @param focus if <code>true</code>, focus on the editor
   */
  public void setHasFocus(boolean focus) {
    options.setFocus(focus);
  }

  /**
   * Set placeholder of the editor.
   *
   * @param placeholder placeholder of the editor
   */
  public void setPlaceholder(String placeholder) {
    options.setPlaceholder(placeholder);
  }

  /**
   * Set customized font names.
   *
   * @param fontNames customized font names
   * @see SummernoteFontName
   */
  public void setFontNames(SummernoteFontName... fontNames) {
    JsArray<String> array = new JsArray<>();
    for (SummernoteFontName fontName : fontNames) {
      array.push(fontName.getName());
    }
    options.setFontNames(array);
  }

  /**
   * Set a list for Web fonts to be ignored. <br>
   * <br>
   * Summernote tests font in fontNames before adding them to drop-down.
   * This is problem while using Web fonts. It’s not easy picking up
   * nice time to check availabilities of Web fonts.
   *
   * @param fontNames
   */
  public void setFontNamesIgnoreCheck(SummernoteFontName... fontNames) {
    JsArray<String> array = new JsArray<>();
    for (SummernoteFontName fontName : fontNames) {
      array.push(fontName.getName());
    }
    options.setFontNamesIgnoreCheck(array);
  }

  /**
   * Set the air mode of the editor. Air-mode gives clearer interface with
   * hidden toolbar. To reveal toolbar, select a text where you want to
   * shape up.<br>
   * <br>
   * Defaults to <code>false</code>.
   *
   * @param airMode if <code>true</code>, the air mode is turn on
   */
  public void setAirMode(boolean airMode) {
    options.setAirMode(airMode);
  }

  /**
   * Set <code>false</code> to disable custom shortcuts.<br>
   * <br>
   * Defaults to <code>true</code>.
   *
   * @param shortcuts if <code>false</code>, disable custom shortcuts
   */
  public void setShortcuts(boolean shortcuts) {
    options.setShortcuts(shortcuts);
  }

  /**
   * Set <code>true</code> to place dialogs in &lt;body&gt;
   * rather than in the editor.<br>
   * <br>
   * Defaults to <code>false</code>.
   *
   * @param dialogsInBody if <code>true</code>, place dialogs in &lt;body&gt;
   */
  public void setDialogsInBody(boolean dialogsInBody) {
    options.setDialogsInBody(dialogsInBody);
  }

  /**
   * Set <code>true</code> to turn on dialogs fading effect
   * when showing or hiding.<br>
   * <br>
   * Defaults to <code>false</code>.
   *
   * @param dialogsFade if <code>true</code>, turn on dialogs fading effect
   */
  public void setDialogsFade(boolean dialogsFade) {
    options.setDialogsFade(dialogsFade);
  }

  /**
   * Set <code>true</code> to disable drag and drop.<br>
   * <br>
   * Defaults to <code>false</code>.
   *
   * @param disableDragAndDrop if <code>true</code>, disable drag and drop
   */
  public void setDisableDragAndDrop(boolean disableDragAndDrop) {
    options.setDisableDragAndDrop(disableDragAndDrop);
  }

  /**
   * Summernote support hint (autocomplete) feature. You can define custom hint
   * with options.
   *
   * @param matchRegexp
   * @param hintHandler
   */
  public void setHint(String matchRegexp, HintHandler hintHandler) {
    options.setHint(matchRegexp, hintHandler);
  }

  /**
   * Set the editor language.
   *
   * @param language supported editor language
   */
  public void setLanguage(SummernoteLanguage language) {
    options.setLanguage(language);
    this.language = language;
  }

  /**
   * Returns the editor language.
   *
   * @return
   */
  public SummernoteLanguage getLanguage() {
    return language;
  }

  /**
   * Gets the HTML code generated from the editor
   *
   * @return generated code
   */
  public String getCode() {
    if (isAttached()) {
      return getCode(getElement());
    }
    return getElement().getInnerHTML();
  }

  /**
   * Sets the given HTML code to the editor.
   *
   * @param code
   */
  public void setCode(String code) {
    if (isAttached()) {
      setCode(getElement(), code);
    } else {
      getElement().setInnerHTML(code);
    }
  }

  /**
   * Returns <code>true</code> if the content is empty.<br>
   * <br>
   * Editing area needs <code>&lt;p&gt;&lt;br&gt;&lt;/p&gt;</code></code>
   * for focus, even if contents is empty. So summernote supports this method
   * for helping to check contents is empty.
   *
   * @return <code>true</code> if the editor is empty
   */
  public boolean isEmpty() {
    if (isAttached()) {
      return isEmpty(getElement());
    }
    return getElement().getInnerHTML().isEmpty();
  }

  /**
   * Removes all contents and restores the editable instance
   * to an <code>_emptyPara_</code>: &lt;p&gt;&lt;br&gt;&lt;/p&gt;
   */
  @Override
  public void clear() {
    if (isAttached()) {
      command(getElement(), "empty");
    } else {
      super.clear();
      getElement().removeAllChildren();
    }
  }

  @Override
  public void setEnabled(boolean enabled) {
    this.enabled = enabled;
    if (isAttached()) {
      command(getElement(), enabled ? "enable" : "disable");
    }
  }

  @Override
  public boolean isEnabled() {
    return enabled;
  }

  /**
   * Clear editor contents and remove all stored history.
   */
  public void reset() {
    if (isAttached()) {
      command(getElement(), "reset");
    } else {
      clear();
    }
  }

  /**
   * Call this when updating options to ensure everything is up to date
   */
  public void reconfigure() {
    destroy(getElement());
    initialize();
  }

  private void initialize() {
    // Inject the language JS is necessary
    if (language.getJs() != null && !language.isInjected()) {
      ScriptInjector.fromString(language.getJs().getText()).setWindow(ScriptInjector.TOP_WINDOW).inject();
      language.setInjected(true);
    }
    // Initialize
    Element e = getElement();
    $(e).summernote(options);
    // Enable/Disable editor
    setEnabled(enabled);
  }

  @Override
  protected void onLoad() {
    super.onLoad();

    // Initialize
    initialize();
  }

  @Override
  protected void onUnload() {
    super.onUnload();

    // Destroy
    destroy(getElement());
  }

  /**
   * Inserts the given images to the editor.<br>
   * <br>
   * This method should be used only when you customize
   * the image upload handler.
   *
   * @param images
   */
  public void insertImages(JsArray<File> images) {
    insertImages(getElement(), images);
  }

  private void destroy(Element e) {
    $(e).summernote("destroy");
    $(e).off(SUMMERNOTE_INIT_EVENT);
    $(e).off(SUMMERNOTE_ENTER_EVENT);
    $(e).off(SUMMERNOTE_FOCUS_EVENT);
    $(e).off(SUMMERNOTE_BLUR_EVENT);
    $(e).off(SUMMERNOTE_KEYUP_EVENT);
    $(e).off(SUMMERNOTE_KEYDOWN_EVENT);
    $(e).off(SUMMERNOTE_PASTE_EVENT);
    $(e).off(SUMMERNOTE_IMAGE_UPLOAD_EVENT);
    $(e).off(SUMMERNOTE_CHANGE_EVENT);
    $(e).off(SUMMERNOTE_BLUR_CODEVIEW_EVENT);
    $(e).off(SUMMERNOTE_IMAGE_LINK_EVENT);
  }

  private void setCode(Element e, String code) {
    $(e).summernote("code", code);
  }

  private String getCode(Element e) {
    return $(e).summernote("code").asString();
  }

  private boolean isEmpty(Element e) {
    return $(e).summernote("isEmpty").asBoolean();
  }

  private void command(Element e, String command) {
    $(e).summernote(command);
  }

  private void insertImages(Element e, JsArray<File> images) {
    $(e).summernote("insertImages", images);
  }

  public JQuery onChange(ChangeFn function) {
    return $(this).on(SUMMERNOTE_CHANGE_EVENT, function);
  }

  @JsFunction
  public interface ChangeFn {
    void onChange(Event we, Any contents, Any $editable);
  }

  public JQuery onEnter(EnterFn function) {
    return $(this).on(SUMMERNOTE_ENTER_EVENT, function);
  }

  @JsFunction
  public interface EnterFn {
    void onEnter();
  }

  public JQuery onFocus(FocusFn function) {
    return $(this).on(SUMMERNOTE_FOCUS_EVENT, function);
  }

  @JsFunction
  public interface FocusFn {
    void onFocus();
  }

  public JQuery onBlur(BlurFn function) {
    return $(this).on(SUMMERNOTE_BLUR_EVENT, function);
  }

  @JsFunction
  public interface BlurFn {
    void onBlur();
  }

  public JQuery onBlurCodeview(BlurCodeviewFn function) {
    return $(this).on(SUMMERNOTE_BLUR_CODEVIEW_EVENT, function);
  }

  @JsFunction
  public interface BlurCodeviewFn {
    void onBlurCodeview();
  }

  public JQuery onImageLinkInsert(ImageLinkInsertFn function) {
    return $(this).on(SUMMERNOTE_IMAGE_LINK_EVENT, function);
  }

  @JsFunction
  public interface ImageLinkInsertFn {
    void onImageLinkInsert(Event we, String url);
  }

  public JQuery onImageUpload(ImageUploadFn function) {
    return $(this).on(SUMMERNOTE_IMAGE_UPLOAD_EVENT, function);
  }

  @JsFunction
  public interface ImageUploadFn {
    void onImageUpload(Event we, JsArray<File> images);
  }

  public JQuery onInit(InitFn function) {
    return $(this).on(SUMMERNOTE_INIT_EVENT, function);
  }

  @JsFunction
  public interface InitFn {
    void onImageUpload();
  }

  public JQuery onKeyup(KeyupFn function) {
    return $(this).on(SUMMERNOTE_KEYUP_EVENT, function);
  }

  @JsFunction
  public interface KeyupFn {
    void onKeyup(Event we, Event e);
  }

  public JQuery onKeydown(KeydownFn function) {
    return $(this).on(SUMMERNOTE_KEYDOWN_EVENT, function);
  }

  @JsFunction
  public interface KeydownFn {
    void onKeydown(Event we, Event e);
  }

  public JQuery onPaste(PasteFn function) {
    return $(this).on(SUMMERNOTE_PASTE_EVENT, function);
  }

  @JsFunction
  public interface PasteFn {
    void onPaste(Event e);
  }

  @JsType(isNative = true, namespace = JsPackage.GLOBAL)
  public static class SummernoteJQuery extends JQuery {
    @JsMethod(namespace = JsPackage.GLOBAL, name = "$")
    public static native SummernoteJQuery $(Element element);

    @JsOverlay
    public static SummernoteJQuery $(IsWidget widget) {
      return $(widget.asWidget().getElement());
    }

    public native SummernoteJQuery summernote(String command);

    public native SummernoteJQuery summernote(JsPropertyMap options);

    public native SummernoteJQuery summernote(String command, Object obj);
  }
}
