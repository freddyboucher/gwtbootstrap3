# GwtBootstrap3 [![Build Status](https://travis-ci.org/gwtbootstrap3/gwtbootstrap3.svg?branch=master)](https://travis-ci.org/gwtbootstrap3/gwtbootstrap3) [![Maven Central](https://maven-badges.herokuapp.com/maven-central/io.github.freddyboucher/gwtbootstrap3/badge.svg?style=flat-square)](https://maven-badges.herokuapp.com/maven-central/io.github.freddyboucher/gwtbootstrap3/)

## NOTE: This project is inactive.


GWTBootstrap3 is a wrapper for [Twitter Bootstrap](http://getbootstrap.com/), which helps you develop responsive, mobile first HTML, CSS, and JS projects on the web using Java and Google Web Toolkit (GWT). 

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
* 1.0.13 - Released on 03 December 2026.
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
* 1.0.1 - Released on 14 November 2019.
  * Based on Bootstrap v3.4.1
* 1.0.0 - Released on 26 August 2019. 
  * Based on Bootstrap v3.4.0
* [Demo](http://gwtbootstrap3.github.io/gwtbootstrap3-demo/) - The GWTBootstrap3 1.0.0 Demo.
* [API Docs](http://gwtbootstrap3.github.io/gwtbootstrap3-demo/apidocs) - The GWTBootstrap3 1.0.0 API Javadoc.
* [Supported Features](https://github.com/freddyboucher/gwtbootstrap3/wiki/Supported-Features) - Current releases supported features.

### Resources
* [Project Wiki](https://github.com/freddyboucher/gwtbootstrap3/wiki) - Help with getting started and other useful project help.
[![Join the chat at https://gitter.im/gwtbootstrap3/gwtbootstrap3](https://badges.gitter.im/Join%20Chat.svg)](https://gitter.im/gwtbootstrap3/gwtbootstrap3?utm_source=badge&utm_medium=badge&utm_campaign=pr-badge&utm_content=badge)
