package org.gwtbootstrap3.client.ui;

import org.gwtbootstrap3.client.ui.base.HasTextBgColor;
import org.gwtbootstrap3.client.ui.constants.Styles;
import org.gwtbootstrap3.client.ui.html.Div;

public class Card extends Div implements HasTextBgColor {

  public Card() {
    setStyleName(Styles.CARD);
  }
}
