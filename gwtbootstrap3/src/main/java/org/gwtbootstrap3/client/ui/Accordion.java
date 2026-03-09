package org.gwtbootstrap3.client.ui;

import org.gwtbootstrap3.client.ui.base.HasBgColor;
import org.gwtbootstrap3.client.ui.base.HasTextColor;
import org.gwtbootstrap3.client.ui.base.helper.StyleHelper;
import org.gwtbootstrap3.client.ui.constants.BgColor;
import org.gwtbootstrap3.client.ui.constants.Styles;
import org.gwtbootstrap3.client.ui.constants.TextColor;
import org.gwtbootstrap3.client.ui.html.Div;

public class Accordion extends Div implements HasTextColor, HasBgColor {

  public Accordion() {
    setStyleName(Styles.ACCORDION);
  }

  @Override
  public void setTextColor(TextColor textColor) {
    StyleHelper.addUniqueEnumStyleName(this, TextColor.class, textColor);
  }

  @Override
  public TextColor getTextColor() {
    return TextColor.fromStyleName(getStyleName());
  }

  @Override
  public void setBgColor(BgColor bgColor) {
    StyleHelper.addUniqueEnumStyleName(this, BgColor.class, bgColor);
  }

  @Override
  public BgColor getBgColor() {
    return BgColor.fromStyleName(getStyleName());
  }
}
