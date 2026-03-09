package org.gwtbootstrap3.client.ui;

import org.gwtbootstrap3.client.ui.constants.HeadingSize;

public class HeadingGwt extends BaseGwt {

  public void testSetText() {
    Heading heading = new Heading(HeadingSize.H1);
    heading.setText("abc");
    assertEquals("<h1>abc</h1>", heading.toString());
  }
}