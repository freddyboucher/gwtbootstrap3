package org.gwtbootstrap3.client.ui;

import org.gwtbootstrap3.client.ui.constants.IconSize;
import org.gwtbootstrap3.client.ui.constants.IconType;
import org.gwtbootstrap3.client.ui.constants.Toggle;

public class DropdownNavItem extends AnchorNavItem {

  public DropdownNavItem() {
    this("");
  }

  public DropdownNavItem(String text) {
    super(text);
    setDataToggle(Toggle.DROPDOWN);
  }

  public DropdownNavItem(String text, IconType iconType) {
    this(text);
    setIcon(iconType);
  }

  public DropdownNavItem(String text, IconType iconType, IconSize iconSize) {
    this(text, iconType);
    setIconSize(iconSize);
  }

  public DropdownNavItem(String text, String badgeText) {
    this(text);
    setBadgeText(badgeText);
  }
}
