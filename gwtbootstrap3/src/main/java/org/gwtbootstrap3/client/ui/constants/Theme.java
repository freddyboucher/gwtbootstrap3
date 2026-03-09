package org.gwtbootstrap3.client.ui.constants;

public enum Theme {
  LIGHT("light"),
  DARK("dark"),
  ;

  private final String cssClass;

  Theme(String cssClass) {
    this.cssClass = cssClass;
  }

  public String getValue() {
    return cssClass;
  }
}
