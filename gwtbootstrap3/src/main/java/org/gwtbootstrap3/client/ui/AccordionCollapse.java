package org.gwtbootstrap3.client.ui;

import org.gwtbootstrap3.client.ui.base.HasDataParent;
import org.gwtbootstrap3.client.ui.base.mixin.DataParentMixin;
import org.gwtbootstrap3.client.ui.constants.Styles;

public class AccordionCollapse extends Collapse implements HasDataParent {

  private final DataParentMixin<AccordionCollapse> parentMixin = new DataParentMixin<>(this);

  public AccordionCollapse() {
    addStyleName(Styles.ACCORDION_COLLAPSE);
  }

  @Override
  public void setDataParent(String dataParent) {
    parentMixin.setDataParent(dataParent);
  }

  @Override
  public String getDataParent() {
    return parentMixin.getDataParent();
  }
}
