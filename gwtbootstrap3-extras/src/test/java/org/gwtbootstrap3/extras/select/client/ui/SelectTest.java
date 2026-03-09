package org.gwtbootstrap3.extras.select.client.ui;

import static org.gwtbootstrap3.client.shared.js.JQuery.$;

import com.google.gwt.core.client.Scheduler;
import com.google.gwt.core.client.ScriptInjector;
import com.google.gwt.user.client.ui.RootPanel;
import java.util.concurrent.atomic.AtomicBoolean;
import org.gwtbootstrap3.client.ui.base.HasPlaceholder;
import org.gwtbootstrap3.extras.CommonGWTTestCase;
import org.gwtbootstrap3.extras.select.client.SelectTestClientBundle;

public class SelectTest extends CommonGWTTestCase {

  @Override
  protected void gwtSetUp() throws Exception {
    super.gwtSetUp();
    ScriptInjector.fromString(SelectTestClientBundle.INSTANCE.diacriticUtils().getText()).setWindow(ScriptInjector.TOP_WINDOW).inject();
  }

  public void testSelect() {
    Select select = new Select();
    assertEquals("", select.getValue());

    select.add(new Option("text", "value"));
    // getValue returns the first option value when the Select is NOT ATTACHED to the DOM
    assertEquals("value", select.getValue());

    RootPanel.get().add(select);
    // getValue returns the first option value when the Select is ATTACHED to the DOM
    assertEquals("value", select.getValue());
    select.scheduledCommand.execute();
    assertEquals("text", readPlaceholder(select));

    select.setValue("xxx");
    assertEquals("", select.getValue());
    assertEquals("", readPlaceholder(select));

    select.setValue("value");
    assertEquals("value", select.getValue());
    assertEquals("text", readPlaceholder(select));

    select.setValue("xxx");
    assertEquals("", select.getValue());
    assertEquals("", readPlaceholder(select));

    select.setValue("");
    assertEquals("", select.getValue());
    assertEquals("", readPlaceholder(select));

    select.setValue(null);
    assertEquals("", select.getValue());
    assertEquals("", readPlaceholder(select));

    select.setValue("xxx");
    assertEquals("", select.getValue());
    assertEquals("", readPlaceholder(select));

    select.setValueIfExist("xxx", false);
    assertEquals("", select.getValue());
    assertEquals("", readPlaceholder(select));

    select.setValueIfExist("value", false);
    assertEquals("value", select.getValue());
    assertEquals("text", readPlaceholder(select));

    select.setValueIfExist("xxx", false);
    assertEquals("value", select.getValue());
    assertEquals("text", readPlaceholder(select));
  }

  private String readPlaceholder(Select select) {
    return select.textBox.getElement().getAttribute(HasPlaceholder.PLACEHOLDER);
  }

  public void testGetItems() {
    Select select = new Select();
    assertTrue(select.options().isEmpty());
    select.add(new Option("text", "value"));
    assertEquals(1, select.options().size());
  }

  public void testEmptyValueOption() {
    Select select = new Select();
    select.add(new Option("text", ""));
    assertEquals("", select.getValue());
  }

  public void testNullValueOption() {
    Select select = new Select();
    Option option = new Option("text", null);
    select.add(option);
    assertEquals(option, select.getSelectedOption());
    assertNull(select.getValue());
  }

  public void testUndefinedValueOption() {
    Select select = new Select();
    select.add(new Option("text"));
    assertEquals("text", select.getValue());
  }

  public void testAddValueChangeHandler() {
    // Adding / Removing Option DO NOT TRIGGER ValueChangeEvent
    {
      Select select = new Select();
      select.addValueChangeHandler(event -> fail());

      assertEquals("", select.getValue());
      select.add(new Option("text", "value"));
      assertEquals("value", select.getValue());
    }
    {
      Select select = new Select();
      select.addValueChangeHandler(event -> fail());

      RootPanel.get().add(select);

      assertEquals("", select.getValue());
      select.add(new Option("text", "value"));
      assertEquals("value", select.getValue());
    }
    {
      Select select = new Select();

      Option option = new Option("text", "value");
      select.add(option);

      select.addValueChangeHandler(event -> fail());

      assertEquals("value", select.getValue());
      option.removeFromParent();
      assertEquals("", select.getValue());
    }
    {
      Select select = new Select();

      Option option = new Option("text", "value");
      select.add(option);

      select.addValueChangeHandler(event -> fail());

      assertEquals("value", select.getValue());
      select.remove(option);
      assertEquals("", select.getValue());
    }
    {
      Select select = new Select();
      select.addValueChangeHandler(event -> fail());

      OptGroup optGroup = new OptGroup();
      Option option = new Option("text", "value");
      optGroup.add(option);

      assertEquals("", select.getValue());
      select.add(option);
      assertEquals("value", select.getValue());
    }
    {
      Select select = new Select();

      OptGroup optGroup = new OptGroup();
      Option option = new Option("text", "value");
      optGroup.add(option);
      select.add(optGroup);

      select.addValueChangeHandler(event -> fail());

      assertEquals("value", select.getValue());
      assertEquals(option, select.getSelectedOption());
      option.removeFromParent();
      assertEquals("", select.getValue());
      assertNull(select.getSelectedOption());
    }
    // Only manuel firing and user interactions triggers ValueChangeEvent, adding/removing Option DO NOT TRIGGER ValueChangeEvent
    {
      Select select = new Select();

      select.addValueChangeHandler(event -> fail());

      Option option = new Option("text", "value");
      select.add(option);
      assertEquals("value", select.getValue());

      // already selected value won't trigger ValueChangeEvent
      select.setValue("value", true);
    }
    {
      AtomicBoolean called = new AtomicBoolean(false);
      Select select = new Select();

      select.addValueChangeHandler(event -> {
        assertFalse(called.get());
        called.set(true);
        assertEquals("value2", select.getValue());
      });

      select.add(new Option("text1", "value1"));
      select.add(new Option("text2", "value2"));

      select.setValue("value2", true);

      assertTrue(called.get());
      assertEquals("value2", select.getValue());
    }
    {
      AtomicBoolean called = new AtomicBoolean(false);
      Select select = new Select();

      select.addValueChangeHandler(event -> {
        assertFalse(called.get());
        called.set(true);
        assertEquals("value2", select.getValue());
      });

      select.add(new Option("text1", "value1"));

      select.add(new Option("text2", "value2"));

      RootPanel.get().add(select);
      assertEquals("value1", select.getValue());

      Scheduler.get().scheduleDeferred(() -> {
        select.setFocus(true);
        $(select.textBox).trigger("click");
        $(select.getElement().getParentElement()).find(":contains('text2')").closest("a").trigger("click");
        assertTrue(called.get());
        assertEquals("value2", select.getValue());
        finishTest();
      });
    }
    {
      AtomicBoolean called = new AtomicBoolean(false);
      Select select = new Select();
      RootPanel.get().add(select);
      select.clear();
      assertEquals("", select.getValue());

      select.addValueChangeHandler(event -> {
        assertFalse(called.get());
        called.set(true);
        assertEquals("value2", select.getValue());
      });

      Option option1 = new Option("text1", "value1");
      option1.setEnabled(false);
      select.add(option1);

      assertEquals("<select><option label=\"text1\" value=\"value1\" disabled=\"disabled\">text1</option></select>",
          select.selectElement.outerHTML);
      // It does NOT make sense and it's wrong!! option1 is disabled so select.getValue() should return the empty string
      assertEquals("value1", select.getValue());
      select.scheduledCommand.execute();
      assertEquals("text1", readPlaceholder(select));

      select.add(new Option("text2", "value2"));
      assertEquals("value1", select.getValue());

      assertEquals("value1", select.getValue());

      select.setValue("value2", true);
      assertEquals("value2", select.getValue());
      assertTrue(called.get());
    }
    {
      Select select = new Select();
      RootPanel.get().add(select);

      Option option1 = new Option("text1", "value1");
      option1.setEnabled(false);
      select.add(option1);

      assertEquals("value1", select.getValue());

      select.clear();

      assertEquals("", select.getValue());
      assertEquals("", readPlaceholder(select));
    }
  }

  public void testDisabled() {
    Select select = new Select();
    RootPanel.get().add(select);

    Option option1 = new Option("text1", "value1");
    option1.setEnabled(false);
    select.add(option1);

    assertEquals("value1", select.getValue());

    select.add(new Option("text2", "value2"));

    assertEquals("value1", select.getValue());
  }
}
