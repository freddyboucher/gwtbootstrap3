package org.gwtbootstrap3.demo.client.application;

/*
 * #%L
 * GwtBootstrap3
 * %%
 * Copyright (C) 2013 - 2015 GwtBootstrap3
 * %%
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 * #L%
 */

import com.google.gwt.user.client.History;
import com.google.gwt.user.client.Window;
import com.google.gwt.user.client.ui.RootPanel;
import org.gwtbootstrap3.client.ui.Label;
import org.gwtbootstrap3.client.ui.NavbarCollapse;
import org.gwtbootstrap3.demo.client.application.components.AlertView;
import org.gwtbootstrap3.demo.client.application.components.BadgeView;
import org.gwtbootstrap3.demo.client.application.components.BreadcrumbView;
import org.gwtbootstrap3.demo.client.application.components.ButtonDropdownView;
import org.gwtbootstrap3.demo.client.application.components.ButtonGroupView;
import org.gwtbootstrap3.demo.client.application.components.DropdownView;
import org.gwtbootstrap3.demo.client.application.components.IconView;
import org.gwtbootstrap3.demo.client.application.components.InputGroupView;
import org.gwtbootstrap3.demo.client.application.components.JumbotronView;
import org.gwtbootstrap3.demo.client.application.components.LabelView;
import org.gwtbootstrap3.demo.client.application.components.ListGroupView;
import org.gwtbootstrap3.demo.client.application.components.MediaObjectView;
import org.gwtbootstrap3.demo.client.application.components.NavView;
import org.gwtbootstrap3.demo.client.application.components.NavbarView;
import org.gwtbootstrap3.demo.client.application.components.PageHeaderView;
import org.gwtbootstrap3.demo.client.application.components.PaginationView;
import org.gwtbootstrap3.demo.client.application.components.PanelView;
import org.gwtbootstrap3.demo.client.application.components.ProgressBarView;
import org.gwtbootstrap3.demo.client.application.components.SuggestBoxView;
import org.gwtbootstrap3.demo.client.application.components.ThumbnailView;
import org.gwtbootstrap3.demo.client.application.components.WellView;
import org.gwtbootstrap3.demo.client.application.css.ButtonsView;
import org.gwtbootstrap3.demo.client.application.css.CodeView;
import org.gwtbootstrap3.demo.client.application.css.FormsView;
import org.gwtbootstrap3.demo.client.application.css.GridSystemView;
import org.gwtbootstrap3.demo.client.application.css.ImagesView;
import org.gwtbootstrap3.demo.client.application.css.ResponsiveUtilitiesView;
import org.gwtbootstrap3.demo.client.application.css.TablesView;
import org.gwtbootstrap3.demo.client.application.css.TypographyView;
import org.gwtbootstrap3.demo.client.application.css.validation.FormsWithValidationView;
import org.gwtbootstrap3.demo.client.application.extras.AnimateView;
import org.gwtbootstrap3.demo.client.application.extras.BootboxJSView;
import org.gwtbootstrap3.demo.client.application.extras.BootstrapSelectView;
import org.gwtbootstrap3.demo.client.application.extras.CardView;
import org.gwtbootstrap3.demo.client.application.extras.DatePickerView;
import org.gwtbootstrap3.demo.client.application.extras.DateTimePickerView;
import org.gwtbootstrap3.demo.client.application.extras.FullCalendarView;
import org.gwtbootstrap3.demo.client.application.extras.GalleryView;
import org.gwtbootstrap3.demo.client.application.extras.NotifyView;
import org.gwtbootstrap3.demo.client.application.extras.OfflineView;
import org.gwtbootstrap3.demo.client.application.extras.SliderView;
import org.gwtbootstrap3.demo.client.application.extras.SummernoteView;
import org.gwtbootstrap3.demo.client.application.extras.TagsInputView;
import org.gwtbootstrap3.demo.client.application.extras.ToggleSwitchView;
import org.gwtbootstrap3.demo.client.application.extras.TypeaheadView;
import org.gwtbootstrap3.demo.client.application.general.HomeView;
import org.gwtbootstrap3.demo.client.application.general.SetupView;
import org.gwtbootstrap3.demo.client.application.javascript.CarouselView;
import org.gwtbootstrap3.demo.client.application.javascript.CollapseView;
import org.gwtbootstrap3.demo.client.application.javascript.ModalView;
import org.gwtbootstrap3.demo.client.application.javascript.PopoverView;
import org.gwtbootstrap3.demo.client.application.javascript.TabView;
import org.gwtbootstrap3.demo.client.application.javascript.TooltipView;
import org.gwtbootstrap3.demo.client.place.NameTokens;

public class ApplicationModule {
  private final ApplicationView applicationView;

  public ApplicationModule() {
    applicationView = new ApplicationView();
    History.addValueChangeHandler(event -> handleToken(event.getValue()));
    handleToken(History.getToken());
  }

  public void setupRootPanel() {
    RootPanel.get().add(applicationView);
  }

  private void handleToken(String token) {
    Window.scrollTo(0, 0);
    // and collapse any nav menus
    hideNavbarCollapse();
    switch (token) {
      case "":
      case NameTokens.HOME:
        applicationView.setView(new HomeView());
        break;
      case NameTokens.SETUP:
        applicationView.setView(new SetupView());
        break;
      case NameTokens.BUTTONS:
        applicationView.setView(new ButtonsView());
        break;
      case NameTokens.CODE:
        applicationView.setView(new CodeView());
        break;
      case NameTokens.FORMS:
        applicationView.setView(new FormsView());
        break;
      case NameTokens.FORMS_WITH_VALIDATION:
        applicationView.setView(new FormsWithValidationView());
        break;
      case NameTokens.GRID_SYSTEM:
        applicationView.setView(new GridSystemView());
        break;
      case NameTokens.IMAGES:
        applicationView.setView(new ImagesView());
        break;
      case NameTokens.RESPONSIVE_UTILITIES:
        applicationView.setView(new ResponsiveUtilitiesView());
        break;
      case NameTokens.TABLES:
        applicationView.setView(new TablesView());
        break;
      case NameTokens.TYPOGRAPHY:
        applicationView.setView(new TypographyView());
        break;
      case NameTokens.ALERTS:
        applicationView.setView(new AlertView());
        break;
      case NameTokens.BADGES:
        applicationView.setView(new BadgeView());
        break;
      case NameTokens.BREADCRUMBS:
        applicationView.setView(new BreadcrumbView());
        break;
      case NameTokens.BUTTON_DROPDOWNS:
        applicationView.setView(new ButtonDropdownView());
        break;
      case NameTokens.BUTTON_GROUPS:
        applicationView.setView(new ButtonGroupView());
        break;
      case NameTokens.DROPDOWNS:
        applicationView.setView(new DropdownView());
        break;
      case NameTokens.ICONS:
        applicationView.setView(new IconView());
        break;
      case NameTokens.INPUT_GROUPS:
        applicationView.setView(new InputGroupView());
        break;
      case NameTokens.JUMBOTRON:
        applicationView.setView(new JumbotronView());
        break;
      case NameTokens.LABELS:
        applicationView.setView(new LabelView());
        break;
      case NameTokens.LIST_GROUP:
        applicationView.setView(new ListGroupView());
        break;
      case NameTokens.MEDIA_OBJECTS:
        applicationView.setView(new MediaObjectView());
        break;
      case NameTokens.NAVBAR:
        applicationView.setView(new NavbarView());
        break;
      case NameTokens.NAVS:
        applicationView.setView(new NavView());
        break;
      case NameTokens.PAGE_HEADER:
        applicationView.setView(new PageHeaderView());
        break;
      case NameTokens.PAGINATION:
        applicationView.setView(new PaginationView());
        break;
      case NameTokens.PANELS:
        applicationView.setView(new PanelView());
        break;
      case NameTokens.PROGRESS_BARS:
        applicationView.setView(new ProgressBarView());
        break;
      case NameTokens.SUGGEST_BOX:
        applicationView.setView(new SuggestBoxView());
        break;
      case NameTokens.THUMBNAILS:
        applicationView.setView(new ThumbnailView());
        break;
      case NameTokens.WELLS:
        applicationView.setView(new WellView());
        break;
      case NameTokens.CAROUSEL:
        applicationView.setView(new CarouselView());
        break;
      case NameTokens.COLLAPSE:
        applicationView.setView(new CollapseView());
        break;
      case NameTokens.MODALS:
        applicationView.setView(new ModalView());
        break;
      case NameTokens.POPOVER:
        applicationView.setView(new PopoverView());
        break;
      case NameTokens.TABS:
        applicationView.setView(new TabView());
        break;
      case NameTokens.TOOLTIPS:
        applicationView.setView(new TooltipView());
        break;
      case NameTokens.ANIMATE:
        applicationView.setView(new AnimateView());
        break;
      case NameTokens.BOOTBOX:
        applicationView.setView(new BootboxJSView());
        break;
      case NameTokens.CARD:
        applicationView.setView(new CardView());
        break;
      case NameTokens.DATE_PICKER:
        applicationView.setView(new DatePickerView());
        break;
      case NameTokens.DATETIME_PICKER:
        applicationView.setView(new DateTimePickerView());
        break;
      case NameTokens.FULL_CALENDAR:
        applicationView.setView(new FullCalendarView());
        break;
      case NameTokens.GALLERY:
        applicationView.setView(new GalleryView());
        break;
      case NameTokens.TAGSINPUT:
        applicationView.setView(new TagsInputView());
        break;
      case NameTokens.NOTIFY:
        applicationView.setView(new NotifyView());
        break;
      case NameTokens.SELECT:
        applicationView.setView(new BootstrapSelectView());
        break;
      case NameTokens.SLIDER:
        applicationView.setView(new SliderView());
        break;
      case NameTokens.SUMMERNOTE:
        applicationView.setView(new SummernoteView());
        break;
      case NameTokens.TOGGLESWITCH:
        applicationView.setView(new ToggleSwitchView());
        break;
      case NameTokens.TYPEAHEAD:
        applicationView.setView(new TypeaheadView());
        break;
      case NameTokens.OFFLINE:
        applicationView.setView(new OfflineView());
        break;
      default:
        applicationView.setView(new Label("404"));
        break;
    }
  }

  private void hideNavbarCollapse() {
    NavbarCollapse navbarCollapse = applicationView.getNavbarCollapse();
    String ariaExpanded = navbarCollapse.getElement().getAttribute("aria-expanded");
    if (Boolean.parseBoolean(ariaExpanded)) {
      navbarCollapse.toggle();
    }
  }
}
