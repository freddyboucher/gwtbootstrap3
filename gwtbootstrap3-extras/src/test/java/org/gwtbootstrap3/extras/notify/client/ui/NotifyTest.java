package org.gwtbootstrap3.extras.notify.client.ui;

import com.google.gwt.core.client.ScriptInjector;
import org.gwtbootstrap3.extras.CommonGWTTestCase;
import org.gwtbootstrap3.extras.notify.client.NotifyClientBundle;

public class NotifyTest extends CommonGWTTestCase {

  @Override
  protected void gwtSetUp() throws Exception {
    super.gwtSetUp();
    ScriptInjector.fromString(NotifyClientBundle.INSTANCE.notifyJS().getText()).setWindow(ScriptInjector.TOP_WINDOW).inject();
  }

  public void testNotify() {
    Notify notify = Notify.notify("test");
    assertEquals("<div data-notify=\"container\" class=\"col-xs-11 col-sm-4 alert alert-info animated fadeInDown\" role=\"alert\" " +
                     "data-notify-position=\"top-right\" style=\"display: inline-block; margin: 0px auto; position: fixed; transition: " +
                     "all 0.5s " +
                     "ease-in-out; z-index: 1031; top: 20px; right: 20px; webkit-animation-iteration-count: 1;\"><button type=\"button\" " +
                     "aria-hidden=\"true\" class=\"close\" data-notify=\"dismiss\">×</button><span data-notify=\"icon\"></span> <span " +
                     "data-notify=\"title\"></span> <span data-notify=\"message\">test</span><a href=\"#\" target=\"_blank\" " +
                     "data-notify=\"url\"></a></div>", notify.$ele.get(0).getString());
    notify.updateMessage("xxxx");
    assertEquals("<div data-notify=\"container\" class=\"col-xs-11 col-sm-4 alert alert-info animated fadeInDown\" role=\"alert\" " +
                     "data-notify-position=\"top-right\" style=\"display: inline-block; margin: 0px auto; position: fixed; transition: " +
                     "all 0.5s " +
                     "ease-in-out; z-index: 1031; top: 20px; right: 20px; webkit-animation-iteration-count: 1;\"><button type=\"button\" " +
                     "aria-hidden=\"true\" class=\"close\" data-notify=\"dismiss\">×</button><span data-notify=\"icon\"></span> <span " +
                     "data-notify=\"title\"></span> <span data-notify=\"message\">xxxx</span><a href=\"#\" target=\"_blank\" " +
                     "data-notify=\"url\"></a></div>", notify.$ele.get(0).getString());
  }
}