package org.gwtbootstrap3.client.ui;

import org.gwtbootstrap3.client.ui.constants.LinkType;

public class AnchorGwt extends BaseGwt {

  public void testSetType() {
    Anchor anchor = new Anchor();
    assertEquals("<a href=\"javascript:;\"></a>", anchor.toString());

    anchor.setType(LinkType.PRIMARY);
    assertEquals(
        "<a href=\"javascript:;\" class=\"link-primary link-offset-2 link-underline-opacity-25 link-underline-opacity-100-hover\"></a>",
        anchor.toString());

    anchor.setType(LinkType.DEFAULT);
    assertEquals("<a href=\"javascript:;\" class=\"\"></a>", anchor.toString());
  }
}