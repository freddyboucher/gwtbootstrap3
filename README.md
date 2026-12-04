GWTBootstrap3 is a wrapper for [Bootstrap](http://getbootstrap.com/), which helps you develop responsive, mobile first HTML, CSS, and JS projects on the web using Java and Google Web Toolkit (GWT). 

This is a fork of [gwtbootstrap3/gwtbootstrap3](https://github.com/gwtbootstrap3/gwtbootstrap3), maintained here since the original project became inactive.

### Add GWTBootstrap3 to your project
You can easily add GWTBootstrap3 to your project by including the library as a Maven dependency.
```xml
<dependency>
    <groupId>io.github.freddyboucher</groupId>
    <artifactId>gwtbootstrap3</artifactId>
    <version>VERSION</version>
    <scope>provided</scope>
</dependency>
```

(Starting with release 1.0.13; this fork's source still identifies as `org.gwtbootstrap3` internally, but Maven Central artifacts are published under `io.github.freddyboucher`. See `RELEASING.md`.)
### Final Release
* 5.3.9.0 - Released on 04 December 2026. [![Maven Central: gwtbootstrap3](https://img.shields.io/badge/gwtbootstrap3-5.3.9.0-blue)](https://central.sonatype.com/artifact/io.github.freddyboucher/gwtbootstrap3/5.3.9.0) [![Maven Central: gwtbootstrap3-extras](https://img.shields.io/badge/gwtbootstrap3--extras-5.3.9.0-blue)](https://central.sonatype.com/artifact/io.github.freddyboucher/gwtbootstrap3-extras/5.3.9.0)
  * Upgraded vendored Bootstrap from 5.3.8 to 5.3.9, and jQuery from 3.7.1 to 3.8.0
  * Added `ModalSize.EXTRA_EXTRA_LARGE` for Bootstrap 5.3.9's new `.modal-xxl` size
  * Added missing `text-*-emphasis` and `table-*` CSS variants (`TextColor`/`TableType`)
  * Added the Offcanvas widget, with a full demo page
  * Documented `bootstrap.java` and `JQuery.java` against the official JS/jQuery API references
  * Removed unused/legacy classes left over from the Bootstrap 5 rewrite
  * Fixed `Collapse#show()` flipping to hidden when called on an already-shown collapse before its JS instance existed (mirrors the existing `hide()` guard)
  * Cleaned up demo build warnings (UiBinder SafeUri escaping, SLF4J no-binding notice)
  * Replaced `Select`'s hand-maintained `DiacriticUtils.js` lookup table with `String.normalize`, backed by a small residual table for ligatures/digraphs it doesn't cover
  * [Demo](https://5-3-9-0-dot-gwtbootstrap3-516608.uc.r.appspot.com)
* 5.3.8.0 - Released on 04 December 2026. [![Maven Central: gwtbootstrap3](https://img.shields.io/badge/gwtbootstrap3-5.3.8.0-blue)](https://central.sonatype.com/artifact/io.github.freddyboucher/gwtbootstrap3/5.3.8.0) [![Maven Central: gwtbootstrap3-extras](https://img.shields.io/badge/gwtbootstrap3--extras-5.3.8.0-blue)](https://central.sonatype.com/artifact/io.github.freddyboucher/gwtbootstrap3-extras/5.3.8.0)
  * Migrated to Bootstrap 5.3.8 (from Bootstrap 3.4.1), with a near-complete rewrite of the widget layer to match Bootstrap 5's component model
  * Replaced Font Awesome and Glyphicons with Bootstrap Icons
  * Removed Bootstrap 3-only components with no Bootstrap 5 equivalent: Jumbotron, Label, MediaObject, PageHeader, Panel, Thumbnail, Well
  * Replaced Affix with Toast; added Accordion (built on Collapse) and Card (replacing Panel)
  * Removed the gwtbootstrap3-extras Notify and TagsInput libraries (no Bootstrap 5 equivalent)
  * Rewrote forms around Bootstrap 5's form layout (FormCheck, FormFloating, FormText, ColFormLabel), replacing FormGroup/HelpBlock
  * Upgraded bootstrap-select (Select/BootstrapSelectView), replacing its old event/constant API
  * [Demo](https://5-3-8-0-dot-gwtbootstrap3-516608.uc.r.appspot.com)
* 1.0.13 - Released on 03 December 2026. [![Maven Central: gwtbootstrap3](https://img.shields.io/badge/gwtbootstrap3-1.0.13-blue)](https://central.sonatype.com/artifact/io.github.freddyboucher/gwtbootstrap3/1.0.13) [![Maven Central: gwtbootstrap3-extras](https://img.shields.io/badge/gwtbootstrap3--extras-1.0.13-blue)](https://central.sonatype.com/artifact/io.github.freddyboucher/gwtbootstrap3-extras/1.0.13)
  * GWT updated to 2.13.1
  * gwt-maven-plugin updated to 1.3.0
  * [Demo](https://1-0-13-dot-gwtbootstrap3-516608.uc.r.appspot.com)
* 1.0.12 - Released on 22 May 2026.
  * Fixed js libraries loading ordering issue when `GwtBootstrap3EntryPoint#onModuleLoad` is called multiple times
  * [Demo](https://1-0-12-dot-gwtbootstrap3-516608.uc.r.appspot.com)
* 1.0.11 - Released on 11 March 2026.
  * GWT updated to 2.13.0
  * Select exposes CoreOptions
  * DatePicker/DateTimePicker call `remove` on destroy
  * Popover/Tooltip `setTitle` demo added
  * [Demo](https://1-0-11-dot-gwtbootstrap3-516608.uc.r.appspot.com)
* 1.0.10 - Released on 20 November 2025.
  * Removed remaining IE8 support
  * Fixed CheckBox/Radio value-change handlers
  * Avoided unnecessary Row/Column wrapping
  * Fixed Font Awesome Cheat Sheet
  * Select now works inside ButtonGroup
  * [Demo](https://1-0-10-dot-gwtbootstrap3-516608.uc.r.appspot.com)
* 1.0.9 - Released on 03 November 2025.
  * Dropped deprecated IE8 support
  * ReadyEvent made more robust, with docs and demo
  * Replaced GWT DOM Element with elemental2.dom.Element in JQuery
  * ReadyEvent replaced by Runnable
  * Updated JQuery with JUnit test coverage
  * [Demo](https://1-0-9-dot-gwtbootstrap3-516608.uc.r.appspot.com)
* 1.0.8 - Released on 31 October 2025.
  * Migrated JSNI to JsInterop and updated JS libraries
  * Introduced ReadyEvent (load script first)
  * UncaughtException handling via Notify
  * Select#setTitle now throws UnsupportedOperationException
  * Demo migrated to pure GWT and Java 17
  * [Demo](https://1-0-8-dot-gwtbootstrap3-516608.uc.r.appspot.com)
* 1.0.7 - Released on 23 September 2025.
  * Updated jQuery to 3.7.1 (from 1.12.4)
  * Simplified Select so selectElement is the single source of truth
  * [Demo](https://1-0-7-dot-gwtbootstrap3-516608.uc.r.appspot.com)
* 1.0.6 - Released on 18 September 2025.
  * Fixed Modal#hideOtherModals
  * [Demo](https://1-0-6-dot-gwtbootstrap3-516608.uc.r.appspot.com)
* 1.0.5 - Released on 16 September 2025.
  * Updated bootstrap-select to 1.13.18
  * Fixed Select inconsistent behavior, with added test coverage
  * Added GWT#setUncaughtExceptionHandler support
  * [Demo](https://1-0-5-dot-gwtbootstrap3-516608.uc.r.appspot.com)
* 1.0.4 - Released on 02 September 2025.
  * Exposed Modal#header, content and dialog
  * Added Option constructors
  * [Demo](https://1-0-4-dot-gwtbootstrap3-516608.uc.r.appspot.com)
* 1.0.3 - Released on 08 August 2025.
  * Fixed Select sizing with ButtonSize
  * Avoided firing onValueChange twice
  * ListBox/DateTimePickerBase implement HasSize<InputSize>
  * Exposed Anchor on AbstractAnchorListItem
  * [Demo](https://1-0-3-dot-gwtbootstrap3-516608.uc.r.appspot.com)
* 1.0.1 - Released on 14 November 2019. [![Maven Central: gwtbootstrap3](https://img.shields.io/badge/gwtbootstrap3-1.0.1-blue)](https://central.sonatype.com/artifact/org.gwtbootstrap3/gwtbootstrap3/1.0.1) [![Maven Central: gwtbootstrap3-extras](https://img.shields.io/badge/gwtbootstrap3--extras-1.0.1-blue)](https://central.sonatype.com/artifact/org.gwtbootstrap3/gwtbootstrap3-extras/1.0.1)
  * Based on Bootstrap v3.4.1
* 1.0.0 - Released on 26 August 2019. [![Maven Central: gwtbootstrap3](https://img.shields.io/badge/gwtbootstrap3-1.0.0-blue)](https://central.sonatype.com/artifact/org.gwtbootstrap3/gwtbootstrap3/1.0.0) [![Maven Central: gwtbootstrap3-extras](https://img.shields.io/badge/gwtbootstrap3--extras-1.0.0-blue)](https://central.sonatype.com/artifact/org.gwtbootstrap3/gwtbootstrap3-extras/1.0.0)
  * Based on Bootstrap v3.4.0