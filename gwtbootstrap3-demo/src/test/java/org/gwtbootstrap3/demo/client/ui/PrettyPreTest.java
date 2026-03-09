package org.gwtbootstrap3.demo.client.ui;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class PrettyPreTest {

  @Test
  public void codeToXml() {
    String input = """
        private void createTemplateTypeahead() {
          CollectionDataset<Person> dataset = new CollectionDataset<>(persons);
          dataset.setSuggestionTemplate(suggestion -> {
            Person person = suggestion.data;
            return "<strong>" + person.name + "</strong>&nbsp; - " + person.age + " years";
          });
          dataset.setEmptyTemplate(() -> "<div style=\\"color:red;padding:6px 12px\\"><strong>Empty, no matches!</strong></div>");
          dataset.setHeaderTemplate(() -> "<span style=\\"padding:6px 12px\\"><i>Header</i></div>");
          dataset.setFooterTemplate(() -> "<span style=\\"padding:6px 12px\\"><i>Footer</i></div>");
          templateTypeahead = new Typeahead<>(dataset);
          templateTypeahead.setPlaceholder(placeholder);
          templateTypeahead.setWidth("360px");
        }""";
    assertEquals("""
        private void createTemplateTypeahead() {\\n
        \\sCollectionDataset<Person> dataset = new CollectionDataset<>(persons);\\n
        \\sdataset.setSuggestionTemplate(suggestion -> {\\n
        \\s\\sPerson person = suggestion.data;\\n
        \\s\\sreturn "<strong>" + person.name + "</strong>&nbsp; - " + person.age + " years";\\n
        \\s});\\n
        \\sdataset.setEmptyTemplate(() -> "<div style=\\"color:red;padding:6px 12px\\"><strong>Empty, no matches!</strong></div>");\\n
        \\sdataset.setHeaderTemplate(() -> "<span style=\\"padding:6px 12px\\"><i>Header</i></div>");\\n
        \\sdataset.setFooterTemplate(() -> "<span style=\\"padding:6px 12px\\"><i>Footer</i></div>");\\n
        \\stemplateTypeahead = new Typeahead<>(dataset);\\n
        \\stemplateTypeahead.setPlaceholder(placeholder);\\n
        \\stemplateTypeahead.setWidth("360px");\\n
        }""", input.replaceAll("  ", "\\\\s").replace("\n", "\\n\n"));
  }
}