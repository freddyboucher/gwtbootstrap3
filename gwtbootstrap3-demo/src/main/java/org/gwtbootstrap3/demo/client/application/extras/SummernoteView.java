package org.gwtbootstrap3.demo.client.application.extras;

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

import com.google.gwt.core.client.GWT;
import com.google.gwt.dom.builder.shared.HtmlBuilderFactory;
import com.google.gwt.dom.builder.shared.HtmlDivBuilder;
import com.google.gwt.dom.builder.shared.ImageBuilder;
import com.google.gwt.dom.builder.shared.SpanBuilder;
import com.google.gwt.dom.client.Style.Unit;
import com.google.gwt.event.dom.client.ChangeEvent;
import com.google.gwt.event.dom.client.ClickEvent;
import com.google.gwt.http.client.Request;
import com.google.gwt.http.client.RequestBuilder;
import com.google.gwt.http.client.RequestCallback;
import com.google.gwt.http.client.RequestException;
import com.google.gwt.http.client.Response;
import com.google.gwt.json.client.JSONObject;
import com.google.gwt.json.client.JSONParser;
import com.google.gwt.uibinder.client.UiBinder;
import com.google.gwt.uibinder.client.UiField;
import com.google.gwt.uibinder.client.UiHandler;
import com.google.gwt.user.client.Window;
import com.google.gwt.user.client.ui.FlowPanel;
import com.google.gwt.user.client.ui.Widget;
import com.google.inject.Inject;
import com.gwtplatform.mvp.client.ViewImpl;
import elemental2.core.JsArray;
import elemental2.dom.Image;
import elemental2.dom.Node;
import java.util.Arrays;
import java.util.List;
import jsinterop.base.Js;
import jsinterop.base.JsArrayLike;
import org.gwtbootstrap3.client.ui.Button;
import org.gwtbootstrap3.client.ui.ListBox;
import org.gwtbootstrap3.client.ui.html.Paragraph;
import org.gwtbootstrap3.extras.summernote.client.ui.Summernote;
import org.gwtbootstrap3.extras.summernote.client.ui.base.DefaultHintHandler;
import org.gwtbootstrap3.extras.summernote.client.ui.base.SummernoteFontName;
import org.gwtbootstrap3.extras.summernote.client.ui.base.SummernoteLanguage;
import org.gwtbootstrap3.extras.summernote.client.ui.base.Toolbar;
import org.gwtbootstrap3.extras.summernote.client.ui.base.ToolbarButton;

/**
 * @author godi
 * @author Xiaodong Sun
 */
public class SummernoteView extends ViewImpl implements SummernotePresenter.MyView {

  @UiField
  Summernote customToolbar;
  @UiField
  Summernote apiTest;
  @UiField
  ListBox languageBox;
  @UiField
  Summernote languageNote;
  @UiField
  Summernote hintWords;
  @UiField
  Summernote hintEmoji;
  @UiField
  Summernote events;
  @UiField
  Button clearLogButton;
  @UiField
  FlowPanel logRow;

  @UiHandler("setCode")
  void setCode(ClickEvent event) {
    apiTest.setCode("<b>This is custom code. </b><u>OH YA</u>");
  }

  @UiHandler("getCode")
  void getCode(ClickEvent event) {
    Window.alert(apiTest.getCode());
  }

  @UiHandler("clear")
  void clear(ClickEvent event) {
    apiTest.clear();
  }

  @UiHandler("isEmpty")
  void isEmpty(ClickEvent event) {
    Window.alert("" + apiTest.isEmpty());
  }

  @UiHandler("enable")
  void enable(ClickEvent event) {
    apiTest.setEnabled(true);
  }

  @UiHandler("disable")
  void disable(ClickEvent event) {
    apiTest.setEnabled(false);
  }

  @UiHandler("reset")
  void reset(ClickEvent event) {
    apiTest.reset();
  }

  @UiHandler("clearLogButton")
  public void handleClearLog(ClickEvent event) {
    logRow.clear();
  }

  @UiHandler("languageBox")
  void onChangeLanguage(ChangeEvent event) {
    String language = languageBox.getSelectedValue();
    languageNote.setLanguage(SummernoteLanguage.valueOf(language));
    languageNote.reconfigure();
  }

  interface Binder extends UiBinder<Widget, SummernoteView> {
  }

  @Inject
  SummernoteView(Binder uiBinder) {

    initWidget(uiBinder.createAndBindUi(this));

    // Hint for words
    hintWords.setHint("\\b(\\w{1,})$", new DefaultHintHandler() {

      List<String> words = Arrays.asList("apple", "orange", "watermelon", "lemon");

      @Override
      public JsArrayLike<String> onSearch(String keyword) {
        JsArray<String> result = new JsArray<>();
        for (String word : words) {
          if (word.indexOf(keyword) == 0) {
            result.push(word);
          }
        }
        return result;
      }
    });

    // Hint for emoji
    RequestBuilder requestBuilder = new RequestBuilder(RequestBuilder.GET, "https://api.github.com/emojis");
    requestBuilder.setCallback(new RequestCallback() {

      @Override
      public void onResponseReceived(Request request, Response response) {
        String text = response.getText();
        JSONObject emojiUrls = JSONParser.parseStrict(text).isObject();
        GWT.log("Found " + emojiUrls.size() + " emojis");
        hintEmoji.setHint(":([\\-+\\w]+)$", new DefaultHintHandler() {

          @Override
          public JsArrayLike<String> onSearch(String keyword) {
            JsArray<String> result = new JsArray<>();
            for (String key : emojiUrls.keySet()) {
              if (key.indexOf(keyword) == 0) {
                result.push(key);
              }
            }
            return result;
          }

          @Override
          public String getTemplate(String item) {
            HtmlDivBuilder divBuilder = HtmlBuilderFactory.get().createDivBuilder();
            ImageBuilder imageBuilder = divBuilder.startImage();
            imageBuilder.src(emojiUrls.get(item).isString().stringValue()).style().width(20, Unit.PX);
            imageBuilder.end();
            SpanBuilder spanBuilder = divBuilder.startSpan();
            spanBuilder.style().marginLeft(10, Unit.PX).endStyle();
            spanBuilder.text(item).end();
            return divBuilder.asSafeHtml().asString();
          }

          @Override
          public Node getContent(String item) {
            Image image = new Image();
            image.src = emojiUrls.get(item).isString().stringValue();
            image.width = 20;
            return image;
          }
        });
        hintEmoji.reconfigure();
      }

      @Override
      public void onError(Request request, Throwable exception) {
        GWT.log("Error while requesting emojis", exception);
      }
    });
    try {
      requestBuilder.send();
    } catch (RequestException e) {
      GWT.log("Error while sending request for emojis", e);
    }

    // Customize toolbar
    customToolbar.setFontNames(SummernoteFontName.HELVETICA_NEUE, SummernoteFontName.VERDANA, SummernoteFontName.ARIAL);
    customToolbar.setToolbar(
        new Toolbar().addGroup(ToolbarButton.FONTNAME, ToolbarButton.FONTSIZE).addGroup(ToolbarButton.UNDO, ToolbarButton.REDO)
            .addGroup(ToolbarButton.CODE_VIEW).addGroup(ToolbarButton.TABLE));

    // Language
    SummernoteLanguage defaultLanguage = languageNote.getLanguage();
    for (SummernoteLanguage language : SummernoteLanguage.values()) {
      languageBox.addItem(language.getCode(), language.name());
    }
    languageBox.setSelectedIndex(defaultLanguage.ordinal());

    events.onInit(() -> {
      Paragraph logEntry = new Paragraph();
      logEntry.setText("Init Event Fired!");
      logRow.add(logEntry);
    });

    events.onEnter(() -> {
      Paragraph logEntry = new Paragraph();
      logEntry.setText("Enter Event Fired!");
      logRow.add(logEntry);
    });

    events.onFocus(() -> {
      Paragraph logEntry = new Paragraph();
      logEntry.setText("Focus Event Fired!");
      logRow.add(logEntry);
    });

    events.onBlur(() -> {
      Paragraph logEntry = new Paragraph();
      logEntry.setText("Blur Event Fired!");
      logRow.add(logEntry);
    });

    events.onKeyup((we, e) -> {
      Paragraph logEntry = new Paragraph();
      logEntry.setText("Key Up Event Fired. The key is: " + Js.asPropertyMap(e).getAsAny("key").asString());
      logRow.add(logEntry);
    });

    events.onKeydown((we, e) -> {
      Paragraph logEntry = new Paragraph();
      logEntry.setText("Key Down Event Fired. The key is: " + Js.asPropertyMap(e).getAsAny("key").asString());
      logRow.add(logEntry);
    });

    events.onPaste(e -> {
      Paragraph logEntry = new Paragraph();
      logEntry.setText("Paste Event Fired!");
      logRow.add(logEntry);
    });

    events.onImageUpload((we, images) -> {
      Paragraph logEntry = new Paragraph();
      StringBuilder sb = new StringBuilder("Image Upload Event Fired:");
      for (int i = 0; i < images.length; i++) {
        sb.append("<br>").append(images.getAt(i).name + " " + images.getAt(i).size);
      }
      logEntry.setHTML(sb.toString());
      logRow.add(logEntry);
      events.insertImages(images);
    });

    events.onChange((we, contents, $editable) -> {
      Paragraph logEntry = new Paragraph();
      logEntry.setText("Change Event Fired!");
      logRow.add(logEntry);
    });

    events.onImageLinkInsert((we, url) -> {
      Paragraph logEntry = new Paragraph();
      logEntry.setText("Image Link Event Fired. url is: " + url);
      logRow.add(logEntry);
    });
  }
}