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

import com.google.gwt.safehtml.shared.annotations.IsSafeHtml;
import elemental2.core.JsMap;
import elemental2.core.JsRegExp;
import elemental2.core.JsString;
import java.util.function.Supplier;
import javax.annotation.Nonnull;

/**
 * Removes diacritics from text so the {@link Select} search box can match an accented option
 * against an unaccented keyword (and vice versa).
 *
 * <p>Most accented Latin characters (e.g. {@code à}, {@code é}, {@code ñ}) are handled generically
 * by decomposing the text with the browser's native {@code String.prototype.normalize("NFD")} and
 * stripping the resulting combining marks. That does not cover characters with no Unicode
 * decomposition to their base letter, mainly ligatures/digraphs ({@code Æ}, {@code Œ}, {@code ß},
 * {@code DZ}/{@code LJ}/{@code NJ}, ...) and a handful of circled, fullwidth or phonetic-alphabet
 * Latin letters; those are covered by the small {@link #RESIDUAL_MAP} below, built from the same
 * table bootstrap-select itself ships for this purpose.
 */
public final class DiacriticUtils {

  private static final JsRegExp COMBINING_MARKS = new JsRegExp("[\\u0300-\\u036f]", "g");
  private static final JsRegExp REGEXP_SPECIAL_CHARS = new JsRegExp("[.*+?^${}()|\\[\\]\\\\]", "g");

  private static final JsMap<String, String> RESIDUAL_MAP = new JsMap<>();
  private static final JsRegExp RESIDUAL_CHARS;

  static {
    StringBuilder allResidualChars = new StringBuilder();
    put(allResidualChars, "ⒶＡȺⱯ", "A");
    put(allResidualChars, "Ꜳ", "AA");
    put(allResidualChars, "ÆǼǢ", "AE");
    put(allResidualChars, "Ꜵ", "AO");
    put(allResidualChars, "Ꜷ", "AU");
    put(allResidualChars, "ꜸꜺ", "AV");
    put(allResidualChars, "Ꜽ", "AY");
    put(allResidualChars, "ⒷＢɃƂƁ", "B");
    put(allResidualChars, "ⒸＣƇȻꜾ", "C");
    put(allResidualChars, "ⒹＤĐƋƊƉꝹ", "D");
    put(allResidualChars, "ǱǄ", "DZ");
    put(allResidualChars, "ǲǅ", "Dz");
    put(allResidualChars, "ⒺＥƐƎ", "E");
    put(allResidualChars, "ⒻＦƑꝻ", "F");
    put(allResidualChars, "ⒼＧǤƓꞠꝽꝾ", "G");
    put(allResidualChars, "ⒽＨĦⱧⱵꞍ", "H");
    put(allResidualChars, "ⒾＩƗ", "I");
    put(allResidualChars, "ⒿＪɈ", "J");
    put(allResidualChars, "ⓀＫƘⱩꝀꝂꝄꞢ", "K");
    put(allResidualChars, "ⓁＬĿŁȽⱢⱠꝈꝆꞀ", "L");
    put(allResidualChars, "Ǉ", "LJ");
    put(allResidualChars, "ǈ", "Lj");
    put(allResidualChars, "ⓂＭⱮƜ", "M");
    put(allResidualChars, "ⓃＮȠƝꞐꞤ", "N");
    put(allResidualChars, "Ǌ", "NJ");
    put(allResidualChars, "ǋ", "Nj");
    put(allResidualChars, "ⓄＯØǾƆƟꝊꝌ", "O");
    put(allResidualChars, "Ƣ", "OI");
    put(allResidualChars, "Ꝏ", "OO");
    put(allResidualChars, "Ȣ", "OU");
    put(allResidualChars, "\u008CŒ", "OE");
    put(allResidualChars, "\u009Cœ", "oe");
    put(allResidualChars, "ⓅＰƤⱣꝐꝒꝔ", "P");
    put(allResidualChars, "ⓆＱꝖꝘɊ", "Q");
    put(allResidualChars, "ⓇＲɌⱤꝚꞦꞂ", "R");
    put(allResidualChars, "ⓈＳẞⱾꞨꞄ", "S");
    put(allResidualChars, "ⓉＴŦƬƮȾꞆ", "T");
    put(allResidualChars, "Ꜩ", "TZ");
    put(allResidualChars, "ⓊＵɄ", "U");
    put(allResidualChars, "ⓋＶƲꝞɅ", "V");
    put(allResidualChars, "Ꝡ", "VY");
    put(allResidualChars, "ⓌＷⱲ", "W");
    put(allResidualChars, "ⓍＸ", "X");
    put(allResidualChars, "ⓎＹƳɎỾ", "Y");
    put(allResidualChars, "ⓏＺƵȤⱿⱫꝢ", "Z");
    put(allResidualChars, "ⓐａẚⱥɐ", "a");
    put(allResidualChars, "ꜳ", "aa");
    put(allResidualChars, "æǽǣ", "ae");
    put(allResidualChars, "ꜵ", "ao");
    put(allResidualChars, "ꜷ", "au");
    put(allResidualChars, "ꜹꜻ", "av");
    put(allResidualChars, "ꜽ", "ay");
    put(allResidualChars, "ⓑｂƀƃɓ", "b");
    put(allResidualChars, "ⓒｃƈȼꜿↄ", "c");
    put(allResidualChars, "ⓓｄđƌɖɗꝺ", "d");
    put(allResidualChars, "ǳǆ", "dz");
    put(allResidualChars, "ⓔｅɇɛǝ", "e");
    put(allResidualChars, "ⓕｆƒꝼ", "f");
    put(allResidualChars, "ⓖｇǥɠꞡᵹꝿ", "g");
    put(allResidualChars, "ⓗｈħⱨⱶɥ", "h");
    put(allResidualChars, "ƕ", "hv");
    put(allResidualChars, "ⓘｉɨı", "i");
    put(allResidualChars, "ⓙｊɉ", "j");
    put(allResidualChars, "ⓚｋƙⱪꝁꝃꝅꞣ", "k");
    put(allResidualChars, "ⓛｌŀſłƚɫⱡꝉꞁꝇ", "l");
    put(allResidualChars, "ǉ", "lj");
    put(allResidualChars, "ⓜｍɱɯ", "m");
    put(allResidualChars, "ⓝｎƞɲŉꞑꞥ", "n");
    put(allResidualChars, "ǌ", "nj");
    put(allResidualChars, "ⓞｏøǿɔꝋꝍɵ", "o");
    put(allResidualChars, "ƣ", "oi");
    put(allResidualChars, "ȣ", "ou");
    put(allResidualChars, "ꝏ", "oo");
    put(allResidualChars, "ⓟｐƥᵽꝑꝓꝕ", "p");
    put(allResidualChars, "ⓠｑɋꝗꝙ", "q");
    put(allResidualChars, "ⓡｒɍɽꝛꞧꞃ", "r");
    put(allResidualChars, "ⓢｓßȿꞩꞅẛ", "s");
    put(allResidualChars, "ⓣｔŧƭʈⱦꞇ", "t");
    put(allResidualChars, "ꜩ", "tz");
    put(allResidualChars, "ⓤｕʉ", "u");
    put(allResidualChars, "ⓥｖʋꝟʌ", "v");
    put(allResidualChars, "ꝡ", "vy");
    put(allResidualChars, "ⓦｗⱳ", "w");
    put(allResidualChars, "ⓧｘ", "x");
    put(allResidualChars, "ⓨｙƴɏỿ", "y");
    put(allResidualChars, "ⓩｚƶȥɀⱬꝣ", "z");
    RESIDUAL_CHARS = new JsRegExp("[" + allResidualChars + "]", "g");
  }

  private static void put(StringBuilder allResidualChars, String letters, String base) {
    for (int i = 0; i < letters.length(); i++) {
      RESIDUAL_MAP.set(String.valueOf(letters.charAt(i)), base);
    }
    allResidualChars.append(letters);
  }

  @Nonnull
  public static String removeDiacritics(@Nonnull String text) {
    String withoutResiduals =
        new JsString(text).replace(RESIDUAL_CHARS, (match, rest) -> RESIDUAL_MAP.get(match));
    String decomposed = new JsString(withoutResiduals).normalize("NFD");
    return new JsString(decomposed).replace(COMBINING_MARKS, "");
  }

  @Nonnull
  public static String removeDiacritics(char character) {
    return removeDiacritics(String.valueOf(character));
  }

  @Nonnull
  public static JsMap<Integer, Integer> buildCharIndexMap(@Nonnull String realSuggestion) {
    JsMap<Integer, Integer> map = new JsMap<>();
    int count = 0;
    for (int i = 0; i < realSuggestion.length(); i++) {
      for (int j = 0; j < removeDiacritics(realSuggestion.charAt(i)).length(); j++) {
        map.set(count++, i);
      }
    }
    return map;
  }

  private static String escapeRegExp(@Nonnull String value) {
    return new JsString(value).replace(REGEXP_SPECIAL_CHARS, "\\$&");
  }

  private static String replaceFn(@Nonnull String text, int startIndex, int endIndex) {
    String substring = new JsString(text).substring(startIndex, endIndex);
    JsRegExp allOccurrences = new JsRegExp(escapeRegExp(substring), "g");
    return new JsString(text).replace(allOccurrences, "<strong>" + substring + "</strong>");
  }

  @IsSafeHtml
  public static String highlight(@Nonnull String text, @Nonnull String keyword, @Nonnull Supplier<JsMap<Integer, Integer>> supplier) {
    int index = text.toLowerCase().indexOf(keyword.toLowerCase());
    if (index != -1) {
      return replaceFn(text, index, index + keyword.length());
    } else {
      String normalizedInnerText = removeDiacritics(text.toLowerCase());
      String normalizedKeyword = removeDiacritics(keyword.toLowerCase());
      index = normalizedInnerText.indexOf(normalizedKeyword);
      if (index != -1) {
        JsMap<Integer, Integer> map = supplier.get();
        return replaceFn(text, map.get(index), map.get(index + normalizedKeyword.length() - 1) + 1);
      }
    }
    return text;
  }
}
