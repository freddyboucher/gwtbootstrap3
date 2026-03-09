package org.gwtbootstrap3.client.ui;

import com.google.gwt.dom.client.Document;
import com.google.gwt.dom.client.Element;
import com.google.gwt.event.dom.client.ClickHandler;
import org.gwtbootstrap3.client.ui.base.button.AbstractToggleButton;
import org.gwtbootstrap3.client.ui.constants.IconType;
import org.gwtbootstrap3.client.ui.constants.Styles;

public class AccordionButton extends AbstractToggleButton {

  public AccordionButton() {
    setStyleName(Styles.ACCORDION_BOUTTON);
    setCollapsed(true);
  }

  public AccordionButton(String text) {
    this();
    setText(text);
  }

  public AccordionButton(String text, ClickHandler handler) {
    this(text);
    addClickHandler(handler);
  }

  public AccordionButton(String text, IconType iconType, ClickHandler clickHandler) {
    this(text, clickHandler);
    setIcon(iconType);
  }

  @Override
  protected Element createElement() {
    return Document.get().createPushButtonElement().cast();
  }

  public void setCollapsed(boolean collapsed) {
    setStyleName(Styles.COLLAPSED, collapsed);
  }
}
