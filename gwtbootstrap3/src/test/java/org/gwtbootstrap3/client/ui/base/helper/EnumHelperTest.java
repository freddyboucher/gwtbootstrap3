package org.gwtbootstrap3.client.ui.base.helper;

/*
 * #%L
 * GwtBootstrap3
 * %%
 * Copyright (C) 2013 GwtBootstrap3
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

import static org.gwtbootstrap3.client.ui.base.helper.EnumHelper.fromStyleName;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.junit.Assert.assertThat;

import org.gwtbootstrap3.client.ui.constants.Float;
import org.junit.Test;

/**
 * @author Sven Jacobs
 */
public class EnumHelperTest {

  @Test
  public void testFromStyleName() {
    assertThat(fromStyleName("123 pull-left abc", Float.class, null), is(Float.START));
    assertThat(fromStyleName("123 pull-right abc", Float.class, null), is(Float.END));
    assertThat(fromStyleName("pull-left pull-right abc", Float.class, null), is(Float.START));
    assertThat(fromStyleName("123 abc", Float.class, null), is(nullValue()));
    assertThat(fromStyleName("123 abc", Float.class, Float.START), is(Float.START));
    assertThat(fromStyleName("123 abc", null, null), is(nullValue()));
    assertThat(fromStyleName(null, Float.class, null), is(nullValue()));
  }
}
