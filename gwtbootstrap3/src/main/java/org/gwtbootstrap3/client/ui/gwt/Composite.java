package org.gwtbootstrap3.client.ui.gwt;

import org.gwtbootstrap3.client.ui.base.HasFloat;
import org.gwtbootstrap3.client.ui.base.HasId;
import org.gwtbootstrap3.client.ui.base.HasResponsiveness;
import org.gwtbootstrap3.client.ui.base.HasSpacing;
import org.gwtbootstrap3.client.ui.base.HasTextBgColor;
import org.gwtbootstrap3.client.ui.base.HasTheme;
import org.gwtbootstrap3.client.ui.base.helper.StyleHelper;
import org.gwtbootstrap3.client.ui.base.mixin.FloatMixin;
import org.gwtbootstrap3.client.ui.base.mixin.IdMixin;
import org.gwtbootstrap3.client.ui.constants.DeviceSize;
import org.gwtbootstrap3.client.ui.constants.Float;
import org.gwtbootstrap3.client.ui.constants.Margin;
import org.gwtbootstrap3.client.ui.constants.Padding;
import org.gwtbootstrap3.client.ui.constants.TextBgColor;
import org.gwtbootstrap3.client.ui.constants.Theme;

public abstract class Composite extends com.google.gwt.user.client.ui.Composite
    implements HasResponsiveness, HasId, HasFloat, HasSpacing, HasTheme, HasTextBgColor {

  private final IdMixin<Composite> idMixin = new IdMixin<>(this);
  private final FloatMixin<Composite> floatMixin = new FloatMixin<>(this);

  @Override
  public void setId(String id) {
    idMixin.setId(id);
  }

  @Override
  public String getId() {
    return idMixin.getId();
  }

  @Override
  public void setVisibleOn(DeviceSize deviceSize) {
    StyleHelper.setVisibleOn(this, deviceSize);
  }

  @Override
  public void setHiddenOn(DeviceSize deviceSize) {
    StyleHelper.setHiddenOn(this, deviceSize);
  }

  @Override
  public void setMargin(Margin margin) {
    StyleHelper.addEnumStyleName(this, margin);
  }

  @Override
  public void setPadding(Padding padding) {
    StyleHelper.addEnumStyleName(this, padding);
  }

  @Override
  public void setTheme(Theme theme) {
    if (theme != null) {
      getElement().setAttribute("data-bs-theme", theme.getValue());
    } else {
      getElement().removeAttribute("data-bs-theme");
    }
  }

  @Override
  public void setTextBgColor(TextBgColor textBgColor) {
    StyleHelper.addUniqueEnumStyleName(this, TextBgColor.class, textBgColor);
  }

  @Override
  public TextBgColor getTextBgColor() {
    return TextBgColor.fromStyleName(getStyleName());
  }

  @Override
  public void setFloat(Float _float) {
    floatMixin.setFloat(_float);
  }

  @Override
  public Float getFloat() {
    return floatMixin.getFloat();
  }
}
