package org.gwtbootstrap3.client;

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

import com.google.gwt.core.client.Callback;
import com.google.gwt.core.client.EntryPoint;
import com.google.gwt.core.client.GWT;
import com.google.gwt.core.client.Scheduler;
import com.google.gwt.core.client.ScriptInjector;
import com.google.gwt.event.shared.HandlerManager;
import elemental2.dom.DomGlobal;
import elemental2.dom.Element;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import org.gwtbootstrap3.client.shared.event.ReadyEvent;
import org.gwtbootstrap3.client.shared.event.ReadyHandler;
import org.gwtbootstrap3.client.shared.js.JQuery;

/**
 * Provides script injection for jQuery and boostrap if they aren't already loaded.
 *
 * @author Sven Jacobs
 * @author Steven Jardine
 */
public class GwtBootstrap3EntryPoint implements EntryPoint {

  private static List<Script> URLS = new LinkedList<>();
  private static HandlerManager handlerManager;

  public GwtBootstrap3EntryPoint() {
    handlerManager = new HandlerManager(this);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void onModuleLoad() {
    if (JQuery.jQuery == null) {
      addScript("jquery-3.7.1.min.cache.js", false);
    }
    if (JQuery.jQuery == null || JQuery.jQuery.asPropertyMap().getAsAny("fn").asPropertyMap().get("emulateTransitionEnd") == null) {
      addScript("bootstrap-3.4.1.min.cache.js", true);
    }

    // ensure URLS is populated by extras modules before loading scripts
    Scheduler.get().scheduleDeferred(() -> {
      // URLS must be populated in onModuleLoad(), otherwise it should throw Exception
      URLS = Collections.unmodifiableList(URLS);
      if (URLS.isEmpty()) {
        handlerManager.fireEvent(new ReadyEvent());
      } else {
        loadScripts();
      }
    });
  }

  private void loadScripts() {
    URLS.stream().filter(_script -> !_script.handled).findFirst().ifPresent(script -> {
      script.handled = true;
      Element existingLink = DomGlobal.document.head.querySelector("script[src$='" + script.script + "']");
      if (existingLink == null) {
        ScriptInjector.fromUrl(GWT.getModuleBaseURL() + "js/" + script.script).setWindow(ScriptInjector.TOP_WINDOW).setRemoveTag(false)
            .setCallback(new Callback<Void, Exception>() {
              @Override
              public void onFailure(Exception reason) {
                throw new RuntimeException(reason);
              }

              @Override
              public void onSuccess(Void result) {
                script.loaded = true;
                if (!script.async) {
                  loadScripts();
                }
                if (URLS.stream().allMatch(_script -> _script.loaded)) {
                  handlerManager.fireEvent(new ReadyEvent());
                }
              }
            }).inject();
      } else {
        script.loaded = true;
      }
      if (existingLink != null || script.async) {
        loadScripts();
      }
    });
  }

  public static void addScript(String script, boolean async) {
    URLS.add(new Script(script, async));
  }

  private static class Script {
    public final String script;
    public final boolean async;
    public boolean handled;
    public boolean loaded;

    public Script(String script, boolean async) {
      this.script = script;
      this.async = async;
    }
  }

  public static void addReadyHandler(ReadyHandler handler, boolean runIfReady) {
    // since we ensure URLS is processed in a ScheduledCommand, we also have to use a ScheduledCommand here
    Scheduler.get().scheduleDeferred(() -> {
      handlerManager.addHandler(ReadyEvent.getType(), handler);
      if (runIfReady && URLS.stream().allMatch(_script -> _script.loaded)) {
        handlerManager.fireEvent(new ReadyEvent());
      }
    });
  }
}
