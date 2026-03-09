package org.gwtbootstrap3.client.ui;

import com.google.gwt.dom.client.Style;
import com.google.gwt.uibinder.client.UiConstructor;
import org.gwtbootstrap3.client.ui.constants.ColumnOffset;
import org.gwtbootstrap3.client.ui.constants.ColumnSize;
import org.gwtbootstrap3.client.ui.constants.Styles;

public class ColFormLabel extends FormLabel {

  private static final String SEPARATOR = "[, ]+";

  /**
   * Convenience constructor for UiBinder to create a Column with one or more
   * sizes.
   * <p/>
   * Size needs to be a space-separated String of {@link ColumnSize} enum
   * names, e.g. "SM_3 LG_3"
   *
   * @param size Space-separated String of {@link ColumnSize}
   * @see ColumnSize
   */
  @UiConstructor
  public ColFormLabel(String size) {
    super(null, Styles.COL_FORM_LABEL);
    setSize(size);
  }

  public ColFormLabel(ColumnSize columnSize) {
    super(null, Styles.COL_FORM_LABEL);
    setSize(columnSize);
  }

  public ColFormLabel(ColumnSize columnSize, String text) {
    super(text, Styles.COL_FORM_LABEL);
    setSize(columnSize);
  }

  public void setSize(String sizes) {
    addEnumStringValues(sizes, ColumnSize.class, true);
  }

  public void setOffset(ColumnOffset... offsets) {
    addEnumVarargsValues(offsets, ColumnOffset.class, true);
  }

  public void setOffset(String offsets) {
    addEnumStringValues(offsets, ColumnOffset.class, true);
  }

  private <E extends Enum<? extends Style.HasCssName>> void addEnumStringValues(String values, Class<E> enumClass, boolean clearOld) {
    if (clearOld) {
      // Remove the previous values
      removeStyleNames(enumClass);
    }

    // Add new ones
    String[] valuesSplit = values.split(SEPARATOR);
    for (String value : valuesSplit) {
      for (E constant : enumClass.getEnumConstants()) {
        if (value.equalsIgnoreCase(constant.name())) {
          addStyleName(((Style.HasCssName) constant).getCssName());
        }
      }
    }
  }

  private <E extends Enum<? extends Style.HasCssName>> void removeStyleNames(Class<E> enumClass) {
    for (E constant : enumClass.getEnumConstants()) {
      removeStyleName(((Style.HasCssName) constant).getCssName());
    }
  }

  public void setSize(ColumnSize firstSize, ColumnSize... otherSizes) {
    addEnumVarargsValues(new ColumnSize[]{firstSize}, ColumnSize.class, true);
    addEnumVarargsValues(otherSizes, ColumnSize.class, false);
  }

  private <E extends Enum<? extends Style.HasCssName>> void addEnumVarargsValues(E[] values, Class<E> enumClass, boolean clearOld) {
    if (clearOld) {
      // Remove the previous values
      removeStyleNames(enumClass);
    }

    for (E value : values) {
      addStyleName(((Style.HasCssName) value).getCssName());
    }
  }
}
