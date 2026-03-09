package org.gwtbootstrap3.extras.select.client.ui;

import com.google.gwt.safehtml.shared.annotations.IsSafeHtml;
import elemental2.core.JsMap;
import elemental2.core.JsString;
import java.util.function.Supplier;
import javax.annotation.Nonnull;
import jsinterop.annotations.JsMethod;
import jsinterop.annotations.JsPackage;

public final class DiacriticUtils {

  @Nonnull
  @JsMethod(namespace = JsPackage.GLOBAL)
  public static native String removeDiacritics(@Nonnull String text);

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

  private static String replaceFn(@Nonnull String text, int startIndex, int endIndex) {
    String substring = new JsString(text).substring(startIndex, endIndex);
    return new JsString(text).replaceAll(substring, "<strong>" + substring + "</strong>");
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
