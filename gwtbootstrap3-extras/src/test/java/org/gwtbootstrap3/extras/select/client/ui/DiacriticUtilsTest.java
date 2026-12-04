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

import elemental2.core.JsMap;
import org.gwtbootstrap3.extras.CommonGWTTestCase;

public class DiacriticUtilsTest extends CommonGWTTestCase {

  public void testRemoveDiacritics_commonAccents() {
    assertEquals("Cafe resume naive facade", DiacriticUtils.removeDiacritics("Café résumé naïve façade"));
    assertEquals("AEIOUaeiou", DiacriticUtils.removeDiacritics("ÀÉÎÕÜàéîõü"));
  }

  public void testRemoveDiacritics_noDiacritics() {
    assertEquals("Hello World 123", DiacriticUtils.removeDiacritics("Hello World 123"));
  }

  public void testRemoveDiacritics_emptyString() {
    assertEquals("", DiacriticUtils.removeDiacritics(""));
  }

  public void testRemoveDiacritics_ligaturesAndDigraphs() {
    assertEquals("AEon OEuvre AESCHYLUS strase", DiacriticUtils.removeDiacritics("Æon Œuvre ÆSCHYLUS straße"));
    assertEquals("DZ Dz dz LJ Lj lj NJ Nj nj TZ tz", DiacriticUtils.removeDiacritics("DZ Dz dz LJ Lj lj NJ Nj nj TZ tz"));
    assertEquals("AA AO AU AV AY VY hv", DiacriticUtils.removeDiacritics("Ꜳ Ꜵ Ꜷ Ꜹ Ꜽ Ꝡ ƕ"));
    assertEquals("OI OO OU", DiacriticUtils.removeDiacritics("Ƣ Ꝏ Ȣ"));
  }

  public void testRemoveDiacritics_ligatureWithCombiningAccent() {
    // Ǽ/Ǣ (U+01FD/U+01E3) decompose under NFD to 'æ' + a combining accent, not directly to "ae";
    // the residual map must replace them before normalization runs, not after.
    assertEquals("AE AE", DiacriticUtils.removeDiacritics("Ǽ Ǣ"));
    assertEquals("ORESUND", DiacriticUtils.removeDiacritics("ǾRESUND"));
  }

  public void testRemoveDiacritics_circledAndFullwidthForms() {
    assertEquals("A B C d", DiacriticUtils.removeDiacritics("Ⓐ Ｂ C ⓓ"));
  }

  public void testRemoveDiacritics_charOverload() {
    assertEquals("e", DiacriticUtils.removeDiacritics('é'));
    assertEquals("AE", DiacriticUtils.removeDiacritics('Æ'));
    assertEquals("a", DiacriticUtils.removeDiacritics('a'));
  }

  public void testBuildCharIndexMap_ligatureMapsToSingleOriginalIndex() {
    // "Æon" normalizes to "AEon" (4 chars) but only has 3 original characters; both A and E
    // must map back to the single original index of the 'Æ' character.
    JsMap<Integer, Integer> map = DiacriticUtils.buildCharIndexMap("Æon");
    assertEquals(Integer.valueOf(0), map.get(0));
    assertEquals(Integer.valueOf(0), map.get(1));
    assertEquals(Integer.valueOf(1), map.get(2));
    assertEquals(Integer.valueOf(2), map.get(3));
  }

  public void testHighlight_directMatchIsCaseInsensitive() {
    String result = DiacriticUtils.highlight("Hello World", "world", () -> DiacriticUtils.buildCharIndexMap("Hello World"));
    assertEquals("Hello <strong>World</strong>", result);
  }

  public void testHighlight_diacriticInsensitiveMatch() {
    String result = DiacriticUtils.highlight("Café", "cafe", () -> DiacriticUtils.buildCharIndexMap("Café"));
    assertEquals("<strong>Café</strong>", result);
  }

  public void testHighlight_matchesSingleLigatureCharacterAgainstTwoLetterKeyword() {
    String result = DiacriticUtils.highlight("Æon", "ae", () -> DiacriticUtils.buildCharIndexMap("Æon"));
    assertEquals("<strong>Æ</strong>on", result);
  }

  public void testHighlight_noMatchReturnsOriginalText() {
    String result = DiacriticUtils.highlight("Hello World", "xyz", () -> DiacriticUtils.buildCharIndexMap("Hello World"));
    assertEquals("Hello World", result);
  }
}
