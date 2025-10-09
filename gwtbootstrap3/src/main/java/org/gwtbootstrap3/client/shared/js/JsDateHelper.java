package org.gwtbootstrap3.client.shared.js;

import elemental2.core.JsDate;
import java.util.Date;

public class JsDateHelper {
  public static JsDate create(Date date) {
    return date != null ? new JsDate((double) date.getTime()) : null;
  }
}
