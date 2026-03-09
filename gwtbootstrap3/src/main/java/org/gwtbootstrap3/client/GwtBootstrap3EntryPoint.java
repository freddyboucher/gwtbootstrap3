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
import elemental2.dom.DomGlobal;
import elemental2.dom.Element;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import jsinterop.base.Js;
import org.gwtbootstrap3.client.shared.js.JQuery;

/**
 * Provides script injection for jQuery and boostrap if they aren't already loaded.
 *
 * @author Sven Jacobs
 * @author Steven Jardine
 */
public class GwtBootstrap3EntryPoint implements EntryPoint {

  private static Set<Script> URLS = new LinkedHashSet<>();
  private static Runnable onReadyRunnable = () -> {
  };

  /**
   * {@inheritDoc}
   */
  @Override
  public void onModuleLoad() {
    if (JQuery.jQuery == null) {
      addScript("jquery-3.7.1.min.cache.js", false);
    }
    if (JQuery.jQuery == null || Js.asPropertyMap(DomGlobal.window).get("bootstrap") == null) {
      addScript("bootstrap.bundle-5.3.8.min.cache.js", true);
    }

    // ensure URLS is populated by extras modules before loading scripts
    Scheduler.get().scheduleDeferred(() -> {
      // URLS must be populated in onModuleLoad(), otherwise it should throw Exception
      URLS = Collections.unmodifiableSet(URLS);
      // In some projects, GwtBootstrap3EntryPoint#onModuleLoad can be call more than once, so ensure we call
      // GwtBootstrap3EntryPoint#onReadyRunnable only once
      if (URLS.stream().noneMatch(script -> script.handled)) {
        if (URLS.isEmpty()) {
          onReadyRunnable.run();
        } else {
          loadScripts();
        }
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
                script.setLoaded(true);
                if (!script.async) {
                  loadScripts();
                }
                if (URLS.stream().allMatch(_script -> _script.loaded)) {
                  onReadyRunnable.run();
                }
              }
            }).inject();
      } else {
        script.setLoaded(true);
      }
      if (existingLink != null || script.async) {
        loadScripts();
      }
    });
  }

  public static void addScript(String script, boolean async) {
    URLS.add(new Script(script, async));
  }

  public static void addScript(String script, boolean async, Runnable onLoaded) {
    URLS.add(new Script(script, async) {
      @Override
      public void setLoaded(boolean loaded) {
        super.setLoaded(loaded);
        onLoaded.run();
      }
    });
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

    @Override
    public boolean equals(Object o) {
      if (!(o instanceof Script)) {
        return false;
      }
      Script script1 = (Script) o;
      return Objects.equals(script, script1.script);
    }

    @Override
    public int hashCode() {
      return Objects.hashCode(script);
    }

    public void setLoaded(boolean loaded) {
      this.loaded = loaded;
    }
  }

  public static void setOnReadyRunnable(Runnable onReadyRunnable, boolean runIfReady) {
    // since we ensure URLS is processed in a ScheduledCommand, we also have to use a ScheduledCommand here
    Scheduler.get().scheduleDeferred(() -> {
      GwtBootstrap3EntryPoint.onReadyRunnable = onReadyRunnable;
      if (runIfReady && URLS.stream().allMatch(_script -> _script.loaded)) {
        GwtBootstrap3EntryPoint.onReadyRunnable.run();
      }
    });
  }
}
