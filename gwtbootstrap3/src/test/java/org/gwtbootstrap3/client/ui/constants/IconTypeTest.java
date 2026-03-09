package org.gwtbootstrap3.client.ui.constants;

import static org.junit.Assert.assertEquals;

import java.util.stream.Collectors;
import org.junit.Test;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.ObjectNode;

public class IconTypeTest {

  @Test
  public void testContainsStyle() {
    ObjectNode objectNode =
        new ObjectMapper().readTree(getClass().getResourceAsStream("/org/gwtbootstrap3/client/resource/css/bootstrap-icons.json"))
            .asObject();

    assertEquals(IconType.values().length, objectNode.properties().size());
    assertEquals("",
        objectNode.propertyNames().stream().map(name -> "_" + name.replace("-", "_").toUpperCase() + "(\"bi bi-" + name + "\"),")
            .collect(Collectors.joining("\n")));
  }
}