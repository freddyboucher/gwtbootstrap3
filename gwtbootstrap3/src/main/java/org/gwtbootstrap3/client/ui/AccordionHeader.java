package org.gwtbootstrap3.client.ui;

import com.google.gwt.uibinder.client.UiConstructor;
import com.google.gwt.user.client.ui.HasText;
import com.google.gwt.user.client.ui.HasWidgets;
import com.google.gwt.user.client.ui.Widget;
import java.util.List;
import org.gwtbootstrap3.client.ui.base.ComplexWidget;
import org.gwtbootstrap3.client.ui.base.HasDataParent;
import org.gwtbootstrap3.client.ui.base.HasDataTarget;
import org.gwtbootstrap3.client.ui.base.HasDataToggle;
import org.gwtbootstrap3.client.ui.base.mixin.DataParentMixin;
import org.gwtbootstrap3.client.ui.base.mixin.DataTargetMixin;
import org.gwtbootstrap3.client.ui.base.mixin.DataToggleMixin;
import org.gwtbootstrap3.client.ui.constants.HeadingSize;
import org.gwtbootstrap3.client.ui.constants.Styles;
import org.gwtbootstrap3.client.ui.constants.Toggle;
import org.gwtbootstrap3.client.ui.html.Text;

public class AccordionHeader extends ComplexWidget implements HasWidgets, HasText, HasDataToggle, HasDataTarget, HasDataParent {
  private final DataParentMixin<AccordionHeader> parentMixin = new DataParentMixin<>(this);
  private final DataTargetMixin<AccordionHeader> targetMixin = new DataTargetMixin<>(this);
  private final DataToggleMixin<AccordionHeader> toggleMixin = new DataToggleMixin<>(this);
  private final Text text = new Text();

  @UiConstructor
  public AccordionHeader(HeadingSize size) {
    setElement(size.createElement());
    setStyleName(Styles.ACCORDION_HEADER);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getText() {
    return text.getText();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setText(String text) {
    this.text.setText(text);
    insert(this.text, 0);
  }

  @Override
  public void setDataTargetWidgets(List<Widget> widgets) {
    targetMixin.setDataTargetWidgets(widgets);
  }

  @Override
  public void setDataTargetWidget(Widget widget) {
    targetMixin.setDataTargetWidget(widget);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setDataTarget(String dataTarget) {
    targetMixin.setDataTarget(dataTarget);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getDataTarget() {
    return targetMixin.getDataTarget();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setDataToggle(Toggle toggle) {
    toggleMixin.setDataToggle(toggle);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public Toggle getDataToggle() {
    return toggleMixin.getDataToggle();
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void setDataParent(String dataParent) {
    parentMixin.setDataParent(dataParent);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public String getDataParent() {
    return parentMixin.getDataParent();
  }
}
