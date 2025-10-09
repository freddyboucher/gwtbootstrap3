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

public interface SummernoteEvents {

  String SUMMERNOTE_INIT_EVENT = "summernote.init";
  String SUMMERNOTE_ENTER_EVENT = "summernote.enter";
  String SUMMERNOTE_FOCUS_EVENT = "summernote.focus";
  String SUMMERNOTE_BLUR_EVENT = "summernote.blur";
  String SUMMERNOTE_BLUR_CODEVIEW_EVENT = "summernote.blur.codeview";
  String SUMMERNOTE_KEYUP_EVENT = "summernote.keyup";
  String SUMMERNOTE_KEYDOWN_EVENT = "summernote.keydown";
  String SUMMERNOTE_PASTE_EVENT = "summernote.paste";
  String SUMMERNOTE_IMAGE_UPLOAD_EVENT = "summernote.image.upload";
  String SUMMERNOTE_CHANGE_EVENT = "summernote.change";
  String SUMMERNOTE_IMAGE_LINK_EVENT = "summernote.image.link.insert";
}
