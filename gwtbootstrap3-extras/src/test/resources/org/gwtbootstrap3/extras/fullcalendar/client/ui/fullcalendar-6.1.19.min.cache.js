function _wrapNativeSuper(t) {
  var r = "function" == typeof Map ? new Map() : void 0;
  return _wrapNativeSuper = function _wrapNativeSuper(t) {
    if (null === t || !_isNativeFunction(t)) return t;
    if ("function" != typeof t) throw new TypeError("Super expression must either be null or a function");
    if (void 0 !== r) {
      if (r.has(t)) return r.get(t);
      r.set(t, Wrapper);
    }

    function Wrapper() {
      return _construct(t, arguments, _getPrototypeOf(this).constructor);
    }

    return Wrapper.prototype = Object.create(t.prototype, {
      constructor: {
        value: Wrapper,
        enumerable: !1,
        writable: !0,
        configurable: !0
      }
    }), _setPrototypeOf(Wrapper, t);
  }, _wrapNativeSuper(t);
}

function _construct(t, e, r) {
  if (_isNativeReflectConstruct()) return Reflect.construct.apply(null, arguments);
  var o = [null];
  o.push.apply(o, e);
  var p = new (t.bind.apply(t, o))();
  return r && _setPrototypeOf(p, r.prototype), p;
}

function _isNativeReflectConstruct() {
  try {
    var t = !Boolean.prototype.valueOf.call(Reflect.construct(Boolean, [], function () {
    }));
  } catch (t) {
  }
  return (_isNativeReflectConstruct = function _isNativeReflectConstruct() {
    return !!t;
  })();
}

function _isNativeFunction(t) {
  try {
    return -1 !== Function.toString.call(t).indexOf("[native code]");
  } catch (n) {
    return "function" == typeof t;
  }
}

function _getPrototypeOf(t) {
  return _getPrototypeOf = Object.setPrototypeOf ? Object.getPrototypeOf.bind() : function (t) {
    return t.__proto__ || Object.getPrototypeOf(t);
  }, _getPrototypeOf(t);
}

function _defineProperties(e, r) {
  for (var t = 0; t < r.length; t++) {
    var o = r[t];
    o.enumerable = o.enumerable || !1, o.configurable = !0, "value" in o && (o.writable = !0), Object.defineProperty(e, _toPropertyKey(o.key), o);
  }
}

function _createClass(e, r, t) {
  return r && _defineProperties(e.prototype, r), t && _defineProperties(e, t), Object.defineProperty(e, "prototype", {writable: !1}), e;
}

function _toPropertyKey(t) {
  var i = _toPrimitive(t, "string");
  return "symbol" == typeof i ? i : i + "";
}

function _toPrimitive(t, r) {
  if ("object" != typeof t || !t) return t;
  var e = t[Symbol.toPrimitive];
  if (void 0 !== e) {
    var i = e.call(t, r || "default");
    if ("object" != typeof i) return i;
    throw new TypeError("@@toPrimitive must return a primitive value.");
  }
  return ("string" === r ? String : Number)(t);
}

function _assertThisInitialized(e) {
  if (void 0 === e) throw new ReferenceError("this hasn't been initialised - super() hasn't been called");
  return e;
}

function _inheritsLoose(t, o) {
  t.prototype = Object.create(o.prototype), t.prototype.constructor = t, _setPrototypeOf(t, o);
}

function _setPrototypeOf(t, e) {
  return _setPrototypeOf = Object.setPrototypeOf ? Object.setPrototypeOf.bind() : function (t, e) {
    return t.__proto__ = e, t;
  }, _setPrototypeOf(t, e);
}

function _createForOfIteratorHelperLoose(r, e) {
  var t = "undefined" != typeof Symbol && r[Symbol.iterator] || r["@@iterator"];
  if (t) return (t = t.call(r)).next.bind(t);
  if (Array.isArray(r) || (t = _unsupportedIterableToArray(r)) || e && r && "number" == typeof r.length) {
    t && (r = t);
    var o = 0;
    return function () {
      return o >= r.length ? {done: !0} : {done: !1, value: r[o++]};
    };
  }
  throw new TypeError("Invalid attempt to iterate non-iterable instance.\nIn order to be iterable, non-array objects must have a [Symbol.iterator]() method.");
}

function _unsupportedIterableToArray(r, a) {
  if (r) {
    if ("string" == typeof r) return _arrayLikeToArray(r, a);
    var t = {}.toString.call(r).slice(8, -1);
    return "Object" === t && r.constructor && (t = r.constructor.name), "Map" === t || "Set" === t ? Array.from(r) : "Arguments" === t || /^(?:Ui|I)nt(?:8|16|32)(?:Clamped)?Array$/.test(t) ? _arrayLikeToArray(r, a) : void 0;
  }
}

function _arrayLikeToArray(r, a) {
  (null == a || a > r.length) && (a = r.length);
  for (var e = 0, n = Array(a); e < a; e++) n[e] = r[e];
  return n;
}

/*!
FullCalendar Standard Bundle v6.1.19
Docs & License: https://fullcalendar.io/docs/initialize-globals
(c) 2024 Adam Shaw
*/
var FullCalendar = function (e) {
  "use strict";

  var t,
      n,
      r,
      i,
      s,
      o,
      a,
      l,
      c,
      d = {},
      u = [],
      h = /acit|ex(?:s|g|n|p|$)|rph|grid|ows|mnc|ntw|ine[ch]|zoo|^ord|itera/i;

  function f(e, t) {
    for (var n in t) e[n] = t[n];
    return e;
  }

  function g(e) {
    var t = e.parentNode;
    t && t.removeChild(e);
  }

  function p(e, n, r) {
    var i,
        s,
        o,
        a = {};
    for (o in n) "key" == o ? i = n[o] : "ref" == o ? s = n[o] : a[o] = n[o];
    if (arguments.length > 2 && (a.children = arguments.length > 3 ? t.call(arguments, 2) : r), "function" == typeof e && null != e.defaultProps) for (o in e.defaultProps) void 0 === a[o] && (a[o] = e.defaultProps[o]);
    return m(e, a, i, s, null);
  }

  function m(e, t, i, s, o) {
    var a = {
      type: e,
      props: t,
      key: i,
      ref: s,
      __k: null,
      __: null,
      __b: 0,
      __e: null,
      __d: void 0,
      __c: null,
      __h: null,
      constructor: void 0,
      __v: null == o ? ++r : o
    };
    return null == o && null != n.vnode && n.vnode(a), a;
  }

  function v() {
    return {
      current: null
    };
  }

  function y(e) {
    return e.children;
  }

  function b(e, t, n) {
    "-" === t[0] ? e.setProperty(t, null == n ? "" : n) : e[t] = null == n ? "" : "number" != typeof n || h.test(t) ? n : n + "px";
  }

  function E(e, t, n, r, i) {
    var s;
    e: if ("style" === t) {
      if ("string" == typeof n) e.style.cssText = n; else {
        if ("string" == typeof r && (e.style.cssText = r = ""), r) for (t in r) n && t in n || b(e.style, t, "");
        if (n) for (t in n) r && n[t] === r[t] || b(e.style, t, n[t]);
      }
    } else if ("o" === t[0] && "n" === t[1]) s = t !== (t = t.replace(/Capture$/, "")), t = t.toLowerCase() in e ? t.toLowerCase().slice(2) : t.slice(2), e.l || (e.l = {}), e.l[t + s] = n, n ? r || e.addEventListener(t, s ? A : S, s) : e.removeEventListener(t, s ? A : S, s); else if ("dangerouslySetInnerHTML" !== t) {
      if (i) t = t.replace(/xlink(H|:h)/, "h").replace(/sName$/, "s"); else if ("width" !== t && "height" !== t && "href" !== t && "list" !== t && "form" !== t && "tabIndex" !== t && "download" !== t && t in e) try {
        e[t] = null == n ? "" : n;
        break e;
      } catch (e) {
      }
      "function" == typeof n || (null == n || !1 === n && -1 == t.indexOf("-") ? e.removeAttribute(t) : e.setAttribute(t, n));
    }
  }

  function S(e) {
    s = !0;
    try {
      return this.l[e.type + !1](n.event ? n.event(e) : e);
    } finally {
      s = !1;
    }
  }

  function A(e) {
    s = !0;
    try {
      return this.l[e.type + !0](n.event ? n.event(e) : e);
    } finally {
      s = !1;
    }
  }

  function D(e, t) {
    this.props = e, this.context = t;
  }

  function w(e, t) {
    if (null == t) return e.__ ? w(e.__, e.__.__k.indexOf(e) + 1) : null;
    for (var n; t < e.__k.length; t++) if (null != (n = e.__k[t]) && null != n.__e) return n.__e;
    return "function" == typeof e.type ? w(e) : null;
  }

  function C(e) {
    var t, n;
    if (null != (e = e.__) && null != e.__c) {
      for (e.__e = e.__c.base = null, t = 0; t < e.__k.length; t++) if (null != (n = e.__k[t]) && null != n.__e) {
        e.__e = e.__c.base = n.__e;
        break;
      }
      return C(e);
    }
  }

  function R(e) {
    s ? setTimeout(e) : l(e);
  }

  function x(e) {
    (!e.__d && (e.__d = !0) && o.push(e) && !_.__r++ || a !== n.debounceRendering) && ((a = n.debounceRendering) || R)(_);
  }

  function _() {
    var e, t, n, r, i, s, a, l;
    for (o.sort(function (e, t) {
      return e.__v.__b - t.__v.__b;
    }); e = o.shift();) e.__d && (t = o.length, r = void 0, i = void 0, a = (s = (n = e).__v).__e, (l = n.__P) && (r = [], (i = f({}, s)).__v = s.__v + 1, N(l, s, i, n.__n, void 0 !== l.ownerSVGElement, null != s.__h ? [a] : null, r, null == a ? w(s) : a, s.__h), P(r, s), s.__e != a && C(s)), o.length > t && o.sort(function (e, t) {
      return e.__v.__b - t.__v.__b;
    }));
    _.__r = 0;
  }

  function T(e, t, n, r, i, s, o, a, l, c) {
    var h,
        f,
        g,
        p,
        v,
        b,
        E,
        S = r && r.__k || u,
        A = S.length;
    for (n.__k = [], h = 0; h < t.length; h++) if (null != (p = n.__k[h] = null == (p = t[h]) || "boolean" == typeof p ? null : "string" == typeof p || "number" == typeof p || "bigint" == typeof p ? m(null, p, null, null, p) : Array.isArray(p) ? m(y, {
      children: p
    }, null, null, null) : p.__b > 0 ? m(p.type, p.props, p.key, p.ref ? p.ref : null, p.__v) : p)) {
      if (p.__ = n, p.__b = n.__b + 1, null === (g = S[h]) || g && p.key == g.key && p.type === g.type) S[h] = void 0; else for (f = 0; f < A; f++) {
        if ((g = S[f]) && p.key == g.key && p.type === g.type) {
          S[f] = void 0;
          break;
        }
        g = null;
      }
      N(e, p, g = g || d, i, s, o, a, l, c), v = p.__e, (f = p.ref) && g.ref != f && (E || (E = []), g.ref && E.push(g.ref, null, p), E.push(f, p.__c || v, p)), null != v ? (null == b && (b = v), "function" == typeof p.type && p.__k === g.__k ? p.__d = l = k(p, l, e) : l = I(e, p, g, S, v, l), "function" == typeof n.type && (n.__d = l)) : l && g.__e == l && l.parentNode != e && (l = w(g));
    }
    for (n.__e = b, h = A; h--;) null != S[h] && ("function" == typeof n.type && null != S[h].__e && S[h].__e == n.__d && (n.__d = O(r).nextSibling), j(S[h], S[h]));
    if (E) for (h = 0; h < E.length; h++) B(E[h], E[++h], E[++h]);
  }

  function k(e, t, n) {
    for (var r, i = e.__k, s = 0; i && s < i.length; s++) (r = i[s]) && (r.__ = e, t = "function" == typeof r.type ? k(r, t, n) : I(n, r, r, i, r.__e, t));
    return t;
  }

  function M(e, t) {
    return t = t || [], null == e || "boolean" == typeof e || (Array.isArray(e) ? e.some(function (e) {
      M(e, t);
    }) : t.push(e)), t;
  }

  function I(e, t, n, r, i, s) {
    var o, a, l;
    if (void 0 !== t.__d) o = t.__d, t.__d = void 0; else if (null == n || i != s || null == i.parentNode) e: if (null == s || s.parentNode !== e) e.appendChild(i), o = null; else {
      for (a = s, l = 0; (a = a.nextSibling) && l < r.length; l += 1) if (a == i) break e;
      e.insertBefore(i, s), o = s;
    }
    return void 0 !== o ? o : i.nextSibling;
  }

  function O(e) {
    var t, n, r;
    if (null == e.type || "string" == typeof e.type) return e.__e;
    if (e.__k) for (t = e.__k.length - 1; t >= 0; t--) if ((n = e.__k[t]) && (r = O(n))) return r;
    return null;
  }

  function N(e, t, r, i, s, o, a, l, c) {
    var d,
        u,
        h,
        g,
        p,
        m,
        v,
        b,
        E,
        S,
        A,
        w,
        C,
        R,
        x,
        _ = t.type;
    if (void 0 !== t.constructor) return null;
    null != r.__h && (c = r.__h, l = t.__e = r.__e, t.__h = null, o = [l]), (d = n.__b) && d(t);
    try {
      e: if ("function" == typeof _) {
        if (b = t.props, E = (d = _.contextType) && i[d.__c], S = d ? E ? E.props.value : d.__ : i, r.__c ? v = (u = t.__c = r.__c).__ = u.__E : ("prototype" in _ && _.prototype.render ? t.__c = u = new _(b, S) : (t.__c = u = new D(b, S), u.constructor = _, u.render = z), E && E.sub(u), u.props = b, u.state || (u.state = {}), u.context = S, u.__n = i, h = u.__d = !0, u.__h = [], u._sb = []), null == u.__s && (u.__s = u.state), null != _.getDerivedStateFromProps && (u.__s == u.state && (u.__s = f({}, u.__s)), f(u.__s, _.getDerivedStateFromProps(b, u.__s))), g = u.props, p = u.state, u.__v = t, h) null == _.getDerivedStateFromProps && null != u.componentWillMount && u.componentWillMount(), null != u.componentDidMount && u.__h.push(u.componentDidMount); else {
          if (null == _.getDerivedStateFromProps && b !== g && null != u.componentWillReceiveProps && u.componentWillReceiveProps(b, S), !u.__e && null != u.shouldComponentUpdate && !1 === u.shouldComponentUpdate(b, u.__s, S) || t.__v === r.__v) {
            for (t.__v !== r.__v && (u.props = b, u.state = u.__s, u.__d = !1), t.__e = r.__e, t.__k = r.__k, t.__k.forEach(function (e) {
              e && (e.__ = t);
            }), A = 0; A < u._sb.length; A++) u.__h.push(u._sb[A]);
            u._sb = [], u.__h.length && a.push(u);
            break e;
          }
          null != u.componentWillUpdate && u.componentWillUpdate(b, u.__s, S), null != u.componentDidUpdate && u.__h.push(function () {
            u.componentDidUpdate(g, p, m);
          });
        }
        if (u.context = S, u.props = b, u.__P = e, w = n.__r, C = 0, "prototype" in _ && _.prototype.render) {
          for (u.state = u.__s, u.__d = !1, w && w(t), d = u.render(u.props, u.state, u.context), R = 0; R < u._sb.length; R++) u.__h.push(u._sb[R]);
          u._sb = [];
        } else do {
          u.__d = !1, w && w(t), d = u.render(u.props, u.state, u.context), u.state = u.__s;
        } while (u.__d && ++C < 25);
        u.state = u.__s, null != u.getChildContext && (i = f(f({}, i), u.getChildContext())), h || null == u.getSnapshotBeforeUpdate || (m = u.getSnapshotBeforeUpdate(g, p)), x = null != d && d.type === y && null == d.key ? d.props.children : d, T(e, Array.isArray(x) ? x : [x], t, r, i, s, o, a, l, c), u.base = t.__e, t.__h = null, u.__h.length && a.push(u), v && (u.__E = u.__ = null), u.__e = !1;
      } else null == o && t.__v === r.__v ? (t.__k = r.__k, t.__e = r.__e) : t.__e = H(r.__e, t, r, i, s, o, a, c);
      (d = n.diffed) && d(t);
    } catch (e) {
      t.__v = null, (c || null != o) && (t.__e = l, t.__h = !!c, o[o.indexOf(l)] = null), n.__e(e, t, r);
    }
  }

  function P(e, t) {
    n.__c && n.__c(t, e), e.some(function (t) {
      try {
        e = t.__h, t.__h = [], e.some(function (e) {
          e.call(t);
        });
      } catch (e) {
        n.__e(e, t.__v);
      }
    });
  }

  function H(e, n, r, i, s, o, a, l) {
    var c,
        u,
        h,
        f = r.props,
        p = n.props,
        m = n.type,
        v = 0;
    if ("svg" === m && (s = !0), null != o) for (; v < o.length; v++) if ((c = o[v]) && "setAttribute" in c == !!m && (m ? c.localName === m : 3 === c.nodeType)) {
      e = c, o[v] = null;
      break;
    }
    if (null == e) {
      if (null === m) return document.createTextNode(p);
      e = s ? document.createElementNS("http://www.w3.org/2000/svg", m) : document.createElement(m, p.is && p), o = null, l = !1;
    }
    if (null === m) f === p || l && e.data === p || (e.data = p); else {
      if (o = o && t.call(e.childNodes), u = (f = r.props || d).dangerouslySetInnerHTML, h = p.dangerouslySetInnerHTML, !l) {
        if (null != o) for (f = {}, v = 0; v < e.attributes.length; v++) f[e.attributes[v].name] = e.attributes[v].value;
        (h || u) && (h && (u && h.__html == u.__html || h.__html === e.innerHTML) || (e.innerHTML = h && h.__html || ""));
      }
      if (function (e, t, n, r, i) {
        var s;
        for (s in n) "children" === s || "key" === s || s in t || E(e, s, null, n[s], r);
        for (s in t) i && "function" != typeof t[s] || "children" === s || "key" === s || "value" === s || "checked" === s || n[s] === t[s] || E(e, s, t[s], n[s], r);
      }(e, p, f, s, l), h) n.__k = []; else if (v = n.props.children, T(e, Array.isArray(v) ? v : [v], n, r, i, s && "foreignObject" !== m, o, a, o ? o[0] : r.__k && w(r, 0), l), null != o) for (v = o.length; v--;) null != o[v] && g(o[v]);
      l || ("value" in p && void 0 !== (v = p.value) && (v !== e.value || "progress" === m && !v || "option" === m && v !== f.value) && E(e, "value", v, f.value, !1), "checked" in p && void 0 !== (v = p.checked) && v !== e.checked && E(e, "checked", v, f.checked, !1));
    }
    return e;
  }

  function B(e, t, r) {
    try {
      "function" == typeof e ? e(t) : e.current = t;
    } catch (e) {
      n.__e(e, r);
    }
  }

  function j(e, t, r) {
    var i, s;
    if (n.unmount && n.unmount(e), (i = e.ref) && (i.current && i.current !== e.__e || B(i, null, t)), null != (i = e.__c)) {
      if (i.componentWillUnmount) try {
        i.componentWillUnmount();
      } catch (e) {
        n.__e(e, t);
      }
      i.base = i.__P = null, e.__c = void 0;
    }
    if (i = e.__k) for (s = 0; s < i.length; s++) i[s] && j(i[s], t, r || "function" != typeof e.type);
    r || null == e.__e || g(e.__e), e.__ = e.__e = e.__d = void 0;
  }

  function z(e, t, n) {
    return this.constructor(e, n);
  }

  function U(e, r, i) {
    var s, o, a;
    n.__ && n.__(e, r), o = (s = "function" == typeof i) ? null : i && i.__k || r.__k, a = [], N(r, e = (!s && i || r).__k = p(y, null, [e]), o || d, d, void 0 !== r.ownerSVGElement, !s && i ? [i] : o ? null : r.firstChild ? t.call(r.childNodes) : null, a, !s && i ? i : o ? o.__e : r.firstChild, s), P(a, e);
  }

  t = u.slice, n = {
    __e: function __e(e, t, n, r) {
      for (var i, s, o; t = t.__;) if ((i = t.__c) && !i.__) try {
        if ((s = i.constructor) && null != s.getDerivedStateFromError && (i.setState(s.getDerivedStateFromError(e)), o = i.__d), null != i.componentDidCatch && (i.componentDidCatch(e, r || {}), o = i.__d), o) return i.__E = i;
      } catch (t) {
        e = t;
      }
      throw e;
    }
  }, r = 0, i = function i(e) {
    return null != e && void 0 === e.constructor;
  }, s = !1, D.prototype.setState = function (e, t) {
    var n;
    n = null != this.__s && this.__s !== this.state ? this.__s : this.__s = f({}, this.state), "function" == typeof e && (e = e(f({}, n), this.props)), e && f(n, e), null != e && this.__v && (t && this._sb.push(t), x(this));
  }, D.prototype.forceUpdate = function (e) {
    this.__v && (this.__e = !0, e && this.__h.push(e), x(this));
  }, D.prototype.render = y, o = [], l = "function" == typeof Promise ? Promise.prototype.then.bind(Promise.resolve()) : setTimeout, _.__r = 0, c = 0;
  var L,
      W,
      F,
      V = [],
      G = [],
      Q = n.__b,
      q = n.__r,
      Y = n.diffed,
      Z = n.__c,
      X = n.unmount;

  function $() {
    for (var e; e = V.shift();) if (e.__P && e.__H) try {
      e.__H.__h.forEach(ee), e.__H.__h.forEach(te), e.__H.__h = [];
    } catch (t) {
      e.__H.__h = [], n.__e(t, e.__v);
    }
  }

  n.__b = function (e) {
    L = null, Q && Q(e);
  }, n.__r = function (e) {
    q && q(e);
    var t = (L = e.__c).__H;
    t && (W === L ? (t.__h = [], L.__h = [], t.__.forEach(function (e) {
      e.__N && (e.__ = e.__N), e.__V = G, e.__N = e.i = void 0;
    })) : (t.__h.forEach(ee), t.__h.forEach(te), t.__h = [])), W = L;
  }, n.diffed = function (e) {
    Y && Y(e);
    var t = e.__c;
    t && t.__H && (t.__H.__h.length && (1 !== V.push(t) && F === n.requestAnimationFrame || ((F = n.requestAnimationFrame) || K)($)), t.__H.__.forEach(function (e) {
      e.i && (e.__H = e.i), e.__V !== G && (e.__ = e.__V), e.i = void 0, e.__V = G;
    })), W = L = null;
  }, n.__c = function (e, t) {
    t.some(function (e) {
      try {
        e.__h.forEach(ee), e.__h = e.__h.filter(function (e) {
          return !e.__ || te(e);
        });
      } catch (r) {
        t.some(function (e) {
          e.__h && (e.__h = []);
        }), t = [], n.__e(r, e.__v);
      }
    }), Z && Z(e, t);
  }, n.unmount = function (e) {
    X && X(e);
    var t,
        r = e.__c;
    r && r.__H && (r.__H.__.forEach(function (e) {
      try {
        ee(e);
      } catch (e) {
        t = e;
      }
    }), r.__H = void 0, t && n.__e(t, r.__v));
  };
  var J = "function" == typeof requestAnimationFrame;

  function K(e) {
    var t,
        n = function n() {
          clearTimeout(r), J && cancelAnimationFrame(t), setTimeout(e);
        },
        r = setTimeout(n, 100);
    J && (t = requestAnimationFrame(n));
  }

  function ee(e) {
    var t = L,
        n = e.__c;
    "function" == typeof n && (e.__c = void 0, n()), L = t;
  }

  function te(e) {
    var t = L;
    e.__c = e.__(), L = t;
  }

  function ne(e, t) {
    for (var n in e) if ("__source" !== n && !(n in t)) return !0;
    for (var r in t) if ("__source" !== r && e[r] !== t[r]) return !0;
    return !1;
  }

  function re(e) {
    this.props = e;
  }

  (re.prototype = new D()).isPureReactComponent = !0, re.prototype.shouldComponentUpdate = function (e, t) {
    return ne(this.props, e) || ne(this.state, t);
  };
  var ie = n.__b;
  n.__b = function (e) {
    e.type && e.type.__f && e.ref && (e.props.ref = e.ref, e.ref = null), ie && ie(e);
  };
  var se = n.__e;
  n.__e = function (e, t, n, r) {
    if (e.then) for (var i, s = t; s = s.__;) if ((i = s.__c) && i.__c) return null == t.__e && (t.__e = n.__e, t.__k = n.__k), i.__c(e, t);
    se(e, t, n, r);
  };
  var oe = n.unmount;

  function ae() {
    this.__u = 0, this.t = null, this.__b = null;
  }

  function le(e) {
    var t = e.__.__c;
    return t && t.__a && t.__a(e);
  }

  function ce() {
    this.u = null, this.o = null;
  }

  n.unmount = function (e) {
    var t = e.__c;
    t && t.__R && t.__R(), t && !0 === e.__h && (e.type = null), oe && oe(e);
  }, (ae.prototype = new D()).__c = function (e, t) {
    var n = t.__c,
        r = this;
    null == r.t && (r.t = []), r.t.push(n);
    var i = le(r.__v),
        s = !1,
        o = function o() {
          s || (s = !0, n.__R = null, i ? i(a) : a());
        };
    n.__R = o;
    var a = function a() {
          if (!--r.__u) {
            if (r.state.__a) {
              var e = r.state.__a;
              r.__v.__k[0] = function e(t, n, r) {
                return t && (t.__v = null, t.__k = t.__k && t.__k.map(function (t) {
                  return e(t, n, r);
                }), t.__c && t.__c.__P === n && (t.__e && r.insertBefore(t.__e, t.__d), t.__c.__e = !0, t.__c.__P = r)), t;
              }(e, e.__c.__P, e.__c.__O);
            }
            var t;
            for (r.setState({
              __a: r.__b = null
            }); t = r.t.pop();) t.forceUpdate();
          }
        },
        l = !0 === t.__h;
    r.__u++ || l || r.setState({
      __a: r.__b = r.__v.__k[0]
    }), e.then(o, o);
  }, ae.prototype.componentWillUnmount = function () {
    this.t = [];
  }, ae.prototype.render = function (e, t) {
    if (this.__b) {
      if (this.__v.__k) {
        var n = document.createElement("div"),
            r = this.__v.__k[0].__c;
        this.__v.__k[0] = function e(t, n, r) {
          return t && (t.__c && t.__c.__H && (t.__c.__H.__.forEach(function (e) {
            "function" == typeof e.__c && e.__c();
          }), t.__c.__H = null), null != (t = function (e, t) {
            for (var n in t) e[n] = t[n];
            return e;
          }({}, t)).__c && (t.__c.__P === r && (t.__c.__P = n), t.__c = null), t.__k = t.__k && t.__k.map(function (t) {
            return e(t, n, r);
          })), t;
        }(this.__b, n, r.__O = r.__P);
      }
      this.__b = null;
    }
    var i = t.__a && p(y, null, e.fallback);
    return i && (i.__h = null), [p(y, null, t.__a ? null : e.children), i];
  };
  var de = function de(e, t, n) {
    if (++n[1] === n[0] && e.o["delete"](t), e.props.revealOrder && ("t" !== e.props.revealOrder[0] || !e.o.size)) for (n = e.u; n;) {
      for (; n.length > 3;) n.pop()();
      if (n[1] < n[0]) break;
      e.u = n = n[2];
    }
  };

  function ue(e) {
    return this.getChildContext = function () {
      return e.context;
    }, e.children;
  }

  function he(e) {
    var t = this,
        n = e.i;
    t.componentWillUnmount = function () {
      U(null, t.l), t.l = null, t.i = null;
    }, t.i && t.i !== n && t.componentWillUnmount(), e.__v ? (t.l || (t.i = n, t.l = {
      nodeType: 1,
      parentNode: n,
      childNodes: [],
      appendChild: function appendChild(e) {
        this.childNodes.push(e), t.i.appendChild(e);
      },
      insertBefore: function insertBefore(e, n) {
        this.childNodes.push(e), t.i.appendChild(e);
      },
      removeChild: function removeChild(e) {
        this.childNodes.splice(this.childNodes.indexOf(e) >>> 1, 1), t.i.removeChild(e);
      }
    }), U(p(ue, {
      context: t.context
    }, e.__v), t.l)) : t.l && t.componentWillUnmount();
  }

  function fe(e, t) {
    var n = p(he, {
      __v: e,
      i: t
    });
    return n.containerInfo = t, n;
  }

  (ce.prototype = new D()).__a = function (e) {
    var t = this,
        n = le(t.__v),
        r = t.o.get(e);
    return r[0]++, function (i) {
      var s = function s() {
        t.props.revealOrder ? (r.push(i), de(t, e, r)) : i();
      };
      n ? n(s) : s();
    };
  }, ce.prototype.render = function (e) {
    this.u = null, this.o = new Map();
    var t = M(e.children);
    e.revealOrder && "b" === e.revealOrder[0] && t.reverse();
    for (var n = t.length; n--;) this.o.set(t[n], this.u = [1, 0, this.u]);
    return e.children;
  }, ce.prototype.componentDidUpdate = ce.prototype.componentDidMount = function () {
    var e = this;
    this.o.forEach(function (t, n) {
      de(e, n, t);
    });
  };
  var ge = "undefined" != typeof Symbol && Symbol["for"] && Symbol["for"]("react.element") || 60103,
      pe = /^(?:accent|alignment|arabic|baseline|cap|clip(?!PathU)|color|dominant|fill|flood|font|glyph(?!R)|horiz|image|letter|lighting|marker(?!H|W|U)|overline|paint|pointer|shape|stop|strikethrough|stroke|text(?!L)|transform|underline|unicode|units|v|vector|vert|word|writing|x(?!C))[A-Z]/,
      me = "undefined" != typeof document,
      ve = function ve(e) {
        return ("undefined" != typeof Symbol && "symbol" == typeof Symbol() ? /fil|che|rad/i : /fil|che|ra/i).test(e);
      };
  D.prototype.isReactComponent = {}, ["componentWillMount", "componentWillReceiveProps", "componentWillUpdate"].forEach(function (e) {
    Object.defineProperty(D.prototype, e, {
      configurable: !0,
      get: function get() {
        return this["UNSAFE_" + e];
      },
      set: function set(t) {
        Object.defineProperty(this, e, {
          configurable: !0,
          writable: !0,
          value: t
        });
      }
    });
  });
  var ye = n.event;

  function be() {
  }

  function Ee() {
    return this.cancelBubble;
  }

  function Se() {
    return this.defaultPrevented;
  }

  n.event = function (e) {
    return ye && (e = ye(e)), e.persist = be, e.isPropagationStopped = Ee, e.isDefaultPrevented = Se, e.nativeEvent = e;
  };
  var Ae = {
        configurable: !0,
        get: function get() {
          return this["class"];
        }
      },
      De = n.vnode;
  n.vnode = function (e) {
    var t = e.type,
        n = e.props,
        r = n;
    if ("string" == typeof t) {
      var i = -1 === t.indexOf("-");
      for (var s in r = {}, n) {
        var o = n[s];
        me && "children" === s && "noscript" === t || "value" === s && "defaultValue" in n && null == o || ("defaultValue" === s && "value" in n && null == n.value ? s = "value" : "download" === s && !0 === o ? o = "" : /ondoubleclick/i.test(s) ? s = "ondblclick" : /^onchange(textarea|input)/i.test(s + t) && !ve(n.type) ? s = "oninput" : /^onfocus$/i.test(s) ? s = "onfocusin" : /^onblur$/i.test(s) ? s = "onfocusout" : /^on(Ani|Tra|Tou|BeforeInp|Compo)/.test(s) ? s = s.toLowerCase() : i && pe.test(s) ? s = s.replace(/[A-Z0-9]/g, "-$&").toLowerCase() : null === o && (o = void 0), /^oninput$/i.test(s) && (s = s.toLowerCase(), r[s] && (s = "oninputCapture")), r[s] = o);
      }
      "select" == t && r.multiple && Array.isArray(r.value) && (r.value = M(n.children).forEach(function (e) {
        e.props.selected = -1 != r.value.indexOf(e.props.value);
      })), "select" == t && null != r.defaultValue && (r.value = M(n.children).forEach(function (e) {
        e.props.selected = r.multiple ? -1 != r.defaultValue.indexOf(e.props.value) : r.defaultValue == e.props.value;
      })), e.props = r, n["class"] != n.className && (Ae.enumerable = "className" in n, null != n.className && (r["class"] = n.className), Object.defineProperty(r, "className", Ae));
    }
    e.$$typeof = ge, De && De(e);
  };
  var we = n.__r;
  n.__r = function (e) {
    we && we(e), e.__c;
  };
  var Ce = [],
      Re = new Map();

  function xe(e) {
    Ce.push(e), Re.forEach(function (t) {
      Te(t, e);
    });
  }

  function _e(e) {
    var t = Re.get(e);
    if (!t || !t.isConnected) {
      if (t = e.querySelector("style[data-fullcalendar]"), !t) {
        t = document.createElement("style"), t.setAttribute("data-fullcalendar", "");
        var _n2 = function () {
          void 0 === ke && (ke = function () {
            var e = document.querySelector('meta[name="csp-nonce"]');
            if (e && e.hasAttribute("content")) return e.getAttribute("content");
            var t = document.querySelector("script[nonce]");
            if (t) return t.nonce || "";
            return "";
          }());
          return ke;
        }();
        _n2 && (t.nonce = _n2);
        var _r2 = e === document ? document.head : e,
            _i2 = e === document ? _r2.querySelector("script,link[rel=stylesheet],link[as=style],style") : _r2.firstChild;
        _r2.insertBefore(t, _i2);
      }
      Re.set(e, t), function (e) {
        for (var _iterator = _createForOfIteratorHelperLoose(Ce), _step; !(_step = _iterator()).done;) {
          var _t2 = _step.value;
          Te(e, _t2);
        }
      }(t);
    }
  }

  function Te(e, t) {
    var n = e.sheet,
        r = n.cssRules.length;
    t.split("}").forEach(function (e, t) {
      (e = e.trim()) && n.insertRule(e + "}", r + t);
    });
  }

  var ke;
  "undefined" != typeof document && _e(document);
  xe(':root{--fc-small-font-size:.85em;--fc-page-bg-color:#fff;--fc-neutral-bg-color:hsla(0,0%,82%,.3);--fc-neutral-text-color:grey;--fc-border-color:#ddd;--fc-button-text-color:#fff;--fc-button-bg-color:#2c3e50;--fc-button-border-color:#2c3e50;--fc-button-hover-bg-color:#1e2b37;--fc-button-hover-border-color:#1a252f;--fc-button-active-bg-color:#1a252f;--fc-button-active-border-color:#151e27;--fc-event-bg-color:#3788d8;--fc-event-border-color:#3788d8;--fc-event-text-color:#fff;--fc-event-selected-overlay-color:rgba(0,0,0,.25);--fc-more-link-bg-color:#d0d0d0;--fc-more-link-text-color:inherit;--fc-event-resizer-thickness:8px;--fc-event-resizer-dot-total-width:8px;--fc-event-resizer-dot-border-width:1px;--fc-non-business-color:hsla(0,0%,84%,.3);--fc-bg-event-color:#8fdf82;--fc-bg-event-opacity:0.3;--fc-highlight-color:rgba(188,232,241,.3);--fc-today-bg-color:rgba(255,220,40,.15);--fc-now-indicator-color:red}.fc-not-allowed,.fc-not-allowed .fc-event{cursor:not-allowed}.fc{display:flex;flex-direction:column;font-size:1em}.fc,.fc *,.fc :after,.fc :before{box-sizing:border-box}.fc table{border-collapse:collapse;border-spacing:0;font-size:1em}.fc th{text-align:center}.fc td,.fc th{padding:0;vertical-align:top}.fc a[data-navlink]{cursor:pointer}.fc a[data-navlink]:hover{text-decoration:underline}.fc-direction-ltr{direction:ltr;text-align:left}.fc-direction-rtl{direction:rtl;text-align:right}.fc-theme-standard td,.fc-theme-standard th{border:1px solid var(--fc-border-color)}.fc-liquid-hack td,.fc-liquid-hack th{position:relative}@font-face{font-family:fcicons;font-style:normal;font-weight:400;src:url("data:application/x-font-ttf;charset=utf-8;base64,AAEAAAALAIAAAwAwT1MvMg8SBfAAAAC8AAAAYGNtYXAXVtKNAAABHAAAAFRnYXNwAAAAEAAAAXAAAAAIZ2x5ZgYydxIAAAF4AAAFNGhlYWQUJ7cIAAAGrAAAADZoaGVhB20DzAAABuQAAAAkaG10eCIABhQAAAcIAAAALGxvY2ED4AU6AAAHNAAAABhtYXhwAA8AjAAAB0wAAAAgbmFtZXsr690AAAdsAAABhnBvc3QAAwAAAAAI9AAAACAAAwPAAZAABQAAApkCzAAAAI8CmQLMAAAB6wAzAQkAAAAAAAAAAAAAAAAAAAABEAAAAAAAAAAAAAAAAAAAAABAAADpBgPA/8AAQAPAAEAAAAABAAAAAAAAAAAAAAAgAAAAAAADAAAAAwAAABwAAQADAAAAHAADAAEAAAAcAAQAOAAAAAoACAACAAIAAQAg6Qb//f//AAAAAAAg6QD//f//AAH/4xcEAAMAAQAAAAAAAAAAAAAAAQAB//8ADwABAAAAAAAAAAAAAgAANzkBAAAAAAEAAAAAAAAAAAACAAA3OQEAAAAAAQAAAAAAAAAAAAIAADc5AQAAAAABAWIAjQKeAskAEwAAJSc3NjQnJiIHAQYUFwEWMjc2NCcCnuLiDQ0MJAz/AA0NAQAMJAwNDcni4gwjDQwM/wANIwz/AA0NDCMNAAAAAQFiAI0CngLJABMAACUBNjQnASYiBwYUHwEHBhQXFjI3AZ4BAA0N/wAMJAwNDeLiDQ0MJAyNAQAMIw0BAAwMDSMM4uINIwwNDQAAAAIA4gC3Ax4CngATACcAACUnNzY0JyYiDwEGFB8BFjI3NjQnISc3NjQnJiIPAQYUHwEWMjc2NCcB87e3DQ0MIw3VDQ3VDSMMDQ0BK7e3DQ0MJAzVDQ3VDCQMDQ3zuLcMJAwNDdUNIwzWDAwNIwy4twwkDA0N1Q0jDNYMDA0jDAAAAgDiALcDHgKeABMAJwAAJTc2NC8BJiIHBhQfAQcGFBcWMjchNzY0LwEmIgcGFB8BBwYUFxYyNwJJ1Q0N1Q0jDA0Nt7cNDQwjDf7V1Q0N1QwkDA0Nt7cNDQwkDLfWDCMN1Q0NDCQMt7gMIw0MDNYMIw3VDQ0MJAy3uAwjDQwMAAADAFUAAAOrA1UAMwBoAHcAABMiBgcOAQcOAQcOARURFBYXHgEXHgEXHgEzITI2Nz4BNz4BNz4BNRE0JicuAScuAScuASMFITIWFx4BFx4BFx4BFREUBgcOAQcOAQcOASMhIiYnLgEnLgEnLgE1ETQ2Nz4BNz4BNz4BMxMhMjY1NCYjISIGFRQWM9UNGAwLFQkJDgUFBQUFBQ4JCRULDBgNAlYNGAwLFQkJDgUFBQUFBQ4JCRULDBgN/aoCVgQIBAQHAwMFAQIBAQIBBQMDBwQECAT9qgQIBAQHAwMFAQIBAQIBBQMDBwQECASAAVYRGRkR/qoRGRkRA1UFBAUOCQkVDAsZDf2rDRkLDBUJCA4FBQUFBQUOCQgVDAsZDQJVDRkLDBUJCQ4FBAVVAgECBQMCBwQECAX9qwQJAwQHAwMFAQICAgIBBQMDBwQDCQQCVQUIBAQHAgMFAgEC/oAZEhEZGRESGQAAAAADAFUAAAOrA1UAMwBoAIkAABMiBgcOAQcOAQcOARURFBYXHgEXHgEXHgEzITI2Nz4BNz4BNz4BNRE0JicuAScuAScuASMFITIWFx4BFx4BFx4BFREUBgcOAQcOAQcOASMhIiYnLgEnLgEnLgE1ETQ2Nz4BNz4BNz4BMxMzFRQWMzI2PQEzMjY1NCYrATU0JiMiBh0BIyIGFRQWM9UNGAwLFQkJDgUFBQUFBQ4JCRULDBgNAlYNGAwLFQkJDgUFBQUFBQ4JCRULDBgN/aoCVgQIBAQHAwMFAQIBAQIBBQMDBwQECAT9qgQIBAQHAwMFAQIBAQIBBQMDBwQECASAgBkSEhmAERkZEYAZEhIZgBEZGREDVQUEBQ4JCRUMCxkN/asNGQsMFQkIDgUFBQUFBQ4JCBUMCxkNAlUNGQsMFQkJDgUEBVUCAQIFAwIHBAQIBf2rBAkDBAcDAwUBAgICAgEFAwMHBAMJBAJVBQgEBAcCAwUCAQL+gIASGRkSgBkSERmAEhkZEoAZERIZAAABAOIAjQMeAskAIAAAExcHBhQXFjI/ARcWMjc2NC8BNzY0JyYiDwEnJiIHBhQX4uLiDQ0MJAzi4gwkDA0N4uINDQwkDOLiDCQMDQ0CjeLiDSMMDQ3h4Q0NDCMN4uIMIw0MDOLiDAwNIwwAAAABAAAAAQAAa5n0y18PPPUACwQAAAAAANivOVsAAAAA2K85WwAAAAADqwNVAAAACAACAAAAAAAAAAEAAAPA/8AAAAQAAAAAAAOrAAEAAAAAAAAAAAAAAAAAAAALBAAAAAAAAAAAAAAAAgAAAAQAAWIEAAFiBAAA4gQAAOIEAABVBAAAVQQAAOIAAAAAAAoAFAAeAEQAagCqAOoBngJkApoAAQAAAAsAigADAAAAAAACAAAAAAAAAAAAAAAAAAAAAAAAAA4ArgABAAAAAAABAAcAAAABAAAAAAACAAcAYAABAAAAAAADAAcANgABAAAAAAAEAAcAdQABAAAAAAAFAAsAFQABAAAAAAAGAAcASwABAAAAAAAKABoAigADAAEECQABAA4ABwADAAEECQACAA4AZwADAAEECQADAA4APQADAAEECQAEAA4AfAADAAEECQAFABYAIAADAAEECQAGAA4AUgADAAEECQAKADQApGZjaWNvbnMAZgBjAGkAYwBvAG4Ac1ZlcnNpb24gMS4wAFYAZQByAHMAaQBvAG4AIAAxAC4AMGZjaWNvbnMAZgBjAGkAYwBvAG4Ac2ZjaWNvbnMAZgBjAGkAYwBvAG4Ac1JlZ3VsYXIAUgBlAGcAdQBsAGEAcmZjaWNvbnMAZgBjAGkAYwBvAG4Ac0ZvbnQgZ2VuZXJhdGVkIGJ5IEljb01vb24uAEYAbwBuAHQAIABnAGUAbgBlAHIAYQB0AGUAZAAgAGIAeQAgAEkAYwBvAE0AbwBvAG4ALgAAAAMAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA=") format("truetype")}.fc-icon{speak:none;-webkit-font-smoothing:antialiased;-moz-osx-font-smoothing:grayscale;display:inline-block;font-family:fcicons!important;font-style:normal;font-variant:normal;font-weight:400;height:1em;line-height:1;text-align:center;text-transform:none;-webkit-user-select:none;-moz-user-select:none;user-select:none;width:1em}.fc-icon-chevron-left:before{content:"\\e900"}.fc-icon-chevron-right:before{content:"\\e901"}.fc-icon-chevrons-left:before{content:"\\e902"}.fc-icon-chevrons-right:before{content:"\\e903"}.fc-icon-minus-square:before{content:"\\e904"}.fc-icon-plus-square:before{content:"\\e905"}.fc-icon-x:before{content:"\\e906"}.fc .fc-button{border-radius:0;font-family:inherit;font-size:inherit;line-height:inherit;margin:0;overflow:visible;text-transform:none}.fc .fc-button:focus{outline:1px dotted;outline:5px auto -webkit-focus-ring-color}.fc .fc-button{-webkit-appearance:button}.fc .fc-button:not(:disabled){cursor:pointer}.fc .fc-button{background-color:transparent;border:1px solid transparent;border-radius:.25em;display:inline-block;font-size:1em;font-weight:400;line-height:1.5;padding:.4em .65em;text-align:center;-webkit-user-select:none;-moz-user-select:none;user-select:none;vertical-align:middle}.fc .fc-button:hover{text-decoration:none}.fc .fc-button:focus{box-shadow:0 0 0 .2rem rgba(44,62,80,.25);outline:0}.fc .fc-button:disabled{opacity:.65}.fc .fc-button-primary{background-color:var(--fc-button-bg-color);border-color:var(--fc-button-border-color);color:var(--fc-button-text-color)}.fc .fc-button-primary:hover{background-color:var(--fc-button-hover-bg-color);border-color:var(--fc-button-hover-border-color);color:var(--fc-button-text-color)}.fc .fc-button-primary:disabled{background-color:var(--fc-button-bg-color);border-color:var(--fc-button-border-color);color:var(--fc-button-text-color)}.fc .fc-button-primary:focus{box-shadow:0 0 0 .2rem rgba(76,91,106,.5)}.fc .fc-button-primary:not(:disabled).fc-button-active,.fc .fc-button-primary:not(:disabled):active{background-color:var(--fc-button-active-bg-color);border-color:var(--fc-button-active-border-color);color:var(--fc-button-text-color)}.fc .fc-button-primary:not(:disabled).fc-button-active:focus,.fc .fc-button-primary:not(:disabled):active:focus{box-shadow:0 0 0 .2rem rgba(76,91,106,.5)}.fc .fc-button .fc-icon{font-size:1.5em;vertical-align:middle}.fc .fc-button-group{display:inline-flex;position:relative;vertical-align:middle}.fc .fc-button-group>.fc-button{flex:1 1 auto;position:relative}.fc .fc-button-group>.fc-button.fc-button-active,.fc .fc-button-group>.fc-button:active,.fc .fc-button-group>.fc-button:focus,.fc .fc-button-group>.fc-button:hover{z-index:1}.fc-direction-ltr .fc-button-group>.fc-button:not(:first-child){border-bottom-left-radius:0;border-top-left-radius:0;margin-left:-1px}.fc-direction-ltr .fc-button-group>.fc-button:not(:last-child){border-bottom-right-radius:0;border-top-right-radius:0}.fc-direction-rtl .fc-button-group>.fc-button:not(:first-child){border-bottom-right-radius:0;border-top-right-radius:0;margin-right:-1px}.fc-direction-rtl .fc-button-group>.fc-button:not(:last-child){border-bottom-left-radius:0;border-top-left-radius:0}.fc .fc-toolbar{align-items:center;display:flex;justify-content:space-between}.fc .fc-toolbar.fc-header-toolbar{margin-bottom:1.5em}.fc .fc-toolbar.fc-footer-toolbar{margin-top:1.5em}.fc .fc-toolbar-title{font-size:1.75em;margin:0}.fc-direction-ltr .fc-toolbar>*>:not(:first-child){margin-left:.75em}.fc-direction-rtl .fc-toolbar>*>:not(:first-child){margin-right:.75em}.fc-direction-rtl .fc-toolbar-ltr{flex-direction:row-reverse}.fc .fc-scroller{-webkit-overflow-scrolling:touch;position:relative}.fc .fc-scroller-liquid{height:100%}.fc .fc-scroller-liquid-absolute{bottom:0;left:0;position:absolute;right:0;top:0}.fc .fc-scroller-harness{direction:ltr;overflow:hidden;position:relative}.fc .fc-scroller-harness-liquid{height:100%}.fc-direction-rtl .fc-scroller-harness>.fc-scroller{direction:rtl}.fc-theme-standard .fc-scrollgrid{border:1px solid var(--fc-border-color)}.fc .fc-scrollgrid,.fc .fc-scrollgrid table{table-layout:fixed;width:100%}.fc .fc-scrollgrid table{border-left-style:hidden;border-right-style:hidden;border-top-style:hidden}.fc .fc-scrollgrid{border-bottom-width:0;border-collapse:separate;border-right-width:0}.fc .fc-scrollgrid-liquid{height:100%}.fc .fc-scrollgrid-section,.fc .fc-scrollgrid-section table,.fc .fc-scrollgrid-section>td{height:1px}.fc .fc-scrollgrid-section-liquid>td{height:100%}.fc .fc-scrollgrid-section>*{border-left-width:0;border-top-width:0}.fc .fc-scrollgrid-section-footer>*,.fc .fc-scrollgrid-section-header>*{border-bottom-width:0}.fc .fc-scrollgrid-section-body table,.fc .fc-scrollgrid-section-footer table{border-bottom-style:hidden}.fc .fc-scrollgrid-section-sticky>*{background:var(--fc-page-bg-color);position:sticky;z-index:3}.fc .fc-scrollgrid-section-header.fc-scrollgrid-section-sticky>*{top:0}.fc .fc-scrollgrid-section-footer.fc-scrollgrid-section-sticky>*{bottom:0}.fc .fc-scrollgrid-sticky-shim{height:1px;margin-bottom:-1px}.fc-sticky{position:sticky}.fc .fc-view-harness{flex-grow:1;position:relative}.fc .fc-view-harness-active>.fc-view{bottom:0;left:0;position:absolute;right:0;top:0}.fc .fc-col-header-cell-cushion{display:inline-block;padding:2px 4px}.fc .fc-bg-event,.fc .fc-highlight,.fc .fc-non-business{bottom:0;left:0;position:absolute;right:0;top:0}.fc .fc-non-business{background:var(--fc-non-business-color)}.fc .fc-bg-event{background:var(--fc-bg-event-color);opacity:var(--fc-bg-event-opacity)}.fc .fc-bg-event .fc-event-title{font-size:var(--fc-small-font-size);font-style:italic;margin:.5em}.fc .fc-highlight{background:var(--fc-highlight-color)}.fc .fc-cell-shaded,.fc .fc-day-disabled{background:var(--fc-neutral-bg-color)}a.fc-event,a.fc-event:hover{text-decoration:none}.fc-event.fc-event-draggable,.fc-event[href]{cursor:pointer}.fc-event .fc-event-main{position:relative;z-index:2}.fc-event-dragging:not(.fc-event-selected){opacity:.75}.fc-event-dragging.fc-event-selected{box-shadow:0 2px 7px rgba(0,0,0,.3)}.fc-event .fc-event-resizer{display:none;position:absolute;z-index:4}.fc-event-selected .fc-event-resizer,.fc-event:hover .fc-event-resizer{display:block}.fc-event-selected .fc-event-resizer{background:var(--fc-page-bg-color);border-color:inherit;border-radius:calc(var(--fc-event-resizer-dot-total-width)/2);border-style:solid;border-width:var(--fc-event-resizer-dot-border-width);height:var(--fc-event-resizer-dot-total-width);width:var(--fc-event-resizer-dot-total-width)}.fc-event-selected .fc-event-resizer:before{bottom:-20px;content:"";left:-20px;position:absolute;right:-20px;top:-20px}.fc-event-selected,.fc-event:focus{box-shadow:0 2px 5px rgba(0,0,0,.2)}.fc-event-selected:before,.fc-event:focus:before{bottom:0;content:"";left:0;position:absolute;right:0;top:0;z-index:3}.fc-event-selected:after,.fc-event:focus:after{background:var(--fc-event-selected-overlay-color);bottom:-1px;content:"";left:-1px;position:absolute;right:-1px;top:-1px;z-index:1}.fc-h-event{background-color:var(--fc-event-bg-color);border:1px solid var(--fc-event-border-color);display:block}.fc-h-event .fc-event-main{color:var(--fc-event-text-color)}.fc-h-event .fc-event-main-frame{display:flex}.fc-h-event .fc-event-time{max-width:100%;overflow:hidden}.fc-h-event .fc-event-title-container{flex-grow:1;flex-shrink:1;min-width:0}.fc-h-event .fc-event-title{display:inline-block;left:0;max-width:100%;overflow:hidden;right:0;vertical-align:top}.fc-h-event.fc-event-selected:before{bottom:-10px;top:-10px}.fc-direction-ltr .fc-daygrid-block-event:not(.fc-event-start),.fc-direction-rtl .fc-daygrid-block-event:not(.fc-event-end){border-bottom-left-radius:0;border-left-width:0;border-top-left-radius:0}.fc-direction-ltr .fc-daygrid-block-event:not(.fc-event-end),.fc-direction-rtl .fc-daygrid-block-event:not(.fc-event-start){border-bottom-right-radius:0;border-right-width:0;border-top-right-radius:0}.fc-h-event:not(.fc-event-selected) .fc-event-resizer{bottom:0;top:0;width:var(--fc-event-resizer-thickness)}.fc-direction-ltr .fc-h-event:not(.fc-event-selected) .fc-event-resizer-start,.fc-direction-rtl .fc-h-event:not(.fc-event-selected) .fc-event-resizer-end{cursor:w-resize;left:calc(var(--fc-event-resizer-thickness)*-.5)}.fc-direction-ltr .fc-h-event:not(.fc-event-selected) .fc-event-resizer-end,.fc-direction-rtl .fc-h-event:not(.fc-event-selected) .fc-event-resizer-start{cursor:e-resize;right:calc(var(--fc-event-resizer-thickness)*-.5)}.fc-h-event.fc-event-selected .fc-event-resizer{margin-top:calc(var(--fc-event-resizer-dot-total-width)*-.5);top:50%}.fc-direction-ltr .fc-h-event.fc-event-selected .fc-event-resizer-start,.fc-direction-rtl .fc-h-event.fc-event-selected .fc-event-resizer-end{left:calc(var(--fc-event-resizer-dot-total-width)*-.5)}.fc-direction-ltr .fc-h-event.fc-event-selected .fc-event-resizer-end,.fc-direction-rtl .fc-h-event.fc-event-selected .fc-event-resizer-start{right:calc(var(--fc-event-resizer-dot-total-width)*-.5)}.fc .fc-popover{box-shadow:0 2px 6px rgba(0,0,0,.15);position:absolute;z-index:9999}.fc .fc-popover-header{align-items:center;display:flex;flex-direction:row;justify-content:space-between;padding:3px 4px}.fc .fc-popover-title{margin:0 2px}.fc .fc-popover-close{cursor:pointer;font-size:1.1em;opacity:.65}.fc-theme-standard .fc-popover{background:var(--fc-page-bg-color);border:1px solid var(--fc-border-color)}.fc-theme-standard .fc-popover-header{background:var(--fc-neutral-bg-color)}');
  var Me = /*#__PURE__*/function () {
    function Me(e) {
      this.drainedOption = e, this.isRunning = !1, this.isDirty = !1, this.pauseDepths = {}, this.timeoutId = 0;
    }

    var _proto = Me.prototype;
    _proto.request = function request(e) {
      this.isDirty = !0, this.isPaused() || (this.clearTimeout(), null == e ? this.tryDrain() : this.timeoutId = setTimeout(this.tryDrain.bind(this), e));
    };
    _proto.pause = function pause(e) {
      if (e === void 0) {
        e = "";
      }
      var t = this.pauseDepths;
      t[e] = (t[e] || 0) + 1, this.clearTimeout();
    };
    _proto.resume = function resume(e, t) {
      if (e === void 0) {
        e = "";
      }
      var n = this.pauseDepths;
      if (e in n) {
        if (t) delete n[e]; else {
          n[e] -= 1, n[e] <= 0 && delete n[e];
        }
        this.tryDrain();
      }
    };
    _proto.isPaused = function isPaused() {
      return Object.keys(this.pauseDepths).length;
    };
    _proto.tryDrain = function tryDrain() {
      if (!this.isRunning && !this.isPaused()) {
        for (this.isRunning = !0; this.isDirty;) this.isDirty = !1, this.drained();
        this.isRunning = !1;
      }
    };
    _proto.clear = function clear() {
      this.clearTimeout(), this.isDirty = !1, this.pauseDepths = {};
    };
    _proto.clearTimeout = function () {
      this.timeoutId && (clearTimeout(this.timeoutId), this.timeoutId = 0);
    };
    _proto.drained = function drained() {
      this.drainedOption && this.drainedOption();
    };
    return Me;
  }();

  function Ie(e) {
    e.parentNode && e.parentNode.removeChild(e);
  }

  function Oe(e, t) {
    if (e.closest) return e.closest(t);
    if (!document.documentElement.contains(e)) return null;
    do {
      if (Ne(e, t)) return e;
      e = e.parentElement || e.parentNode;
    } while (null !== e && 1 === e.nodeType);
    return null;
  }

  function Ne(e, t) {
    return (e.matches || e.matchesSelector || e.msMatchesSelector).call(e, t);
  }

  function Pe(e, t) {
    var n = e instanceof HTMLElement ? [e] : e,
        r = [];
    for (var _e2 = 0; _e2 < n.length; _e2 += 1) {
      var _i3 = n[_e2].querySelectorAll(t);
      for (var _e3 = 0; _e3 < _i3.length; _e3 += 1) r.push(_i3[_e3]);
    }
    return r;
  }

  var He = /(top|left|right|bottom|width|height)$/i;

  function Be(e, t) {
    for (var _n3 in t) je(e, _n3, t[_n3]);
  }

  function je(e, t, n) {
    null == n ? e.style[t] = "" : "number" == typeof n && He.test(t) ? e.style[t] = n + "px" : e.style[t] = n;
  }

  function ze(e) {
    var t, n;
    return null !== (n = null === (t = e.composedPath) || void 0 === t ? void 0 : t.call(e)[0]) && void 0 !== n ? n : e.target;
  }

  var Ue = 0;

  function Le() {
    return Ue += 1, "fc-dom-" + Ue;
  }

  function We(e) {
    e.preventDefault();
  }

  function Fe(e, t, n, r) {
    var i = function (e, t) {
      return function (n) {
        var r = Oe(n.target, e);
        r && t.call(r, n, r);
      };
    }(n, r);
    return e.addEventListener(t, i), function () {
      e.removeEventListener(t, i);
    };
  }

  var Ve = ["webkitTransitionEnd", "otransitionend", "oTransitionEnd", "msTransitionEnd", "transitionend"];

  function Ge(e, t) {
    var _n4 = function n(r) {
      t(r), Ve.forEach(function (t) {
        e.removeEventListener(t, _n4);
      });
    };
    Ve.forEach(function (t) {
      e.addEventListener(t, _n4);
    });
  }

  function Qe(e) {
    return Object.assign({
      onClick: e
    }, qe(e));
  }

  function qe(e) {
    return {
      tabIndex: 0,
      onKeyDown: function onKeyDown(t) {
        "Enter" !== t.key && " " !== t.key || (e(t), t.preventDefault());
      }
    };
  }

  var Ye = 0;

  function Ze() {
    return Ye += 1, String(Ye);
  }

  function Xe() {
    document.body.classList.add("fc-not-allowed");
  }

  function $e() {
    document.body.classList.remove("fc-not-allowed");
  }

  function Je(e) {
    e.style.userSelect = "none", e.style.webkitUserSelect = "none", e.addEventListener("selectstart", We);
  }

  function Ke(e) {
    e.style.userSelect = "", e.style.webkitUserSelect = "", e.removeEventListener("selectstart", We);
  }

  function et(e) {
    e.addEventListener("contextmenu", We);
  }

  function tt(e) {
    e.removeEventListener("contextmenu", We);
  }

  function nt(e) {
    var t,
        n,
        r = [],
        i = [];
    for ("string" == typeof e ? i = e.split(/\s*,\s*/) : "function" == typeof e ? i = [e] : Array.isArray(e) && (i = e), t = 0; t < i.length; t += 1) n = i[t], "string" == typeof n ? r.push("-" === n.charAt(0) ? {
      field: n.substring(1),
      order: -1
    } : {
      field: n,
      order: 1
    }) : "function" == typeof n && r.push({
      func: n
    });
    return r;
  }

  function rt(e, t, n) {
    var r, i;
    for (r = 0; r < n.length; r += 1) if (i = it(e, t, n[r]), i) return i;
    return 0;
  }

  function it(e, t, n) {
    return n.func ? n.func(e, t) : st(e[n.field], t[n.field]) * (n.order || 1);
  }

  function st(e, t) {
    return e || t ? null == t ? -1 : null == e ? 1 : "string" == typeof e || "string" == typeof t ? String(e).localeCompare(String(t)) : e - t : 0;
  }

  function ot(e, t) {
    var n = String(e);
    return "000".substr(0, t - n.length) + n;
  }

  function at(e, t, n) {
    return "function" == typeof e ? e.apply(void 0, t) : "string" == typeof e ? t.reduce(function (e, t, n) {
      return e.replace("$" + n, t || "");
    }, e) : n;
  }

  function lt(e, t) {
    return e - t;
  }

  function ct(e) {
    return e % 1 == 0;
  }

  function dt(e) {
    var t = e.querySelector(".fc-scrollgrid-shrink-frame"),
        n = e.querySelector(".fc-scrollgrid-shrink-cushion");
    if (!t) throw new Error("needs fc-scrollgrid-shrink-frame className");
    if (!n) throw new Error("needs fc-scrollgrid-shrink-cushion className");
    return e.getBoundingClientRect().width - t.getBoundingClientRect().width + n.getBoundingClientRect().width;
  }

  var ut = ["years", "months", "days", "milliseconds"],
      ht = /^(-?)(?:(\d+)\.)?(\d+):(\d\d)(?::(\d\d)(?:\.(\d\d\d))?)?/;

  function ft(e, t) {
    var _gt;
    return "string" == typeof e ? function (e) {
      var t = ht.exec(e);
      if (t) {
        var _e4 = t[1] ? -1 : 1;
        return {
          years: 0,
          months: 0,
          days: _e4 * (t[2] ? parseInt(t[2], 10) : 0),
          milliseconds: _e4 * (60 * (t[3] ? parseInt(t[3], 10) : 0) * 60 * 1e3 + 60 * (t[4] ? parseInt(t[4], 10) : 0) * 1e3 + 1e3 * (t[5] ? parseInt(t[5], 10) : 0) + (t[6] ? parseInt(t[6], 10) : 0))
        };
      }
      return null;
    }(e) : "object" == typeof e && e ? gt(e) : "number" == typeof e ? gt((_gt = {}, _gt[t || "milliseconds"] = e, _gt)) : null;
  }

  function gt(e) {
    var t = {
          years: e.years || e.year || 0,
          months: e.months || e.month || 0,
          days: e.days || e.day || 0,
          milliseconds: 60 * (e.hours || e.hour || 0) * 60 * 1e3 + 60 * (e.minutes || e.minute || 0) * 1e3 + 1e3 * (e.seconds || e.second || 0) + (e.milliseconds || e.millisecond || e.ms || 0)
        },
        n = e.weeks || e.week;
    return n && (t.days += 7 * n, t.specifiedWeeks = !0), t;
  }

  function pt(e, t) {
    return {
      years: e.years + t.years,
      months: e.months + t.months,
      days: e.days + t.days,
      milliseconds: e.milliseconds + t.milliseconds
    };
  }

  function mt(e, t) {
    return {
      years: e.years * t,
      months: e.months * t,
      days: e.days * t,
      milliseconds: e.milliseconds * t
    };
  }

  function vt(e) {
    return yt(e) / 864e5;
  }

  function yt(e) {
    return 31536e6 * e.years + 2592e6 * e.months + 864e5 * e.days + e.milliseconds;
  }

  function bt(e, t) {
    var n = null;
    for (var _r3 = 0; _r3 < ut.length; _r3 += 1) {
      var _i4 = ut[_r3];
      if (t[_i4]) {
        var _r4 = e[_i4] / t[_i4];
        if (!ct(_r4) || null !== n && n !== _r4) return null;
        n = _r4;
      } else if (e[_i4]) return null;
    }
    return n;
  }

  function Et(e) {
    var t = e.milliseconds;
    if (t) {
      if (t % 1e3 != 0) return {
        unit: "millisecond",
        value: t
      };
      if (t % 6e4 != 0) return {
        unit: "second",
        value: t / 1e3
      };
      if (t % 36e5 != 0) return {
        unit: "minute",
        value: t / 6e4
      };
      if (t) return {
        unit: "hour",
        value: t / 36e5
      };
    }
    return e.days ? e.specifiedWeeks && e.days % 7 == 0 ? {
      unit: "week",
      value: e.days / 7
    } : {
      unit: "day",
      value: e.days
    } : e.months ? {
      unit: "month",
      value: e.months
    } : e.years ? {
      unit: "year",
      value: e.years
    } : {
      unit: "millisecond",
      value: 0
    };
  }

  function St(e, t, n) {
    if (e === t) return !0;
    var r,
        i = e.length;
    if (i !== t.length) return !1;
    for (r = 0; r < i; r += 1) if (!(n ? n(e[r], t[r]) : e[r] === t[r])) return !1;
    return !0;
  }

  var At = ["sun", "mon", "tue", "wed", "thu", "fri", "sat"];

  function Dt(e, t) {
    var n = Ht(e);
    return n[2] += 7 * t, Bt(n);
  }

  function wt(e, t) {
    var n = Ht(e);
    return n[2] += t, Bt(n);
  }

  function Ct(e, t) {
    var n = Ht(e);
    return n[6] += t, Bt(n);
  }

  function Rt(e, t) {
    return xt(e, t) / 7;
  }

  function xt(e, t) {
    return (t.valueOf() - e.valueOf()) / 864e5;
  }

  function _t(e, t) {
    var n = Mt(e),
        r = Mt(t);
    return {
      years: 0,
      months: 0,
      days: Math.round(xt(n, r)),
      milliseconds: t.valueOf() - r.valueOf() - (e.valueOf() - n.valueOf())
    };
  }

  function Tt(e, t) {
    var n = kt(e, t);
    return null !== n && n % 7 == 0 ? n / 7 : null;
  }

  function kt(e, t) {
    return zt(e) === zt(t) ? Math.round(xt(e, t)) : null;
  }

  function Mt(e) {
    return Bt([e.getUTCFullYear(), e.getUTCMonth(), e.getUTCDate()]);
  }

  function It(e, t, n, r) {
    var i = Bt([t, 0, 1 + Ot(t, n, r)]),
        s = Mt(e),
        o = Math.round(xt(i, s));
    return Math.floor(o / 7) + 1;
  }

  function Ot(e, t, n) {
    var r = 7 + t - n;
    return -((7 + Bt([e, 0, r]).getUTCDay() - t) % 7) + r - 1;
  }

  function Nt(e) {
    return [e.getFullYear(), e.getMonth(), e.getDate(), e.getHours(), e.getMinutes(), e.getSeconds(), e.getMilliseconds()];
  }

  function Pt(e) {
    return new Date(e[0], e[1] || 0, null == e[2] ? 1 : e[2], e[3] || 0, e[4] || 0, e[5] || 0);
  }

  function Ht(e) {
    return [e.getUTCFullYear(), e.getUTCMonth(), e.getUTCDate(), e.getUTCHours(), e.getUTCMinutes(), e.getUTCSeconds(), e.getUTCMilliseconds()];
  }

  function Bt(e) {
    return 1 === e.length && (e = e.concat([0])), new Date(Date.UTC.apply(Date, e));
  }

  function jt(e) {
    return !isNaN(e.valueOf());
  }

  function zt(e) {
    return 1e3 * e.getUTCHours() * 60 * 60 + 1e3 * e.getUTCMinutes() * 60 + 1e3 * e.getUTCSeconds() + e.getUTCMilliseconds();
  }

  function Ut(e, t, n) {
    if (n === void 0) {
      n = !1;
    }
    var r = e.toISOString();
    return r = r.replace(".000", ""), n && (r = r.replace("T00:00:00Z", "")), r.length > 10 && (null == t ? r = r.replace("Z", "") : 0 !== t && (r = r.replace("Z", Vt(t, !0)))), r;
  }

  function Lt(e) {
    return e.toISOString().replace(/T.*$/, "");
  }

  function Wt(e) {
    return e.toISOString().match(/^\d{4}-\d{2}/)[0];
  }

  function Ft(e) {
    return ot(e.getUTCHours(), 2) + ":" + ot(e.getUTCMinutes(), 2) + ":" + ot(e.getUTCSeconds(), 2);
  }

  function Vt(e, t) {
    if (t === void 0) {
      t = !1;
    }
    var n = e < 0 ? "-" : "+",
        r = Math.abs(e),
        i = Math.floor(r / 60),
        s = Math.round(r % 60);
    return t ? n + ot(i, 2) + ":" + ot(s, 2) : "GMT" + n + i + (s ? ":" + ot(s, 2) : "");
  }

  function Gt(e, t, n) {
    var r, i;
    return function () {
      for (var _len = arguments.length, s = new Array(_len), _key = 0; _key < _len; _key++) {
        s[_key] = arguments[_key];
      }
      if (r) {
        if (!St(r, s)) {
          n && n(i);
          var _r5 = e.apply(this, s);
          t && t(_r5, i) || (i = _r5);
        }
      } else i = e.apply(this, s);
      return r = s, i;
    };
  }

  function Qt(e, t, n) {
    var _this = this;
    var r, i;
    return function (s) {
      if (r) {
        if (!Cn(r, s)) {
          n && n(i);
          var _r6 = e.call(_this, s);
          t && t(_r6, i) || (i = _r6);
        }
      } else i = e.call(_this, s);
      return r = s, i;
    };
  }

  var qt = {
        week: 3,
        separator: 9,
        omitZeroMinute: 9,
        meridiem: 9,
        omitCommas: 9
      },
      Yt = {
        timeZoneName: 7,
        era: 6,
        year: 5,
        month: 4,
        day: 2,
        weekday: 2,
        hour: 1,
        minute: 1,
        second: 1
      },
      Zt = /\s*([ap])\.?m\.?/i,
      Xt = /,/g,
      $t = /\s+/g,
      Jt = /\u200e/g,
      Kt = /UTC|GMT/;
  var en = /*#__PURE__*/function () {
    function en(e) {
      var t = {},
          n = {},
          r = 9;
      for (var _i5 in e) if (_i5 in qt) {
        n[_i5] = e[_i5];
        qt[_i5] < 9 && (r = Math.min(qt[_i5], r));
      } else t[_i5] = e[_i5], _i5 in Yt && (r = Math.min(Yt[_i5], r));
      this.standardDateProps = t, this.extendedSettings = n, this.smallestUnitNum = r, this.buildFormattingFunc = Gt(tn);
    }

    var _proto2 = en.prototype;
    _proto2.format = function format(e, t) {
      return this.buildFormattingFunc(this.standardDateProps, this.extendedSettings, t)(e);
    };
    _proto2.formatRange = function formatRange(e, t, n, r) {
      var i = this.standardDateProps,
          s = this.extendedSettings,
          o = function (e, t, n) {
            if (n.getMarkerYear(e) !== n.getMarkerYear(t)) return 5;
            if (n.getMarkerMonth(e) !== n.getMarkerMonth(t)) return 4;
            if (n.getMarkerDay(e) !== n.getMarkerDay(t)) return 2;
            if (zt(e) !== zt(t)) return 1;
            return 0;
          }(e.marker, t.marker, n.calendarSystem);
      if (!o) return this.format(e, n);
      var a = o;
      !(a > 1) || "numeric" !== i.year && "2-digit" !== i.year || "numeric" !== i.month && "2-digit" !== i.month || "numeric" !== i.day && "2-digit" !== i.day || (a = 1);
      var l = this.format(e, n),
          c = this.format(t, n);
      if (l === c) return l;
      var d = tn(function (e, t) {
            var n = {};
            for (var _r7 in e) (!(_r7 in Yt) || Yt[_r7] <= t) && (n[_r7] = e[_r7]);
            return n;
          }(i, a), s, n),
          u = d(e),
          h = d(t),
          f = function (e, t, n, r) {
            var i = 0;
            for (; i < e.length;) {
              var _s2 = e.indexOf(t, i);
              if (-1 === _s2) break;
              var _o2 = e.substr(0, _s2);
              i = _s2 + t.length;
              var _a2 = e.substr(i),
                  _l2 = 0;
              for (; _l2 < n.length;) {
                var _e5 = n.indexOf(r, _l2);
                if (-1 === _e5) break;
                var _t3 = n.substr(0, _e5);
                _l2 = _e5 + r.length;
                var _i6 = n.substr(_l2);
                if (_o2 === _t3 && _a2 === _i6) return {
                  before: _o2,
                  after: _a2
                };
              }
            }
            return null;
          }(l, u, c, h),
          g = s.separator || r || n.defaultSeparator || "";
      return f ? f.before + u + g + h + f.after : l + g + c;
    };
    _proto2.getSmallestUnit = function getSmallestUnit() {
      switch (this.smallestUnitNum) {
        case 7:
        case 6:
        case 5:
          return "year";
        case 4:
          return "month";
        case 3:
          return "week";
        case 2:
          return "day";
        default:
          return "time";
      }
    };
    return en;
  }();

  function tn(e, t, n) {
    var r = Object.keys(e).length;
    return 1 === r && "short" === e.timeZoneName ? function (e) {
      return Vt(e.timeZoneOffset);
    } : 0 === r && t.week ? function (e) {
      return function (e, t, n, r, i) {
        var s = [];
        "long" === i ? s.push(n) : "short" !== i && "narrow" !== i || s.push(t);
        "long" !== i && "short" !== i || s.push(" ");
        s.push(r.simpleNumberFormat.format(e)), "rtl" === r.options.direction && s.reverse();
        return s.join("");
      }(n.computeWeekNumber(e.marker), n.weekText, n.weekTextLong, n.locale, t.week);
    } : function (e, t, n) {
      e = Object.assign({}, e), t = Object.assign({}, t), function (e, t) {
        e.timeZoneName && (e.hour || (e.hour = "2-digit"), e.minute || (e.minute = "2-digit"));
        "long" === e.timeZoneName && (e.timeZoneName = "short");
        t.omitZeroMinute && (e.second || e.millisecond) && delete t.omitZeroMinute;
      }(e, t), e.timeZone = "UTC";
      var r,
          i = new Intl.DateTimeFormat(n.locale.codes, e);
      if (t.omitZeroMinute) {
        var _t4 = Object.assign({}, e);
        delete _t4.minute, r = new Intl.DateTimeFormat(n.locale.codes, _t4);
      }
      return function (s) {
        var o,
            a = s.marker;
        return o = r && !a.getUTCMinutes() ? r : i, function (e, t, n, r, i) {
          e = e.replace(Jt, ""), "short" === n.timeZoneName && (e = function (e, t) {
            var n = !1;
            e = e.replace(Kt, function () {
              return n = !0, t;
            }), n || (e += " " + t);
            return e;
          }(e, "UTC" === i.timeZone || null == t.timeZoneOffset ? "UTC" : Vt(t.timeZoneOffset)));
          r.omitCommas && (e = e.replace(Xt, "").trim());
          r.omitZeroMinute && (e = e.replace(":00", ""));
          !1 === r.meridiem ? e = e.replace(Zt, "").trim() : "narrow" === r.meridiem ? e = e.replace(Zt, function (e, t) {
            return t.toLocaleLowerCase();
          }) : "short" === r.meridiem ? e = e.replace(Zt, function (e, t) {
            return t.toLocaleLowerCase() + "m";
          }) : "lowercase" === r.meridiem && (e = e.replace(Zt, function (e) {
            return e.toLocaleLowerCase();
          }));
          return e = (e = e.replace($t, " ")).trim();
        }(o.format(a), s, e, t, n);
      };
    }(e, t, n);
  }

  function nn(e, t) {
    var n = t.markerToArray(e.marker);
    return {
      marker: e.marker,
      timeZoneOffset: e.timeZoneOffset,
      array: n,
      year: n[0],
      month: n[1],
      day: n[2],
      hour: n[3],
      minute: n[4],
      second: n[5],
      millisecond: n[6]
    };
  }

  function rn(e, t, n, r) {
    var i = nn(e, n.calendarSystem);
    return {
      date: i,
      start: i,
      end: t ? nn(t, n.calendarSystem) : null,
      timeZone: n.timeZone,
      localeCodes: n.locale.codes,
      defaultSeparator: r || n.defaultSeparator
    };
  }

  var sn = /*#__PURE__*/function () {
    function sn(e) {
      this.cmdStr = e;
    }

    var _proto3 = sn.prototype;
    _proto3.format = function format(e, t, n) {
      return t.cmdFormatter(this.cmdStr, rn(e, null, t, n));
    };
    _proto3.formatRange = function formatRange(e, t, n, r) {
      return n.cmdFormatter(this.cmdStr, rn(e, t, n, r));
    };
    return sn;
  }();
  var on = /*#__PURE__*/function () {
    function on(e) {
      this.func = e;
    }

    var _proto4 = on.prototype;
    _proto4.format = function format(e, t, n) {
      return this.func(rn(e, null, t, n));
    };
    _proto4.formatRange = function formatRange(e, t, n, r) {
      return this.func(rn(e, t, n, r));
    };
    return on;
  }();

  function an(e) {
    return "object" == typeof e && e ? new en(e) : "string" == typeof e ? new sn(e) : "function" == typeof e ? new on(e) : null;
  }

  var ln = {
        navLinkDayClick: yn,
        navLinkWeekClick: yn,
        duration: ft,
        bootstrapFontAwesome: yn,
        buttonIcons: yn,
        customButtons: yn,
        defaultAllDayEventDuration: ft,
        defaultTimedEventDuration: ft,
        nextDayThreshold: ft,
        scrollTime: ft,
        scrollTimeReset: Boolean,
        slotMinTime: ft,
        slotMaxTime: ft,
        dayPopoverFormat: an,
        slotDuration: ft,
        snapDuration: ft,
        headerToolbar: yn,
        footerToolbar: yn,
        defaultRangeSeparator: String,
        titleRangeSeparator: String,
        forceEventDuration: Boolean,
        dayHeaders: Boolean,
        dayHeaderFormat: an,
        dayHeaderClassNames: yn,
        dayHeaderContent: yn,
        dayHeaderDidMount: yn,
        dayHeaderWillUnmount: yn,
        dayCellClassNames: yn,
        dayCellContent: yn,
        dayCellDidMount: yn,
        dayCellWillUnmount: yn,
        initialView: String,
        aspectRatio: Number,
        weekends: Boolean,
        weekNumberCalculation: yn,
        weekNumbers: Boolean,
        weekNumberClassNames: yn,
        weekNumberContent: yn,
        weekNumberDidMount: yn,
        weekNumberWillUnmount: yn,
        editable: Boolean,
        viewClassNames: yn,
        viewDidMount: yn,
        viewWillUnmount: yn,
        nowIndicator: Boolean,
        nowIndicatorSnap: yn,
        nowIndicatorClassNames: yn,
        nowIndicatorContent: yn,
        nowIndicatorDidMount: yn,
        nowIndicatorWillUnmount: yn,
        showNonCurrentDates: Boolean,
        lazyFetching: Boolean,
        startParam: String,
        endParam: String,
        timeZoneParam: String,
        timeZone: String,
        locales: yn,
        locale: yn,
        themeSystem: String,
        dragRevertDuration: Number,
        dragScroll: Boolean,
        allDayMaintainDuration: Boolean,
        unselectAuto: Boolean,
        dropAccept: yn,
        eventOrder: nt,
        eventOrderStrict: Boolean,
        handleWindowResize: Boolean,
        windowResizeDelay: Number,
        longPressDelay: Number,
        eventDragMinDistance: Number,
        expandRows: Boolean,
        height: yn,
        contentHeight: yn,
        direction: String,
        weekNumberFormat: an,
        eventResizableFromStart: Boolean,
        displayEventTime: Boolean,
        displayEventEnd: Boolean,
        weekText: String,
        weekTextLong: String,
        progressiveEventRendering: Boolean,
        businessHours: yn,
        initialDate: yn,
        now: yn,
        eventDataTransform: yn,
        stickyHeaderDates: yn,
        stickyFooterScrollbar: yn,
        viewHeight: yn,
        defaultAllDay: Boolean,
        eventSourceFailure: yn,
        eventSourceSuccess: yn,
        eventDisplay: String,
        eventStartEditable: Boolean,
        eventDurationEditable: Boolean,
        eventOverlap: yn,
        eventConstraint: yn,
        eventAllow: yn,
        eventBackgroundColor: String,
        eventBorderColor: String,
        eventTextColor: String,
        eventColor: String,
        eventClassNames: yn,
        eventContent: yn,
        eventDidMount: yn,
        eventWillUnmount: yn,
        selectConstraint: yn,
        selectOverlap: yn,
        selectAllow: yn,
        droppable: Boolean,
        unselectCancel: String,
        slotLabelFormat: yn,
        slotLaneClassNames: yn,
        slotLaneContent: yn,
        slotLaneDidMount: yn,
        slotLaneWillUnmount: yn,
        slotLabelClassNames: yn,
        slotLabelContent: yn,
        slotLabelDidMount: yn,
        slotLabelWillUnmount: yn,
        dayMaxEvents: yn,
        dayMaxEventRows: yn,
        dayMinWidth: Number,
        slotLabelInterval: ft,
        allDayText: String,
        allDayClassNames: yn,
        allDayContent: yn,
        allDayDidMount: yn,
        allDayWillUnmount: yn,
        slotMinWidth: Number,
        navLinks: Boolean,
        eventTimeFormat: an,
        rerenderDelay: Number,
        moreLinkText: yn,
        moreLinkHint: yn,
        selectMinDistance: Number,
        selectable: Boolean,
        selectLongPressDelay: Number,
        eventLongPressDelay: Number,
        selectMirror: Boolean,
        eventMaxStack: Number,
        eventMinHeight: Number,
        eventMinWidth: Number,
        eventShortHeight: Number,
        slotEventOverlap: Boolean,
        plugins: yn,
        firstDay: Number,
        dayCount: Number,
        dateAlignment: String,
        dateIncrement: ft,
        hiddenDays: yn,
        fixedWeekCount: Boolean,
        validRange: yn,
        visibleRange: yn,
        titleFormat: yn,
        eventInteractive: Boolean,
        noEventsText: String,
        viewHint: yn,
        navLinkHint: yn,
        closeHint: String,
        timeHint: String,
        eventHint: String,
        moreLinkClick: yn,
        moreLinkClassNames: yn,
        moreLinkContent: yn,
        moreLinkDidMount: yn,
        moreLinkWillUnmount: yn,
        monthStartFormat: an,
        handleCustomRendering: yn,
        customRenderingMetaMap: yn,
        customRenderingReplaces: Boolean
      },
      cn = {
        eventDisplay: "auto",
        defaultRangeSeparator: " - ",
        titleRangeSeparator: " – ",
        defaultTimedEventDuration: "01:00:00",
        defaultAllDayEventDuration: {
          day: 1
        },
        forceEventDuration: !1,
        nextDayThreshold: "00:00:00",
        dayHeaders: !0,
        initialView: "",
        aspectRatio: 1.35,
        headerToolbar: {
          start: "title",
          center: "",
          end: "today prev,next"
        },
        weekends: !0,
        weekNumbers: !1,
        weekNumberCalculation: "local",
        editable: !1,
        nowIndicator: !1,
        scrollTime: "06:00:00",
        scrollTimeReset: !0,
        slotMinTime: "00:00:00",
        slotMaxTime: "24:00:00",
        showNonCurrentDates: !0,
        lazyFetching: !0,
        startParam: "start",
        endParam: "end",
        timeZoneParam: "timeZone",
        timeZone: "local",
        locales: [],
        locale: "",
        themeSystem: "standard",
        dragRevertDuration: 500,
        dragScroll: !0,
        allDayMaintainDuration: !1,
        unselectAuto: !0,
        dropAccept: "*",
        eventOrder: "start,-duration,allDay,title",
        dayPopoverFormat: {
          month: "long",
          day: "numeric",
          year: "numeric"
        },
        handleWindowResize: !0,
        windowResizeDelay: 100,
        longPressDelay: 1e3,
        eventDragMinDistance: 5,
        expandRows: !1,
        navLinks: !1,
        selectable: !1,
        eventMinHeight: 15,
        eventMinWidth: 30,
        eventShortHeight: 30,
        monthStartFormat: {
          month: "long",
          day: "numeric"
        },
        nowIndicatorSnap: "auto"
      },
      dn = {
        datesSet: yn,
        eventsSet: yn,
        eventAdd: yn,
        eventChange: yn,
        eventRemove: yn,
        windowResize: yn,
        eventClick: yn,
        eventMouseEnter: yn,
        eventMouseLeave: yn,
        select: yn,
        unselect: yn,
        loading: yn,
        _unmount: yn,
        _beforeprint: yn,
        _afterprint: yn,
        _noEventDrop: yn,
        _noEventResize: yn,
        _resize: yn,
        _scrollRequest: yn
      },
      un = {
        buttonText: yn,
        buttonHints: yn,
        views: yn,
        plugins: yn,
        initialEvents: yn,
        events: yn,
        eventSources: yn
      },
      hn = {
        headerToolbar: fn,
        footerToolbar: fn,
        buttonText: fn,
        buttonHints: fn,
        buttonIcons: fn,
        dateIncrement: fn,
        plugins: gn,
        events: gn,
        eventSources: gn,
        resources: gn
      };

  function fn(e, t) {
    return "object" == typeof e && "object" == typeof t && e && t ? Cn(e, t) : e === t;
  }

  function gn(e, t) {
    return Array.isArray(e) && Array.isArray(t) ? St(e, t) : e === t;
  }

  var pn = {
    type: String,
    component: yn,
    buttonText: String,
    buttonTextKey: String,
    dateProfileGeneratorClass: yn,
    usesMinMaxTime: Boolean,
    classNames: yn,
    content: yn,
    didMount: yn,
    willUnmount: yn
  };

  function mn(e) {
    return En(e, hn);
  }

  function vn(e, t) {
    var n = {},
        r = {};
    for (var _r8 in t) _r8 in e && (n[_r8] = t[_r8](e[_r8]));
    for (var _n5 in e) _n5 in t || (r[_n5] = e[_n5]);
    return {
      refined: n,
      extra: r
    };
  }

  function yn(e) {
    return e;
  }

  var bn = Object.prototype.hasOwnProperty;

  function En(e, t) {
    var n = {};
    if (t) for (var _r9 in t) if (t[_r9] === fn) {
      var _t5 = [];
      for (var _i7 = e.length - 1; _i7 >= 0; _i7 -= 1) {
        var _s3 = e[_i7][_r9];
        if ("object" == typeof _s3 && _s3) _t5.unshift(_s3); else if (void 0 !== _s3) {
          n[_r9] = _s3;
          break;
        }
      }
      _t5.length && (n[_r9] = En(_t5));
    }
    for (var _t6 = e.length - 1; _t6 >= 0; _t6 -= 1) {
      var _r0 = e[_t6];
      for (var _e6 in _r0) _e6 in n || (n[_e6] = _r0[_e6]);
    }
    return n;
  }

  function Sn(e, t) {
    var n = {};
    for (var _r1 in e) t(e[_r1], _r1) && (n[_r1] = e[_r1]);
    return n;
  }

  function An(e, t) {
    var n = {};
    for (var _r10 in e) n[_r10] = t(e[_r10], _r10);
    return n;
  }

  function Dn(e) {
    var t = {};
    for (var _iterator2 = _createForOfIteratorHelperLoose(e), _step2; !(_step2 = _iterator2()).done;) {
      var _n6 = _step2.value;
      t[_n6] = !0;
    }
    return t;
  }

  function wn(e) {
    var t = [];
    for (var _n7 in e) t.push(e[_n7]);
    return t;
  }

  function Cn(e, t) {
    if (e === t) return !0;
    for (var _n8 in e) if (bn.call(e, _n8) && !(_n8 in t)) return !1;
    for (var _n9 in t) if (bn.call(t, _n9) && e[_n9] !== t[_n9]) return !1;
    return !0;
  }

  var Rn = /^on[A-Z]/;

  function xn(e, t, n) {
    if (n === void 0) {
      n = {};
    }
    if (e === t) return !0;
    for (var _r11 in t) if (!(_r11 in e) || !_n(e[_r11], t[_r11], n[_r11])) return !1;
    for (var _n0 in e) if (!(_n0 in t)) return !1;
    return !0;
  }

  function _n(e, t, n) {
    return e === t || !0 === n || !!n && n(e, t);
  }

  function Tn(e, t, n, r) {
    if (t === void 0) {
      t = 0;
    }
    if (r === void 0) {
      r = 1;
    }
    var i = [];
    null == n && (n = Object.keys(e).length);
    for (var _s4 = t; _s4 < n; _s4 += r) {
      var _t7 = e[_s4];
      void 0 !== _t7 && i.push(_t7);
    }
    return i;
  }

  var kn = {};
  var Mn, In;
  Mn = "gregory", In = /*#__PURE__*/function () {
    function In() {
    }

    var _proto5 = In.prototype;
    _proto5.getMarkerYear = function getMarkerYear(e) {
      return e.getUTCFullYear();
    };
    _proto5.getMarkerMonth = function getMarkerMonth(e) {
      return e.getUTCMonth();
    };
    _proto5.getMarkerDay = function getMarkerDay(e) {
      return e.getUTCDate();
    };
    _proto5.arrayToMarker = function arrayToMarker(e) {
      return Bt(e);
    };
    _proto5.markerToArray = function markerToArray(e) {
      return Ht(e);
    };
    return In;
  }(), kn[Mn] = In;
  var On = /^\s*(\d{4})(-?(\d{2})(-?(\d{2})([T ](\d{2}):?(\d{2})(:?(\d{2})(\.(\d+))?)?(Z|(([-+])(\d{2})(:?(\d{2}))?))?)?)?)?$/;

  function Nn(e) {
    var t = On.exec(e);
    if (t) {
      var _e7 = new Date(Date.UTC(Number(t[1]), t[3] ? Number(t[3]) - 1 : 0, Number(t[5] || 1), Number(t[7] || 0), Number(t[8] || 0), Number(t[10] || 0), t[12] ? 1e3 * Number("0." + t[12]) : 0));
      if (jt(_e7)) {
        var _n1 = null;
        return t[13] && (_n1 = ("-" === t[15] ? -1 : 1) * (60 * Number(t[16] || 0) + Number(t[18] || 0))), {
          marker: _e7,
          isTimeUnspecified: !t[6],
          timeZoneOffset: _n1
        };
      }
    }
    return null;
  }

  var Pn = /*#__PURE__*/function () {
    function Pn(e) {
      var t = this.timeZone = e.timeZone,
          n = "local" !== t && "UTC" !== t;
      e.namedTimeZoneImpl && n && (this.namedTimeZoneImpl = new e.namedTimeZoneImpl(t)), this.canComputeOffset = Boolean(!n || this.namedTimeZoneImpl), this.calendarSystem = function (e) {
        return new kn[e]();
      }(e.calendarSystem), this.locale = e.locale, this.weekDow = e.locale.week.dow, this.weekDoy = e.locale.week.doy, "ISO" === e.weekNumberCalculation && (this.weekDow = 1, this.weekDoy = 4), "number" == typeof e.firstDay && (this.weekDow = e.firstDay), "function" == typeof e.weekNumberCalculation && (this.weekNumberFunc = e.weekNumberCalculation), this.weekText = null != e.weekText ? e.weekText : e.locale.options.weekText, this.weekTextLong = (null != e.weekTextLong ? e.weekTextLong : e.locale.options.weekTextLong) || this.weekText, this.cmdFormatter = e.cmdFormatter, this.defaultSeparator = e.defaultSeparator;
    }

    var _proto6 = Pn.prototype;
    _proto6.createMarker = function createMarker(e) {
      var t = this.createMarkerMeta(e);
      return null === t ? null : t.marker;
    };
    _proto6.createNowMarker = function createNowMarker() {
      return this.canComputeOffset ? this.timestampToMarker(new Date().valueOf()) : Bt(Nt(new Date()));
    };
    _proto6.createMarkerMeta = function createMarkerMeta(e) {
      if ("string" == typeof e) return this.parse(e);
      var t = null;
      return "number" == typeof e ? t = this.timestampToMarker(e) : e instanceof Date ? (e = e.valueOf(), isNaN(e) || (t = this.timestampToMarker(e))) : Array.isArray(e) && (t = Bt(e)), null !== t && jt(t) ? {
        marker: t,
        isTimeUnspecified: !1,
        forcedTzo: null
      } : null;
    };
    _proto6.parse = function parse(e) {
      var t = Nn(e);
      if (null === t) return null;
      var n = t.marker,
          r = null;
      return null !== t.timeZoneOffset && (this.canComputeOffset ? n = this.timestampToMarker(n.valueOf() - 60 * t.timeZoneOffset * 1e3) : r = t.timeZoneOffset), {
        marker: n,
        isTimeUnspecified: t.isTimeUnspecified,
        forcedTzo: r
      };
    };
    _proto6.getYear = function getYear(e) {
      return this.calendarSystem.getMarkerYear(e);
    };
    _proto6.getMonth = function getMonth(e) {
      return this.calendarSystem.getMarkerMonth(e);
    };
    _proto6.getDay = function getDay(e) {
      return this.calendarSystem.getMarkerDay(e);
    };
    _proto6.add = function add(e, t) {
      var n = this.calendarSystem.markerToArray(e);
      return n[0] += t.years, n[1] += t.months, n[2] += t.days, n[6] += t.milliseconds, this.calendarSystem.arrayToMarker(n);
    };
    _proto6.subtract = function subtract(e, t) {
      var n = this.calendarSystem.markerToArray(e);
      return n[0] -= t.years, n[1] -= t.months, n[2] -= t.days, n[6] -= t.milliseconds, this.calendarSystem.arrayToMarker(n);
    };
    _proto6.addYears = function addYears(e, t) {
      var n = this.calendarSystem.markerToArray(e);
      return n[0] += t, this.calendarSystem.arrayToMarker(n);
    };
    _proto6.addMonths = function addMonths(e, t) {
      var n = this.calendarSystem.markerToArray(e);
      return n[1] += t, this.calendarSystem.arrayToMarker(n);
    };
    _proto6.diffWholeYears = function diffWholeYears(e, t) {
      var n = this.calendarSystem;
      return zt(e) === zt(t) && n.getMarkerDay(e) === n.getMarkerDay(t) && n.getMarkerMonth(e) === n.getMarkerMonth(t) ? n.getMarkerYear(t) - n.getMarkerYear(e) : null;
    };
    _proto6.diffWholeMonths = function diffWholeMonths(e, t) {
      var n = this.calendarSystem;
      return zt(e) === zt(t) && n.getMarkerDay(e) === n.getMarkerDay(t) ? n.getMarkerMonth(t) - n.getMarkerMonth(e) + 12 * (n.getMarkerYear(t) - n.getMarkerYear(e)) : null;
    };
    _proto6.greatestWholeUnit = function greatestWholeUnit(e, t) {
      var n = this.diffWholeYears(e, t);
      return null !== n ? {
        unit: "year",
        value: n
      } : (n = this.diffWholeMonths(e, t), null !== n ? {
        unit: "month",
        value: n
      } : (n = Tt(e, t), null !== n ? {
        unit: "week",
        value: n
      } : (n = kt(e, t), null !== n ? {
        unit: "day",
        value: n
      } : (n = function (e, t) {
        return (t.valueOf() - e.valueOf()) / 36e5;
      }(e, t), ct(n) ? {
        unit: "hour",
        value: n
      } : (n = function (e, t) {
        return (t.valueOf() - e.valueOf()) / 6e4;
      }(e, t), ct(n) ? {
        unit: "minute",
        value: n
      } : (n = function (e, t) {
        return (t.valueOf() - e.valueOf()) / 1e3;
      }(e, t), ct(n) ? {
        unit: "second",
        value: n
      } : {
        unit: "millisecond",
        value: t.valueOf() - e.valueOf()
      }))))));
    };
    _proto6.countDurationsBetween = function countDurationsBetween(e, t, n) {
      var r;
      return n.years && (r = this.diffWholeYears(e, t), null !== r) ? r / (vt(n) / 365) : n.months && (r = this.diffWholeMonths(e, t), null !== r) ? r / function (e) {
        return vt(e) / 30;
      }(n) : n.days && (r = kt(e, t), null !== r) ? r / vt(n) : (t.valueOf() - e.valueOf()) / yt(n);
    };
    _proto6.startOf = function startOf(e, t) {
      return "year" === t ? this.startOfYear(e) : "month" === t ? this.startOfMonth(e) : "week" === t ? this.startOfWeek(e) : "day" === t ? Mt(e) : "hour" === t ? function (e) {
        return Bt([e.getUTCFullYear(), e.getUTCMonth(), e.getUTCDate(), e.getUTCHours()]);
      }(e) : "minute" === t ? function (e) {
        return Bt([e.getUTCFullYear(), e.getUTCMonth(), e.getUTCDate(), e.getUTCHours(), e.getUTCMinutes()]);
      }(e) : "second" === t ? function (e) {
        return Bt([e.getUTCFullYear(), e.getUTCMonth(), e.getUTCDate(), e.getUTCHours(), e.getUTCMinutes(), e.getUTCSeconds()]);
      }(e) : null;
    };
    _proto6.startOfYear = function startOfYear(e) {
      return this.calendarSystem.arrayToMarker([this.calendarSystem.getMarkerYear(e)]);
    };
    _proto6.startOfMonth = function startOfMonth(e) {
      return this.calendarSystem.arrayToMarker([this.calendarSystem.getMarkerYear(e), this.calendarSystem.getMarkerMonth(e)]);
    };
    _proto6.startOfWeek = function startOfWeek(e) {
      return this.calendarSystem.arrayToMarker([this.calendarSystem.getMarkerYear(e), this.calendarSystem.getMarkerMonth(e), e.getUTCDate() - (e.getUTCDay() - this.weekDow + 7) % 7]);
    };
    _proto6.computeWeekNumber = function computeWeekNumber(e) {
      return this.weekNumberFunc ? this.weekNumberFunc(this.toDate(e)) : function (e, t, n) {
        var r = e.getUTCFullYear(),
            i = It(e, r, t, n);
        if (i < 1) return It(e, r - 1, t, n);
        var s = It(e, r + 1, t, n);
        return s >= 1 ? Math.min(i, s) : i;
      }(e, this.weekDow, this.weekDoy);
    };
    _proto6.format = function format(e, t, n) {
      if (n === void 0) {
        n = {};
      }
      return t.format({
        marker: e,
        timeZoneOffset: null != n.forcedTzo ? n.forcedTzo : this.offsetForMarker(e)
      }, this);
    };
    _proto6.formatRange = function formatRange(e, t, n, r) {
      if (r === void 0) {
        r = {};
      }
      return r.isEndExclusive && (t = Ct(t, -1)), n.formatRange({
        marker: e,
        timeZoneOffset: null != r.forcedStartTzo ? r.forcedStartTzo : this.offsetForMarker(e)
      }, {
        marker: t,
        timeZoneOffset: null != r.forcedEndTzo ? r.forcedEndTzo : this.offsetForMarker(t)
      }, this, r.defaultSeparator);
    };
    _proto6.formatIso = function formatIso(e, t) {
      if (t === void 0) {
        t = {};
      }
      var n = null;
      return t.omitTimeZoneOffset || (n = null != t.forcedTzo ? t.forcedTzo : this.offsetForMarker(e)), Ut(e, n, t.omitTime);
    };
    _proto6.timestampToMarker = function timestampToMarker(e) {
      return "local" === this.timeZone ? Bt(Nt(new Date(e))) : "UTC" !== this.timeZone && this.namedTimeZoneImpl ? Bt(this.namedTimeZoneImpl.timestampToArray(e)) : new Date(e);
    };
    _proto6.offsetForMarker = function offsetForMarker(e) {
      return "local" === this.timeZone ? -Pt(Ht(e)).getTimezoneOffset() : "UTC" === this.timeZone ? 0 : this.namedTimeZoneImpl ? this.namedTimeZoneImpl.offsetForArray(Ht(e)) : null;
    };
    _proto6.toDate = function toDate(e, t) {
      return "local" === this.timeZone ? Pt(Ht(e)) : "UTC" === this.timeZone ? new Date(e.valueOf()) : this.namedTimeZoneImpl ? new Date(e.valueOf() - 1e3 * this.namedTimeZoneImpl.offsetForArray(Ht(e)) * 60) : new Date(e.valueOf() - (t || 0));
    };
    return Pn;
  }();
  var Hn = /*#__PURE__*/function () {
    function Hn(e) {
      this.iconOverrideOption && this.setIconOverride(e[this.iconOverrideOption]);
    }

    var _proto7 = Hn.prototype;
    _proto7.setIconOverride = function setIconOverride(e) {
      var t, n;
      if ("object" == typeof e && e) {
        for (n in t = Object.assign({}, this.iconClasses), e) t[n] = this.applyIconOverridePrefix(e[n]);
        this.iconClasses = t;
      } else !1 === e && (this.iconClasses = {});
    };
    _proto7.applyIconOverridePrefix = function applyIconOverridePrefix(e) {
      var t = this.iconOverridePrefix;
      return t && 0 !== e.indexOf(t) && (e = t + e), e;
    };
    _proto7.getClass = function getClass(e) {
      return this.classes[e] || "";
    };
    _proto7.getIconClass = function getIconClass(e, t) {
      var n;
      return n = t && this.rtlIconClasses && this.rtlIconClasses[e] || this.iconClasses[e], n ? this.baseIconClass + " " + n : "";
    };
    _proto7.getCustomButtonIconClass = function getCustomButtonIconClass(e) {
      var t;
      return this.iconOverrideCustomButtonOption && (t = e[this.iconOverrideCustomButtonOption], t) ? this.baseIconClass + " " + this.applyIconOverridePrefix(t) : "";
    };
    return Hn;
  }();

  function Bn(e) {
    e();
    var t = n.debounceRendering,
        r = [];
    for (n.debounceRendering = function (e) {
      r.push(e);
    }, U(p(jn, {}), document.createElement("div")); r.length;) r.shift()();
    n.debounceRendering = t;
  }

  Hn.prototype.classes = {}, Hn.prototype.iconClasses = {}, Hn.prototype.baseIconClass = "", Hn.prototype.iconOverridePrefix = "";
  var jn = /*#__PURE__*/function (_D) {
    function jn() {
      return _D.apply(this, arguments) || this;
    }

    _inheritsLoose(jn, _D);
    var _proto8 = jn.prototype;
    _proto8.render = function render() {
      return p("div", {});
    };
    _proto8.componentDidMount = function componentDidMount() {
      this.setState({});
    };
    return jn;
  }(D);

  function zn(e) {
    var t = function (e, t) {
          var n = {
            __c: t = "__cC" + c++,
            __: e,
            Consumer: function Consumer(e, t) {
              return e.children(t);
            },
            Provider: function Provider(e) {
              var n, r;
              return this.getChildContext || (n = [], (r = {})[t] = this, this.getChildContext = function () {
                return r;
              }, this.shouldComponentUpdate = function (e) {
                this.props.value !== e.value && n.some(function (e) {
                  e.__e = !0, x(e);
                });
              }, this.sub = function (e) {
                n.push(e);
                var t = e.componentWillUnmount;
                e.componentWillUnmount = function () {
                  n.splice(n.indexOf(e), 1), t && t.call(e);
                };
              }), e.children;
            }
          };
          return n.Provider.__ = n.Consumer.contextType = n;
        }(e),
        n = t.Provider;
    return t.Provider = function () {
      var _this2 = this;
      var e = !this.getChildContext,
          t = n.apply(this, arguments);
      if (e) {
        var _e8 = [];
        this.shouldComponentUpdate = function (t) {
          _this2.props.value !== t.value && _e8.forEach(function (e) {
            e.context = t.value, e.forceUpdate();
          });
        }, this.sub = function (t) {
          _e8.push(t);
          var n = t.componentWillUnmount;
          t.componentWillUnmount = function () {
            _e8.splice(_e8.indexOf(t), 1), n && n.call(t);
          };
        };
      }
      return t;
    }, t;
  }

  var Un = /*#__PURE__*/function () {
    function Un(e, t, n, r) {
      var _this3 = this;
      this.execFunc = e, this.emitter = t, this.scrollTime = n, this.scrollTimeReset = r, this.handleScrollRequest = function (e) {
        _this3.queuedRequest = Object.assign({}, _this3.queuedRequest || {}, e), _this3.drain();
      }, t.on("_scrollRequest", this.handleScrollRequest), this.fireInitialScroll();
    }

    var _proto9 = Un.prototype;
    _proto9.detach = function detach() {
      this.emitter.off("_scrollRequest", this.handleScrollRequest);
    };
    _proto9.update = function update(e) {
      e && this.scrollTimeReset ? this.fireInitialScroll() : this.drain();
    };
    _proto9.fireInitialScroll = function fireInitialScroll() {
      this.handleScrollRequest({
        time: this.scrollTime
      });
    };
    _proto9.drain = function drain() {
      this.queuedRequest && this.execFunc(this.queuedRequest) && (this.queuedRequest = null);
    };
    return Un;
  }();
  var Ln = zn({});

  function Wn(e, t, n, r, i, s, o, a, l, c, d, u, h, f) {
    return {
      dateEnv: i,
      nowManager: s,
      options: n,
      pluginHooks: a,
      emitter: d,
      dispatch: l,
      getCurrentData: c,
      calendarApi: u,
      viewSpec: e,
      viewApi: t,
      dateProfileGenerator: r,
      theme: o,
      isRtl: "rtl" === n.direction,
      addResizeHandler: function addResizeHandler(e) {
        d.on("_resize", e);
      },
      removeResizeHandler: function removeResizeHandler(e) {
        d.off("_resize", e);
      },
      createScrollResponder: function createScrollResponder(e) {
        return new Un(e, d, ft(n.scrollTime), n.scrollTimeReset);
      },
      registerInteractiveComponent: h,
      unregisterInteractiveComponent: f
    };
  }

  var Fn = /*#__PURE__*/function (_D2) {
    function Fn() {
      return _D2.apply(this, arguments) || this;
    }

    _inheritsLoose(Fn, _D2);
    var _proto0 = Fn.prototype;
    _proto0.shouldComponentUpdate = function shouldComponentUpdate(e, t) {
      return !xn(this.props, e, this.propEquality) || !xn(this.state, t, this.stateEquality);
    };
    _proto0.safeSetState = function safeSetState(e) {
      xn(this.state, Object.assign(Object.assign({}, this.state), e), this.stateEquality) || this.setState(e);
    };
    return Fn;
  }(D);
  Fn.addPropsEquality = function (e) {
    var t = Object.create(this.prototype.propEquality);
    Object.assign(t, e), this.prototype.propEquality = t;
  }, Fn.addStateEquality = function (e) {
    var t = Object.create(this.prototype.stateEquality);
    Object.assign(t, e), this.prototype.stateEquality = t;
  }, Fn.contextType = Ln, Fn.prototype.propEquality = {}, Fn.prototype.stateEquality = {};
  var Vn = /*#__PURE__*/function (_Fn) {
    function Vn() {
      return _Fn.apply(this, arguments) || this;
    }

    _inheritsLoose(Vn, _Fn);
    return Vn;
  }(Fn);

  function Gn(e, t) {
    "function" == typeof e ? e(t) : e && (e.current = t);
  }

  Vn.contextType = Ln;
  var Qn = /*#__PURE__*/function (_Vn) {
    function Qn() {
      var _this4;
      _this4 = _Vn.apply(this, arguments) || this, _this4.id = Ze(), _this4.queuedDomNodes = [], _this4.currentDomNodes = [], _this4.handleEl = function (e) {
        var t = _this4.context.options,
            n = _this4.props.generatorName;
        t.customRenderingReplaces && qn(n, t) || _this4.updateElRef(e);
      }, _this4.updateElRef = function (e) {
        _this4.props.elRef && Gn(_this4.props.elRef, e);
      };
      return _this4;
    }

    _inheritsLoose(Qn, _Vn);
    var _proto1 = Qn.prototype;
    _proto1.render = function render() {
      var e = this.props,
          t = this.context,
          n = t.options,
          r = e.customGenerator,
          s = e.defaultGenerator,
          o = e.renderProps,
          a = Yn(e, [], this.handleEl);
      var l,
          c,
          d = !1,
          u = [];
      if (null != r) {
        var _e9 = "function" == typeof r ? r(o, p) : r;
        if (!0 === _e9) d = !0; else {
          var _t8 = _e9 && "object" == typeof _e9;
          _t8 && "html" in _e9 ? a.dangerouslySetInnerHTML = {
            __html: _e9.html
          } : _t8 && "domNodes" in _e9 ? u = Array.prototype.slice.call(_e9.domNodes) : (_t8 ? i(_e9) : "function" != typeof _e9) ? l = _e9 : c = _e9;
        }
      } else d = !qn(e.generatorName, n);
      return d && s && (l = s(o)), this.queuedDomNodes = u, this.currentGeneratorMeta = c, p(e.elTag, a, l);
    };
    _proto1.componentDidMount = function componentDidMount() {
      this.applyQueueudDomNodes(), this.triggerCustomRendering(!0);
    };
    _proto1.componentDidUpdate = function componentDidUpdate() {
      this.applyQueueudDomNodes(), this.triggerCustomRendering(!0);
    };
    _proto1.componentWillUnmount = function componentWillUnmount() {
      this.triggerCustomRendering(!1);
    };
    _proto1.triggerCustomRendering = function triggerCustomRendering(e) {
      var t;
      var n = this.props,
          r = this.context,
          _r$options = r.options,
          i = _r$options.handleCustomRendering,
          s = _r$options.customRenderingMetaMap;
      if (i) {
        var _r12 = null !== (t = this.currentGeneratorMeta) && void 0 !== t ? t : null == s ? void 0 : s[n.generatorName];
        _r12 && i(Object.assign(Object.assign({
          id: this.id,
          isActive: e,
          containerEl: this.base,
          reportNewContainerEl: this.updateElRef,
          generatorMeta: _r12
        }, n), {
          elClasses: (n.elClasses || []).filter(Zn)
        }));
      }
    };
    _proto1.applyQueueudDomNodes = function applyQueueudDomNodes() {
      var e = this.queuedDomNodes,
          t = this.currentDomNodes,
          n = this.base;
      if (!St(e, t)) {
        t.forEach(Ie);
        for (var _iterator3 = _createForOfIteratorHelperLoose(e), _step3; !(_step3 = _iterator3()).done;) {
          var _t9 = _step3.value;
          n.appendChild(_t9);
        }
        this.currentDomNodes = e;
      }
    };
    return Qn;
  }(Vn);

  function qn(e, t) {
    var n;
    return Boolean(t.handleCustomRendering && e && (null === (n = t.customRenderingMetaMap) || void 0 === n ? void 0 : n[e]));
  }

  function Yn(e, t, n) {
    var r = Object.assign(Object.assign({}, e.elAttrs), {
      ref: n
    });
    return (e.elClasses || t) && (r.className = (e.elClasses || []).concat(t || []).concat(r.className || []).filter(Boolean).join(" ")), e.elStyle && (r.style = e.elStyle), r;
  }

  function Zn(e) {
    return Boolean(e);
  }

  Qn.addPropsEquality({
    elClasses: St,
    elStyle: Cn,
    elAttrs: function elAttrs(e, t) {
      var n = function (e, t) {
        var n = [];
        for (var _r13 in e) bn.call(e, _r13) && (_r13 in t || n.push(_r13));
        for (var _r14 in t) bn.call(t, _r14) && e[_r14] !== t[_r14] && n.push(_r14);
        return n;
      }(e, t);
      for (var _iterator4 = _createForOfIteratorHelperLoose(n), _step4; !(_step4 = _iterator4()).done;) {
        var _e0 = _step4.value;
        if (!Rn.test(_e0)) return !1;
      }
      return !0;
    },
    renderProps: Cn
  });
  var Xn = zn(0);
  var $n = /*#__PURE__*/function (_D3) {
    function $n() {
      var _this5;
      _this5 = _D3.apply(this, arguments) || this, _this5.InnerContent = Jn.bind(void 0, _assertThisInitialized(_this5)), _this5.handleEl = function (e) {
        _this5.el = e, _this5.props.elRef && (Gn(_this5.props.elRef, e), e && _this5.didMountMisfire && _this5.componentDidMount());
      };
      return _this5;
    }

    _inheritsLoose($n, _D3);
    var _proto10 = $n.prototype;
    _proto10.render = function render() {
      var e = this.props,
          t = function (e, t) {
            var n = "function" == typeof e ? e(t) : e || [];
            return "string" == typeof n ? [n] : n;
          }(e.classNameGenerator, e.renderProps);
      if (e.children) {
        var _n10 = Yn(e, t, this.handleEl),
            _r15 = e.children(this.InnerContent, e.renderProps, _n10);
        return e.elTag ? p(e.elTag, _n10, _r15) : _r15;
      }
      return p(Qn, Object.assign(Object.assign({}, e), {
        elRef: this.handleEl,
        elTag: e.elTag || "div",
        elClasses: (e.elClasses || []).concat(t),
        renderId: this.context
      }));
    };
    _proto10.componentDidMount = function componentDidMount() {
      var e, t;
      this.el ? null === (t = (e = this.props).didMount) || void 0 === t || t.call(e, Object.assign(Object.assign({}, this.props.renderProps), {
        el: this.el
      })) : this.didMountMisfire = !0;
    };
    _proto10.componentWillUnmount = function componentWillUnmount() {
      var e, t;
      null === (t = (e = this.props).willUnmount) || void 0 === t || t.call(e, Object.assign(Object.assign({}, this.props.renderProps), {
        el: this.el
      }));
    };
    return $n;
  }(D);

  function Jn(e, t) {
    var n = e.props;
    return p(Qn, Object.assign({
      renderProps: n.renderProps,
      generatorName: n.generatorName,
      customGenerator: n.customGenerator,
      defaultGenerator: n.defaultGenerator,
      renderId: e.context
    }, t));
  }

  $n.contextType = Xn;
  var Kn = /*#__PURE__*/function (_Vn2) {
    function Kn() {
      return _Vn2.apply(this, arguments) || this;
    }

    _inheritsLoose(Kn, _Vn2);
    var _proto11 = Kn.prototype;
    _proto11.render = function render() {
      var e = this.props,
          t = this.context,
          n = t.options,
          r = {
            view: t.viewApi
          };
      return p($n, {
        elRef: e.elRef,
        elTag: e.elTag || "div",
        elAttrs: e.elAttrs,
        elClasses: [].concat(er(e.viewSpec), e.elClasses || []),
        elStyle: e.elStyle,
        renderProps: r,
        classNameGenerator: n.viewClassNames,
        generatorName: void 0,
        didMount: n.viewDidMount,
        willUnmount: n.viewWillUnmount
      }, function () {
        return e.children;
      });
    };
    return Kn;
  }(Vn);

  function er(e) {
    return ["fc-" + e.type + "-view", "fc-view"];
  }

  function tr(e, t) {
    var n,
        r,
        i = [],
        s = t.start;
    for (e.sort(nr), n = 0; n < e.length; n += 1) r = e[n], r.start > s && i.push({
      start: s,
      end: r.start
    }), r.end > s && (s = r.end);
    return s < t.end && i.push({
      start: s,
      end: t.end
    }), i;
  }

  function nr(e, t) {
    return e.start.valueOf() - t.start.valueOf();
  }

  function rr(e, t) {
    var n = e.start,
        r = e.end,
        i = null;
    return null !== t.start && (n = null === n ? t.start : new Date(Math.max(n.valueOf(), t.start.valueOf()))), null != t.end && (r = null === r ? t.end : new Date(Math.min(r.valueOf(), t.end.valueOf()))), (null === n || null === r || n < r) && (i = {
      start: n,
      end: r
    }), i;
  }

  function ir(e, t) {
    return (null === e.start ? null : e.start.valueOf()) === (null === t.start ? null : t.start.valueOf()) && (null === e.end ? null : e.end.valueOf()) === (null === t.end ? null : t.end.valueOf());
  }

  function sr(e, t) {
    return (null === e.end || null === t.start || e.end > t.start) && (null === e.start || null === t.end || e.start < t.end);
  }

  function or(e, t) {
    return (null === e.start || null !== t.start && t.start >= e.start) && (null === e.end || null !== t.end && t.end <= e.end);
  }

  function ar(e, t) {
    return (null === e.start || t >= e.start) && (null === e.end || t < e.end);
  }

  function lr(e) {
    var t = Math.floor(xt(e.start, e.end)) || 1,
        n = Mt(e.start);
    return {
      start: n,
      end: wt(n, t)
    };
  }

  function cr(e, t) {
    if (t === void 0) {
      t = ft(0);
    }
    var n = null,
        r = null;
    if (e.end) {
      r = Mt(e.end);
      var _n11 = e.end.valueOf() - r.valueOf();
      _n11 && _n11 >= yt(t) && (r = wt(r, 1));
    }
    return e.start && (n = Mt(e.start), r && r <= n && (r = wt(n, 1))), {
      start: n,
      end: r
    };
  }

  function dr(e) {
    var t = cr(e);
    return xt(t.start, t.end) > 1;
  }

  function ur(e, t, n, r) {
    return "year" === r ? ft(n.diffWholeYears(e, t), "year") : "month" === r ? ft(n.diffWholeMonths(e, t), "month") : _t(e, t);
  }

  var hr = /*#__PURE__*/function () {
    function hr(e) {
      this.props = e, this.initHiddenDays();
    }

    var _proto12 = hr.prototype;
    _proto12.buildPrev = function buildPrev(e, t, n) {
      var r = this.props.dateEnv,
          i = r.subtract(r.startOf(t, e.currentRangeUnit), e.dateIncrement);
      return this.build(i, -1, n);
    };
    _proto12.buildNext = function buildNext(e, t, n) {
      var r = this.props.dateEnv,
          i = r.add(r.startOf(t, e.currentRangeUnit), e.dateIncrement);
      return this.build(i, 1, n);
    };
    _proto12.build = function build(e, t, n) {
      if (n === void 0) {
        n = !0;
      }
      var r,
          i,
          s,
          o,
          a,
          l,
          c = this.props;
      var d, u;
      return r = this.buildValidRange(), r = this.trimHiddenDays(r), n && (d = e, e = null != (u = r).start && d < u.start ? u.start : null != u.end && d >= u.end ? new Date(u.end.valueOf() - 1) : d), i = this.buildCurrentRangeInfo(e, t), s = /^(year|month|week|day)$/.test(i.unit), o = this.buildRenderRange(this.trimHiddenDays(i.range), i.unit, s), o = this.trimHiddenDays(o), a = o, c.showNonCurrentDates || (a = rr(a, i.range)), a = this.adjustActiveRange(a), a = rr(a, r), l = sr(i.range, r), ar(o, e) || (e = o.start), {
        currentDate: e,
        validRange: r,
        currentRange: i.range,
        currentRangeUnit: i.unit,
        isRangeAllDay: s,
        activeRange: a,
        renderRange: o,
        slotMinTime: c.slotMinTime,
        slotMaxTime: c.slotMaxTime,
        isValid: l,
        dateIncrement: this.buildDateIncrement(i.duration)
      };
    };
    _proto12.buildValidRange = function buildValidRange() {
      var e = this.props.validRangeInput,
          t = "function" == typeof e ? e.call(this.props.calendarApi, this.props.dateEnv.toDate(this.props.nowManager.getDateMarker())) : e;
      return this.refineRange(t) || {
        start: null,
        end: null
      };
    };
    _proto12.buildCurrentRangeInfo = function buildCurrentRangeInfo(e, t) {
      var n,
          r = this.props,
          i = null,
          s = null,
          o = null;
      return r.duration ? (i = r.duration, s = r.durationUnit, o = this.buildRangeFromDuration(e, t, i, s)) : (n = this.props.dayCount) ? (s = "day", o = this.buildRangeFromDayCount(e, t, n)) : (o = this.buildCustomVisibleRange(e)) ? s = r.dateEnv.greatestWholeUnit(o.start, o.end).unit : (i = this.getFallbackDuration(), s = Et(i).unit, o = this.buildRangeFromDuration(e, t, i, s)), {
        duration: i,
        unit: s,
        range: o
      };
    };
    _proto12.getFallbackDuration = function getFallbackDuration() {
      return ft({
        day: 1
      });
    };
    _proto12.adjustActiveRange = function adjustActiveRange(e) {
      var _this$props = this.props,
          t = _this$props.dateEnv,
          n = _this$props.usesMinMaxTime,
          r = _this$props.slotMinTime,
          i = _this$props.slotMaxTime,
          s = e.start,
          o = e.end;
      return n && (vt(r) < 0 && (s = Mt(s), s = t.add(s, r)), vt(i) > 1 && (o = Mt(o), o = wt(o, -1), o = t.add(o, i))), {
        start: s,
        end: o
      };
    };
    _proto12.buildRangeFromDuration = function buildRangeFromDuration(e, t, n, r) {
      var i,
          s,
          o,
          _this$props2 = this.props,
          a = _this$props2.dateEnv,
          l = _this$props2.dateAlignment;
      if (!l) {
        var _e1 = this.props.dateIncrement;
        l = _e1 && yt(_e1) < yt(n) ? Et(_e1).unit : r;
      }

      function c() {
        i = a.startOf(e, l), s = a.add(i, n), o = {
          start: i,
          end: s
        };
      }

      return vt(n) <= 1 && this.isHiddenDay(i) && (i = this.skipHiddenDays(i, t), i = Mt(i)), c(), this.trimHiddenDays(o) || (e = this.skipHiddenDays(e, t), c()), o;
    };
    _proto12.buildRangeFromDayCount = function buildRangeFromDayCount(e, t, n) {
      var r,
          _this$props3 = this.props,
          i = _this$props3.dateEnv,
          s = _this$props3.dateAlignment,
          o = 0,
          a = e;
      s && (a = i.startOf(a, s)), a = Mt(a), a = this.skipHiddenDays(a, t), r = a;
      do {
        r = wt(r, 1), this.isHiddenDay(r) || (o += 1);
      } while (o < n);
      return {
        start: a,
        end: r
      };
    };
    _proto12.buildCustomVisibleRange = function buildCustomVisibleRange(e) {
      var t = this.props,
          n = t.visibleRangeInput,
          r = "function" == typeof n ? n.call(t.calendarApi, t.dateEnv.toDate(e)) : n,
          i = this.refineRange(r);
      return !i || null != i.start && null != i.end ? i : null;
    };
    _proto12.buildRenderRange = function buildRenderRange(e, t, n) {
      return e;
    };
    _proto12.buildDateIncrement = function buildDateIncrement(e) {
      var t,
          n = this.props.dateIncrement;
      return n || ((t = this.props.dateAlignment) ? ft(1, t) : e || ft({
        days: 1
      }));
    };
    _proto12.refineRange = function refineRange(e) {
      if (e) {
        var _t0 = function (e, t) {
          var n = null,
              r = null;
          return e.start && (n = t.createMarker(e.start)), e.end && (r = t.createMarker(e.end)), n || r ? n && r && r < n ? null : {
            start: n,
            end: r
          } : null;
        }(e, this.props.dateEnv);
        return _t0 && (_t0 = cr(_t0)), _t0;
      }
      return null;
    };
    _proto12.initHiddenDays = function initHiddenDays() {
      var e,
          t = this.props.hiddenDays || [],
          n = [],
          r = 0;
      for (!1 === this.props.weekends && t.push(0, 6), e = 0; e < 7; e += 1) (n[e] = -1 !== t.indexOf(e)) || (r += 1);
      if (!r) throw new Error("invalid hiddenDays");
      this.isHiddenDayHash = n;
    };
    _proto12.trimHiddenDays = function trimHiddenDays(e) {
      var t = e.start,
          n = e.end;
      return t && (t = this.skipHiddenDays(t)), n && (n = this.skipHiddenDays(n, -1, !0)), null == t || null == n || t < n ? {
        start: t,
        end: n
      } : null;
    };
    _proto12.isHiddenDay = function isHiddenDay(e) {
      return e instanceof Date && (e = e.getUTCDay()), this.isHiddenDayHash[e];
    };
    _proto12.skipHiddenDays = function skipHiddenDays(e, t, n) {
      if (t === void 0) {
        t = 1;
      }
      if (n === void 0) {
        n = !1;
      }
      for (; this.isHiddenDayHash[(e.getUTCDay() + (n ? t : 0) + 7) % 7];) e = wt(e, t);
      return e;
    };
    return hr;
  }();

  function fr(e, t, n, r) {
    return {
      instanceId: Ze(),
      defId: e,
      range: t,
      forcedStartTzo: null == n ? null : n,
      forcedEndTzo: null == r ? null : r
    };
  }

  function gr(e, t, n) {
    var r = n.dateEnv,
        i = n.pluginHooks,
        s = n.options,
        o = e.defs,
        a = e.instances;
    a = Sn(a, function (e) {
      return !o[e.defId].recurringDef;
    });
    for (var _e10 in o) {
      var _n12 = o[_e10];
      if (_n12.recurringDef) {
        var _o3 = _n12.recurringDef.duration;
        _o3 || (_o3 = _n12.allDay ? s.defaultAllDayEventDuration : s.defaultTimedEventDuration);
        var _l3 = pr(_n12, _o3, t, r, i.recurringTypes);
        for (var _iterator5 = _createForOfIteratorHelperLoose(_l3), _step5; !(_step5 = _iterator5()).done;) {
          var _t1 = _step5.value;
          var _n13 = fr(_e10, {
            start: _t1,
            end: r.add(_t1, _o3)
          });
          a[_n13.instanceId] = _n13;
        }
      }
    }
    return {
      defs: o,
      instances: a
    };
  }

  function pr(e, t, n, r, i) {
    var s = i[e.recurringDef.typeId].expand(e.recurringDef.typeData, {
      start: r.subtract(n.start, t),
      end: n.end
    }, r);
    return e.allDay && (s = s.map(Mt)), s;
  }

  var mr = {
        id: String,
        groupId: String,
        title: String,
        url: String,
        interactive: Boolean
      },
      vr = {
        start: yn,
        end: yn,
        date: yn,
        allDay: Boolean
      },
      yr = Object.assign(Object.assign(Object.assign({}, mr), vr), {
        extendedProps: yn
      });

  function br(e, t, n, r, i, s, o) {
    if (i === void 0) {
      i = Sr(n);
    }
    var _Er = Er(e, n, i),
        a = _Er.refined,
        l = _Er.extra,
        c = function (e, t) {
          var n = null;
          e && (n = e.defaultAllDay);
          null == n && (n = t.options.defaultAllDay);
          return n;
        }(t, n),
        d = function (e, t, n, r) {
          for (var _i8 = 0; _i8 < r.length; _i8 += 1) {
            var _s5 = r[_i8].parse(e, n);
            if (_s5) {
              var _n14 = e.allDay;
              return null == _n14 && (_n14 = t, null == _n14 && (_n14 = _s5.allDayGuess, null == _n14 && (_n14 = !1))), {
                allDay: _n14,
                duration: _s5.duration,
                typeData: _s5.typeData,
                typeId: _i8
              };
            }
          }
          return null;
        }(a, c, n.dateEnv, n.pluginHooks.recurringTypes);
    if (d) {
      var _e11 = Ar(a, l, t ? t.sourceId : "", d.allDay, Boolean(d.duration), n, s);
      return _e11.recurringDef = {
        typeId: d.typeId,
        typeData: d.typeData,
        duration: d.duration
      }, {
        def: _e11,
        instance: null
      };
    }
    var u = function (e, t, n, r) {
      var i,
          s,
          o = e.allDay,
          a = null,
          l = !1,
          c = null,
          d = null != e.start ? e.start : e.date;
      if (i = n.dateEnv.createMarkerMeta(d), i) a = i.marker; else if (!r) return null;
      null != e.end && (s = n.dateEnv.createMarkerMeta(e.end));
      null == o && (o = null != t ? t : (!i || i.isTimeUnspecified) && (!s || s.isTimeUnspecified));
      o && a && (a = Mt(a));
      s && (c = s.marker, o && (c = Mt(c)), a && c <= a && (c = null));
      c ? l = !0 : r || (l = n.options.forceEventDuration || !1, c = n.dateEnv.add(a, o ? n.options.defaultAllDayEventDuration : n.options.defaultTimedEventDuration));
      return {
        allDay: o,
        hasEnd: l,
        range: {
          start: a,
          end: c
        },
        forcedStartTzo: i ? i.forcedTzo : null,
        forcedEndTzo: s ? s.forcedTzo : null
      };
    }(a, c, n, r);
    if (u) {
      var _e12 = Ar(a, l, t ? t.sourceId : "", u.allDay, u.hasEnd, n, s),
          _r16 = fr(_e12.defId, u.range, u.forcedStartTzo, u.forcedEndTzo);
      return o && _e12.publicId && o[_e12.publicId] && (_r16.instanceId = o[_e12.publicId]), {
        def: _e12,
        instance: _r16
      };
    }
    return null;
  }

  function Er(e, t, n) {
    if (n === void 0) {
      n = Sr(t);
    }
    return vn(e, n);
  }

  function Sr(e) {
    return Object.assign(Object.assign(Object.assign({}, kr), yr), e.pluginHooks.eventRefiners);
  }

  function Ar(e, t, n, r, i, s, o) {
    var a = {
      title: e.title || "",
      groupId: e.groupId || "",
      publicId: e.id || "",
      url: e.url || "",
      recurringDef: null,
      defId: (o && e.id ? o[e.id] : "") || Ze(),
      sourceId: n,
      allDay: r,
      hasEnd: i,
      interactive: e.interactive,
      ui: Ir(e, s),
      extendedProps: Object.assign(Object.assign({}, e.extendedProps || {}), t)
    };
    for (var _iterator6 = _createForOfIteratorHelperLoose(s.pluginHooks.eventDefMemberAdders), _step6; !(_step6 = _iterator6()).done;) {
      var _t10 = _step6.value;
      Object.assign(a, _t10(e));
    }
    return Object.freeze(a.ui.classNames), Object.freeze(a.extendedProps), a;
  }

  function Dr(e, t, n, r, i, s) {
    var o = {
          defs: {},
          instances: {}
        },
        a = Sr(n);
    for (var _iterator7 = _createForOfIteratorHelperLoose(e), _step7; !(_step7 = _iterator7()).done;) {
      var _l4 = _step7.value;
      var _e13 = br(_l4, t, n, r, a, i, s);
      _e13 && wr(_e13, o);
    }
    return o;
  }

  function wr(e, t) {
    if (t === void 0) {
      t = {
        defs: {},
        instances: {}
      };
    }
    return t.defs[e.def.defId] = e.def, e.instance && (t.instances[e.instance.instanceId] = e.instance), t;
  }

  function Cr(e, t) {
    var n = e.instances[t];
    if (n) {
      var _t11 = e.defs[n.defId],
          _r17 = _r(e, function (e) {
            return n = _t11, r = e, Boolean(n.groupId && n.groupId === r.groupId);
            var n, r;
          });
      return _r17.defs[_t11.defId] = _t11, _r17.instances[n.instanceId] = n, _r17;
    }
    return {
      defs: {},
      instances: {}
    };
  }

  function Rr() {
    return {
      defs: {},
      instances: {}
    };
  }

  function xr(e, t) {
    return {
      defs: Object.assign(Object.assign({}, e.defs), t.defs),
      instances: Object.assign(Object.assign({}, e.instances), t.instances)
    };
  }

  function _r(e, t) {
    var n = Sn(e.defs, t),
        r = Sn(e.instances, function (e) {
          return n[e.defId];
        });
    return {
      defs: n,
      instances: r
    };
  }

  function Tr(e) {
    return Array.isArray(e) ? e : "string" == typeof e ? e.split(/\s+/) : [];
  }

  var kr = {
        display: String,
        editable: Boolean,
        startEditable: Boolean,
        durationEditable: Boolean,
        constraint: yn,
        overlap: yn,
        allow: yn,
        className: Tr,
        classNames: Tr,
        color: String,
        backgroundColor: String,
        borderColor: String,
        textColor: String
      },
      Mr = {
        display: null,
        startEditable: null,
        durationEditable: null,
        constraints: [],
        overlap: null,
        allows: [],
        backgroundColor: "",
        borderColor: "",
        textColor: "",
        classNames: []
      };

  function Ir(e, t) {
    var n = function (e, t) {
      return Array.isArray(e) ? Dr(e, null, t, !0) : "object" == typeof e && e ? Dr([e], null, t, !0) : null != e ? String(e) : null;
    }(e.constraint, t);
    return {
      display: e.display || null,
      startEditable: null != e.startEditable ? e.startEditable : e.editable,
      durationEditable: null != e.durationEditable ? e.durationEditable : e.editable,
      constraints: null != n ? [n] : [],
      overlap: null != e.overlap ? e.overlap : null,
      allows: null != e.allow ? [e.allow] : [],
      backgroundColor: e.backgroundColor || e.color || "",
      borderColor: e.borderColor || e.color || "",
      textColor: e.textColor || "",
      classNames: (e.className || []).concat(e.classNames || [])
    };
  }

  function Or(e) {
    return e.reduce(Nr, Mr);
  }

  function Nr(e, t) {
    return {
      display: null != t.display ? t.display : e.display,
      startEditable: null != t.startEditable ? t.startEditable : e.startEditable,
      durationEditable: null != t.durationEditable ? t.durationEditable : e.durationEditable,
      constraints: e.constraints.concat(t.constraints),
      overlap: "boolean" == typeof t.overlap ? t.overlap : e.overlap,
      allows: e.allows.concat(t.allows),
      backgroundColor: t.backgroundColor || e.backgroundColor,
      borderColor: t.borderColor || e.borderColor,
      textColor: t.textColor || e.textColor,
      classNames: e.classNames.concat(t.classNames)
    };
  }

  var Pr = {
    id: String,
    defaultAllDay: Boolean,
    url: String,
    format: String,
    events: yn,
    eventDataTransform: yn,
    success: yn,
    failure: yn
  };

  function Hr(e, t, n) {
    if (n === void 0) {
      n = Br(t);
    }
    var r;
    if ("string" == typeof e ? r = {
      url: e
    } : "function" == typeof e || Array.isArray(e) ? r = {
      events: e
    } : "object" == typeof e && e && (r = e), r) {
      var _vn = vn(r, n),
          _i9 = _vn.refined,
          _s6 = _vn.extra,
          _o4 = function (e, t) {
            var n = t.pluginHooks.eventSourceDefs;
            for (var _t12 = n.length - 1; _t12 >= 0; _t12 -= 1) {
              var _r18 = n[_t12].parseMeta(e);
              if (_r18) return {
                sourceDefId: _t12,
                meta: _r18
              };
            }
            return null;
          }(_i9, t);
      if (_o4) return {
        _raw: e,
        isFetching: !1,
        latestFetchId: "",
        fetchRange: null,
        defaultAllDay: _i9.defaultAllDay,
        eventDataTransform: _i9.eventDataTransform,
        success: _i9.success,
        failure: _i9.failure,
        publicId: _i9.id || "",
        sourceId: Ze(),
        sourceDefId: _o4.sourceDefId,
        meta: _o4.meta,
        ui: Ir(_i9, t),
        extendedProps: _s6
      };
    }
    return null;
  }

  function Br(e) {
    return Object.assign(Object.assign(Object.assign({}, kr), Pr), e.pluginHooks.eventSourceRefiners);
  }

  function jr(e, t, n, r, i) {
    switch (t.type) {
      case "RECEIVE_EVENTS":
        return function (e, t, n, r, i, s) {
          if (t && n === t.latestFetchId) {
            var _n15 = Dr(zr(i, t, s), t, s);
            return r && (_n15 = gr(_n15, r, s)), xr(Wr(e, t.sourceId), _n15);
          }
          return e;
        }(e, n[t.sourceId], t.fetchId, t.fetchRange, t.rawEvents, i);
      case "RESET_RAW_EVENTS":
        return function (e, t, n, r, i) {
          var _ref = function (e) {
                var t = e.defs,
                    n = e.instances,
                    r = {},
                    i = {};
                for (var _e14 in t) {
                  var _n16 = t[_e14],
                      _i0 = _n16.publicId;
                  _i0 && (r[_i0] = _e14);
                }
                for (var _e15 in n) {
                  var _r19 = n[_e15],
                      _s7 = t[_r19.defId],
                      _o5 = _s7.publicId;
                  _o5 && (i[_o5] = _e15);
                }
                return {
                  defIdMap: r,
                  instanceIdMap: i
                };
              }(e),
              s = _ref.defIdMap,
              o = _ref.instanceIdMap;
          return gr(Dr(zr(n, t, i), t, i, !1, s, o), r, i);
        }(e, n[t.sourceId], t.rawEvents, r.activeRange, i);
      case "ADD_EVENTS":
        return function (e, t, n, r) {
          n && (t = gr(t, n, r));
          return xr(e, t);
        }(e, t.eventStore, r ? r.activeRange : null, i);
      case "RESET_EVENTS":
        return t.eventStore;
      case "MERGE_EVENTS":
        return xr(e, t.eventStore);
      case "PREV":
      case "NEXT":
      case "CHANGE_DATE":
      case "CHANGE_VIEW_TYPE":
        return r ? gr(e, r.activeRange, i) : e;
      case "REMOVE_EVENTS":
        return function (e, t) {
          var n = e.defs,
              r = e.instances,
              i = {},
              s = {};
          for (var _e16 in n) t.defs[_e16] || (i[_e16] = n[_e16]);
          for (var _e17 in r) !t.instances[_e17] && i[r[_e17].defId] && (s[_e17] = r[_e17]);
          return {
            defs: i,
            instances: s
          };
        }(e, t.eventStore);
      case "REMOVE_EVENT_SOURCE":
        return Wr(e, t.sourceId);
      case "REMOVE_ALL_EVENT_SOURCES":
        return _r(e, function (e) {
          return !e.sourceId;
        });
      case "REMOVE_ALL_EVENTS":
        return {
          defs: {},
          instances: {}
        };
      default:
        return e;
    }
  }

  function zr(e, t, n) {
    var r = n.options.eventDataTransform,
        i = t ? t.eventDataTransform : null;
    return i && (e = Ur(e, i)), r && (e = Ur(e, r)), e;
  }

  function Ur(e, t) {
    var n;
    if (t) {
      n = [];
      for (var _iterator8 = _createForOfIteratorHelperLoose(e), _step8; !(_step8 = _iterator8()).done;) {
        var _r20 = _step8.value;
        var _e18 = t(_r20);
        _e18 ? n.push(_e18) : null == _e18 && n.push(_r20);
      }
    } else n = e;
    return n;
  }

  function Lr(e, t, n) {
    var r = e.defs,
        i = An(e.instances, function (e) {
          return r[e.defId].allDay ? e : Object.assign(Object.assign({}, e), {
            range: {
              start: n.createMarker(t.toDate(e.range.start, e.forcedStartTzo)),
              end: n.createMarker(t.toDate(e.range.end, e.forcedEndTzo))
            },
            forcedStartTzo: n.canComputeOffset ? null : e.forcedStartTzo,
            forcedEndTzo: n.canComputeOffset ? null : e.forcedEndTzo
          });
        });
    return {
      defs: r,
      instances: i
    };
  }

  function Wr(e, t) {
    return _r(e, function (e) {
      return e.sourceId !== t;
    });
  }

  var Fr = /*#__PURE__*/function () {
    function Fr() {
      this.handlers = {}, this.thisContext = null;
    }

    var _proto13 = Fr.prototype;
    _proto13.setThisContext = function setThisContext(e) {
      this.thisContext = e;
    };
    _proto13.setOptions = function setOptions(e) {
      this.options = e;
    };
    _proto13.on = function on(e, t) {
      !function (e, t, n) {
        (e[t] || (e[t] = [])).push(n);
      }(this.handlers, e, t);
    };
    _proto13.off = function off(e, t) {
      !function (e, t, n) {
        n ? e[t] && (e[t] = e[t].filter(function (e) {
          return e !== n;
        })) : delete e[t];
      }(this.handlers, e, t);
    };
    _proto13.trigger = function trigger(e) {
      var n = this.handlers[e] || [],
          r = this.options && this.options[e],
          i = [].concat(r || [], n);
      for (var _len2 = arguments.length, t = new Array(_len2 > 1 ? _len2 - 1 : 0), _key2 = 1; _key2 < _len2; _key2++) {
        t[_key2 - 1] = arguments[_key2];
      }
      for (var _iterator9 = _createForOfIteratorHelperLoose(i), _step9; !(_step9 = _iterator9()).done;) {
        var _e19 = _step9.value;
        _e19.apply(this.thisContext, t);
      }
    };
    _proto13.hasHandlers = function hasHandlers(e) {
      return Boolean(this.handlers[e] && this.handlers[e].length || this.options && this.options[e]);
    };
    return Fr;
  }();
  var Vr = {
    startTime: "09:00",
    endTime: "17:00",
    daysOfWeek: [1, 2, 3, 4, 5],
    display: "inverse-background",
    classNames: "fc-non-business",
    groupId: "_businessHours"
  };

  function Gr(e, t) {
    return Dr(function (e) {
      var t;
      t = !0 === e ? [{}] : Array.isArray(e) ? e.filter(function (e) {
        return e.daysOfWeek;
      }) : "object" == typeof e && e ? [e] : [];
      return t = t.map(function (e) {
        return Object.assign(Object.assign({}, Vr), e);
      }), t;
    }(e), null, t);
  }

  function Qr(e, t, n) {
    n.emitter.trigger("select", Object.assign(Object.assign({}, qr(e, n)), {
      jsEvent: t ? t.origEvent : null,
      view: n.viewApi || n.calendarApi.view
    }));
  }

  function qr(e, t) {
    var n = {};
    for (var _iterator0 = _createForOfIteratorHelperLoose(t.pluginHooks.dateSpanTransforms), _step0; !(_step0 = _iterator0()).done;) {
      var _r21 = _step0.value;
      Object.assign(n, _r21(e, t));
    }
    var r, i;
    return Object.assign(n, (r = e, i = t.dateEnv, Object.assign(Object.assign({}, Ai(r.range, i, r.allDay)), {
      allDay: r.allDay
    }))), n;
  }

  function Yr(e, t, n) {
    var r = n.dateEnv,
        i = n.options,
        s = t;
    return e ? (s = Mt(s), s = r.add(s, i.defaultAllDayEventDuration)) : s = r.add(s, i.defaultTimedEventDuration), s;
  }

  function Zr(e, t, n, r) {
    var i = oi(e.defs, t),
        s = {
          defs: {},
          instances: {}
        };
    for (var _t13 in e.defs) {
      var _o6 = e.defs[_t13];
      s.defs[_t13] = Xr(_o6, i[_t13], n, r);
    }
    for (var _t14 in e.instances) {
      var _o7 = e.instances[_t14],
          _a3 = s.defs[_o7.defId];
      s.instances[_t14] = $r(_o7, _a3, i[_o7.defId], n, r);
    }
    return s;
  }

  function Xr(e, t, n, r) {
    var i = n.standardProps || {};
    null == i.hasEnd && t.durationEditable && (n.startDelta || n.endDelta) && (i.hasEnd = !0);
    var s = Object.assign(Object.assign(Object.assign({}, e), i), {
      ui: Object.assign(Object.assign({}, e.ui), i.ui)
    });
    n.extendedProps && (s.extendedProps = Object.assign(Object.assign({}, s.extendedProps), n.extendedProps));
    for (var _iterator1 = _createForOfIteratorHelperLoose(r.pluginHooks.eventDefMutationAppliers), _step1; !(_step1 = _iterator1()).done;) {
      var _e20 = _step1.value;
      _e20(s, n, r);
    }
    return !s.hasEnd && r.options.forceEventDuration && (s.hasEnd = !0), s;
  }

  function $r(e, t, n, r, i) {
    var s = i.dateEnv,
        o = r.standardProps && !0 === r.standardProps.allDay,
        a = r.standardProps && !1 === r.standardProps.hasEnd,
        l = Object.assign({}, e);
    return o && (l.range = lr(l.range)), r.datesDelta && n.startEditable && (l.range = {
      start: s.add(l.range.start, r.datesDelta),
      end: s.add(l.range.end, r.datesDelta)
    }), r.startDelta && n.durationEditable && (l.range = {
      start: s.add(l.range.start, r.startDelta),
      end: l.range.end
    }), r.endDelta && n.durationEditable && (l.range = {
      start: l.range.start,
      end: s.add(l.range.end, r.endDelta)
    }), a && (l.range = {
      start: l.range.start,
      end: Yr(t.allDay, l.range.start, i)
    }), t.allDay && (l.range = {
      start: Mt(l.range.start),
      end: Mt(l.range.end)
    }), l.range.end < l.range.start && (l.range.end = Yr(t.allDay, l.range.start, i)), l;
  }

  var Jr = /*#__PURE__*/function () {
    function Jr(e, t) {
      this.context = e, this.internalEventSource = t;
    }

    var _proto14 = Jr.prototype;
    _proto14.remove = function remove() {
      this.context.dispatch({
        type: "REMOVE_EVENT_SOURCE",
        sourceId: this.internalEventSource.sourceId
      });
    };
    _proto14.refetch = function refetch() {
      this.context.dispatch({
        type: "FETCH_EVENT_SOURCES",
        sourceIds: [this.internalEventSource.sourceId],
        isRefetch: !0
      });
    };
    return _createClass(Jr, [{
      key: "id",
      get: function get() {
        return this.internalEventSource.publicId;
      }
    }, {
      key: "url",
      get: function get() {
        return this.internalEventSource.meta.url;
      }
    }, {
      key: "format",
      get: function get() {
        return this.internalEventSource.meta.format;
      }
    }]);
  }();
  var Kr = /*#__PURE__*/function () {
    function Kr(e, t, n) {
      this._context = e, this._def = t, this._instance = n || null;
    }

    var _proto15 = Kr.prototype;
    _proto15.setProp = function setProp(e, t) {
      var _standardProps;
      if (e in vr) console.warn("Could not set date-related prop 'name'. Use one of the date-related methods instead."); else if ("id" === e) t = mr[e](t), this.mutate({
        standardProps: {
          publicId: t
        }
      }); else if (e in mr) t = mr[e](t), this.mutate({
        standardProps: (_standardProps = {}, _standardProps[e] = t, _standardProps)
      }); else if (e in kr) {
        var _ref2;
        var _n17 = kr[e](t);
        _n17 = "color" === e ? {
          backgroundColor: t,
          borderColor: t
        } : "editable" === e ? {
          startEditable: t,
          durationEditable: t
        } : (_ref2 = {}, _ref2[e] = t, _ref2), this.mutate({
          standardProps: {
            ui: _n17
          }
        });
      } else console.warn("Could not set prop '" + e + "'. Use setExtendedProp instead.");
    };
    _proto15.setExtendedProp = function setExtendedProp(e, t) {
      var _extendedProps;
      this.mutate({
        extendedProps: (_extendedProps = {}, _extendedProps[e] = t, _extendedProps)
      });
    };
    _proto15.setStart = function setStart(e, t) {
      if (t === void 0) {
        t = {};
      }
      var n = this._context.dateEnv,
          r = n.createMarker(e);
      if (r && this._instance) {
        var _e21 = ur(this._instance.range.start, r, n, t.granularity);
        t.maintainDuration ? this.mutate({
          datesDelta: _e21
        }) : this.mutate({
          startDelta: _e21
        });
      }
    };
    _proto15.setEnd = function setEnd(e, t) {
      if (t === void 0) {
        t = {};
      }
      var n,
          r = this._context.dateEnv;
      if ((null == e || (n = r.createMarker(e), n)) && this._instance) if (n) {
        var _e22 = ur(this._instance.range.end, n, r, t.granularity);
        this.mutate({
          endDelta: _e22
        });
      } else this.mutate({
        standardProps: {
          hasEnd: !1
        }
      });
    };
    _proto15.setDates = function setDates(e, t, n) {
      if (n === void 0) {
        n = {};
      }
      var r,
          i = this._context.dateEnv,
          s = {
            allDay: n.allDay
          },
          o = i.createMarker(e);
      var a, l;
      if (o && (null == t || (r = i.createMarker(t), r)) && this._instance) {
        var _e23 = this._instance.range;
        !0 === n.allDay && (_e23 = lr(_e23));
        var _t15 = ur(_e23.start, o, i, n.granularity);
        if (r) {
          var _o8 = ur(_e23.end, r, i, n.granularity);
          l = _o8, (a = _t15).years === l.years && a.months === l.months && a.days === l.days && a.milliseconds === l.milliseconds ? this.mutate({
            datesDelta: _t15,
            standardProps: s
          }) : this.mutate({
            startDelta: _t15,
            endDelta: _o8,
            standardProps: s
          });
        } else s.hasEnd = !1, this.mutate({
          datesDelta: _t15,
          standardProps: s
        });
      }
    };
    _proto15.moveStart = function moveStart(e) {
      var t = ft(e);
      t && this.mutate({
        startDelta: t
      });
    };
    _proto15.moveEnd = function moveEnd(e) {
      var t = ft(e);
      t && this.mutate({
        endDelta: t
      });
    };
    _proto15.moveDates = function moveDates(e) {
      var t = ft(e);
      t && this.mutate({
        datesDelta: t
      });
    };
    _proto15.setAllDay = function setAllDay(e, t) {
      if (t === void 0) {
        t = {};
      }
      var n = {
            allDay: e
          },
          _t16 = t,
          r = _t16.maintainDuration;
      null == r && (r = this._context.options.allDayMaintainDuration), this._def.allDay !== e && (n.hasEnd = r), this.mutate({
        standardProps: n
      });
    };
    _proto15.formatRange = function formatRange(e) {
      var t = this._context.dateEnv,
          n = this._instance,
          r = an(e);
      return this._def.hasEnd ? t.formatRange(n.range.start, n.range.end, r, {
        forcedStartTzo: n.forcedStartTzo,
        forcedEndTzo: n.forcedEndTzo
      }) : t.format(n.range.start, r, {
        forcedTzo: n.forcedStartTzo
      });
    };
    _proto15.mutate = function mutate(e) {
      var t = this._instance;
      if (t) {
        var _n18 = this._def,
            _r22 = this._context,
            _r$getCurrentData = _r22.getCurrentData(),
            _i1 = _r$getCurrentData.eventStore,
            _s8 = Cr(_i1, t.instanceId);
        _s8 = Zr(_s8, {
          "": {
            display: "",
            startEditable: !0,
            durationEditable: !0,
            constraints: [],
            overlap: null,
            allows: [],
            backgroundColor: "",
            borderColor: "",
            textColor: "",
            classNames: []
          }
        }, e, _r22);
        var _o9 = new Kr(_r22, _n18, t);
        this._def = _s8.defs[_n18.defId], this._instance = _s8.instances[t.instanceId], _r22.dispatch({
          type: "MERGE_EVENTS",
          eventStore: _s8
        }), _r22.emitter.trigger("eventChange", {
          oldEvent: _o9,
          event: this,
          relatedEvents: ti(_s8, _r22, t),
          revert: function revert() {
            _r22.dispatch({
              type: "RESET_EVENTS",
              eventStore: _i1
            });
          }
        });
      }
    };
    _proto15.remove = function remove() {
      var e = this._context,
          t = ei(this);
      e.dispatch({
        type: "REMOVE_EVENTS",
        eventStore: t
      }), e.emitter.trigger("eventRemove", {
        event: this,
        relatedEvents: [],
        revert: function revert() {
          e.dispatch({
            type: "MERGE_EVENTS",
            eventStore: t
          });
        }
      });
    };
    _proto15.toPlainObject = function toPlainObject(e) {
      if (e === void 0) {
        e = {};
      }
      var t = this._def,
          n = t.ui,
          r = this.startStr,
          i = this.endStr,
          s = {
            allDay: t.allDay
          };
      return t.title && (s.title = t.title), r && (s.start = r), i && (s.end = i), t.publicId && (s.id = t.publicId), t.groupId && (s.groupId = t.groupId), t.url && (s.url = t.url), n.display && "auto" !== n.display && (s.display = n.display), e.collapseColor && n.backgroundColor && n.backgroundColor === n.borderColor ? s.color = n.backgroundColor : (n.backgroundColor && (s.backgroundColor = n.backgroundColor), n.borderColor && (s.borderColor = n.borderColor)), n.textColor && (s.textColor = n.textColor), n.classNames.length && (s.classNames = n.classNames), Object.keys(t.extendedProps).length && (e.collapseExtendedProps ? Object.assign(s, t.extendedProps) : s.extendedProps = t.extendedProps), s;
    };
    _proto15.toJSON = function toJSON() {
      return this.toPlainObject();
    };
    return _createClass(Kr, [{
      key: "source",
      get: function get() {
        var e = this._def.sourceId;
        return e ? new Jr(this._context, this._context.getCurrentData().eventSources[e]) : null;
      }
    }, {
      key: "start",
      get: function get() {
        return this._instance ? this._context.dateEnv.toDate(this._instance.range.start) : null;
      }
    }, {
      key: "end",
      get: function get() {
        return this._instance && this._def.hasEnd ? this._context.dateEnv.toDate(this._instance.range.end) : null;
      }
    }, {
      key: "startStr",
      get: function get() {
        var e = this._instance;
        return e ? this._context.dateEnv.formatIso(e.range.start, {
          omitTime: this._def.allDay,
          forcedTzo: e.forcedStartTzo
        }) : "";
      }
    }, {
      key: "endStr",
      get: function get() {
        var e = this._instance;
        return e && this._def.hasEnd ? this._context.dateEnv.formatIso(e.range.end, {
          omitTime: this._def.allDay,
          forcedTzo: e.forcedEndTzo
        }) : "";
      }
    }, {
      key: "id",
      get: function get() {
        return this._def.publicId;
      }
    }, {
      key: "groupId",
      get: function get() {
        return this._def.groupId;
      }
    }, {
      key: "allDay",
      get: function get() {
        return this._def.allDay;
      }
    }, {
      key: "title",
      get: function get() {
        return this._def.title;
      }
    }, {
      key: "url",
      get: function get() {
        return this._def.url;
      }
    }, {
      key: "display",
      get: function get() {
        return this._def.ui.display || "auto";
      }
    }, {
      key: "startEditable",
      get: function get() {
        return this._def.ui.startEditable;
      }
    }, {
      key: "durationEditable",
      get: function get() {
        return this._def.ui.durationEditable;
      }
    }, {
      key: "constraint",
      get: function get() {
        return this._def.ui.constraints[0] || null;
      }
    }, {
      key: "overlap",
      get: function get() {
        return this._def.ui.overlap;
      }
    }, {
      key: "allow",
      get: function get() {
        return this._def.ui.allows[0] || null;
      }
    }, {
      key: "backgroundColor",
      get: function get() {
        return this._def.ui.backgroundColor;
      }
    }, {
      key: "borderColor",
      get: function get() {
        return this._def.ui.borderColor;
      }
    }, {
      key: "textColor",
      get: function get() {
        return this._def.ui.textColor;
      }
    }, {
      key: "classNames",
      get: function get() {
        return this._def.ui.classNames;
      }
    }, {
      key: "extendedProps",
      get: function get() {
        return this._def.extendedProps;
      }
    }]);
  }();

  function ei(e) {
    var _defs, _ref3;
    var t = e._def,
        n = e._instance;
    return {
      defs: (_defs = {}, _defs[t.defId] = t, _defs),
      instances: n ? (_ref3 = {}, _ref3[n.instanceId] = n, _ref3) : {}
    };
  }

  function ti(e, t, n) {
    var r = e.defs,
        i = e.instances,
        s = [],
        o = n ? n.instanceId : "";
    for (var _e24 in i) {
      var _n19 = i[_e24],
          _a4 = r[_n19.defId];
      _n19.instanceId !== o && s.push(new Kr(t, _a4, _n19));
    }
    return s;
  }

  function ni(e, t, n, r) {
    var i = {},
        s = {},
        o = {},
        a = [],
        l = [],
        c = oi(e.defs, t);
    for (var _t17 in e.defs) {
      var _n20 = e.defs[_t17];
      "inverse-background" === c[_n20.defId].display && (_n20.groupId ? (i[_n20.groupId] = [], o[_n20.groupId] || (o[_n20.groupId] = _n20)) : s[_t17] = []);
    }
    for (var _t18 in e.instances) {
      var _o0 = e.instances[_t18],
          _d = e.defs[_o0.defId],
          _u = c[_d.defId],
          _h = _o0.range,
          _f = !_d.allDay && r ? cr(_h, r) : _h,
          _g = rr(_f, n);
      _g && ("inverse-background" === _u.display ? _d.groupId ? i[_d.groupId].push(_g) : s[_o0.defId].push(_g) : "none" !== _u.display && ("background" === _u.display ? a : l).push({
        def: _d,
        ui: _u,
        instance: _o0,
        range: _g,
        isStart: _f.start && _f.start.valueOf() === _g.start.valueOf(),
        isEnd: _f.end && _f.end.valueOf() === _g.end.valueOf()
      }));
    }
    for (var _e25 in i) {
      var _t19 = tr(i[_e25], n);
      for (var _iterator10 = _createForOfIteratorHelperLoose(_t19), _step10; !(_step10 = _iterator10()).done;) {
        var _n21 = _step10.value;
        var _t20 = o[_e25],
            _r23 = c[_t20.defId];
        a.push({
          def: _t20,
          ui: _r23,
          instance: null,
          range: _n21,
          isStart: !1,
          isEnd: !1
        });
      }
    }
    for (var _t21 in s) {
      var _r24 = tr(s[_t21], n);
      for (var _iterator11 = _createForOfIteratorHelperLoose(_r24), _step11; !(_step11 = _iterator11()).done;) {
        var _n22 = _step11.value;
        a.push({
          def: e.defs[_t21],
          ui: c[_t21],
          instance: null,
          range: _n22,
          isStart: !1,
          isEnd: !1
        });
      }
    }
    return {
      bg: a,
      fg: l
    };
  }

  function ri(e) {
    return "background" === e.ui.display || "inverse-background" === e.ui.display;
  }

  function ii(e, t) {
    e.fcSeg = t;
  }

  function si(e) {
    return e.fcSeg || e.parentNode.fcSeg || null;
  }

  function oi(e, t) {
    return An(e, function (e) {
      return ai(e, t);
    });
  }

  function ai(e, t) {
    var n = [];
    return t[""] && n.push(t[""]), t[e.defId] && n.push(t[e.defId]), n.push(e.ui), Or(n);
  }

  function li(e, t) {
    var n = e.map(ci);
    return n.sort(function (e, n) {
      return rt(e, n, t);
    }), n.map(function (e) {
      return e._seg;
    });
  }

  function ci(e) {
    var t = e.eventRange,
        n = t.def,
        r = t.instance ? t.instance.range : t.range,
        i = r.start ? r.start.valueOf() : 0,
        s = r.end ? r.end.valueOf() : 0;
    return Object.assign(Object.assign(Object.assign({}, n.extendedProps), n), {
      id: n.publicId,
      start: i,
      end: s,
      duration: s - i,
      allDay: Number(n.allDay),
      _seg: e
    });
  }

  function di(e, t) {
    var n = t.pluginHooks,
        r = n.isDraggableTransformers,
        _e$eventRange = e.eventRange,
        i = _e$eventRange.def,
        s = _e$eventRange.ui,
        o = s.startEditable;
    for (var _iterator12 = _createForOfIteratorHelperLoose(r), _step12; !(_step12 = _iterator12()).done;) {
      var _e26 = _step12.value;
      o = _e26(o, i, s, t);
    }
    return o;
  }

  function ui(e, t) {
    return e.isStart && e.eventRange.ui.durationEditable && t.options.eventResizableFromStart;
  }

  function hi(e, t) {
    return e.isEnd && e.eventRange.ui.durationEditable;
  }

  function fi(e, t, n, r, i, s, o) {
    var a = n.dateEnv,
        l = n.options,
        c = l.displayEventTime,
        d = l.displayEventEnd,
        u = e.eventRange.def,
        h = e.eventRange.instance;
    null == c && (c = !1 !== r), null == d && (d = !1 !== i);
    var f = h.range.start,
        g = h.range.end,
        p = s || e.start || e.eventRange.range.start,
        m = o || e.end || e.eventRange.range.end,
        v = Mt(f).valueOf() === Mt(p).valueOf(),
        y = Mt(Ct(g, -1)).valueOf() === Mt(Ct(m, -1)).valueOf();
    return c && !u.allDay && (v || y) ? (p = v ? f : p, m = y ? g : m, d && u.hasEnd ? a.formatRange(p, m, t, {
      forcedStartTzo: s ? null : h.forcedStartTzo,
      forcedEndTzo: o ? null : h.forcedEndTzo
    }) : a.format(p, t, {
      forcedTzo: s ? null : h.forcedStartTzo
    })) : "";
  }

  function gi(e, t, n) {
    var r = e.eventRange.range;
    return {
      isPast: r.end <= (n || t.start),
      isFuture: r.start >= (n || t.end),
      isToday: t && ar(t, r.start)
    };
  }

  function pi(e) {
    var t = ["fc-event"];
    return e.isMirror && t.push("fc-event-mirror"), e.isDraggable && t.push("fc-event-draggable"), (e.isStartResizable || e.isEndResizable) && t.push("fc-event-resizable"), e.isDragging && t.push("fc-event-dragging"), e.isResizing && t.push("fc-event-resizing"), e.isSelected && t.push("fc-event-selected"), e.isStart && t.push("fc-event-start"), e.isEnd && t.push("fc-event-end"), e.isPast && t.push("fc-event-past"), e.isToday && t.push("fc-event-today"), e.isFuture && t.push("fc-event-future"), t;
  }

  function mi(e) {
    return e.instance ? e.instance.instanceId : e.def.defId + ":" + e.range.start.toISOString();
  }

  function vi(e, t) {
    var _e$eventRange2 = e.eventRange,
        n = _e$eventRange2.def,
        r = _e$eventRange2.instance,
        i = n.url;
    if (i) return {
      href: i
    };
    var s = t.emitter,
        o = t.options,
        a = o.eventInteractive;
    return null == a && (a = n.interactive, null == a && (a = Boolean(s.hasHandlers("eventClick")))), a ? qe(function (e) {
      s.trigger("eventClick", {
        el: e.target,
        event: new Kr(t, n, r),
        jsEvent: e,
        view: t.viewApi
      });
    }) : {};
  }

  var yi = {
    start: yn,
    end: yn,
    allDay: Boolean
  };

  function bi(e, t, n) {
    var r = function (e, t) {
          var _vn2 = vn(e, yi),
              n = _vn2.refined,
              r = _vn2.extra,
              i = n.start ? t.createMarkerMeta(n.start) : null,
              s = n.end ? t.createMarkerMeta(n.end) : null,
              o = n.allDay;
          null == o && (o = i && i.isTimeUnspecified && (!s || s.isTimeUnspecified));
          return Object.assign({
            range: {
              start: i ? i.marker : null,
              end: s ? s.marker : null
            },
            allDay: o
          }, r);
        }(e, t),
        i = r.range;
    if (!i.start) return null;
    if (!i.end) {
      if (null == n) return null;
      i.end = t.add(i.start, n);
    }
    return r;
  }

  function Ei(e, t) {
    return ir(e.range, t.range) && e.allDay === t.allDay && function (e, t) {
      for (var _n23 in t) if ("range" !== _n23 && "allDay" !== _n23 && e[_n23] !== t[_n23]) return !1;
      for (var _n24 in e) if (!(_n24 in t)) return !1;
      return !0;
    }(e, t);
  }

  function Si(e, t, n) {
    return Object.assign(Object.assign({}, Ai(e, t, n)), {
      timeZone: t.timeZone
    });
  }

  function Ai(e, t, n) {
    return {
      start: t.toDate(e.start),
      end: t.toDate(e.end),
      startStr: t.formatIso(e.start, {
        omitTime: n
      }),
      endStr: t.formatIso(e.end, {
        omitTime: n
      })
    };
  }

  function Di(e, t, n) {
    var r = !1,
        i = function i(e) {
          r || (r = !0, t(e));
        },
        s = function s(e) {
          r || (r = !0, n(e));
        },
        o = e(i, s);
    o && "function" == typeof o.then && o.then(i, s);
  }

  var wi = /*#__PURE__*/function (_Error) {
    function wi(e, t) {
      var _this6;
      _this6 = _Error.call(this, e) || this, _this6.response = t;
      return _this6;
    }

    _inheritsLoose(wi, _Error);
    return wi;
  }(/*#__PURE__*/_wrapNativeSuper(Error));

  function Ci(e, t, n) {
    var r = {
      method: e = e.toUpperCase()
    };
    return "GET" === e ? t += (-1 === t.indexOf("?") ? "?" : "&") + new URLSearchParams(n) : (r.body = new URLSearchParams(n), r.headers = {
      "Content-Type": "application/x-www-form-urlencoded"
    }), fetch(t, r).then(function (e) {
      if (e.ok) return e.json().then(function (t) {
        return [t, e];
      }, function () {
        throw new wi("Failure parsing JSON", e);
      });
      throw new wi("Request failed", e);
    });
  }

  var Ri;

  function xi() {
    return null == Ri && (Ri = function () {
      if ("undefined" == typeof document) return !0;
      var e = document.createElement("div");
      e.style.position = "absolute", e.style.top = "0px", e.style.left = "0px", e.innerHTML = "<table><tr><td><div></div></td></tr></table>", e.querySelector("table").style.height = "100px", e.querySelector("div").style.height = "100%", document.body.appendChild(e);
      var t = e.querySelector("div").offsetHeight > 0;
      return document.body.removeChild(e), t;
    }()), Ri;
  }

  var _i = /*#__PURE__*/function (_Vn3) {
    function _i() {
      var _this7;
      _this7 = _Vn3.apply(this, arguments) || this, _this7.state = {
        forPrint: !1
      }, _this7.handleBeforePrint = function () {
        Bn(function () {
          _this7.setState({
            forPrint: !0
          });
        });
      }, _this7.handleAfterPrint = function () {
        Bn(function () {
          _this7.setState({
            forPrint: !1
          });
        });
      };
      return _this7;
    }

    _inheritsLoose(_i, _Vn3);
    var _proto16 = _i.prototype;
    _proto16.render = function render() {
      var e = this.props,
          t = e.options,
          n = this.state.forPrint,
          r = n || "auto" === t.height || "auto" === t.contentHeight,
          i = r || null == t.height ? "" : t.height,
          s = ["fc", n ? "fc-media-print" : "fc-media-screen", "fc-direction-" + t.direction, e.theme.getClass("root")];
      return xi() || s.push("fc-liquid-hack"), e.children(s, i, r, n);
    };
    _proto16.componentDidMount = function componentDidMount() {
      var e = this.props.emitter;
      e.on("_beforeprint", this.handleBeforePrint), e.on("_afterprint", this.handleAfterPrint);
    };
    _proto16.componentWillUnmount = function componentWillUnmount() {
      var e = this.props.emitter;
      e.off("_beforeprint", this.handleBeforePrint), e.off("_afterprint", this.handleAfterPrint);
    };
    return _i;
  }(Vn);
  var Ti = /*#__PURE__*/function () {
    function Ti(e) {
      this.component = e.component, this.isHitComboAllowed = e.isHitComboAllowed || null;
    }

    var _proto17 = Ti.prototype;
    _proto17.destroy = function destroy() {
    };
    return Ti;
  }();

  function ki(e) {
    var _ref4;
    return _ref4 = {}, _ref4[e.component.uid] = e, _ref4;
  }

  var Mi = {};
  var Ii = /*#__PURE__*/function (_D4) {
    function Ii(e, t) {
      var _this8;
      _this8 = _D4.call(this, e, t) || this, _this8.handleRefresh = function () {
        var e = _this8.computeTiming();
        e.state.nowDate.valueOf() !== _this8.state.nowDate.valueOf() && _this8.setState(e.state), _this8.clearTimeout(), _this8.setTimeout(e.waitMs);
      }, _this8.handleVisibilityChange = function () {
        document.hidden || _this8.handleRefresh();
      }, _this8.state = _this8.computeTiming().state;
      return _this8;
    }

    _inheritsLoose(Ii, _D4);
    var _proto18 = Ii.prototype;
    _proto18.render = function render() {
      var e = this.props,
          t = this.state;
      return e.children(t.nowDate, t.todayRange);
    };
    _proto18.componentDidMount = function componentDidMount() {
      this.setTimeout(), this.context.nowManager.addResetListener(this.handleRefresh), document.addEventListener("visibilitychange", this.handleVisibilityChange);
    };
    _proto18.componentDidUpdate = function componentDidUpdate(e) {
      e.unit !== this.props.unit && (this.clearTimeout(), this.setTimeout());
    };
    _proto18.componentWillUnmount = function componentWillUnmount() {
      this.clearTimeout(), this.context.nowManager.removeResetListener(this.handleRefresh), document.removeEventListener("visibilitychange", this.handleVisibilityChange);
    };
    _proto18.computeTiming = function computeTiming() {
      var e,
          t,
          n = this.props,
          r = this.context,
          i = r.nowManager.getDateMarker(),
          s = r.options.nowIndicatorSnap;
      if ("auto" === s && (s = /year|month|week|day/.test(n.unit) || 1 === (n.unitValue || 1)), s) {
        e = r.dateEnv.startOf(i, n.unit), t = r.dateEnv.add(e, ft(1, n.unit)).valueOf() - i.valueOf();
      } else e = i, t = 6e4;
      return t = Math.min(864e5, t), {
        state: {
          nowDate: e,
          todayRange: Oi(e)
        },
        waitMs: t
      };
    };
    _proto18.setTimeout = function (e) {
      var _this9 = this;
      if (e === void 0) {
        e = this.computeTiming().waitMs;
      }
      this.timeoutId = setTimeout(function () {
        var e = _this9.computeTiming();
        _this9.setState(e.state, function () {
          _this9.setTimeout(e.waitMs);
        });
      }, e);
    };
    _proto18.clearTimeout = function () {
      this.timeoutId && clearTimeout(this.timeoutId);
    };
    return Ii;
  }(D);

  function Oi(e) {
    var t = Mt(e);
    return {
      start: t,
      end: wt(t, 1)
    };
  }

  Ii.contextType = Ln;
  var Ni = /*#__PURE__*/function () {
    function Ni() {
    }

    var _proto19 = Ni.prototype;
    _proto19.getCurrentData = function getCurrentData() {
      return this.currentDataManager.getCurrentData();
    };
    _proto19.dispatch = function dispatch(e) {
      this.currentDataManager.dispatch(e);
    };
    _proto19.batchRendering = function batchRendering(e) {
      e();
    };
    _proto19.updateSize = function updateSize() {
      this.trigger("_resize", !0);
    };
    _proto19.setOption = function setOption(e, t) {
      this.dispatch({
        type: "SET_OPTION",
        optionName: e,
        rawOptionValue: t
      });
    };
    _proto19.getOption = function getOption(e) {
      return this.currentDataManager.currentCalendarOptionsInput[e];
    };
    _proto19.getAvailableLocaleCodes = function getAvailableLocaleCodes() {
      return Object.keys(this.getCurrentData().availableRawLocales);
    };
    _proto19.on = function on(e, t) {
      var n = this.currentDataManager;
      n.currentCalendarOptionsRefiners[e] ? n.emitter.on(e, t) : console.warn("Unknown listener name '" + e + "'");
    };
    _proto19.off = function off(e, t) {
      this.currentDataManager.emitter.off(e, t);
    };
    _proto19.trigger = function trigger(e) {
      var _this$currentDataMana;
      for (var _len3 = arguments.length, t = new Array(_len3 > 1 ? _len3 - 1 : 0), _key3 = 1; _key3 < _len3; _key3++) {
        t[_key3 - 1] = arguments[_key3];
      }
      (_this$currentDataMana = this.currentDataManager.emitter).trigger.apply(_this$currentDataMana, [e].concat(t));
    };
    _proto19.changeView = function changeView(e, t) {
      var _this0 = this;
      this.batchRendering(function () {
        if (_this0.unselect(), t) {
          if (t.start && t.end) _this0.dispatch({
            type: "CHANGE_VIEW_TYPE",
            viewType: e
          }), _this0.dispatch({
            type: "SET_OPTION",
            optionName: "visibleRange",
            rawOptionValue: t
          }); else {
            var _this0$getCurrentData = _this0.getCurrentData(),
                _n25 = _this0$getCurrentData.dateEnv;
            _this0.dispatch({
              type: "CHANGE_VIEW_TYPE",
              viewType: e,
              dateMarker: _n25.createMarker(t)
            });
          }
        } else _this0.dispatch({
          type: "CHANGE_VIEW_TYPE",
          viewType: e
        });
      });
    };
    _proto19.zoomTo = function zoomTo(e, t) {
      var n;
      t = t || "day", n = this.getCurrentData().viewSpecs[t] || this.getUnitViewSpec(t), this.unselect(), n ? this.dispatch({
        type: "CHANGE_VIEW_TYPE",
        viewType: n.type,
        dateMarker: e
      }) : this.dispatch({
        type: "CHANGE_DATE",
        dateMarker: e
      });
    };
    _proto19.getUnitViewSpec = function getUnitViewSpec(e) {
      var t,
          n,
          _this$getCurrentData = this.getCurrentData(),
          r = _this$getCurrentData.viewSpecs,
          i = _this$getCurrentData.toolbarConfig,
          s = [].concat(i.header ? i.header.viewsWithButtons : [], i.footer ? i.footer.viewsWithButtons : []);
      for (var _e27 in r) s.push(_e27);
      for (t = 0; t < s.length; t += 1) if (n = r[s[t]], n && n.singleUnit === e) return n;
      return null;
    };
    _proto19.prev = function prev() {
      this.unselect(), this.dispatch({
        type: "PREV"
      });
    };
    _proto19.next = function next() {
      this.unselect(), this.dispatch({
        type: "NEXT"
      });
    };
    _proto19.prevYear = function prevYear() {
      var e = this.getCurrentData();
      this.unselect(), this.dispatch({
        type: "CHANGE_DATE",
        dateMarker: e.dateEnv.addYears(e.currentDate, -1)
      });
    };
    _proto19.nextYear = function nextYear() {
      var e = this.getCurrentData();
      this.unselect(), this.dispatch({
        type: "CHANGE_DATE",
        dateMarker: e.dateEnv.addYears(e.currentDate, 1)
      });
    };
    _proto19.today = function today() {
      var e = this.getCurrentData();
      this.unselect(), this.dispatch({
        type: "CHANGE_DATE",
        dateMarker: e.nowManager.getDateMarker()
      });
    };
    _proto19.gotoDate = function gotoDate(e) {
      var t = this.getCurrentData();
      this.unselect(), this.dispatch({
        type: "CHANGE_DATE",
        dateMarker: t.dateEnv.createMarker(e)
      });
    };
    _proto19.incrementDate = function incrementDate(e) {
      var t = this.getCurrentData(),
          n = ft(e);
      n && (this.unselect(), this.dispatch({
        type: "CHANGE_DATE",
        dateMarker: t.dateEnv.add(t.currentDate, n)
      }));
    };
    _proto19.getDate = function getDate() {
      var e = this.getCurrentData();
      return e.dateEnv.toDate(e.currentDate);
    };
    _proto19.formatDate = function formatDate(e, t) {
      var _this$getCurrentData2 = this.getCurrentData(),
          n = _this$getCurrentData2.dateEnv;
      return n.format(n.createMarker(e), an(t));
    };
    _proto19.formatRange = function formatRange(e, t, n) {
      var _this$getCurrentData3 = this.getCurrentData(),
          r = _this$getCurrentData3.dateEnv;
      return r.formatRange(r.createMarker(e), r.createMarker(t), an(n), n);
    };
    _proto19.formatIso = function formatIso(e, t) {
      var _this$getCurrentData4 = this.getCurrentData(),
          n = _this$getCurrentData4.dateEnv;
      return n.formatIso(n.createMarker(e), {
        omitTime: t
      });
    };
    _proto19.select = function select(e, t) {
      var n;
      n = null == t ? null != e.start ? e : {
        start: e,
        end: null
      } : {
        start: e,
        end: t
      };
      var r = this.getCurrentData(),
          i = bi(n, r.dateEnv, ft({
            days: 1
          }));
      i && (this.dispatch({
        type: "SELECT_DATES",
        selection: i
      }), Qr(i, null, r));
    };
    _proto19.unselect = function unselect(e) {
      var t = this.getCurrentData();
      t.dateSelection && (this.dispatch({
        type: "UNSELECT_DATES"
      }), function (e, t) {
        t.emitter.trigger("unselect", {
          jsEvent: e ? e.origEvent : null,
          view: t.viewApi || t.calendarApi.view
        });
      }(e, t));
    };
    _proto19.addEvent = function addEvent(e, t) {
      var _wn;
      if (e instanceof Kr) {
        var _t22 = e._def,
            _n26 = e._instance;
        return this.getCurrentData().eventStore.defs[_t22.defId] || (this.dispatch({
          type: "ADD_EVENTS",
          eventStore: wr({
            def: _t22,
            instance: _n26
          })
        }), this.triggerEventAdd(e)), e;
      }
      var n,
          r = this.getCurrentData();
      if (t instanceof Jr) n = t.internalEventSource; else if ("boolean" == typeof t) t && (_wn = wn(r.eventSources), n = _wn[0], _wn); else if (null != t) {
        var _e28 = this.getEventSourceById(t);
        if (!_e28) return console.warn("Could not find an event source with ID \"" + t + "\""), null;
        n = _e28.internalEventSource;
      }
      var i = br(e, n, r, !1);
      if (i) {
        var _e29 = new Kr(r, i.def, i.def.recurringDef ? null : i.instance);
        return this.dispatch({
          type: "ADD_EVENTS",
          eventStore: wr(i)
        }), this.triggerEventAdd(_e29), _e29;
      }
      return null;
    };
    _proto19.triggerEventAdd = function triggerEventAdd(e) {
      var _this1 = this;
      var _this$getCurrentData5 = this.getCurrentData(),
          t = _this$getCurrentData5.emitter;
      t.trigger("eventAdd", {
        event: e,
        relatedEvents: [],
        revert: function revert() {
          _this1.dispatch({
            type: "REMOVE_EVENTS",
            eventStore: ei(e)
          });
        }
      });
    };
    _proto19.getEventById = function getEventById(e) {
      var t = this.getCurrentData(),
          _t$eventStore = t.eventStore,
          n = _t$eventStore.defs,
          r = _t$eventStore.instances;
      e = String(e);
      for (var _i10 in n) {
        var _s9 = n[_i10];
        if (_s9.publicId === e) {
          if (_s9.recurringDef) return new Kr(t, _s9, null);
          for (var _e30 in r) {
            var _n27 = r[_e30];
            if (_n27.defId === _s9.defId) return new Kr(t, _s9, _n27);
          }
        }
      }
      return null;
    };
    _proto19.getEvents = function getEvents() {
      var e = this.getCurrentData();
      return ti(e.eventStore, e);
    };
    _proto19.removeAllEvents = function removeAllEvents() {
      this.dispatch({
        type: "REMOVE_ALL_EVENTS"
      });
    };
    _proto19.getEventSources = function getEventSources() {
      var e = this.getCurrentData(),
          t = e.eventSources,
          n = [];
      for (var _r25 in t) n.push(new Jr(e, t[_r25]));
      return n;
    };
    _proto19.getEventSourceById = function getEventSourceById(e) {
      var t = this.getCurrentData(),
          n = t.eventSources;
      e = String(e);
      for (var _r26 in n) if (n[_r26].publicId === e) return new Jr(t, n[_r26]);
      return null;
    };
    _proto19.addEventSource = function addEventSource(e) {
      var t = this.getCurrentData();
      if (e instanceof Jr) return t.eventSources[e.internalEventSource.sourceId] || this.dispatch({
        type: "ADD_EVENT_SOURCES",
        sources: [e.internalEventSource]
      }), e;
      var n = Hr(e, t);
      return n ? (this.dispatch({
        type: "ADD_EVENT_SOURCES",
        sources: [n]
      }), new Jr(t, n)) : null;
    };
    _proto19.removeAllEventSources = function removeAllEventSources() {
      this.dispatch({
        type: "REMOVE_ALL_EVENT_SOURCES"
      });
    };
    _proto19.refetchEvents = function refetchEvents() {
      this.dispatch({
        type: "FETCH_EVENT_SOURCES",
        isRefetch: !0
      });
    };
    _proto19.scrollToTime = function scrollToTime(e) {
      var t = ft(e);
      t && this.trigger("_scrollRequest", {
        time: t
      });
    };
    return _createClass(Ni, [{
      key: "view",
      get: function get() {
        return this.getCurrentData().viewApi;
      }
    }]);
  }();

  function Pi(e, t) {
    return e.left >= t.left && e.left < t.right && e.top >= t.top && e.top < t.bottom;
  }

  function Hi(e, t) {
    var n = {
      left: Math.max(e.left, t.left),
      right: Math.min(e.right, t.right),
      top: Math.max(e.top, t.top),
      bottom: Math.min(e.bottom, t.bottom)
    };
    return n.left < n.right && n.top < n.bottom && n;
  }

  function Bi(e, t) {
    return {
      left: Math.min(Math.max(e.left, t.left), t.right),
      top: Math.min(Math.max(e.top, t.top), t.bottom)
    };
  }

  function ji(e) {
    return {
      left: (e.left + e.right) / 2,
      top: (e.top + e.bottom) / 2
    };
  }

  function zi(e, t) {
    return {
      left: e.left - t.left,
      top: e.top - t.top
    };
  }

  var Ui = {
    defs: {},
    instances: {}
  };
  var Li = /*#__PURE__*/function () {
    function Li() {
      this.getKeysForEventDefs = Gt(this._getKeysForEventDefs), this.splitDateSelection = Gt(this._splitDateSpan), this.splitEventStore = Gt(this._splitEventStore), this.splitIndividualUi = Gt(this._splitIndividualUi), this.splitEventDrag = Gt(this._splitInteraction), this.splitEventResize = Gt(this._splitInteraction), this.eventUiBuilders = {};
    }

    var _proto20 = Li.prototype;
    _proto20.splitProps = function splitProps(e) {
      var _this10 = this;
      var t = this.getKeyInfo(e),
          n = this.getKeysForEventDefs(e.eventStore),
          r = this.splitDateSelection(e.dateSelection),
          i = this.splitIndividualUi(e.eventUiBases, n),
          s = this.splitEventStore(e.eventStore, n),
          o = this.splitEventDrag(e.eventDrag),
          a = this.splitEventResize(e.eventResize),
          l = {};
      this.eventUiBuilders = An(t, function (e, t) {
        return _this10.eventUiBuilders[t] || Gt(Wi);
      });
      for (var _n28 in t) {
        var _c2 = t[_n28],
            _d2 = s[_n28] || Ui,
            _u2 = this.eventUiBuilders[_n28];
        l[_n28] = {
          businessHours: _c2.businessHours || e.businessHours,
          dateSelection: r[_n28] || null,
          eventStore: _d2,
          eventUiBases: _u2(e.eventUiBases[""], _c2.ui, i[_n28]),
          eventSelection: _d2.instances[e.eventSelection] ? e.eventSelection : "",
          eventDrag: o[_n28] || null,
          eventResize: a[_n28] || null
        };
      }
      return l;
    };
    _proto20._splitDateSpan = function _splitDateSpan(e) {
      var t = {};
      if (e) {
        var _n29 = this.getKeysForDateSpan(e);
        for (var _iterator13 = _createForOfIteratorHelperLoose(_n29), _step13; !(_step13 = _iterator13()).done;) {
          var _r27 = _step13.value;
          t[_r27] = e;
        }
      }
      return t;
    };
    _proto20._getKeysForEventDefs = function _getKeysForEventDefs(e) {
      var _this11 = this;
      return An(e.defs, function (e) {
        return _this11.getKeysForEventDef(e);
      });
    };
    _proto20._splitEventStore = function _splitEventStore(e, t) {
      var n = e.defs,
          r = e.instances,
          i = {};
      for (var _e31 in n) {
        for (var _iterator14 = _createForOfIteratorHelperLoose(t[_e31]), _step14; !(_step14 = _iterator14()).done;) {
          var _r28 = _step14.value;
          i[_r28] || (i[_r28] = {
            defs: {},
            instances: {}
          }), i[_r28].defs[_e31] = n[_e31];
        }
      }
      for (var _e32 in r) {
        var _n30 = r[_e32];
        for (var _iterator15 = _createForOfIteratorHelperLoose(t[_n30.defId]), _step15; !(_step15 = _iterator15()).done;) {
          var _r29 = _step15.value;
          i[_r29] && (i[_r29].instances[_e32] = _n30);
        }
      }
      return i;
    };
    _proto20._splitIndividualUi = function _splitIndividualUi(e, t) {
      var n = {};
      for (var _r30 in e) if (_r30) {
        for (var _iterator16 = _createForOfIteratorHelperLoose(t[_r30]), _step16; !(_step16 = _iterator16()).done;) {
          var _i11 = _step16.value;
          n[_i11] || (n[_i11] = {}), n[_i11][_r30] = e[_r30];
        }
      }
      return n;
    };
    _proto20._splitInteraction = function _splitInteraction(e) {
      var t = {};
      if (e) {
        var _n31 = this._splitEventStore(e.affectedEvents, this._getKeysForEventDefs(e.affectedEvents)),
            _r31 = this._getKeysForEventDefs(e.mutatedEvents),
            _i12 = this._splitEventStore(e.mutatedEvents, _r31),
            _s0 = function _s0(r) {
              t[r] || (t[r] = {
                affectedEvents: _n31[r] || Ui,
                mutatedEvents: _i12[r] || Ui,
                isEvent: e.isEvent
              });
            };
        for (var _e33 in _n31) _s0(_e33);
        for (var _e34 in _i12) _s0(_e34);
      }
      return t;
    };
    return Li;
  }();

  function Wi(e, t, n) {
    var r = [];
    e && r.push(e), t && r.push(t);
    var i = {
      "": Or(r)
    };
    return n && Object.assign(i, n), i;
  }

  function Fi(e, t, n, r) {
    return {
      dow: e.getUTCDay(),
      isDisabled: Boolean(r && (!r.activeRange || !ar(r.activeRange, e))),
      isOther: Boolean(r && !ar(r.currentRange, e)),
      isToday: Boolean(t && ar(t, e)),
      isPast: Boolean(n ? e < n : !!t && e < t.start),
      isFuture: Boolean(n ? e > n : !!t && e >= t.end)
    };
  }

  function Vi(e, t) {
    var n = ["fc-day", "fc-day-" + At[e.dow]];
    return e.isDisabled ? n.push("fc-day-disabled") : (e.isToday && (n.push("fc-day-today"), n.push(t.getClass("today"))), e.isPast && n.push("fc-day-past"), e.isFuture && n.push("fc-day-future"), e.isOther && n.push("fc-day-other")), n;
  }

  var Gi = an({
        year: "numeric",
        month: "long",
        day: "numeric"
      }),
      Qi = an({
        week: "long"
      });

  function qi(e, t, n, r) {
    if (n === void 0) {
      n = "day";
    }
    if (r === void 0) {
      r = !0;
    }
    var i = e.dateEnv,
        s = e.options,
        o = e.calendarApi;
    var a = i.format(t, "week" === n ? Qi : Gi);
    if (s.navLinks) {
      var _e35 = i.toDate(t);
      var _l5 = function _l5(e) {
        var r = "day" === n ? s.navLinkDayClick : "week" === n ? s.navLinkWeekClick : null;
        "function" == typeof r ? r.call(o, i.toDate(t), e) : ("string" == typeof r && (n = r), o.zoomTo(t, n));
      };
      return Object.assign({
        title: at(s.navLinkHint, [a, _e35], a),
        "data-navlink": ""
      }, r ? Qe(_l5) : {
        onClick: _l5
      });
    }
    return {
      "aria-label": a
    };
  }

  var Yi,
      Zi = null;

  function Xi() {
    return null === Zi && (Zi = function () {
      var e = document.createElement("div");
      Be(e, {
        position: "absolute",
        top: -1e3,
        left: 0,
        border: 0,
        padding: 0,
        overflow: "scroll",
        direction: "rtl"
      }), e.innerHTML = "<div></div>", document.body.appendChild(e);
      var t = e.firstChild.getBoundingClientRect().left > e.getBoundingClientRect().left;
      return Ie(e), t;
    }()), Zi;
  }

  function $i() {
    return Yi || (Yi = function () {
      var e = document.createElement("div");
      e.style.overflow = "scroll", e.style.position = "absolute", e.style.top = "-9999px", e.style.left = "-9999px", document.body.appendChild(e);
      var t = Ji(e);
      return document.body.removeChild(e), t;
    }()), Yi;
  }

  function Ji(e) {
    return {
      x: e.offsetHeight - e.clientHeight,
      y: e.offsetWidth - e.clientWidth
    };
  }

  function Ki(e, t) {
    if (t === void 0) {
      t = !1;
    }
    var n = window.getComputedStyle(e),
        r = parseInt(n.borderLeftWidth, 10) || 0,
        i = parseInt(n.borderRightWidth, 10) || 0,
        s = parseInt(n.borderTopWidth, 10) || 0,
        o = parseInt(n.borderBottomWidth, 10) || 0,
        a = Ji(e),
        l = a.y - r - i,
        c = {
          borderLeft: r,
          borderRight: i,
          borderTop: s,
          borderBottom: o,
          scrollbarBottom: a.x - s - o,
          scrollbarLeft: 0,
          scrollbarRight: 0
        };
    return Xi() && "rtl" === n.direction ? c.scrollbarLeft = l : c.scrollbarRight = l, t && (c.paddingLeft = parseInt(n.paddingLeft, 10) || 0, c.paddingRight = parseInt(n.paddingRight, 10) || 0, c.paddingTop = parseInt(n.paddingTop, 10) || 0, c.paddingBottom = parseInt(n.paddingBottom, 10) || 0), c;
  }

  function es(e, t, n) {
    if (t === void 0) {
      t = !1;
    }
    var r = n ? e.getBoundingClientRect() : ts(e),
        i = Ki(e, t),
        s = {
          left: r.left + i.borderLeft + i.scrollbarLeft,
          right: r.right - i.borderRight - i.scrollbarRight,
          top: r.top + i.borderTop,
          bottom: r.bottom - i.borderBottom - i.scrollbarBottom
        };
    return t && (s.left += i.paddingLeft, s.right -= i.paddingRight, s.top += i.paddingTop, s.bottom -= i.paddingBottom), s;
  }

  function ts(e) {
    var t = e.getBoundingClientRect();
    return {
      left: t.left + window.scrollX,
      top: t.top + window.scrollY,
      right: t.right + window.scrollX,
      bottom: t.bottom + window.scrollY
    };
  }

  function ns(e) {
    var t = [];
    for (; e instanceof HTMLElement;) {
      var _n32 = window.getComputedStyle(e);
      if ("fixed" === _n32.position) break;
      /(auto|scroll)/.test(_n32.overflow + _n32.overflowY + _n32.overflowX) && t.push(e), e = e.parentNode;
    }
    return t;
  }

  var rs = /*#__PURE__*/function () {
    function rs(e, t, n, r) {
      this.els = t;
      var i = this.originClientRect = e.getBoundingClientRect();
      n && this.buildElHorizontals(i.left), r && this.buildElVerticals(i.top);
    }

    var _proto21 = rs.prototype;
    _proto21.buildElHorizontals = function buildElHorizontals(e) {
      var t = [],
          n = [];
      for (var _iterator17 = _createForOfIteratorHelperLoose(this.els), _step17; !(_step17 = _iterator17()).done;) {
        var _r32 = _step17.value;
        var _i13 = _r32.getBoundingClientRect();
        t.push(_i13.left - e), n.push(_i13.right - e);
      }
      this.lefts = t, this.rights = n;
    };
    _proto21.buildElVerticals = function buildElVerticals(e) {
      var t = [],
          n = [];
      for (var _iterator18 = _createForOfIteratorHelperLoose(this.els), _step18; !(_step18 = _iterator18()).done;) {
        var _r33 = _step18.value;
        var _i14 = _r33.getBoundingClientRect();
        t.push(_i14.top - e), n.push(_i14.bottom - e);
      }
      this.tops = t, this.bottoms = n;
    };
    _proto21.leftToIndex = function leftToIndex(e) {
      var t,
          n = this.lefts,
          r = this.rights,
          i = n.length;
      for (t = 0; t < i; t += 1) if (e >= n[t] && e < r[t]) return t;
    };
    _proto21.topToIndex = function topToIndex(e) {
      var t,
          n = this.tops,
          r = this.bottoms,
          i = n.length;
      for (t = 0; t < i; t += 1) if (e >= n[t] && e < r[t]) return t;
    };
    _proto21.getWidth = function getWidth(e) {
      return this.rights[e] - this.lefts[e];
    };
    _proto21.getHeight = function getHeight(e) {
      return this.bottoms[e] - this.tops[e];
    };
    _proto21.similarTo = function similarTo(e) {
      return is(this.tops || [], e.tops || []) && is(this.bottoms || [], e.bottoms || []) && is(this.lefts || [], e.lefts || []) && is(this.rights || [], e.rights || []);
    };
    return rs;
  }();

  function is(e, t) {
    var n = e.length;
    if (n !== t.length) return !1;
    for (var _r34 = 0; _r34 < n; _r34++) if (Math.round(e[_r34]) !== Math.round(t[_r34])) return !1;
    return !0;
  }

  var ss = /*#__PURE__*/function () {
    function ss() {
    }

    var _proto22 = ss.prototype;
    _proto22.getMaxScrollTop = function getMaxScrollTop() {
      return this.getScrollHeight() - this.getClientHeight();
    };
    _proto22.getMaxScrollLeft = function getMaxScrollLeft() {
      return this.getScrollWidth() - this.getClientWidth();
    };
    _proto22.canScrollVertically = function canScrollVertically() {
      return this.getMaxScrollTop() > 0;
    };
    _proto22.canScrollHorizontally = function canScrollHorizontally() {
      return this.getMaxScrollLeft() > 0;
    };
    _proto22.canScrollUp = function canScrollUp() {
      return this.getScrollTop() > 0;
    };
    _proto22.canScrollDown = function canScrollDown() {
      return this.getScrollTop() < this.getMaxScrollTop();
    };
    _proto22.canScrollLeft = function canScrollLeft() {
      return this.getScrollLeft() > 0;
    };
    _proto22.canScrollRight = function canScrollRight() {
      return this.getScrollLeft() < this.getMaxScrollLeft();
    };
    return ss;
  }();
  var os = /*#__PURE__*/function (_ss) {
    function os(e) {
      var _this12;
      _this12 = _ss.call(this) || this, _this12.el = e;
      return _this12;
    }

    _inheritsLoose(os, _ss);
    var _proto23 = os.prototype;
    _proto23.getScrollTop = function getScrollTop() {
      return this.el.scrollTop;
    };
    _proto23.getScrollLeft = function getScrollLeft() {
      return this.el.scrollLeft;
    };
    _proto23.setScrollTop = function setScrollTop(e) {
      this.el.scrollTop = e;
    };
    _proto23.setScrollLeft = function setScrollLeft(e) {
      this.el.scrollLeft = e;
    };
    _proto23.getScrollWidth = function getScrollWidth() {
      return this.el.scrollWidth;
    };
    _proto23.getScrollHeight = function getScrollHeight() {
      return this.el.scrollHeight;
    };
    _proto23.getClientHeight = function getClientHeight() {
      return this.el.clientHeight;
    };
    _proto23.getClientWidth = function getClientWidth() {
      return this.el.clientWidth;
    };
    return os;
  }(ss);
  var as = /*#__PURE__*/function (_ss2) {
    function as() {
      return _ss2.apply(this, arguments) || this;
    }

    _inheritsLoose(as, _ss2);
    var _proto24 = as.prototype;
    _proto24.getScrollTop = function getScrollTop() {
      return window.scrollY;
    };
    _proto24.getScrollLeft = function getScrollLeft() {
      return window.scrollX;
    };
    _proto24.setScrollTop = function setScrollTop(e) {
      window.scroll(window.scrollX, e);
    };
    _proto24.setScrollLeft = function setScrollLeft(e) {
      window.scroll(e, window.scrollY);
    };
    _proto24.getScrollWidth = function getScrollWidth() {
      return document.documentElement.scrollWidth;
    };
    _proto24.getScrollHeight = function getScrollHeight() {
      return document.documentElement.scrollHeight;
    };
    _proto24.getClientHeight = function getClientHeight() {
      return document.documentElement.clientHeight;
    };
    _proto24.getClientWidth = function getClientWidth() {
      return document.documentElement.clientWidth;
    };
    return as;
  }(ss);
  var ls = /*#__PURE__*/function (_Vn4) {
    function ls() {
      var _this13;
      _this13 = _Vn4.apply(this, arguments) || this, _this13.uid = Ze();
      return _this13;
    }

    _inheritsLoose(ls, _Vn4);
    var _proto25 = ls.prototype;
    _proto25.prepareHits = function prepareHits() {
    };
    _proto25.queryHit = function queryHit(e, t, n, r) {
      return null;
    };
    _proto25.isValidSegDownEl = function isValidSegDownEl(e) {
      return !this.props.eventDrag && !this.props.eventResize && !Oe(e, ".fc-event-mirror");
    };
    _proto25.isValidDateDownEl = function isValidDateDownEl(e) {
      return !(Oe(e, ".fc-event:not(.fc-bg-event)") || Oe(e, ".fc-more-link") || Oe(e, "a[data-navlink]") || Oe(e, ".fc-popover"));
    };
    return ls;
  }(Vn);
  var cs = /*#__PURE__*/function () {
    function cs(e) {
      if (e === void 0) {
        e = function e(_e36) {
          return _e36.thickness || 1;
        };
      }
      this.getEntryThickness = e, this.strictOrder = !1, this.allowReslicing = !1, this.maxCoord = -1, this.maxStackCnt = -1, this.levelCoords = [], this.entriesByLevel = [], this.stackCnts = {};
    }

    var _proto26 = cs.prototype;
    _proto26.addSegs = function addSegs(e) {
      var t = [];
      for (var _iterator19 = _createForOfIteratorHelperLoose(e), _step19; !(_step19 = _iterator19()).done;) {
        var _n33 = _step19.value;
        this.insertEntry(_n33, t);
      }
      return t;
    };
    _proto26.insertEntry = function insertEntry(e, t) {
      var n = this.findInsertion(e);
      this.isInsertionValid(n, e) ? this.insertEntryAt(e, n) : this.handleInvalidInsertion(n, e, t);
    };
    _proto26.isInsertionValid = function isInsertionValid(e, t) {
      return (-1 === this.maxCoord || e.levelCoord + this.getEntryThickness(t) <= this.maxCoord) && (-1 === this.maxStackCnt || e.stackCnt < this.maxStackCnt);
    };
    _proto26.handleInvalidInsertion = function handleInvalidInsertion(e, t, n) {
      if (this.allowReslicing && e.touchingEntry) {
        var _r35 = Object.assign(Object.assign({}, t), {
          span: fs(t.span, e.touchingEntry.span)
        });
        n.push(_r35), this.splitEntry(t, e.touchingEntry, n);
      } else n.push(t);
    };
    _proto26.splitEntry = function splitEntry(e, t, n) {
      var r = e.span,
          i = t.span;
      r.start < i.start && this.insertEntry({
        index: e.index,
        thickness: e.thickness,
        span: {
          start: r.start,
          end: i.start
        }
      }, n), r.end > i.end && this.insertEntry({
        index: e.index,
        thickness: e.thickness,
        span: {
          start: i.end,
          end: r.end
        }
      }, n);
    };
    _proto26.insertEntryAt = function insertEntryAt(e, t) {
      var n = this.entriesByLevel,
          r = this.levelCoords;
      -1 === t.lateral ? (gs(r, t.level, t.levelCoord), gs(n, t.level, [e])) : gs(n[t.level], t.lateral, e), this.stackCnts[us(e)] = t.stackCnt;
    };
    _proto26.findInsertion = function findInsertion(e) {
      var t = this.levelCoords,
          n = this.entriesByLevel,
          r = this.strictOrder,
          i = this.stackCnts,
          s = t.length,
          o = 0,
          a = -1,
          l = -1,
          c = null,
          d = 0;
      for (var _u3 = 0; _u3 < s; _u3 += 1) {
        var _s1 = t[_u3];
        if (!r && _s1 >= o + this.getEntryThickness(e)) break;
        var _h2 = void 0,
            _f2 = n[_u3],
            _g2 = ps(_f2, e.span.start, ds),
            _p = _g2[0] + _g2[1];
        for (; (_h2 = _f2[_p]) && _h2.span.start < e.span.end;) {
          var _e37 = _s1 + this.getEntryThickness(_h2);
          _e37 > o && (o = _e37, c = _h2, a = _u3, l = _p), _e37 === o && (d = Math.max(d, i[us(_h2)] + 1)), _p += 1;
        }
      }
      var u = 0;
      if (c) for (u = a + 1; u < s && t[u] < o;) u += 1;
      var h = -1;
      return u < s && t[u] === o && (h = ps(n[u], e.span.end, ds)[0]), {
        touchingLevel: a,
        touchingLateral: l,
        touchingEntry: c,
        stackCnt: d,
        levelCoord: o,
        level: u,
        lateral: h
      };
    };
    _proto26.toRects = function toRects() {
      var e = this.entriesByLevel,
          t = this.levelCoords,
          n = e.length,
          r = [];
      for (var _i15 = 0; _i15 < n; _i15 += 1) {
        var _n34 = e[_i15],
            _s10 = t[_i15];
        for (var _iterator20 = _createForOfIteratorHelperLoose(_n34), _step20; !(_step20 = _iterator20()).done;) {
          var _e38 = _step20.value;
          r.push(Object.assign(Object.assign({}, _e38), {
            thickness: this.getEntryThickness(_e38),
            levelCoord: _s10
          }));
        }
      }
      return r;
    };
    return cs;
  }();

  function ds(e) {
    return e.span.end;
  }

  function us(e) {
    return e.index + ":" + e.span.start;
  }

  function hs(e) {
    var t = [];
    for (var _iterator21 = _createForOfIteratorHelperLoose(e), _step21; !(_step21 = _iterator21()).done;) {
      var _i16 = _step21.value;
      var _e39 = [],
          _s11 = {
            span: _i16.span,
            entries: [_i16]
          };
      for (var _iterator22 = _createForOfIteratorHelperLoose(t), _step22; !(_step22 = _iterator22()).done;) {
        var _i17 = _step22.value;
        fs(_i17.span, _s11.span) ? _s11 = {
          entries: _i17.entries.concat(_s11.entries),
          span: (n = _i17.span, r = _s11.span, {
            start: Math.min(n.start, r.start),
            end: Math.max(n.end, r.end)
          })
        } : _e39.push(_i17);
      }
      _e39.push(_s11), t = _e39;
    }
    var n, r;
    return t;
  }

  function fs(e, t) {
    var n = Math.max(e.start, t.start),
        r = Math.min(e.end, t.end);
    return n < r ? {
      start: n,
      end: r
    } : null;
  }

  function gs(e, t, n) {
    e.splice(t, 0, n);
  }

  function ps(e, t, n) {
    var r = 0,
        i = e.length;
    if (!i || t < n(e[r])) return [0, 0];
    if (t > n(e[i - 1])) return [i, 0];
    for (; r < i;) {
      var _s12 = Math.floor(r + (i - r) / 2),
          _o1 = n(e[_s12]);
      if (t < _o1) i = _s12; else {
        if (!(t > _o1)) return [_s12, 1];
        r = _s12 + 1;
      }
    }
    return [r, 0];
  }

  var ms = /*#__PURE__*/function () {
    function ms(e, t) {
      this.emitter = new Fr();
    }

    var _proto27 = ms.prototype;
    _proto27.destroy = function destroy() {
    };
    _proto27.setMirrorIsVisible = function setMirrorIsVisible(e) {
    };
    _proto27.setMirrorNeedsRevert = function setMirrorNeedsRevert(e) {
    };
    _proto27.setAutoScrollEnabled = function setAutoScrollEnabled(e) {
    };
    return ms;
  }();
  var vs = {},
      ys = {
        startTime: ft,
        duration: ft,
        create: Boolean,
        sourceId: String
      };

  function bs(e) {
    var _vn3 = vn(e, ys),
        t = _vn3.refined,
        n = _vn3.extra;
    return {
      startTime: t.startTime || null,
      duration: t.duration || null,
      create: null == t.create || t.create,
      sourceId: t.sourceId,
      leftoverProps: n
    };
  }

  function Es(e, t) {
    return an(!e || t > 10 ? {
      weekday: "short"
    } : t > 1 ? {
      weekday: "short",
      month: "numeric",
      day: "numeric",
      omitCommas: !0
    } : {
      weekday: "long"
    });
  }

  var Ss = "fc-col-header-cell";

  function As(e) {
    return e.text;
  }

  var Ds = /*#__PURE__*/function (_Vn5) {
    function Ds() {
      return _Vn5.apply(this, arguments) || this;
    }

    _inheritsLoose(Ds, _Vn5);
    var _proto28 = Ds.prototype;
    _proto28.render = function render() {
      var _this$context = this.context,
          e = _this$context.dateEnv,
          t = _this$context.options,
          n = _this$context.theme,
          r = _this$context.viewApi,
          i = this.props,
          s = i.date,
          o = i.dateProfile,
          a = Fi(s, i.todayRange, null, o),
          l = [Ss].concat(Vi(a, n)),
          c = e.format(s, i.dayHeaderFormat),
          d = !a.isDisabled && i.colCnt > 1 ? qi(this.context, s) : {},
          u = e.toDate(s);
      e.namedTimeZoneImpl && (u = Ct(u, 36e5));
      var h = Object.assign(Object.assign(Object.assign({
        date: u,
        view: r
      }, i.extraRenderProps), {
        text: c
      }), a);
      return p($n, {
        elTag: "th",
        elClasses: l,
        elAttrs: Object.assign({
          role: "columnheader",
          colSpan: i.colSpan,
          "data-date": a.isDisabled ? void 0 : Lt(s)
        }, i.extraDataAttrs),
        renderProps: h,
        generatorName: "dayHeaderContent",
        customGenerator: t.dayHeaderContent,
        defaultGenerator: As,
        classNameGenerator: t.dayHeaderClassNames,
        didMount: t.dayHeaderDidMount,
        willUnmount: t.dayHeaderWillUnmount
      }, function (e) {
        return p("div", {
          className: "fc-scrollgrid-sync-inner"
        }, !a.isDisabled && p(e, {
          elTag: "a",
          elAttrs: d,
          elClasses: ["fc-col-header-cell-cushion", i.isSticky && "fc-sticky"]
        }));
      });
    };
    return Ds;
  }(Vn);
  var ws = an({
    weekday: "long"
  });
  var Cs = /*#__PURE__*/function (_Vn6) {
    function Cs() {
      return _Vn6.apply(this, arguments) || this;
    }

    _inheritsLoose(Cs, _Vn6);
    var _proto29 = Cs.prototype;
    _proto29.render = function render() {
      var e = this.props,
          _this$context2 = this.context,
          t = _this$context2.dateEnv,
          n = _this$context2.theme,
          r = _this$context2.viewApi,
          i = _this$context2.options,
          s = wt(new Date(2592e5), e.dow),
          o = {
            dow: e.dow,
            isDisabled: !1,
            isFuture: !1,
            isPast: !1,
            isToday: !1,
            isOther: !1
          },
          a = t.format(s, e.dayHeaderFormat),
          l = Object.assign(Object.assign(Object.assign(Object.assign({
            date: s
          }, o), {
            view: r
          }), e.extraRenderProps), {
            text: a
          });
      return p($n, {
        elTag: "th",
        elClasses: [Ss].concat(Vi(o, n), e.extraClassNames || []),
        elAttrs: Object.assign({
          role: "columnheader",
          colSpan: e.colSpan
        }, e.extraDataAttrs),
        renderProps: l,
        generatorName: "dayHeaderContent",
        customGenerator: i.dayHeaderContent,
        defaultGenerator: As,
        classNameGenerator: i.dayHeaderClassNames,
        didMount: i.dayHeaderDidMount,
        willUnmount: i.dayHeaderWillUnmount
      }, function (n) {
        return p("div", {
          className: "fc-scrollgrid-sync-inner"
        }, p(n, {
          elTag: "a",
          elClasses: ["fc-col-header-cell-cushion", e.isSticky && "fc-sticky"],
          elAttrs: {
            "aria-label": t.format(s, ws)
          }
        }));
      });
    };
    return Cs;
  }(Vn);
  var Rs = /*#__PURE__*/function (_Vn7) {
    function Rs() {
      var _this14;
      _this14 = _Vn7.apply(this, arguments) || this, _this14.createDayHeaderFormatter = Gt(xs);
      return _this14;
    }

    _inheritsLoose(Rs, _Vn7);
    var _proto30 = Rs.prototype;
    _proto30.render = function render() {
      var e = this.context,
          _this$props4 = this.props,
          t = _this$props4.dates,
          n = _this$props4.dateProfile,
          r = _this$props4.datesRepDistinctDays,
          i = _this$props4.renderIntro,
          s = this.createDayHeaderFormatter(e.options.dayHeaderFormat, r, t.length);
      return p(Ii, {
        unit: "day"
      }, function (e, o) {
        return p("tr", {
          role: "row"
        }, i && i("day"), t.map(function (e) {
          return r ? p(Ds, {
            key: e.toISOString(),
            date: e,
            dateProfile: n,
            todayRange: o,
            colCnt: t.length,
            dayHeaderFormat: s
          }) : p(Cs, {
            key: e.getUTCDay(),
            dow: e.getUTCDay(),
            dayHeaderFormat: s
          });
        }));
      });
    };
    return Rs;
  }(Vn);

  function xs(e, t, n) {
    return e || Es(t, n);
  }

  var _s = /*#__PURE__*/function () {
    function _s(e, t) {
      var n = e.start,
          r = e.end,
          i = [],
          s = [],
          o = -1;
      for (; n < r;) t.isHiddenDay(n) ? i.push(o + .5) : (o += 1, i.push(o), s.push(n)), n = wt(n, 1);
      this.dates = s, this.indices = i, this.cnt = s.length;
    }

    var _proto31 = _s.prototype;
    _proto31.sliceRange = function sliceRange(e) {
      var t = this.getDateDayIndex(e.start),
          n = this.getDateDayIndex(wt(e.end, -1)),
          r = Math.max(0, t),
          i = Math.min(this.cnt - 1, n);
      return r = Math.ceil(r), i = Math.floor(i), r <= i ? {
        firstIndex: r,
        lastIndex: i,
        isStart: t === r,
        isEnd: n === i
      } : null;
    };
    _proto31.getDateDayIndex = function getDateDayIndex(e) {
      var t = this.indices,
          n = Math.floor(xt(this.dates[0], e));
      return n < 0 ? t[0] - 1 : n >= t.length ? t[t.length - 1] + 1 : t[n];
    };
    return _s;
  }();
  var Ts = /*#__PURE__*/function () {
    function Ts(e, t) {
      var n,
          r,
          i,
          s = e.dates;
      if (t) {
        for (r = s[0].getUTCDay(), n = 1; n < s.length && s[n].getUTCDay() !== r; n += 1) ;
        i = Math.ceil(s.length / n);
      } else i = 1, n = s.length;
      this.rowCnt = i, this.colCnt = n, this.daySeries = e, this.cells = this.buildCells(), this.headerDates = this.buildHeaderDates();
    }

    var _proto32 = Ts.prototype;
    _proto32.buildCells = function buildCells() {
      var e = [];
      for (var _t23 = 0; _t23 < this.rowCnt; _t23 += 1) {
        var _n35 = [];
        for (var _e40 = 0; _e40 < this.colCnt; _e40 += 1) _n35.push(this.buildCell(_t23, _e40));
        e.push(_n35);
      }
      return e;
    };
    _proto32.buildCell = function buildCell(e, t) {
      var n = this.daySeries.dates[e * this.colCnt + t];
      return {
        key: n.toISOString(),
        date: n
      };
    };
    _proto32.buildHeaderDates = function buildHeaderDates() {
      var e = [];
      for (var _t24 = 0; _t24 < this.colCnt; _t24 += 1) e.push(this.cells[0][_t24].date);
      return e;
    };
    _proto32.sliceRange = function sliceRange(e) {
      var t = this.colCnt,
          n = this.daySeries.sliceRange(e),
          r = [];
      if (n) {
        var _e41 = n.firstIndex,
            _i18 = n.lastIndex,
            _s13 = _e41;
        for (; _s13 <= _i18;) {
          var _o10 = Math.floor(_s13 / t),
              _a5 = Math.min((_o10 + 1) * t, _i18 + 1);
          r.push({
            row: _o10,
            firstCol: _s13 % t,
            lastCol: (_a5 - 1) % t,
            isStart: n.isStart && _s13 === _e41,
            isEnd: n.isEnd && _a5 - 1 === _i18
          }), _s13 = _a5;
        }
      }
      return r;
    };
    return Ts;
  }();
  var ks = /*#__PURE__*/function () {
    function ks() {
      this.sliceBusinessHours = Gt(this._sliceBusinessHours), this.sliceDateSelection = Gt(this._sliceDateSpan), this.sliceEventStore = Gt(this._sliceEventStore), this.sliceEventDrag = Gt(this._sliceInteraction), this.sliceEventResize = Gt(this._sliceInteraction), this.forceDayIfListItem = !1;
    }

    var _proto33 = ks.prototype;
    _proto33.sliceProps = function sliceProps(e, t, n, r) {
      for (var _len4 = arguments.length, i = new Array(_len4 > 4 ? _len4 - 4 : 0), _key4 = 4; _key4 < _len4; _key4++) {
        i[_key4 - 4] = arguments[_key4];
      }
      var s = e.eventUiBases,
          o = this.sliceEventStore.apply(this, [e.eventStore, s, t, n].concat(i));
      return {
        dateSelectionSegs: this.sliceDateSelection.apply(this, [e.dateSelection, t, n, s, r].concat(i)),
        businessHourSegs: this.sliceBusinessHours.apply(this, [e.businessHours, t, n, r].concat(i)),
        fgEventSegs: o.fg,
        bgEventSegs: o.bg,
        eventDrag: this.sliceEventDrag.apply(this, [e.eventDrag, s, t, n].concat(i)),
        eventResize: this.sliceEventResize.apply(this, [e.eventResize, s, t, n].concat(i)),
        eventSelection: e.eventSelection
      };
    };
    _proto33.sliceNowDate = function sliceNowDate(e, t, n, r) {
      for (var _len5 = arguments.length, i = new Array(_len5 > 4 ? _len5 - 4 : 0), _key5 = 4; _key5 < _len5; _key5++) {
        i[_key5 - 4] = arguments[_key5];
      }
      return this._sliceDateSpan.apply(this, [{
        range: {
          start: e,
          end: Ct(e, 1)
        },
        allDay: !1
      }, t, n, {}, r].concat(i));
    };
    _proto33._sliceBusinessHours = function _sliceBusinessHours(e, t, n, r) {
      for (var _len6 = arguments.length, i = new Array(_len6 > 4 ? _len6 - 4 : 0), _key6 = 4; _key6 < _len6; _key6++) {
        i[_key6 - 4] = arguments[_key6];
      }
      return e ? this._sliceEventStore.apply(this, [gr(e, Ms(t, Boolean(n)), r), {}, t, n].concat(i)).bg : [];
    };
    _proto33._sliceEventStore = function _sliceEventStore(e, t, n, r) {
      if (e) {
        var _s14 = ni(e, t, Ms(n, Boolean(r)), r);
        for (var _len7 = arguments.length, i = new Array(_len7 > 4 ? _len7 - 4 : 0), _key7 = 4; _key7 < _len7; _key7++) {
          i[_key7 - 4] = arguments[_key7];
        }
        return {
          bg: this.sliceEventRanges(_s14.bg, i),
          fg: this.sliceEventRanges(_s14.fg, i)
        };
      }
      return {
        bg: [],
        fg: []
      };
    };
    _proto33._sliceInteraction = function _sliceInteraction(e, t, n, r) {
      if (!e) return null;
      var s = ni(e.mutatedEvents, t, Ms(n, Boolean(r)), r);
      for (var _len8 = arguments.length, i = new Array(_len8 > 4 ? _len8 - 4 : 0), _key8 = 4; _key8 < _len8; _key8++) {
        i[_key8 - 4] = arguments[_key8];
      }
      return {
        segs: this.sliceEventRanges(s.fg, i),
        affectedInstances: e.affectedEvents.instances,
        isEvent: e.isEvent
      };
    };
    _proto33._sliceDateSpan = function _sliceDateSpan(e, t, n, r, i) {
      if (!e) return [];
      var o = Ms(t, Boolean(n)),
          a = rr(e.range, o);
      if (a) {
        for (var _len9 = arguments.length, s = new Array(_len9 > 5 ? _len9 - 5 : 0), _key9 = 5; _key9 < _len9; _key9++) {
          s[_key9 - 5] = arguments[_key9];
        }
        var _t25 = function (e, t, n) {
              var r = Er({
                    editable: !1
                  }, n),
                  i = Ar(r.refined, r.extra, "", e.allDay, !0, n);
              return {
                def: i,
                ui: ai(i, t),
                instance: fr(i.defId, e.range),
                range: e.range,
                isStart: !0,
                isEnd: !0
              };
            }(e = Object.assign(Object.assign({}, e), {
              range: a
            }), r, i),
            _n36 = this.sliceRange.apply(this, [e.range].concat(s));
        for (var _iterator23 = _createForOfIteratorHelperLoose(_n36), _step23; !(_step23 = _iterator23()).done;) {
          var _e42 = _step23.value;
          _e42.eventRange = _t25;
        }
        return _n36;
      }
      return [];
    };
    _proto33.sliceEventRanges = function sliceEventRanges(e, t) {
      var n = [];
      for (var _iterator24 = _createForOfIteratorHelperLoose(e), _step24; !(_step24 = _iterator24()).done;) {
        var _r36 = _step24.value;
        n.push.apply(n, this.sliceEventRange(_r36, t));
      }
      return n;
    };
    _proto33.sliceEventRange = function sliceEventRange(e, t) {
      var n = e.range;
      this.forceDayIfListItem && "list-item" === e.ui.display && (n = {
        start: n.start,
        end: wt(n.start, 1)
      });
      var r = this.sliceRange.apply(this, [n].concat(t));
      for (var _iterator25 = _createForOfIteratorHelperLoose(r), _step25; !(_step25 = _iterator25()).done;) {
        var _t26 = _step25.value;
        _t26.eventRange = e, _t26.isStart = e.isStart && _t26.isStart, _t26.isEnd = e.isEnd && _t26.isEnd;
      }
      return r;
    };
    return ks;
  }();

  function Ms(e, t) {
    var n = e.activeRange;
    return t ? n : {
      start: Ct(n.start, e.slotMinTime.milliseconds),
      end: Ct(n.end, e.slotMaxTime.milliseconds - 864e5)
    };
  }

  function Is(e, t, n) {
    var r = e.mutatedEvents.instances;
    for (var _e43 in r) if (!or(t.validRange, r[_e43].range)) return !1;
    return Ns({
      eventDrag: e
    }, n);
  }

  function Os(e, t, n) {
    return !!or(t.validRange, e.range) && Ns({
      dateSelection: e
    }, n);
  }

  function Ns(e, t) {
    var n = t.getCurrentData(),
        r = Object.assign({
          businessHours: n.businessHours,
          dateSelection: "",
          eventStore: n.eventStore,
          eventUiBases: n.eventUiBases,
          eventSelection: "",
          eventDrag: null,
          eventResize: null
        }, e);
    return (t.pluginHooks.isPropsValid || Ps)(r, t);
  }

  function Ps(e, t, n, r) {
    if (n === void 0) {
      n = {};
    }
    return !(e.eventDrag && !function (e, t, n, r) {
      var i = t.getCurrentData(),
          s = e.eventDrag,
          o = s.mutatedEvents,
          a = o.defs,
          l = o.instances,
          c = oi(a, s.isEvent ? e.eventUiBases : {
            "": i.selectionConfig
          });
      r && (c = An(c, r));
      var d = (g = e.eventStore, p = s.affectedEvents.instances, {
            defs: g.defs,
            instances: Sn(g.instances, function (e) {
              return !p[e.instanceId];
            })
          }),
          u = d.defs,
          h = d.instances,
          f = oi(u, e.eventUiBases);
      var g, p;
      for (var _r37 in l) {
        var _o11 = l[_r37],
            _g3 = _o11.range,
            _p2 = c[_o11.defId],
            _m = a[_o11.defId];
        if (!Hs(_p2.constraints, _g3, d, e.businessHours, t)) return !1;
        var _v = t.options.eventOverlap,
            _y = "function" == typeof _v ? _v : null;
        for (var _e44 in h) {
          var _n37 = h[_e44];
          if (sr(_g3, _n37.range)) {
            if (!1 === f[_n37.defId].overlap && s.isEvent) return !1;
            if (!1 === _p2.overlap) return !1;
            if (_y && !_y(new Kr(t, u[_n37.defId], _n37), new Kr(t, _m, _o11))) return !1;
          }
        }
        var _b = i.eventStore;
        for (var _iterator26 = _createForOfIteratorHelperLoose(_p2.allows), _step26; !(_step26 = _iterator26()).done;) {
          var _e45 = _step26.value;
          var _i19 = void 0,
              _s15 = Object.assign(Object.assign({}, n), {
                range: _o11.range,
                allDay: _m.allDay
              }),
              _a6 = _b.defs[_m.defId],
              _l6 = _b.instances[_r37];
          if (_i19 = _a6 ? new Kr(t, _a6, _l6) : new Kr(t, _m), !_e45(qr(_s15, t), _i19)) return !1;
        }
      }
      return !0;
    }(e, t, n, r)) && !(e.dateSelection && !function (e, t, n, r) {
      var i = e.eventStore,
          s = i.defs,
          o = i.instances,
          a = e.dateSelection,
          l = a.range,
          _t$getCurrentData = t.getCurrentData(),
          c = _t$getCurrentData.selectionConfig;
      r && (c = r(c));
      if (!Hs(c.constraints, l, i, e.businessHours, t)) return !1;
      var d = t.options.selectOverlap,
          u = "function" == typeof d ? d : null;
      for (var _e46 in o) {
        var _n38 = o[_e46];
        if (sr(l, _n38.range)) {
          if (!1 === c.overlap) return !1;
          if (u && !u(new Kr(t, s[_n38.defId], _n38), null)) return !1;
        }
      }
      for (var _iterator27 = _createForOfIteratorHelperLoose(c.allows), _step27; !(_step27 = _iterator27()).done;) {
        var _e47 = _step27.value;
        var _r38 = Object.assign(Object.assign({}, n), a);
        if (!_e47(qr(_r38, t), null)) return !1;
      }
      return !0;
    }(e, t, n, r));
  }

  function Hs(e, t, n, r, i) {
    for (var _iterator28 = _createForOfIteratorHelperLoose(e), _step28; !(_step28 = _iterator28()).done;) {
      var _s16 = _step28.value;
      if (!zs(Bs(_s16, t, n, r, i), t)) return !1;
    }
    return !0;
  }

  function Bs(e, t, n, r, i) {
    return "businessHours" === e ? js(gr(r, t, i)) : "string" == typeof e ? js(_r(n, function (t) {
      return t.groupId === e;
    })) : "object" == typeof e && e ? js(gr(e, t, i)) : [];
  }

  function js(e) {
    var t = e.instances,
        n = [];
    for (var _e48 in t) n.push(t[_e48].range);
    return n;
  }

  function zs(e, t) {
    for (var _iterator29 = _createForOfIteratorHelperLoose(e), _step29; !(_step29 = _iterator29()).done;) {
      var _n39 = _step29.value;
      if (or(_n39, t)) return !0;
    }
    return !1;
  }

  var Us = /^(visible|hidden)$/;
  var Ls = /*#__PURE__*/function (_Vn8) {
    function Ls() {
      var _this15;
      _this15 = _Vn8.apply(this, arguments) || this, _this15.handleEl = function (e) {
        _this15.el = e, Gn(_this15.props.elRef, e);
      };
      return _this15;
    }

    _inheritsLoose(Ls, _Vn8);
    var _proto34 = Ls.prototype;
    _proto34.render = function render() {
      var e = this.props,
          t = e.liquid,
          n = e.liquidIsAbsolute,
          r = t && n,
          i = ["fc-scroller"];
      return t && (n ? i.push("fc-scroller-liquid-absolute") : i.push("fc-scroller-liquid")), p("div", {
        ref: this.handleEl,
        className: i.join(" "),
        style: {
          overflowX: e.overflowX,
          overflowY: e.overflowY,
          left: r && -(e.overcomeLeft || 0) || "",
          right: r && -(e.overcomeRight || 0) || "",
          bottom: r && -(e.overcomeBottom || 0) || "",
          marginLeft: !r && -(e.overcomeLeft || 0) || "",
          marginRight: !r && -(e.overcomeRight || 0) || "",
          marginBottom: !r && -(e.overcomeBottom || 0) || "",
          maxHeight: e.maxHeight || ""
        }
      }, e.children);
    };
    _proto34.needsXScrolling = function needsXScrolling() {
      if (Us.test(this.props.overflowX)) return !1;
      var e = this.el,
          t = this.el.getBoundingClientRect().width - this.getYScrollbarWidth(),
          n = e.children;
      for (var _e49 = 0; _e49 < n.length; _e49 += 1) {
        if (n[_e49].getBoundingClientRect().width > t) return !0;
      }
      return !1;
    };
    _proto34.needsYScrolling = function needsYScrolling() {
      if (Us.test(this.props.overflowY)) return !1;
      var e = this.el,
          t = this.el.getBoundingClientRect().height - this.getXScrollbarWidth(),
          n = e.children;
      for (var _e50 = 0; _e50 < n.length; _e50 += 1) {
        if (n[_e50].getBoundingClientRect().height > t) return !0;
      }
      return !1;
    };
    _proto34.getXScrollbarWidth = function getXScrollbarWidth() {
      return Us.test(this.props.overflowX) ? 0 : this.el.offsetHeight - this.el.clientHeight;
    };
    _proto34.getYScrollbarWidth = function getYScrollbarWidth() {
      return Us.test(this.props.overflowY) ? 0 : this.el.offsetWidth - this.el.clientWidth;
    };
    return Ls;
  }(Vn);
  var Ws = /*#__PURE__*/function () {
    function Ws(e) {
      var _this16 = this;
      this.masterCallback = e, this.currentMap = {}, this.depths = {}, this.callbackMap = {}, this.handleValue = function (e, t) {
        var n = _this16.depths,
            r = _this16.currentMap,
            i = !1,
            s = !1;
        null !== e ? (i = t in r, r[t] = e, n[t] = (n[t] || 0) + 1, s = !0) : (n[t] -= 1, n[t] || (delete r[t], delete _this16.callbackMap[t], i = !0)), _this16.masterCallback && (i && _this16.masterCallback(null, String(t)), s && _this16.masterCallback(e, String(t)));
      };
    }

    var _proto35 = Ws.prototype;
    _proto35.createRef = function createRef(e) {
      var _this17 = this;
      var t = this.callbackMap[e];
      return t || (t = this.callbackMap[e] = function (t) {
        _this17.handleValue(t, String(e));
      }), t;
    };
    _proto35.collect = function collect(e, t, n) {
      return Tn(this.currentMap, e, t, n);
    };
    _proto35.getAll = function getAll() {
      return wn(this.currentMap);
    };
    return Ws;
  }();

  function Fs(e) {
    var t = Pe(e, ".fc-scrollgrid-shrink"),
        n = 0;
    for (var _iterator30 = _createForOfIteratorHelperLoose(t), _step30; !(_step30 = _iterator30()).done;) {
      var _e51 = _step30.value;
      n = Math.max(n, dt(_e51));
    }
    return Math.ceil(n);
  }

  function Vs(e, t) {
    return e.liquid && t.liquid;
  }

  function Gs(e, t) {
    return null != t.maxHeight || Vs(e, t);
  }

  function Qs(e, t, n, r) {
    var i = n.expandRows;
    return "function" == typeof t.content ? t.content(n) : p("table", {
      role: "presentation",
      className: [t.tableClassName, e.syncRowHeights ? "fc-scrollgrid-sync-table" : ""].join(" "),
      style: {
        minWidth: n.tableMinWidth,
        width: n.clientWidth,
        height: i ? n.clientHeight : ""
      }
    }, n.tableColGroupNode, p(r ? "thead" : "tbody", {
      role: "presentation"
    }, "function" == typeof t.rowContent ? t.rowContent(n) : t.rowContent));
  }

  function qs(e, t) {
    return St(e, t, Cn);
  }

  function Ys(e, t) {
    var n = [];
    for (var _iterator31 = _createForOfIteratorHelperLoose(e), _step31; !(_step31 = _iterator31()).done;) {
      var _r39 = _step31.value;
      var _e52 = _r39.span || 1;
      for (var _i20 = 0; _i20 < _e52; _i20 += 1) n.push(p("col", {
        style: {
          width: "shrink" === _r39.width ? Zs(t) : _r39.width || "",
          minWidth: _r39.minWidth || ""
        }
      }));
    }
    return p.apply(void 0, ["colgroup", {}].concat(n));
  }

  function Zs(e) {
    return null == e ? 4 : e;
  }

  function Xs(e) {
    for (var _iterator32 = _createForOfIteratorHelperLoose(e), _step32; !(_step32 = _iterator32()).done;) {
      var _t27 = _step32.value;
      if ("shrink" === _t27.width) return !0;
    }
    return !1;
  }

  function $s(e, t) {
    var n = ["fc-scrollgrid", t.theme.getClass("table")];
    return e && n.push("fc-scrollgrid-liquid"), n;
  }

  function Js(e, t) {
    var n = ["fc-scrollgrid-section", "fc-scrollgrid-section-" + e.type, e.className];
    return t && e.liquid && null == e.maxHeight && n.push("fc-scrollgrid-section-liquid"), e.isSticky && n.push("fc-scrollgrid-section-sticky"), n;
  }

  function Ks(e) {
    return p("div", {
      className: "fc-scrollgrid-sticky-shim",
      style: {
        width: e.clientWidth,
        minWidth: e.tableMinWidth
      }
    });
  }

  function eo(e) {
    var t = e.stickyHeaderDates;
    return null != t && "auto" !== t || (t = "auto" === e.height || "auto" === e.viewHeight), t;
  }

  function to(e) {
    var t = e.stickyFooterScrollbar;
    return null != t && "auto" !== t || (t = "auto" === e.height || "auto" === e.viewHeight), t;
  }

  var no = /*#__PURE__*/function (_Vn9) {
    function no() {
      var _this18;
      _this18 = _Vn9.apply(this, arguments) || this, _this18.processCols = Gt(function (e) {
        return e;
      }, qs), _this18.renderMicroColGroup = Gt(Ys), _this18.scrollerRefs = new Ws(), _this18.scrollerElRefs = new Ws(_this18._handleScrollerEl.bind(_assertThisInitialized(_this18))), _this18.state = {
        shrinkWidth: null,
        forceYScrollbars: !1,
        scrollerClientWidths: {},
        scrollerClientHeights: {}
      }, _this18.handleSizing = function () {
        _this18.safeSetState(Object.assign({
          shrinkWidth: _this18.computeShrinkWidth()
        }, _this18.computeScrollerDims()));
      };
      return _this18;
    }

    _inheritsLoose(no, _Vn9);
    var _proto36 = no.prototype;
    _proto36.render = function render() {
      var e = this.props,
          t = this.state,
          n = this.context,
          r = e.sections || [],
          i = this.processCols(e.cols),
          s = this.renderMicroColGroup(i, t.shrinkWidth),
          o = $s(e.liquid, n);
      e.collapsibleWidth && o.push("fc-scrollgrid-collapsible");
      var a,
          l = r.length,
          c = 0,
          d = [],
          u = [],
          h = [];
      for (; c < l && "header" === (a = r[c]).type;) d.push(this.renderSection(a, s, !0)), c += 1;
      for (; c < l && "body" === (a = r[c]).type;) u.push(this.renderSection(a, s, !1)), c += 1;
      for (; c < l && "footer" === (a = r[c]).type;) h.push(this.renderSection(a, s, !0)), c += 1;
      var f = !xi();
      var g = {
        role: "rowgroup"
      };
      return p("table", {
        role: "grid",
        className: o.join(" "),
        style: {
          height: e.height
        }
      }, Boolean(!f && d.length) && p.apply(void 0, ["thead", g].concat(d)), Boolean(!f && u.length) && p.apply(void 0, ["tbody", g].concat(u)), Boolean(!f && h.length) && p.apply(void 0, ["tfoot", g].concat(h)), f && p.apply(void 0, ["tbody", g].concat(d, u, h)));
    };
    _proto36.renderSection = function renderSection(e, t, n) {
      return "outerContent" in e ? p(y, {
        key: e.key
      }, e.outerContent) : p("tr", {
        key: e.key,
        role: "presentation",
        className: Js(e, this.props.liquid).join(" ")
      }, this.renderChunkTd(e, t, e.chunk, n));
    };
    _proto36.renderChunkTd = function renderChunkTd(e, t, n, r) {
      if ("outerContent" in n) return n.outerContent;
      var i = this.props,
          _this$state = this.state,
          s = _this$state.forceYScrollbars,
          o = _this$state.scrollerClientWidths,
          a = _this$state.scrollerClientHeights,
          l = Gs(i, e),
          c = Vs(i, e),
          d = i.liquid ? s ? "scroll" : l ? "auto" : "hidden" : "visible",
          u = e.key,
          h = Qs(e, n, {
            tableColGroupNode: t,
            tableMinWidth: "",
            clientWidth: i.collapsibleWidth || void 0 === o[u] ? null : o[u],
            clientHeight: void 0 !== a[u] ? a[u] : null,
            expandRows: e.expandRows,
            syncRowHeights: !1,
            rowSyncHeights: [],
            reportRowHeightChange: function reportRowHeightChange() {
            }
          }, r);
      return p(r ? "th" : "td", {
        ref: n.elRef,
        role: "presentation"
      }, p("div", {
        className: "fc-scroller-harness" + (c ? " fc-scroller-harness-liquid" : "")
      }, p(Ls, {
        ref: this.scrollerRefs.createRef(u),
        elRef: this.scrollerElRefs.createRef(u),
        overflowY: d,
        overflowX: i.liquid ? "hidden" : "visible",
        maxHeight: e.maxHeight,
        liquid: c,
        liquidIsAbsolute: !0
      }, h)));
    };
    _proto36._handleScrollerEl = function _handleScrollerEl(e, t) {
      var n = function (e, t) {
        for (var _iterator33 = _createForOfIteratorHelperLoose(e), _step33; !(_step33 = _iterator33()).done;) {
          var _n40 = _step33.value;
          if (_n40.key === t) return _n40;
        }
        return null;
      }(this.props.sections, t);
      n && Gn(n.chunk.scrollerElRef, e);
    };
    _proto36.componentDidMount = function componentDidMount() {
      this.handleSizing(), this.context.addResizeHandler(this.handleSizing);
    };
    _proto36.componentDidUpdate = function componentDidUpdate() {
      this.handleSizing();
    };
    _proto36.componentWillUnmount = function componentWillUnmount() {
      this.context.removeResizeHandler(this.handleSizing);
    };
    _proto36.computeShrinkWidth = function computeShrinkWidth() {
      return Xs(this.props.cols) ? Fs(this.scrollerElRefs.getAll()) : 0;
    };
    _proto36.computeScrollerDims = function computeScrollerDims() {
      var e = $i(),
          t = this.scrollerRefs,
          n = this.scrollerElRefs,
          r = !1,
          i = {},
          s = {};
      for (var _e53 in t.currentMap) {
        var _n41 = t.currentMap[_e53];
        if (_n41 && _n41.needsYScrolling()) {
          r = !0;
          break;
        }
      }
      for (var _iterator34 = _createForOfIteratorHelperLoose(this.props.sections), _step34; !(_step34 = _iterator34()).done;) {
        var _t28 = _step34.value;
        var _o12 = _t28.key,
            _a7 = n.currentMap[_o12];
        if (_a7) {
          var _t29 = _a7.parentNode;
          i[_o12] = Math.floor(_t29.getBoundingClientRect().width - (r ? e.y : 0)), s[_o12] = Math.floor(_t29.getBoundingClientRect().height);
        }
      }
      return {
        forceYScrollbars: r,
        scrollerClientWidths: i,
        scrollerClientHeights: s
      };
    };
    return no;
  }(Vn);
  no.addStateEquality({
    scrollerClientWidths: Cn,
    scrollerClientHeights: Cn
  });
  var ro = /*#__PURE__*/function (_Vn0) {
    function ro() {
      var _this19;
      _this19 = _Vn0.apply(this, arguments) || this, _this19.buildPublicEvent = Gt(function (e, t, n) {
        return new Kr(e, t, n);
      }), _this19.handleEl = function (e) {
        _this19.el = e, Gn(_this19.props.elRef, e), e && ii(e, _this19.props.seg);
      };
      return _this19;
    }

    _inheritsLoose(ro, _Vn0);
    var _proto37 = ro.prototype;
    _proto37.render = function render() {
      var e = this.props,
          t = this.context,
          n = t.options,
          r = e.seg,
          i = r.eventRange,
          s = i.ui,
          o = {
            event: this.buildPublicEvent(t, i.def, i.instance),
            view: t.viewApi,
            timeText: e.timeText,
            textColor: s.textColor,
            backgroundColor: s.backgroundColor,
            borderColor: s.borderColor,
            isDraggable: !e.disableDragging && di(r, t),
            isStartResizable: !e.disableResizing && ui(r, t),
            isEndResizable: !e.disableResizing && hi(r),
            isMirror: Boolean(e.isDragging || e.isResizing || e.isDateSelecting),
            isStart: Boolean(r.isStart),
            isEnd: Boolean(r.isEnd),
            isPast: Boolean(e.isPast),
            isFuture: Boolean(e.isFuture),
            isToday: Boolean(e.isToday),
            isSelected: Boolean(e.isSelected),
            isDragging: Boolean(e.isDragging),
            isResizing: Boolean(e.isResizing)
          };
      return p($n, {
        elRef: this.handleEl,
        elTag: e.elTag,
        elAttrs: e.elAttrs,
        elClasses: [].concat(pi(o), r.eventRange.ui.classNames, e.elClasses || []),
        elStyle: e.elStyle,
        renderProps: o,
        generatorName: "eventContent",
        customGenerator: n.eventContent,
        defaultGenerator: e.defaultGenerator,
        classNameGenerator: n.eventClassNames,
        didMount: n.eventDidMount,
        willUnmount: n.eventWillUnmount
      }, e.children);
    };
    _proto37.componentDidUpdate = function componentDidUpdate(e) {
      this.el && this.props.seg !== e.seg && ii(this.el, this.props.seg);
    };
    return ro;
  }(Vn);
  var io = /*#__PURE__*/function (_Vn1) {
    function io() {
      return _Vn1.apply(this, arguments) || this;
    }

    _inheritsLoose(io, _Vn1);
    var _proto38 = io.prototype;
    _proto38.render = function render() {
      var e = this.props,
          t = this.context,
          n = t.options,
          r = e.seg,
          i = r.eventRange.ui,
          s = fi(r, n.eventTimeFormat || e.defaultTimeFormat, t, e.defaultDisplayEventTime, e.defaultDisplayEventEnd);
      return p(ro, Object.assign({}, e, {
        elTag: "a",
        elStyle: {
          borderColor: i.borderColor,
          backgroundColor: i.backgroundColor
        },
        elAttrs: vi(r, t),
        defaultGenerator: so,
        timeText: s
      }), function (e, t) {
        return p(y, null, p(e, {
          elTag: "div",
          elClasses: ["fc-event-main"],
          elStyle: {
            color: t.textColor
          }
        }), Boolean(t.isStartResizable) && p("div", {
          className: "fc-event-resizer fc-event-resizer-start"
        }), Boolean(t.isEndResizable) && p("div", {
          className: "fc-event-resizer fc-event-resizer-end"
        }));
      });
    };
    return io;
  }(Vn);

  function so(e) {
    return p("div", {
      className: "fc-event-main-frame"
    }, e.timeText && p("div", {
      className: "fc-event-time"
    }, e.timeText), p("div", {
      className: "fc-event-title-container"
    }, p("div", {
      className: "fc-event-title fc-sticky"
    }, e.event.title || p(y, null, " "))));
  }

  io.addPropsEquality({
    seg: Cn
  });
  var oo = function oo(e) {
        return p(Ln.Consumer, null, function (t) {
          var n = t.options,
              r = {
                isAxis: e.isAxis,
                date: t.dateEnv.toDate(e.date),
                view: t.viewApi
              };
          return p($n, {
            elRef: e.elRef,
            elTag: e.elTag || "div",
            elAttrs: e.elAttrs,
            elClasses: e.elClasses,
            elStyle: e.elStyle,
            renderProps: r,
            generatorName: "nowIndicatorContent",
            customGenerator: n.nowIndicatorContent,
            classNameGenerator: n.nowIndicatorClassNames,
            didMount: n.nowIndicatorDidMount,
            willUnmount: n.nowIndicatorWillUnmount
          }, e.children);
        });
      },
      ao = an({
        day: "numeric"
      });
  var lo = /*#__PURE__*/function (_Vn10) {
    function lo() {
      var _this20;
      _this20 = _Vn10.apply(this, arguments) || this, _this20.refineRenderProps = Qt(uo);
      return _this20;
    }

    _inheritsLoose(lo, _Vn10);
    var _proto39 = lo.prototype;
    _proto39.render = function render() {
      var e = this.props,
          t = this.context,
          n = t.options,
          r = this.refineRenderProps({
            date: e.date,
            dateProfile: e.dateProfile,
            todayRange: e.todayRange,
            isMonthStart: e.isMonthStart || !1,
            showDayNumber: e.showDayNumber,
            extraRenderProps: e.extraRenderProps,
            viewApi: t.viewApi,
            dateEnv: t.dateEnv,
            monthStartFormat: n.monthStartFormat
          });
      return p($n, {
        elRef: e.elRef,
        elTag: e.elTag,
        elAttrs: Object.assign(Object.assign({}, e.elAttrs), r.isDisabled ? {} : {
          "data-date": Lt(e.date)
        }),
        elClasses: [].concat(Vi(r, t.theme), e.elClasses || []),
        elStyle: e.elStyle,
        renderProps: r,
        generatorName: "dayCellContent",
        customGenerator: n.dayCellContent,
        defaultGenerator: e.defaultGenerator,
        classNameGenerator: r.isDisabled ? void 0 : n.dayCellClassNames,
        didMount: n.dayCellDidMount,
        willUnmount: n.dayCellWillUnmount
      }, e.children);
    };
    return lo;
  }(Vn);

  function co(e) {
    return Boolean(e.dayCellContent || qn("dayCellContent", e));
  }

  function uo(e) {
    var t = e.date,
        n = e.dateEnv,
        r = e.dateProfile,
        i = e.isMonthStart,
        s = Fi(t, e.todayRange, null, r),
        o = e.showDayNumber ? n.format(t, i ? e.monthStartFormat : ao) : "";
    return Object.assign(Object.assign(Object.assign({
      date: n.toDate(t),
      view: e.viewApi
    }, s), {
      isMonthStart: i,
      dayNumberText: o
    }), e.extraRenderProps);
  }

  var ho = /*#__PURE__*/function (_Vn11) {
    function ho() {
      return _Vn11.apply(this, arguments) || this;
    }

    _inheritsLoose(ho, _Vn11);
    var _proto40 = ho.prototype;
    _proto40.render = function render() {
      var e = this.props,
          t = e.seg;
      return p(ro, {
        elTag: "div",
        elClasses: ["fc-bg-event"],
        elStyle: {
          backgroundColor: t.eventRange.ui.backgroundColor
        },
        defaultGenerator: fo,
        seg: t,
        timeText: "",
        isDragging: !1,
        isResizing: !1,
        isDateSelecting: !1,
        isSelected: !1,
        isPast: e.isPast,
        isFuture: e.isFuture,
        isToday: e.isToday,
        disableDragging: !0,
        disableResizing: !0
      });
    };
    return ho;
  }(Vn);

  function fo(e) {
    var t = e.event.title;
    return t && p("div", {
      className: "fc-event-title"
    }, e.event.title);
  }

  function go(e) {
    return p("div", {
      className: "fc-" + e
    });
  }

  var po = function po(e) {
    return p(Ln.Consumer, null, function (t) {
      var n = t.dateEnv,
          r = t.options,
          i = e.date,
          s = r.weekNumberFormat || e.defaultFormat,
          o = {
            num: n.computeWeekNumber(i),
            text: n.format(i, s),
            date: i
          };
      return p($n, {
        elRef: e.elRef,
        elTag: e.elTag,
        elAttrs: e.elAttrs,
        elClasses: e.elClasses,
        elStyle: e.elStyle,
        renderProps: o,
        generatorName: "weekNumberContent",
        customGenerator: r.weekNumberContent,
        defaultGenerator: mo,
        classNameGenerator: r.weekNumberClassNames,
        didMount: r.weekNumberDidMount,
        willUnmount: r.weekNumberWillUnmount
      }, e.children);
    });
  };

  function mo(e) {
    return e.text;
  }

  var vo = /*#__PURE__*/function (_Vn12) {
    function vo() {
      var _this21;
      _this21 = _Vn12.apply(this, arguments) || this, _this21.state = {
        titleId: Le()
      }, _this21.handleRootEl = function (e) {
        _this21.rootEl = e, _this21.props.elRef && Gn(_this21.props.elRef, e);
      }, _this21.handleDocumentMouseDown = function (e) {
        var t = ze(e);
        _this21.rootEl.contains(t) || _this21.handleCloseClick();
      }, _this21.handleDocumentKeyDown = function (e) {
        "Escape" === e.key && _this21.handleCloseClick();
      }, _this21.handleCloseClick = function () {
        var e = _this21.props.onClose;
        e && e();
      };
      return _this21;
    }

    _inheritsLoose(vo, _Vn12);
    var _proto41 = vo.prototype;
    _proto41.render = function render() {
      var _this$context3 = this.context,
          e = _this$context3.theme,
          t = _this$context3.options,
          n = this.props,
          r = this.state,
          i = ["fc-popover", e.getClass("popover")].concat(n.extraClassNames || []);
      return fe(p("div", Object.assign({}, n.extraAttrs, {
        id: n.id,
        className: i.join(" "),
        "aria-labelledby": r.titleId,
        ref: this.handleRootEl
      }), p("div", {
        className: "fc-popover-header " + e.getClass("popoverHeader")
      }, p("span", {
        className: "fc-popover-title",
        id: r.titleId
      }, n.title), p("span", {
        className: "fc-popover-close " + e.getIconClass("close"),
        title: t.closeHint,
        onClick: this.handleCloseClick
      })), p("div", {
        className: "fc-popover-body " + e.getClass("popoverContent")
      }, n.children)), n.parentEl);
    };
    _proto41.componentDidMount = function componentDidMount() {
      document.addEventListener("mousedown", this.handleDocumentMouseDown), document.addEventListener("keydown", this.handleDocumentKeyDown), this.updateSize();
    };
    _proto41.componentWillUnmount = function componentWillUnmount() {
      document.removeEventListener("mousedown", this.handleDocumentMouseDown), document.removeEventListener("keydown", this.handleDocumentKeyDown);
    };
    _proto41.updateSize = function updateSize() {
      var e = this.context.isRtl,
          _this$props5 = this.props,
          t = _this$props5.alignmentEl,
          n = _this$props5.alignGridTop,
          r = this.rootEl,
          i = function (e) {
            var t = ns(e),
                n = e.getBoundingClientRect();
            for (var _iterator35 = _createForOfIteratorHelperLoose(t), _step35; !(_step35 = _iterator35()).done;) {
              var _e54 = _step35.value;
              var _t30 = Hi(n, _e54.getBoundingClientRect());
              if (!_t30) return null;
              n = _t30;
            }
            return n;
          }(t);
      if (i) {
        var _s17 = r.getBoundingClientRect(),
            _o13 = n ? Oe(t, ".fc-scrollgrid").getBoundingClientRect().top : i.top,
            _a8 = e ? i.right - _s17.width : i.left;
        _o13 = Math.max(_o13, 10), _a8 = Math.min(_a8, document.documentElement.clientWidth - 10 - _s17.width), _a8 = Math.max(_a8, 10);
        var _l7 = r.offsetParent.getBoundingClientRect();
        Be(r, {
          top: _o13 - _l7.top,
          left: _a8 - _l7.left
        });
      }
    };
    return vo;
  }(Vn);
  var yo = /*#__PURE__*/function (_ls) {
    function yo() {
      var _this22;
      _this22 = _ls.apply(this, arguments) || this, _this22.handleRootEl = function (e) {
        _this22.rootEl = e, e ? _this22.context.registerInteractiveComponent(_assertThisInitialized(_this22), {
          el: e,
          useEventCenter: !1
        }) : _this22.context.unregisterInteractiveComponent(_assertThisInitialized(_this22));
      };
      return _this22;
    }

    _inheritsLoose(yo, _ls);
    var _proto42 = yo.prototype;
    _proto42.render = function render() {
      var _this$context4 = this.context,
          e = _this$context4.options,
          t = _this$context4.dateEnv,
          n = this.props,
          r = n.startDate,
          i = n.todayRange,
          s = n.dateProfile,
          o = t.format(r, e.dayPopoverFormat);
      return p(lo, {
        elRef: this.handleRootEl,
        date: r,
        dateProfile: s,
        todayRange: i
      }, function (t, r, i) {
        return p(vo, {
          elRef: i.ref,
          id: n.id,
          title: o,
          extraClassNames: ["fc-more-popover"].concat(i.className || []),
          extraAttrs: i,
          parentEl: n.parentEl,
          alignmentEl: n.alignmentEl,
          alignGridTop: n.alignGridTop,
          onClose: n.onClose
        }, co(e) && p(t, {
          elTag: "div",
          elClasses: ["fc-more-popover-misc"]
        }), n.children);
      });
    };
    _proto42.queryHit = function queryHit(e, t, n, r) {
      var i = this.rootEl,
          s = this.props;
      return e >= 0 && e < n && t >= 0 && t < r ? {
        dateProfile: s.dateProfile,
        dateSpan: Object.assign({
          allDay: !s.forceTimed,
          range: {
            start: s.startDate,
            end: s.endDate
          }
        }, s.extraDateSpan),
        dayEl: i,
        rect: {
          left: 0,
          top: 0,
          right: n,
          bottom: r
        },
        layer: 1
      } : null;
    };
    return yo;
  }(ls);
  var bo = /*#__PURE__*/function (_Vn13) {
    function bo() {
      var _this23;
      _this23 = _Vn13.apply(this, arguments) || this, _this23.state = {
        isPopoverOpen: !1,
        popoverId: Le()
      }, _this23.handleLinkEl = function (e) {
        _this23.linkEl = e, _this23.props.elRef && Gn(_this23.props.elRef, e);
      }, _this23.handleClick = function (e) {
        var _assertThisInitialize = _assertThisInitialized(_this23),
            t = _assertThisInitialize.props,
            n = _assertThisInitialize.context,
            r = n.options.moreLinkClick,
            i = So(t).start;

        function s(e) {
          var _e$eventRange3 = e.eventRange,
              t = _e$eventRange3.def,
              r = _e$eventRange3.instance,
              i = _e$eventRange3.range;
          return {
            event: new Kr(n, t, r),
            start: n.dateEnv.toDate(i.start),
            end: n.dateEnv.toDate(i.end),
            isStart: e.isStart,
            isEnd: e.isEnd
          };
        }

        "function" == typeof r && (r = r({
          date: i,
          allDay: Boolean(t.allDayDate),
          allSegs: t.allSegs.map(s),
          hiddenSegs: t.hiddenSegs.map(s),
          jsEvent: e,
          view: n.viewApi
        })), r && "popover" !== r ? "string" == typeof r && n.calendarApi.zoomTo(i, r) : _this23.setState({
          isPopoverOpen: !0
        });
      }, _this23.handlePopoverClose = function () {
        _this23.setState({
          isPopoverOpen: !1
        });
      };
      return _this23;
    }

    _inheritsLoose(bo, _Vn13);
    var _proto43 = bo.prototype;
    _proto43.render = function render() {
      var _this24 = this;
      var e = this.props,
          t = this.state;
      return p(Ln.Consumer, null, function (n) {
        var r = n.viewApi,
            i = n.options,
            s = n.calendarApi,
            o = i.moreLinkText,
            a = e.moreCnt,
            l = So(e),
            c = "function" == typeof o ? o.call(s, a) : "+" + a + " " + o,
            d = at(i.moreLinkHint, [a], c),
            u = {
              num: a,
              shortText: "+" + a,
              text: c,
              view: r
            };
        return p(y, null, Boolean(e.moreCnt) && p($n, {
          elTag: e.elTag || "a",
          elRef: _this24.handleLinkEl,
          elClasses: [].concat(e.elClasses || [], ["fc-more-link"]),
          elStyle: e.elStyle,
          elAttrs: Object.assign(Object.assign(Object.assign({}, e.elAttrs), Qe(_this24.handleClick)), {
            title: d,
            "aria-expanded": t.isPopoverOpen,
            "aria-controls": t.isPopoverOpen ? t.popoverId : ""
          }),
          renderProps: u,
          generatorName: "moreLinkContent",
          customGenerator: i.moreLinkContent,
          defaultGenerator: e.defaultGenerator || Eo,
          classNameGenerator: i.moreLinkClassNames,
          didMount: i.moreLinkDidMount,
          willUnmount: i.moreLinkWillUnmount
        }, e.children), t.isPopoverOpen && p(yo, {
          id: t.popoverId,
          startDate: l.start,
          endDate: l.end,
          dateProfile: e.dateProfile,
          todayRange: e.todayRange,
          extraDateSpan: e.extraDateSpan,
          parentEl: _this24.parentEl,
          alignmentEl: e.alignmentElRef ? e.alignmentElRef.current : _this24.linkEl,
          alignGridTop: e.alignGridTop,
          forceTimed: e.forceTimed,
          onClose: _this24.handlePopoverClose
        }, e.popoverContent()));
      });
    };
    _proto43.componentDidMount = function componentDidMount() {
      this.updateParentEl();
    };
    _proto43.componentDidUpdate = function componentDidUpdate() {
      this.updateParentEl();
    };
    _proto43.updateParentEl = function updateParentEl() {
      this.linkEl && (this.parentEl = Oe(this.linkEl, ".fc-view-harness"));
    };
    return bo;
  }(Vn);

  function Eo(e) {
    return e.text;
  }

  function So(e) {
    if (e.allDayDate) return {
      start: e.allDayDate,
      end: wt(e.allDayDate, 1)
    };
    var t = e.hiddenSegs;
    return {
      start: Ao(t),
      end: (n = t, n.reduce(wo).eventRange.range.end)
    };
    var n;
  }

  function Ao(e) {
    return e.reduce(Do).eventRange.range.start;
  }

  function Do(e, t) {
    return e.eventRange.range.start < t.eventRange.range.start ? e : t;
  }

  function wo(e, t) {
    return e.eventRange.range.end > t.eventRange.range.end ? e : t;
  }

  var Co = {
        __proto__: null,
        BASE_OPTION_DEFAULTS: cn,
        BaseComponent: Vn,
        BgEvent: ho,
        CalendarImpl: Ni,
        CalendarRoot: _i,
        ContentContainer: $n,
        CustomRenderingStore: /*#__PURE__*/function (_ref5) {
          function CustomRenderingStore() {
            var _this25;
            _this25 = _ref5.apply(this, arguments) || this, _this25.map = new Map();
            return _this25;
          }

          _inheritsLoose(CustomRenderingStore, _ref5);
          var _proto44 = CustomRenderingStore.prototype;
          _proto44.handle = function handle(e) {
            var t = this.map;
            var n = !1;
            e.isActive ? (t.set(e.id, e), n = !0) : t.has(e.id) && (t["delete"](e.id), n = !0), n && this.set(t);
          };
          return CustomRenderingStore;
        }(/*#__PURE__*/function () {
          function _class() {
            this.handlers = [];
          }

          var _proto45 = _class.prototype;
          _proto45.set = function set(e) {
            this.currentValue = e;
            for (var _iterator36 = _createForOfIteratorHelperLoose(this.handlers), _step36; !(_step36 = _iterator36()).done;) {
              var _t31 = _step36.value;
              _t31(e);
            }
          };
          _proto45.subscribe = function subscribe(e) {
            this.handlers.push(e), void 0 !== this.currentValue && e(this.currentValue);
          };
          return _class;
        }()),
        DateComponent: ls,
        DateEnv: Pn,
        DateProfileGenerator: hr,
        DayCellContainer: lo,
        DayHeader: Rs,
        DaySeriesModel: _s,
        DayTableModel: Ts,
        DelayedRunner: Me,
        ElementDragging: ms,
        ElementScrollController: os,
        Emitter: Fr,
        EventContainer: ro,
        EventImpl: Kr,
        Interaction: Ti,
        MoreLinkContainer: bo,
        NamedTimeZoneImpl: function NamedTimeZoneImpl(e) {
          this.timeZoneName = e;
        },
        NowIndicatorContainer: oo,
        NowTimer: Ii,
        PositionCache: rs,
        RefMap: Ws,
        ScrollController: ss,
        ScrollResponder: Un,
        Scroller: Ls,
        SegHierarchy: cs,
        SimpleScrollGrid: no,
        Slicer: ks,
        Splitter: Li,
        StandardEvent: io,
        TableDateCell: Ds,
        TableDowCell: Cs,
        Theme: Hn,
        ViewContainer: Kn,
        ViewContextType: Ln,
        WeekNumberContainer: po,
        WindowScrollController: as,
        addDays: wt,
        addDurations: pt,
        addMs: Ct,
        addWeeks: Dt,
        allowContextMenu: tt,
        allowSelection: Ke,
        applyMutationToEventStore: Zr,
        applyStyle: Be,
        asCleanDays: function asCleanDays(e) {
          return e.years || e.months || e.milliseconds ? 0 : e.days;
        },
        asRoughMinutes: function asRoughMinutes(e) {
          return yt(e) / 6e4;
        },
        asRoughMs: yt,
        asRoughSeconds: function asRoughSeconds(e) {
          return yt(e) / 1e3;
        },
        binarySearch: ps,
        buildElAttrs: Yn,
        buildEntryKey: us,
        buildEventApis: ti,
        buildEventRangeKey: mi,
        buildIsoString: Ut,
        buildNavLinkAttrs: qi,
        buildSegTimeText: fi,
        collectFromHash: Tn,
        combineEventUis: Or,
        compareByFieldSpecs: rt,
        compareNumbers: lt,
        compareObjs: xn,
        computeEarliestSegStart: Ao,
        computeEdges: Ki,
        computeFallbackHeaderFormat: Es,
        computeInnerRect: es,
        computeRect: ts,
        computeShrinkWidth: Fs,
        computeVisibleDayRange: cr,
        config: vs,
        constrainPoint: Bi,
        createDuration: ft,
        createEmptyEventStore: Rr,
        createEventInstance: fr,
        createEventUi: Ir,
        createFormatter: an,
        diffDates: ur,
        diffDayAndTime: _t,
        diffDays: xt,
        diffPoints: zi,
        diffWeeks: Rt,
        diffWholeDays: kt,
        diffWholeWeeks: Tt,
        disableCursor: Xe,
        elementClosest: Oe,
        elementMatches: Ne,
        enableCursor: $e,
        eventTupleToStore: wr,
        filterHash: Sn,
        findDirectChildren: function findDirectChildren(e, t) {
          var n = e instanceof HTMLElement ? [e] : e,
              r = [];
          for (var _e55 = 0; _e55 < n.length; _e55 += 1) {
            var _i21 = n[_e55].children;
            for (var _e56 = 0; _e56 < _i21.length; _e56 += 1) {
              var _n42 = _i21[_e56];
              t && !Ne(_n42, t) || r.push(_n42);
            }
          }
          return r;
        },
        findElements: Pe,
        flexibleCompare: st,
        formatDayString: Lt,
        formatIsoMonthStr: Wt,
        formatIsoTimeString: Ft,
        getAllowYScrolling: Gs,
        getCanVGrowWithinCell: xi,
        getClippingParents: ns,
        getDateMeta: Fi,
        getDayClassNames: Vi,
        getDefaultEventEnd: Yr,
        getElSeg: si,
        getEntrySpanEnd: ds,
        getEventTargetViaRoot: ze,
        getIsRtlScrollbarOnLeft: Xi,
        getRectCenter: ji,
        getRelevantEvents: Cr,
        getScrollGridClassNames: $s,
        getScrollbarWidths: $i,
        getSectionClassNames: Js,
        getSectionHasLiquidHeight: Vs,
        getSegAnchorAttrs: vi,
        getSegMeta: gi,
        getSlotClassNames: function getSlotClassNames(e, t) {
          var n = ["fc-slot", "fc-slot-" + At[e.dow]];
          return e.isDisabled ? n.push("fc-slot-disabled") : (e.isToday && (n.push("fc-slot-today"), n.push(t.getClass("today"))), e.isPast && n.push("fc-slot-past"), e.isFuture && n.push("fc-slot-future")), n;
        },
        getStickyFooterScrollbar: to,
        getStickyHeaderDates: eo,
        getUniqueDomId: Le,
        greatestDurationDenominator: Et,
        groupIntersectingEntries: hs,
        guid: Ze,
        hasBgRendering: ri,
        hasCustomDayCellContent: co,
        hasShrinkWidth: Xs,
        identity: yn,
        injectStyles: xe,
        interactionSettingsStore: Mi,
        interactionSettingsToStore: ki,
        intersectRanges: rr,
        intersectRects: Hi,
        intersectSpans: fs,
        isArraysEqual: St,
        isColPropsEqual: qs,
        isDateSelectionValid: Os,
        isDateSpansEqual: Ei,
        isInt: ct,
        isInteractionValid: Is,
        isMultiDayRange: dr,
        isPropsEqual: Cn,
        isPropsValid: Ps,
        isValidDate: jt,
        mapHash: An,
        memoize: Gt,
        memoizeArraylike: function memoizeArraylike(e, t, n) {
          var _this26 = this;
          var r = [],
              i = [];
          return function (s) {
            var o = r.length,
                a = s.length,
                l = 0;
            for (; l < o; l += 1) if (s[l]) {
              if (!St(r[l], s[l])) {
                n && n(i[l]);
                var _r40 = e.apply(_this26, s[l]);
                t && t(_r40, i[l]) || (i[l] = _r40);
              }
            } else n && n(i[l]);
            for (; l < a; l += 1) i[l] = e.apply(_this26, s[l]);
            return r = s, i.splice(a), i;
          };
        },
        memoizeHashlike: function memoizeHashlike(e, t, n) {
          var _this27 = this;
          var r = {},
              i = {};
          return function (s) {
            var o = {};
            for (var _a9 in s) if (i[_a9]) {
              if (St(r[_a9], s[_a9])) o[_a9] = i[_a9]; else {
                n && n(i[_a9]);
                var _r41 = e.apply(_this27, s[_a9]);
                o[_a9] = t && t(_r41, i[_a9]) ? i[_a9] : _r41;
              }
            } else o[_a9] = e.apply(_this27, s[_a9]);
            return r = s, i = o, o;
          };
        },
        memoizeObjArg: Qt,
        mergeEventStores: xr,
        multiplyDuration: mt,
        padStart: ot,
        parseBusinessHours: Gr,
        parseClassNames: Tr,
        parseDragMeta: bs,
        parseEventDef: Ar,
        parseFieldSpecs: nt,
        parseMarker: Nn,
        pointInsideRect: Pi,
        preventContextMenu: et,
        preventDefault: We,
        preventSelection: Je,
        rangeContainsMarker: ar,
        rangeContainsRange: or,
        rangesEqual: ir,
        rangesIntersect: sr,
        refineEventDef: Er,
        refineProps: vn,
        removeElement: Ie,
        removeExact: function removeExact(e, t) {
          var n = 0,
              r = 0;
          for (; r < e.length;) e[r] === t ? (e.splice(r, 1), n += 1) : r += 1;
          return n;
        },
        renderChunkContent: Qs,
        renderFill: go,
        renderMicroColGroup: Ys,
        renderScrollShim: Ks,
        requestJson: Ci,
        sanitizeShrinkWidth: Zs,
        setRef: Gn,
        sliceEventStore: ni,
        sortEventSegs: li,
        startOfDay: Mt,
        translateRect: function translateRect(e, t, n) {
          return {
            left: e.left + t,
            right: e.right + t,
            top: e.top + n,
            bottom: e.bottom + n
          };
        },
        triggerDateSelect: Qr,
        unpromisify: Di,
        whenTransitionDone: Ge,
        wholeDivideDurations: bt
      },
      Ro = {
        __proto__: null,
        createPortal: fe,
        createContext: zn,
        flushSync: Bn,
        Component: D,
        Fragment: y,
        cloneElement: function cloneElement(e, n, r) {
          var i,
              s,
              o,
              a = f({}, e.props);
          for (o in n) "key" == o ? i = n[o] : "ref" == o ? s = n[o] : a[o] = n[o];
          return arguments.length > 2 && (a.children = arguments.length > 3 ? t.call(arguments, 2) : r), m(e.type, a, i || e.key, s || e.ref, null);
        },
        createElement: p,
        createRef: v,
        h: p,
        hydrate: function e(t, n) {
          U(t, n, e);
        },
        get isValidElement() {
          return i;
        },
        get options() {
          return n;
        },
        render: U,
        toChildArray: M
      };
  var xo = [],
      _o = {
        code: "en",
        week: {
          dow: 0,
          doy: 4
        },
        direction: "ltr",
        buttonText: {
          prev: "prev",
          next: "next",
          prevYear: "prev year",
          nextYear: "next year",
          year: "year",
          today: "today",
          month: "month",
          week: "week",
          day: "day",
          list: "list"
        },
        weekText: "W",
        weekTextLong: "Week",
        closeHint: "Close",
        timeHint: "Time",
        eventHint: "Event",
        allDayText: "all-day",
        moreLinkText: "more",
        noEventsText: "No events to display"
      },
      To = Object.assign(Object.assign({}, _o), {
        buttonHints: {
          prev: "Previous $0",
          next: "Next $0",
          today: function today(e, t) {
            return "day" === t ? "Today" : "This " + e;
          }
        },
        viewHint: "$0 view",
        navLinkHint: "Go to $0",
        moreLinkHint: function moreLinkHint(e) {
          return "Show " + e + " more event" + (1 === e ? "" : "s");
        }
      });

  function ko(e) {
    var t = e.length > 0 ? e[0].code : "en",
        n = xo.concat(e),
        r = {
          en: To
        };
    for (var _iterator37 = _createForOfIteratorHelperLoose(n), _step37; !(_step37 = _iterator37()).done;) {
      var _e57 = _step37.value;
      r[_e57.code] = _e57;
    }
    return {
      map: r,
      defaultCode: t
    };
  }

  function Mo(e, t) {
    return "object" != typeof e || Array.isArray(e) ? function (e, t) {
      var n = [].concat(e || []),
          r = function (e, t) {
            for (var _n43 = 0; _n43 < e.length; _n43 += 1) {
              var _r42 = e[_n43].toLocaleLowerCase().split("-");
              for (var _e58 = _r42.length; _e58 > 0; _e58 -= 1) {
                var _n44 = _r42.slice(0, _e58).join("-");
                if (t[_n44]) return t[_n44];
              }
            }
            return null;
          }(n, t) || To;
      return Io(e, n, r);
    }(e, t) : Io(e.code, [e.code], e);
  }

  function Io(e, t, n) {
    var r = En([_o, n], ["buttonText"]);
    delete r.code;
    var i = r.week;
    return delete r.week, {
      codeArg: e,
      codes: t,
      week: i,
      simpleNumberFormat: new Intl.NumberFormat(e),
      options: r
    };
  }

  function Oo(e) {
    return {
      id: Ze(),
      name: e.name,
      premiumReleaseDate: e.premiumReleaseDate ? new Date(e.premiumReleaseDate) : void 0,
      deps: e.deps || [],
      reducers: e.reducers || [],
      isLoadingFuncs: e.isLoadingFuncs || [],
      contextInit: [].concat(e.contextInit || []),
      eventRefiners: e.eventRefiners || {},
      eventDefMemberAdders: e.eventDefMemberAdders || [],
      eventSourceRefiners: e.eventSourceRefiners || {},
      isDraggableTransformers: e.isDraggableTransformers || [],
      eventDragMutationMassagers: e.eventDragMutationMassagers || [],
      eventDefMutationAppliers: e.eventDefMutationAppliers || [],
      dateSelectionTransformers: e.dateSelectionTransformers || [],
      datePointTransforms: e.datePointTransforms || [],
      dateSpanTransforms: e.dateSpanTransforms || [],
      views: e.views || {},
      viewPropsTransformers: e.viewPropsTransformers || [],
      isPropsValid: e.isPropsValid || null,
      externalDefTransforms: e.externalDefTransforms || [],
      viewContainerAppends: e.viewContainerAppends || [],
      eventDropTransformers: e.eventDropTransformers || [],
      componentInteractions: e.componentInteractions || [],
      calendarInteractions: e.calendarInteractions || [],
      themeClasses: e.themeClasses || {},
      eventSourceDefs: e.eventSourceDefs || [],
      cmdFormatter: e.cmdFormatter,
      recurringTypes: e.recurringTypes || [],
      namedTimeZonedImpl: e.namedTimeZonedImpl,
      initialView: e.initialView || "",
      elementDraggingImpl: e.elementDraggingImpl,
      optionChangeHandlers: e.optionChangeHandlers || {},
      scrollGridImpl: e.scrollGridImpl || null,
      listenerRefiners: e.listenerRefiners || {},
      optionRefiners: e.optionRefiners || {},
      propSetHandlers: e.propSetHandlers || {}
    };
  }

  function No() {
    var e,
        t = [],
        n = [];
    return function (r, i) {
      return e && St(r, t) && St(i, n) || (e = function (e, t) {
        var n = {},
            r = {
              premiumReleaseDate: void 0,
              reducers: [],
              isLoadingFuncs: [],
              contextInit: [],
              eventRefiners: {},
              eventDefMemberAdders: [],
              eventSourceRefiners: {},
              isDraggableTransformers: [],
              eventDragMutationMassagers: [],
              eventDefMutationAppliers: [],
              dateSelectionTransformers: [],
              datePointTransforms: [],
              dateSpanTransforms: [],
              views: {},
              viewPropsTransformers: [],
              isPropsValid: null,
              externalDefTransforms: [],
              viewContainerAppends: [],
              eventDropTransformers: [],
              componentInteractions: [],
              calendarInteractions: [],
              themeClasses: {},
              eventSourceDefs: [],
              cmdFormatter: null,
              recurringTypes: [],
              namedTimeZonedImpl: null,
              initialView: "",
              elementDraggingImpl: null,
              optionChangeHandlers: {},
              scrollGridImpl: null,
              listenerRefiners: {},
              optionRefiners: {},
              propSetHandlers: {}
            };

        function i(e) {
          for (var _iterator38 = _createForOfIteratorHelperLoose(e), _step38; !(_step38 = _iterator38()).done;) {
            var _o14 = _step38.value;
            var _e59 = _o14.name,
                _a0 = n[_e59];
            void 0 === _a0 ? (n[_e59] = _o14.id, i(_o14.deps), s = _o14, r = {
              premiumReleaseDate: Po((t = r).premiumReleaseDate, s.premiumReleaseDate),
              reducers: t.reducers.concat(s.reducers),
              isLoadingFuncs: t.isLoadingFuncs.concat(s.isLoadingFuncs),
              contextInit: t.contextInit.concat(s.contextInit),
              eventRefiners: Object.assign(Object.assign({}, t.eventRefiners), s.eventRefiners),
              eventDefMemberAdders: t.eventDefMemberAdders.concat(s.eventDefMemberAdders),
              eventSourceRefiners: Object.assign(Object.assign({}, t.eventSourceRefiners), s.eventSourceRefiners),
              isDraggableTransformers: t.isDraggableTransformers.concat(s.isDraggableTransformers),
              eventDragMutationMassagers: t.eventDragMutationMassagers.concat(s.eventDragMutationMassagers),
              eventDefMutationAppliers: t.eventDefMutationAppliers.concat(s.eventDefMutationAppliers),
              dateSelectionTransformers: t.dateSelectionTransformers.concat(s.dateSelectionTransformers),
              datePointTransforms: t.datePointTransforms.concat(s.datePointTransforms),
              dateSpanTransforms: t.dateSpanTransforms.concat(s.dateSpanTransforms),
              views: Object.assign(Object.assign({}, t.views), s.views),
              viewPropsTransformers: t.viewPropsTransformers.concat(s.viewPropsTransformers),
              isPropsValid: s.isPropsValid || t.isPropsValid,
              externalDefTransforms: t.externalDefTransforms.concat(s.externalDefTransforms),
              viewContainerAppends: t.viewContainerAppends.concat(s.viewContainerAppends),
              eventDropTransformers: t.eventDropTransformers.concat(s.eventDropTransformers),
              calendarInteractions: t.calendarInteractions.concat(s.calendarInteractions),
              componentInteractions: t.componentInteractions.concat(s.componentInteractions),
              themeClasses: Object.assign(Object.assign({}, t.themeClasses), s.themeClasses),
              eventSourceDefs: t.eventSourceDefs.concat(s.eventSourceDefs),
              cmdFormatter: s.cmdFormatter || t.cmdFormatter,
              recurringTypes: t.recurringTypes.concat(s.recurringTypes),
              namedTimeZonedImpl: s.namedTimeZonedImpl || t.namedTimeZonedImpl,
              initialView: t.initialView || s.initialView,
              elementDraggingImpl: t.elementDraggingImpl || s.elementDraggingImpl,
              optionChangeHandlers: Object.assign(Object.assign({}, t.optionChangeHandlers), s.optionChangeHandlers),
              scrollGridImpl: s.scrollGridImpl || t.scrollGridImpl,
              listenerRefiners: Object.assign(Object.assign({}, t.listenerRefiners), s.listenerRefiners),
              optionRefiners: Object.assign(Object.assign({}, t.optionRefiners), s.optionRefiners),
              propSetHandlers: Object.assign(Object.assign({}, t.propSetHandlers), s.propSetHandlers)
            }) : _a0 !== _o14.id && console.warn("Duplicate plugin '" + _e59 + "'");
          }
          var t, s;
        }

        return e && i(e), i(t), r;
      }(r, i)), t = r, n = i, e;
    };
  }

  function Po(e, t) {
    return void 0 === e ? t : void 0 === t ? e : new Date(Math.max(e.valueOf(), t.valueOf()));
  }

  var Ho = /*#__PURE__*/function (_Hn) {
    function Ho() {
      return _Hn.apply(this, arguments) || this;
    }

    _inheritsLoose(Ho, _Hn);
    return Ho;
  }(Hn);

  function Bo(e, t, n, r) {
    if (t[e]) return t[e];
    var i = function (e, t, n, r) {
      var i = n[e],
          s = r[e],
          o = function o(e) {
            return i && null !== i[e] ? i[e] : s && null !== s[e] ? s[e] : null;
          },
          a = o("component"),
          l = o("superType"),
          c = null;
      if (l) {
        if (l === e) throw new Error("Can't have a custom view type that references itself");
        c = Bo(l, t, n, r);
      }
      !a && c && (a = c.component);
      if (!a) return null;
      return {
        type: e,
        component: a,
        defaults: Object.assign(Object.assign({}, c ? c.defaults : {}), i ? i.rawOptions : {}),
        overrides: Object.assign(Object.assign({}, c ? c.overrides : {}), s ? s.rawOptions : {})
      };
    }(e, t, n, r);
    return i && (t[e] = i), i;
  }

  function jo(e) {
    return An(e, zo);
  }

  function zo(e) {
    var t = "function" == typeof e ? {
          component: e
        } : e,
        n = t.component;
    return t.content ? n = Uo(t) : !n || n.prototype instanceof Vn || (n = Uo(Object.assign(Object.assign({}, t), {
      content: n
    }))), {
      superType: t.type,
      component: n,
      rawOptions: t
    };
  }

  function Uo(e) {
    return function (t) {
      return p(Ln.Consumer, null, function (n) {
        return p($n, {
          elTag: "div",
          elClasses: er(n.viewSpec),
          renderProps: Object.assign(Object.assign({}, t), {
            nextDayThreshold: n.options.nextDayThreshold
          }),
          generatorName: void 0,
          customGenerator: e.content,
          classNameGenerator: e.classNames,
          didMount: e.didMount,
          willUnmount: e.willUnmount
        });
      });
    };
  }

  function Lo(e, t, n, r) {
    var i = jo(e),
        s = jo(t.views);
    return An(function (e, t) {
      var n,
          r = {};
      for (n in e) Bo(n, r, e, t);
      for (n in t) Bo(n, r, e, t);
      return r;
    }(i, s), function (e) {
      return function (e, t, n, r, i) {
        var s = e.overrides.duration || e.defaults.duration || r.duration || n.duration,
            o = null,
            a = "",
            l = "",
            c = {};
        if (s && (o = function (e) {
          var t = JSON.stringify(e),
              n = Wo[t];
          void 0 === n && (n = ft(e), Wo[t] = n);
          return n;
        }(s), o)) {
          var _e60 = Et(o);
          a = _e60.unit, 1 === _e60.value && (l = a, c = t[a] ? t[a].rawOptions : {});
        }
        var d = function d(t) {
              var n = t.buttonText || {},
                  r = e.defaults.buttonTextKey;
              return null != r && null != n[r] ? n[r] : null != n[e.type] ? n[e.type] : null != n[l] ? n[l] : null;
            },
            u = function u(t) {
              var n = t.buttonHints || {},
                  r = e.defaults.buttonTextKey;
              return null != r && null != n[r] ? n[r] : null != n[e.type] ? n[e.type] : null != n[l] ? n[l] : null;
            };
        return {
          type: e.type,
          component: e.component,
          duration: o,
          durationUnit: a,
          singleUnit: l,
          optionDefaults: e.defaults,
          optionOverrides: Object.assign(Object.assign({}, c), e.overrides),
          buttonTextOverride: d(r) || d(n) || e.overrides.buttonText,
          buttonTextDefault: d(i) || e.defaults.buttonText || d(cn) || e.type,
          buttonTitleOverride: u(r) || u(n) || e.overrides.buttonHint,
          buttonTitleDefault: u(i) || e.defaults.buttonHint || u(cn)
        };
      }(e, s, t, n, r);
    });
  }

  Ho.prototype.classes = {
    root: "fc-theme-standard",
    tableCellShaded: "fc-cell-shaded",
    buttonGroup: "fc-button-group",
    button: "fc-button fc-button-primary",
    buttonActive: "fc-button-active"
  }, Ho.prototype.baseIconClass = "fc-icon", Ho.prototype.iconClasses = {
    close: "fc-icon-x",
    prev: "fc-icon-chevron-left",
    next: "fc-icon-chevron-right",
    prevYear: "fc-icon-chevrons-left",
    nextYear: "fc-icon-chevrons-right"
  }, Ho.prototype.rtlIconClasses = {
    prev: "fc-icon-chevron-right",
    next: "fc-icon-chevron-left",
    prevYear: "fc-icon-chevrons-right",
    nextYear: "fc-icon-chevrons-left"
  }, Ho.prototype.iconOverrideOption = "buttonIcons", Ho.prototype.iconOverrideCustomButtonOption = "icon", Ho.prototype.iconOverridePrefix = "fc-icon-";
  var Wo = {};

  function Fo(e, t, n) {
    var r = t ? t.activeRange : null;
    return Qo({}, function (e, t) {
      var n = Br(t),
          r = [].concat(e.eventSources || []),
          i = [];
      e.initialEvents && r.unshift(e.initialEvents);
      e.events && r.unshift(e.events);
      for (var _iterator39 = _createForOfIteratorHelperLoose(r), _step39; !(_step39 = _iterator39()).done;) {
        var _e61 = _step39.value;
        var _r43 = Hr(_e61, t, n);
        _r43 && i.push(_r43);
      }
      return i;
    }(e, n), r, n);
  }

  function Vo(e, t, n, r) {
    var i = n ? n.activeRange : null;
    switch (t.type) {
      case "ADD_EVENT_SOURCES":
        return Qo(e, t.sources, i, r);
      case "REMOVE_EVENT_SOURCE":
        return s = e, o = t.sourceId, Sn(s, function (e) {
          return e.sourceId !== o;
        });
      case "PREV":
      case "NEXT":
      case "CHANGE_DATE":
      case "CHANGE_VIEW_TYPE":
        return n ? qo(e, i, r) : e;
      case "FETCH_EVENT_SOURCES":
        return Yo(e, t.sourceIds ? Dn(t.sourceIds) : Xo(e, r), i, t.isRefetch || !1, r);
      case "RECEIVE_EVENTS":
      case "RECEIVE_EVENT_ERROR":
        return function (e, t, n, r, _Object$assign) {
          var i = e[t];
          if (i && n === i.latestFetchId) return Object.assign(Object.assign({}, e), (_Object$assign = {}, _Object$assign[t] = Object.assign(Object.assign({}, i), {
            isFetching: !1,
            fetchRange: r
          }), _Object$assign));
          return e;
        }(e, t.sourceId, t.fetchId, t.fetchRange);
      case "REMOVE_ALL_EVENT_SOURCES":
        return {};
      default:
        return e;
    }
    var s, o;
  }

  function Go(e) {
    for (var _t32 in e) if (e[_t32].isFetching) return !0;
    return !1;
  }

  function Qo(e, t, n, r) {
    var i = {};
    for (var _iterator40 = _createForOfIteratorHelperLoose(t), _step40; !(_step40 = _iterator40()).done;) {
      var _e62 = _step40.value;
      i[_e62.sourceId] = _e62;
    }
    return n && (i = qo(i, n, r)), Object.assign(Object.assign({}, e), i);
  }

  function qo(e, t, n) {
    return Yo(e, Sn(e, function (e) {
      return function (e, t, n) {
        if (!$o(e, n)) return !e.latestFetchId;
        return !n.options.lazyFetching || !e.fetchRange || e.isFetching || t.start < e.fetchRange.start || t.end > e.fetchRange.end;
      }(e, t, n);
    }), t, !1, n);
  }

  function Yo(e, t, n, r, i) {
    var s = {};
    for (var _o15 in e) {
      var _a1 = e[_o15];
      t[_o15] ? s[_o15] = Zo(_a1, n, r, i) : s[_o15] = _a1;
    }
    return s;
  }

  function Zo(e, t, n, r) {
    var i = r.options,
        s = r.calendarApi,
        o = r.pluginHooks.eventSourceDefs[e.sourceDefId],
        a = Ze();
    return o.fetch({
      eventSource: e,
      range: t,
      isRefetch: n,
      context: r
    }, function (n) {
      var o = n.rawEvents;
      i.eventSourceSuccess && (o = i.eventSourceSuccess.call(s, o, n.response) || o), e.success && (o = e.success.call(s, o, n.response) || o), r.dispatch({
        type: "RECEIVE_EVENTS",
        sourceId: e.sourceId,
        fetchId: a,
        fetchRange: t,
        rawEvents: o
      });
    }, function (n) {
      var o = !1;
      i.eventSourceFailure && (i.eventSourceFailure.call(s, n), o = !0), e.failure && (e.failure(n), o = !0), o || console.warn(n.message, n), r.dispatch({
        type: "RECEIVE_EVENT_ERROR",
        sourceId: e.sourceId,
        fetchId: a,
        fetchRange: t,
        error: n
      });
    }), Object.assign(Object.assign({}, e), {
      isFetching: !0,
      latestFetchId: a
    });
  }

  function Xo(e, t) {
    return Sn(e, function (e) {
      return $o(e, t);
    });
  }

  function $o(e, t) {
    return !t.pluginHooks.eventSourceDefs[e.sourceDefId].ignoreRange;
  }

  function Jo(e, t) {
    switch (t.type) {
      case "UNSELECT_DATES":
        return null;
      case "SELECT_DATES":
        return t.selection;
      default:
        return e;
    }
  }

  function Ko(e, t) {
    switch (t.type) {
      case "UNSELECT_EVENT":
        return "";
      case "SELECT_EVENT":
        return t.eventInstanceId;
      default:
        return e;
    }
  }

  function ea(e, t) {
    var n;
    switch (t.type) {
      case "UNSET_EVENT_DRAG":
        return null;
      case "SET_EVENT_DRAG":
        return n = t.state, {
          affectedEvents: n.affectedEvents,
          mutatedEvents: n.mutatedEvents,
          isEvent: n.isEvent
        };
      default:
        return e;
    }
  }

  function ta(e, t) {
    var n;
    switch (t.type) {
      case "UNSET_EVENT_RESIZE":
        return null;
      case "SET_EVENT_RESIZE":
        return n = t.state, {
          affectedEvents: n.affectedEvents,
          mutatedEvents: n.mutatedEvents,
          isEvent: n.isEvent
        };
      default:
        return e;
    }
  }

  function na(e, t, n, r, i) {
    return {
      header: e.headerToolbar ? ra(e.headerToolbar, e, t, n, r, i) : null,
      footer: e.footerToolbar ? ra(e.footerToolbar, e, t, n, r, i) : null
    };
  }

  function ra(e, t, n, r, i, s) {
    var o = {},
        a = [],
        l = !1;
    for (var _c3 in e) {
      var _d3 = ia(e[_c3], t, n, r, i, s);
      o[_c3] = _d3.widgets, a.push.apply(a, _d3.viewsWithButtons), l = l || _d3.hasTitle;
    }
    return {
      sectionWidgets: o,
      viewsWithButtons: a,
      hasTitle: l
    };
  }

  function ia(e, t, n, r, i, s) {
    var o = "rtl" === t.direction,
        a = t.customButtons || {},
        l = n.buttonText || {},
        c = t.buttonText || {},
        d = n.buttonHints || {},
        u = t.buttonHints || {},
        h = e ? e.split(" ") : [],
        f = [],
        g = !1;
    return {
      widgets: h.map(function (e) {
        return e.split(",").map(function (e) {
          if ("title" === e) return g = !0, {
            buttonName: e
          };
          var n, h, p, m, v, y;
          if (n = a[e]) p = function p(e) {
            n.click && n.click.call(e.target, e, e.target);
          }, (m = r.getCustomButtonIconClass(n)) || (m = r.getIconClass(e, o)) || (v = n.text), y = n.hint || n.text; else if (h = i[e]) {
            f.push(e), p = function p() {
              s.changeView(e);
            }, (v = h.buttonTextOverride) || (m = r.getIconClass(e, o)) || (v = h.buttonTextDefault);
            var _n45 = h.buttonTextOverride || h.buttonTextDefault;
            y = at(h.buttonTitleOverride || h.buttonTitleDefault || t.viewHint, [_n45, e], _n45);
          } else if (s[e]) if (p = function p() {
            s[e]();
          }, (v = l[e]) || (m = r.getIconClass(e, o)) || (v = c[e]), "prevYear" === e || "nextYear" === e) {
            var _t33 = "prevYear" === e ? "prev" : "next";
            y = at(d[_t33] || u[_t33], [c.year || "year", "year"], c[e]);
          } else y = function y(t) {
            return at(d[e] || u[e], [c[t] || t, t], c[e]);
          };
          return {
            buttonName: e,
            buttonClick: p,
            buttonIcon: m,
            buttonText: v,
            buttonHint: y
          };
        });
      }),
      viewsWithButtons: f,
      hasTitle: g
    };
  }

  var sa = /*#__PURE__*/function () {
    function sa(e, t, n) {
      this.type = e, this.getCurrentData = t, this.dateEnv = n;
    }

    var _proto46 = sa.prototype;
    _proto46.getOption = function getOption(e) {
      return this.getCurrentData().options[e];
    };
    return _createClass(sa, [{
      key: "calendar",
      get: function get() {
        return this.getCurrentData().calendarApi;
      }
    }, {
      key: "title",
      get: function get() {
        return this.getCurrentData().viewTitle;
      }
    }, {
      key: "activeStart",
      get: function get() {
        return this.dateEnv.toDate(this.getCurrentData().dateProfile.activeRange.start);
      }
    }, {
      key: "activeEnd",
      get: function get() {
        return this.dateEnv.toDate(this.getCurrentData().dateProfile.activeRange.end);
      }
    }, {
      key: "currentStart",
      get: function get() {
        return this.dateEnv.toDate(this.getCurrentData().dateProfile.currentRange.start);
      }
    }, {
      key: "currentEnd",
      get: function get() {
        return this.dateEnv.toDate(this.getCurrentData().dateProfile.currentRange.end);
      }
    }]);
  }();

  function oa(e, t) {
    var n = wn(t.getCurrentData().eventSources);
    if (1 === n.length && 1 === e.length && Array.isArray(n[0]._raw) && Array.isArray(e[0])) return void t.dispatch({
      type: "RESET_RAW_EVENTS",
      sourceId: n[0].sourceId,
      rawEvents: e[0]
    });
    var r = [];
    for (var _iterator41 = _createForOfIteratorHelperLoose(e), _step41; !(_step41 = _iterator41()).done;) {
      var _t34 = _step41.value;
      var _e64 = !1;
      for (var _r45 = 0; _r45 < n.length; _r45 += 1) if (n[_r45]._raw === _t34) {
        n.splice(_r45, 1), _e64 = !0;
        break;
      }
      _e64 || r.push(_t34);
    }
    for (var _iterator42 = _createForOfIteratorHelperLoose(n), _step42; !(_step42 = _iterator42()).done;) {
      var _e65 = _step42.value;
      t.dispatch({
        type: "REMOVE_EVENT_SOURCE",
        sourceId: _e65.sourceId
      });
    }
    for (var _i22 = 0, _r44 = r; _i22 < _r44.length; _i22++) {
      var _e63 = _r44[_i22];
      t.calendarApi.addEventSource(_e63);
    }
  }

  var aa = [Oo({
    name: "array-event-source",
    eventSourceDefs: [{
      ignoreRange: !0,
      parseMeta: function parseMeta(e) {
        return Array.isArray(e.events) ? e.events : null;
      },
      fetch: function fetch(e, t) {
        t({
          rawEvents: e.eventSource.meta
        });
      }
    }]
  }), Oo({
    name: "func-event-source",
    eventSourceDefs: [{
      parseMeta: function parseMeta(e) {
        return "function" == typeof e.events ? e.events : null;
      },
      fetch: function fetch(e, t, n) {
        var r = e.context.dateEnv;
        Di(e.eventSource.meta.bind(null, Si(e.range, r)), function (e) {
          return t({
            rawEvents: e
          });
        }, n);
      }
    }]
  }), Oo({
    name: "json-event-source",
    eventSourceRefiners: {
      method: String,
      extraParams: yn,
      startParam: String,
      endParam: String,
      timeZoneParam: String
    },
    eventSourceDefs: [{
      parseMeta: function parseMeta(e) {
        return !e.url || "json" !== e.format && e.format ? null : {
          url: e.url,
          format: "json",
          method: (e.method || "GET").toUpperCase(),
          extraParams: e.extraParams,
          startParam: e.startParam,
          endParam: e.endParam,
          timeZoneParam: e.timeZoneParam
        };
      },
      fetch: function fetch(e, t, n) {
        var r = e.eventSource.meta,
            i = function (e, t, n) {
              var r,
                  i,
                  s,
                  o,
                  a = n.dateEnv,
                  l = n.options,
                  c = {};
              r = e.startParam, null == r && (r = l.startParam);
              i = e.endParam, null == i && (i = l.endParam);
              s = e.timeZoneParam, null == s && (s = l.timeZoneParam);
              o = "function" == typeof e.extraParams ? e.extraParams() : e.extraParams || {};
              Object.assign(c, o), c[r] = a.formatIso(t.start), c[i] = a.formatIso(t.end), "local" !== a.timeZone && (c[s] = a.timeZone);
              return c;
            }(r, e.range, e.context);
        Ci(r.method, r.url, i).then(function (_ref6) {
          var e = _ref6[0],
              n = _ref6[1];
          t({
            rawEvents: e,
            response: n
          });
        }, n);
      }
    }]
  }), Oo({
    name: "simple-recurring-event",
    recurringTypes: [{
      parse: function parse(e, t) {
        if (e.daysOfWeek || e.startTime || e.endTime || e.startRecur || e.endRecur) {
          var _i23,
              _s18 = {
                daysOfWeek: e.daysOfWeek || null,
                startTime: e.startTime || null,
                endTime: e.endTime || null,
                startRecur: e.startRecur ? t.createMarker(e.startRecur) : null,
                endRecur: e.endRecur ? t.createMarker(e.endRecur) : null,
                dateEnv: t
              };
          return e.duration && (_i23 = e.duration), !_i23 && e.startTime && e.endTime && (n = e.endTime, r = e.startTime, _i23 = {
            years: n.years - r.years,
            months: n.months - r.months,
            days: n.days - r.days,
            milliseconds: n.milliseconds - r.milliseconds
          }), {
            allDayGuess: Boolean(!e.startTime && !e.endTime),
            duration: _i23,
            typeData: _s18
          };
        }
        var n, r;
        return null;
      },
      expand: function expand(e, t, n) {
        var r = rr(t, {
          start: e.startRecur,
          end: e.endRecur
        });
        return r ? function (e, t, n, r, i) {
          var s = e ? Dn(e) : null,
              o = Mt(i.start),
              a = i.end,
              l = [];
          t && (t.milliseconds < 0 ? a = wt(a, 1) : t.milliseconds >= 864e5 && (o = wt(o, -1)));
          for (; o < a;) {
            var _e66 = void 0;
            s && !s[o.getUTCDay()] || (_e66 = t ? r.add(o, t) : o, l.push(r.createMarker(n.toDate(_e66)))), o = wt(o, 1);
          }
          return l;
        }(e.daysOfWeek, e.startTime, e.dateEnv, n, r) : [];
      }
    }],
    eventRefiners: {
      daysOfWeek: yn,
      startTime: ft,
      endTime: ft,
      duration: ft,
      startRecur: yn,
      endRecur: yn
    }
  }), Oo({
    name: "change-handler",
    optionChangeHandlers: {
      events: function events(e, t) {
        oa([e], t);
      },
      eventSources: oa
    }
  }), Oo({
    name: "misc",
    isLoadingFuncs: [function (e) {
      return Go(e.eventSources);
    }],
    propSetHandlers: {
      dateProfile: function dateProfile(e, t) {
        t.emitter.trigger("datesSet", Object.assign(Object.assign({}, Si(e.activeRange, t.dateEnv)), {
          view: t.viewApi
        }));
      },
      eventStore: function eventStore(e, t) {
        var n = t.emitter;
        n.hasHandlers("eventsSet") && n.trigger("eventsSet", ti(e, t));
      }
    }
  })];
  var la = /*#__PURE__*/function () {
    function la(e, t) {
      this.runTaskOption = e, this.drainedOption = t, this.queue = [], this.delayedRunner = new Me(this.drain.bind(this));
    }

    var _proto47 = la.prototype;
    _proto47.request = function request(e, t) {
      this.queue.push(e), this.delayedRunner.request(t);
    };
    _proto47.pause = function pause(e) {
      this.delayedRunner.pause(e);
    };
    _proto47.resume = function resume(e, t) {
      this.delayedRunner.resume(e, t);
    };
    _proto47.drain = function drain() {
      var e = this.queue;
      for (; e.length;) {
        var _t35 = void 0,
            _n46 = [];
        for (; _t35 = e.shift();) this.runTask(_t35), _n46.push(_t35);
        this.drained(_n46);
      }
    };
    _proto47.runTask = function runTask(e) {
      this.runTaskOption && this.runTaskOption(e);
    };
    _proto47.drained = function drained(e) {
      this.drainedOption && this.drainedOption(e);
    };
    return la;
  }();

  function ca(e, t, n) {
    var r;
    return r = /^(year|month)$/.test(e.currentRangeUnit) ? e.currentRange : e.activeRange, n.formatRange(r.start, r.end, an(t.titleFormat || function (e) {
      var t = e.currentRangeUnit;
      if ("year" === t) return {
        year: "numeric"
      };
      if ("month" === t) return {
        year: "numeric",
        month: "long"
      };
      var n = kt(e.currentRange.start, e.currentRange.end);
      if (null !== n && n > 1) return {
        year: "numeric",
        month: "short",
        day: "numeric"
      };
      return {
        year: "numeric",
        month: "long",
        day: "numeric"
      };
    }(e)), {
      isEndExclusive: e.isRangeAllDay,
      defaultSeparator: t.titleRangeSeparator
    });
  }

  var da = /*#__PURE__*/function () {
    function da() {
      this.resetListeners = new Set();
    }

    var _proto48 = da.prototype;
    _proto48.handleInput = function handleInput(e, t) {
      var n = this.dateEnv;
      if (e !== n && ("function" == typeof t ? this.nowFn = t : n || (this.nowAnchorDate = e.toDate(t ? e.createMarker(t) : e.createNowMarker()), this.nowAnchorQueried = Date.now()), this.dateEnv = e, n)) {
        for (var _iterator43 = _createForOfIteratorHelperLoose(this.resetListeners.values()), _step43; !(_step43 = _iterator43()).done;) {
          var _e67 = _step43.value;
          _e67();
        }
      }
    };
    _proto48.getDateMarker = function getDateMarker() {
      return this.nowAnchorDate ? this.dateEnv.timestampToMarker(this.nowAnchorDate.valueOf() + (Date.now() - this.nowAnchorQueried)) : this.dateEnv.createMarker(this.nowFn());
    };
    _proto48.addResetListener = function addResetListener(e) {
      this.resetListeners.add(e);
    };
    _proto48.removeResetListener = function removeResetListener(e) {
      this.resetListeners["delete"](e);
    };
    return da;
  }();
  var ua = /*#__PURE__*/function () {
    function ua(e) {
      var _this28 = this;
      this.computeCurrentViewData = Gt(this._computeCurrentViewData), this.organizeRawLocales = Gt(ko), this.buildLocale = Gt(Mo), this.buildPluginHooks = No(), this.buildDateEnv = Gt(ha), this.buildTheme = Gt(fa), this.parseToolbars = Gt(na), this.buildViewSpecs = Gt(Lo), this.buildDateProfileGenerator = Qt(ga), this.buildViewApi = Gt(pa), this.buildViewUiProps = Qt(ya), this.buildEventUiBySource = Gt(ma, Cn), this.buildEventUiBases = Gt(va), this.parseContextBusinessHours = Qt(Ea), this.buildTitle = Gt(ca), this.nowManager = new da(), this.emitter = new Fr(), this.actionRunner = new la(this._handleAction.bind(this), this.updateData.bind(this)), this.currentCalendarOptionsInput = {}, this.currentCalendarOptionsRefined = {}, this.currentViewOptionsInput = {}, this.currentViewOptionsRefined = {}, this.currentCalendarOptionsRefiners = {}, this.optionsForRefining = [], this.optionsForHandling = [], this.getCurrentData = function () {
        return _this28.data;
      }, this.dispatch = function (e) {
        _this28.actionRunner.request(e);
      }, this.props = e, this.actionRunner.pause(), this.nowManager = new da();
      var t = {},
          n = this.computeOptionsData(e.optionOverrides, t, e.calendarApi),
          r = n.calendarOptions.initialView || n.pluginHooks.initialView,
          i = this.computeCurrentViewData(r, n, e.optionOverrides, t);
      e.calendarApi.currentDataManager = this, this.emitter.setThisContext(e.calendarApi), this.emitter.setOptions(i.options);
      var s = {
            nowManager: this.nowManager,
            dateEnv: n.dateEnv,
            options: n.calendarOptions,
            pluginHooks: n.pluginHooks,
            calendarApi: e.calendarApi,
            dispatch: this.dispatch,
            emitter: this.emitter,
            getCurrentData: this.getCurrentData
          },
          o = function (e, t, n) {
            var r = e.initialDate;
            return null != r ? t.createMarker(r) : n.getDateMarker();
          }(n.calendarOptions, n.dateEnv, this.nowManager),
          a = i.dateProfileGenerator.build(o);
      ar(a.activeRange, o) || (o = a.currentRange.start);
      for (var _iterator44 = _createForOfIteratorHelperLoose(n.pluginHooks.contextInit), _step44; !(_step44 = _iterator44()).done;) {
        var _e68 = _step44.value;
        _e68(s);
      }
      var l = Fo(n.calendarOptions, a, s),
          c = {
            dynamicOptionOverrides: t,
            currentViewType: r,
            currentDate: o,
            dateProfile: a,
            businessHours: this.parseContextBusinessHours(s),
            eventSources: l,
            eventUiBases: {},
            eventStore: {
              defs: {},
              instances: {}
            },
            renderableEventStore: {
              defs: {},
              instances: {}
            },
            dateSelection: null,
            eventSelection: "",
            eventDrag: null,
            eventResize: null,
            selectionConfig: this.buildViewUiProps(s).selectionConfig
          },
          d = Object.assign(Object.assign({}, s), c);
      for (var _iterator45 = _createForOfIteratorHelperLoose(n.pluginHooks.reducers), _step45; !(_step45 = _iterator45()).done;) {
        var _e69 = _step45.value;
        Object.assign(c, _e69(null, null, d));
      }
      ba(c, s) && this.emitter.trigger("loading", !0), this.state = c, this.updateData(), this.actionRunner.resume();
    }

    var _proto49 = ua.prototype;
    _proto49.resetOptions = function resetOptions(e, t) {
      var _this$optionsForRefin;
      var n = this.props;
      void 0 === t ? n.optionOverrides = e : (n.optionOverrides = Object.assign(Object.assign({}, n.optionOverrides || {}), e), (_this$optionsForRefin = this.optionsForRefining).push.apply(_this$optionsForRefin, t)), (void 0 === t || t.length) && this.actionRunner.request({
        type: "NOTHING"
      });
    };
    _proto49._handleAction = function _handleAction(e) {
      var t = this.props,
          n = this.state,
          r = this.emitter,
          i = function (e, t, _Object$assign2) {
            switch (t.type) {
              case "SET_OPTION":
                return Object.assign(Object.assign({}, e), (_Object$assign2 = {}, _Object$assign2[t.optionName] = t.rawOptionValue, _Object$assign2));
              default:
                return e;
            }
          }(n.dynamicOptionOverrides, e),
          s = this.computeOptionsData(t.optionOverrides, i, t.calendarApi),
          o = function (e, t) {
            switch (t.type) {
              case "CHANGE_VIEW_TYPE":
                e = t.viewType;
            }
            return e;
          }(n.currentViewType, e),
          a = this.computeCurrentViewData(o, s, t.optionOverrides, i);
      t.calendarApi.currentDataManager = this, r.setThisContext(t.calendarApi), r.setOptions(a.options);
      var l = {
            nowManager: this.nowManager,
            dateEnv: s.dateEnv,
            options: s.calendarOptions,
            pluginHooks: s.pluginHooks,
            calendarApi: t.calendarApi,
            dispatch: this.dispatch,
            emitter: r,
            getCurrentData: this.getCurrentData
          },
          c = n.currentDate,
          d = n.dateProfile;
      this.data && this.data.dateProfileGenerator !== a.dateProfileGenerator && (d = a.dateProfileGenerator.build(c)), c = function (e, t) {
        switch (t.type) {
          case "CHANGE_DATE":
            return t.dateMarker;
          default:
            return e;
        }
      }(c, e), d = function (e, t, n, r) {
        var i;
        switch (t.type) {
          case "CHANGE_VIEW_TYPE":
            return r.build(t.dateMarker || n);
          case "CHANGE_DATE":
            return r.build(t.dateMarker);
          case "PREV":
            if (i = r.buildPrev(e, n), i.isValid) return i;
            break;
          case "NEXT":
            if (i = r.buildNext(e, n), i.isValid) return i;
        }
        return e;
      }(d, e, c, a.dateProfileGenerator), "PREV" !== e.type && "NEXT" !== e.type && ar(d.currentRange, c) || (c = d.currentRange.start);
      var u = Vo(n.eventSources, e, d, l),
          h = jr(n.eventStore, e, u, d, l),
          f = Go(u) && !a.options.progressiveEventRendering && n.renderableEventStore || h,
          _this$buildViewUiProp = this.buildViewUiProps(l),
          g = _this$buildViewUiProp.eventUiSingleBase,
          p = _this$buildViewUiProp.selectionConfig,
          m = this.buildEventUiBySource(u),
          v = {
            dynamicOptionOverrides: i,
            currentViewType: o,
            currentDate: c,
            dateProfile: d,
            eventSources: u,
            eventStore: h,
            renderableEventStore: f,
            selectionConfig: p,
            eventUiBases: this.buildEventUiBases(f.defs, g, m),
            businessHours: this.parseContextBusinessHours(l),
            dateSelection: Jo(n.dateSelection, e),
            eventSelection: Ko(n.eventSelection, e),
            eventDrag: ea(n.eventDrag, e),
            eventResize: ta(n.eventResize, e)
          },
          y = Object.assign(Object.assign({}, l), v);
      for (var _iterator46 = _createForOfIteratorHelperLoose(s.pluginHooks.reducers), _step46; !(_step46 = _iterator46()).done;) {
        var _t36 = _step46.value;
        Object.assign(v, _t36(n, e, y));
      }
      var b = ba(n, l),
          E = ba(v, l);
      !b && E ? r.trigger("loading", !0) : b && !E && r.trigger("loading", !1), this.state = v, t.onAction && t.onAction(e);
    };
    _proto49.updateData = function updateData() {
      var e = this.props,
          t = this.state,
          n = this.data,
          r = this.computeOptionsData(e.optionOverrides, t.dynamicOptionOverrides, e.calendarApi),
          i = this.computeCurrentViewData(t.currentViewType, r, e.optionOverrides, t.dynamicOptionOverrides),
          s = this.data = Object.assign(Object.assign(Object.assign({
            nowManager: this.nowManager,
            viewTitle: this.buildTitle(t.dateProfile, i.options, r.dateEnv),
            calendarApi: e.calendarApi,
            dispatch: this.dispatch,
            emitter: this.emitter,
            getCurrentData: this.getCurrentData
          }, r), i), t),
          o = r.pluginHooks.optionChangeHandlers,
          a = n && n.calendarOptions,
          l = r.calendarOptions;
      if (a && a !== l) {
        a.timeZone !== l.timeZone && (t.eventSources = s.eventSources = function (e, t, n) {
          var r = t ? t.activeRange : null;
          return Yo(e, Xo(e, n), r, !0, n);
        }(s.eventSources, t.dateProfile, s), t.eventStore = s.eventStore = Lr(s.eventStore, n.dateEnv, s.dateEnv), t.renderableEventStore = s.renderableEventStore = Lr(s.renderableEventStore, n.dateEnv, s.dateEnv));
        for (var _e70 in o) -1 === this.optionsForHandling.indexOf(_e70) && a[_e70] === l[_e70] || o[_e70](l[_e70], s);
      }
      this.optionsForHandling = [], e.onData && e.onData(s);
    };
    _proto49.computeOptionsData = function computeOptionsData(e, t, n) {
      if (!this.optionsForRefining.length && e === this.stableOptionOverrides && t === this.stableDynamicOptionOverrides) return this.stableCalendarOptionsData;
      var _this$processRawCalen = this.processRawCalendarOptions(e, t),
          r = _this$processRawCalen.refinedOptions,
          i = _this$processRawCalen.pluginHooks,
          s = _this$processRawCalen.localeDefaults,
          o = _this$processRawCalen.availableLocaleData,
          a = _this$processRawCalen.extra;
      Sa(a);
      var l = this.buildDateEnv(r.timeZone, r.locale, r.weekNumberCalculation, r.firstDay, r.weekText, i, o, r.defaultRangeSeparator),
          c = this.buildViewSpecs(i.views, this.stableOptionOverrides, this.stableDynamicOptionOverrides, s),
          d = this.buildTheme(r, i),
          u = this.parseToolbars(r, this.stableOptionOverrides, d, c, n);
      return this.stableCalendarOptionsData = {
        calendarOptions: r,
        pluginHooks: i,
        dateEnv: l,
        viewSpecs: c,
        theme: d,
        toolbarConfig: u,
        localeDefaults: s,
        availableRawLocales: o.map
      };
    };
    _proto49.processRawCalendarOptions = function processRawCalendarOptions(e, t) {
      var _this$optionsForHandl;
      var _mn = mn([cn, e, t]),
          n = _mn.locales,
          r = _mn.locale,
          i = this.organizeRawLocales(n),
          s = i.map,
          o = this.buildLocale(r || i.defaultCode, s).options,
          a = this.buildPluginHooks(e.plugins || [], aa),
          l = this.currentCalendarOptionsRefiners = Object.assign(Object.assign(Object.assign(Object.assign(Object.assign({}, ln), dn), un), a.listenerRefiners), a.optionRefiners),
          c = {},
          d = mn([cn, o, e, t]),
          u = {},
          h = this.currentCalendarOptionsInput,
          f = this.currentCalendarOptionsRefined,
          g = !1;
      for (var _e71 in d) -1 === this.optionsForRefining.indexOf(_e71) && (d[_e71] === h[_e71] || hn[_e71] && _e71 in h && hn[_e71](h[_e71], d[_e71])) ? u[_e71] = f[_e71] : l[_e71] ? (u[_e71] = l[_e71](d[_e71]), g = !0) : c[_e71] = h[_e71];
      return g && (this.currentCalendarOptionsInput = d, this.currentCalendarOptionsRefined = u, this.stableOptionOverrides = e, this.stableDynamicOptionOverrides = t), (_this$optionsForHandl = this.optionsForHandling).push.apply(_this$optionsForHandl, this.optionsForRefining), this.optionsForRefining = [], {
        rawOptions: this.currentCalendarOptionsInput,
        refinedOptions: this.currentCalendarOptionsRefined,
        pluginHooks: a,
        availableLocaleData: i,
        localeDefaults: o,
        extra: c
      };
    };
    _proto49._computeCurrentViewData = function _computeCurrentViewData(e, t, n, r) {
      var i = t.viewSpecs[e];
      if (!i) throw new Error("viewType \"" + e + "\" is not available. Please make sure you've loaded all neccessary plugins");
      var _this$processRawViewO = this.processRawViewOptions(i, t.pluginHooks, t.localeDefaults, n, r),
          s = _this$processRawViewO.refinedOptions,
          o = _this$processRawViewO.extra;
      return Sa(o), this.nowManager.handleInput(t.dateEnv, s.now), {
        viewSpec: i,
        options: s,
        dateProfileGenerator: this.buildDateProfileGenerator({
          dateProfileGeneratorClass: i.optionDefaults.dateProfileGeneratorClass,
          nowManager: this.nowManager,
          duration: i.duration,
          durationUnit: i.durationUnit,
          usesMinMaxTime: i.optionDefaults.usesMinMaxTime,
          dateEnv: t.dateEnv,
          calendarApi: this.props.calendarApi,
          slotMinTime: s.slotMinTime,
          slotMaxTime: s.slotMaxTime,
          showNonCurrentDates: s.showNonCurrentDates,
          dayCount: s.dayCount,
          dateAlignment: s.dateAlignment,
          dateIncrement: s.dateIncrement,
          hiddenDays: s.hiddenDays,
          weekends: s.weekends,
          validRangeInput: s.validRange,
          visibleRangeInput: s.visibleRange,
          fixedWeekCount: s.fixedWeekCount
        }),
        viewApi: this.buildViewApi(e, this.getCurrentData, t.dateEnv)
      };
    };
    _proto49.processRawViewOptions = function processRawViewOptions(e, t, n, r, i) {
      var s = mn([cn, e.optionDefaults, n, r, e.optionOverrides, i]),
          o = Object.assign(Object.assign(Object.assign(Object.assign(Object.assign(Object.assign({}, ln), dn), un), pn), t.listenerRefiners), t.optionRefiners),
          a = {},
          l = this.currentViewOptionsInput,
          c = this.currentViewOptionsRefined,
          d = !1,
          u = {};
      for (var _e72 in s) s[_e72] === l[_e72] || hn[_e72] && hn[_e72](s[_e72], l[_e72]) ? a[_e72] = c[_e72] : (s[_e72] === this.currentCalendarOptionsInput[_e72] || hn[_e72] && hn[_e72](s[_e72], this.currentCalendarOptionsInput[_e72]) ? _e72 in this.currentCalendarOptionsRefined && (a[_e72] = this.currentCalendarOptionsRefined[_e72]) : o[_e72] ? a[_e72] = o[_e72](s[_e72]) : u[_e72] = s[_e72], d = !0);
      return d && (this.currentViewOptionsInput = s, this.currentViewOptionsRefined = a), {
        rawOptions: this.currentViewOptionsInput,
        refinedOptions: this.currentViewOptionsRefined,
        extra: u
      };
    };
    return ua;
  }();

  function ha(e, t, n, r, i, s, o, a) {
    var l = Mo(t || o.defaultCode, o.map);
    return new Pn({
      calendarSystem: "gregory",
      timeZone: e,
      namedTimeZoneImpl: s.namedTimeZonedImpl,
      locale: l,
      weekNumberCalculation: n,
      firstDay: r,
      weekText: i,
      cmdFormatter: s.cmdFormatter,
      defaultSeparator: a
    });
  }

  function fa(e, t) {
    return new (t.themeClasses[e.themeSystem] || Ho)(e);
  }

  function ga(e) {
    return new (e.dateProfileGeneratorClass || hr)(e);
  }

  function pa(e, t, n) {
    return new sa(e, t, n);
  }

  function ma(e) {
    return An(e, function (e) {
      return e.ui;
    });
  }

  function va(e, t, n) {
    var r = {
      "": t
    };
    for (var _t37 in e) {
      var _i24 = e[_t37];
      _i24.sourceId && n[_i24.sourceId] && (r[_t37] = n[_i24.sourceId]);
    }
    return r;
  }

  function ya(e) {
    var t = e.options;
    return {
      eventUiSingleBase: Ir({
        display: t.eventDisplay,
        editable: t.editable,
        startEditable: t.eventStartEditable,
        durationEditable: t.eventDurationEditable,
        constraint: t.eventConstraint,
        overlap: "boolean" == typeof t.eventOverlap ? t.eventOverlap : void 0,
        allow: t.eventAllow,
        backgroundColor: t.eventBackgroundColor,
        borderColor: t.eventBorderColor,
        textColor: t.eventTextColor,
        color: t.eventColor
      }, e),
      selectionConfig: Ir({
        constraint: t.selectConstraint,
        overlap: "boolean" == typeof t.selectOverlap ? t.selectOverlap : void 0,
        allow: t.selectAllow
      }, e)
    };
  }

  function ba(e, t) {
    for (var _iterator47 = _createForOfIteratorHelperLoose(t.pluginHooks.isLoadingFuncs), _step47; !(_step47 = _iterator47()).done;) {
      var _n47 = _step47.value;
      if (_n47(e)) return !0;
    }
    return !1;
  }

  function Ea(e) {
    return Gr(e.options.businessHours, e);
  }

  function Sa(e, t) {
    for (var _n48 in e) console.warn("Unknown option '" + _n48 + "'" + (t ? " for view '" + t + "'" : ""));
  }

  var Aa = /*#__PURE__*/function (_Vn14) {
    function Aa() {
      return _Vn14.apply(this, arguments) || this;
    }

    _inheritsLoose(Aa, _Vn14);
    var _proto50 = Aa.prototype;
    _proto50.render = function render() {
      var _this29 = this;
      return p.apply(void 0, ["div", {
        className: "fc-toolbar-chunk"
      }].concat(this.props.widgetGroups.map(function (e) {
        return _this29.renderWidgetGroup(e);
      })));
    };
    _proto50.renderWidgetGroup = function renderWidgetGroup(e) {
      var t = this.props,
          n = this.context.theme,
          r = [],
          i = !0;
      for (var _iterator48 = _createForOfIteratorHelperLoose(e), _step48; !(_step48 = _iterator48()).done;) {
        var _s19 = _step48.value;
        var _e73 = _s19.buttonName,
            _o16 = _s19.buttonClick,
            _a10 = _s19.buttonText,
            _l8 = _s19.buttonIcon,
            _c4 = _s19.buttonHint;
        if ("title" === _e73) i = !1, r.push(p("h2", {
          className: "fc-toolbar-title",
          id: t.titleId
        }, t.title)); else {
          var _i25 = _e73 === t.activeButton,
              _s20 = !t.isTodayEnabled && "today" === _e73 || !t.isPrevEnabled && "prev" === _e73 || !t.isNextEnabled && "next" === _e73,
              _d4 = ["fc-" + _e73 + "-button", n.getClass("button")];
          _i25 && _d4.push(n.getClass("buttonActive")), r.push(p("button", {
            type: "button",
            title: "function" == typeof _c4 ? _c4(t.navUnit) : _c4,
            disabled: _s20,
            "aria-pressed": _i25,
            className: _d4.join(" "),
            onClick: _o16
          }, _a10 || (_l8 ? p("span", {
            className: _l8,
            role: "img"
          }) : "")));
        }
      }
      if (r.length > 1) {
        return p.apply(void 0, ["div", {
          className: i && n.getClass("buttonGroup") || ""
        }].concat(r));
      }
      return r[0];
    };
    return Aa;
  }(Vn);
  var Da = /*#__PURE__*/function (_Vn15) {
    function Da() {
      return _Vn15.apply(this, arguments) || this;
    }

    _inheritsLoose(Da, _Vn15);
    var _proto51 = Da.prototype;
    _proto51.render = function render() {
      var e,
          t,
          _this$props6 = this.props,
          n = _this$props6.model,
          r = _this$props6.extraClassName,
          i = !1,
          s = n.sectionWidgets,
          o = s.center;
      return s.left ? (i = !0, e = s.left) : e = s.start, s.right ? (i = !0, t = s.right) : t = s.end, p("div", {
        className: [r || "", "fc-toolbar", i ? "fc-toolbar-ltr" : ""].join(" ")
      }, this.renderSection("start", e || []), this.renderSection("center", o || []), this.renderSection("end", t || []));
    };
    _proto51.renderSection = function renderSection(e, t) {
      var n = this.props;
      return p(Aa, {
        key: e,
        widgetGroups: t,
        title: n.title,
        navUnit: n.navUnit,
        activeButton: n.activeButton,
        isTodayEnabled: n.isTodayEnabled,
        isPrevEnabled: n.isPrevEnabled,
        isNextEnabled: n.isNextEnabled,
        titleId: n.titleId
      });
    };
    return Da;
  }(Vn);
  var wa = /*#__PURE__*/function (_Vn16) {
    function wa() {
      var _this30;
      _this30 = _Vn16.apply(this, arguments) || this, _this30.state = {
        availableWidth: null
      }, _this30.handleEl = function (e) {
        _this30.el = e, Gn(_this30.props.elRef, e), _this30.updateAvailableWidth();
      }, _this30.handleResize = function () {
        _this30.updateAvailableWidth();
      };
      return _this30;
    }

    _inheritsLoose(wa, _Vn16);
    var _proto52 = wa.prototype;
    _proto52.render = function render() {
      var e = this.props,
          t = this.state,
          n = e.aspectRatio,
          r = ["fc-view-harness", n || e.liquid || e.height ? "fc-view-harness-active" : "fc-view-harness-passive"],
          i = "",
          s = "";
      return n ? null !== t.availableWidth ? i = t.availableWidth / n : s = 1 / n * 100 + "%" : i = e.height || "", p("div", {
        "aria-labelledby": e.labeledById,
        ref: this.handleEl,
        className: r.join(" "),
        style: {
          height: i,
          paddingBottom: s
        }
      }, e.children);
    };
    _proto52.componentDidMount = function componentDidMount() {
      this.context.addResizeHandler(this.handleResize);
    };
    _proto52.componentWillUnmount = function componentWillUnmount() {
      this.context.removeResizeHandler(this.handleResize);
    };
    _proto52.updateAvailableWidth = function updateAvailableWidth() {
      this.el && this.props.aspectRatio && this.setState({
        availableWidth: this.el.offsetWidth
      });
    };
    return wa;
  }(Vn);
  var Ca = /*#__PURE__*/function (_Ti) {
    function Ca(e) {
      var _this31;
      _this31 = _Ti.call(this, e) || this, _this31.handleSegClick = function (e, t) {
        var _assertThisInitialize2 = _assertThisInitialized(_this31),
            n = _assertThisInitialize2.component,
            r = n.context,
            i = si(t);
        if (i && n.isValidSegDownEl(e.target)) {
          var _s21 = Oe(e.target, ".fc-event-forced-url"),
              _o17 = _s21 ? _s21.querySelector("a[href]").href : "";
          r.emitter.trigger("eventClick", {
            el: t,
            event: new Kr(n.context, i.eventRange.def, i.eventRange.instance),
            jsEvent: e,
            view: r.viewApi
          }), _o17 && !e.defaultPrevented && (window.location.href = _o17);
        }
      }, _this31.destroy = Fe(e.el, "click", ".fc-event", _this31.handleSegClick);
      return _this31;
    }

    _inheritsLoose(Ca, _Ti);
    return Ca;
  }(Ti);
  var Ra = /*#__PURE__*/function (_Ti2) {
    function Ra(e) {
      var _this32;
      _this32 = _Ti2.call(this, e) || this, _this32.handleEventElRemove = function (e) {
        e === _this32.currentSegEl && _this32.handleSegLeave(null, _this32.currentSegEl);
      }, _this32.handleSegEnter = function (e, t) {
        si(t) && (_this32.currentSegEl = t, _this32.triggerEvent("eventMouseEnter", e, t));
      }, _this32.handleSegLeave = function (e, t) {
        _this32.currentSegEl && (_this32.currentSegEl = null, _this32.triggerEvent("eventMouseLeave", e, t));
      }, _this32.removeHoverListeners = function (e, t, n, r) {
        var i;
        return Fe(e, "mouseover", t, function (e, t) {
          if (t !== i) {
            i = t, n(e, t);
            var _s23 = function _s22(e) {
              i = null, r(e, t), t.removeEventListener("mouseleave", _s23);
            };
            t.addEventListener("mouseleave", _s23);
          }
        });
      }(e.el, ".fc-event", _this32.handleSegEnter, _this32.handleSegLeave);
      return _this32;
    }

    _inheritsLoose(Ra, _Ti2);
    var _proto53 = Ra.prototype;
    _proto53.destroy = function destroy() {
      this.removeHoverListeners();
    };
    _proto53.triggerEvent = function triggerEvent(e, t, n) {
      var r = this.component,
          i = r.context,
          s = si(n);
      t && !r.isValidSegDownEl(t.target) || i.emitter.trigger(e, {
        el: n,
        event: new Kr(i, s.eventRange.def, s.eventRange.instance),
        jsEvent: t,
        view: i.viewApi
      });
    };
    return Ra;
  }(Ti);
  var xa = /*#__PURE__*/function (_Fn2) {
    function xa() {
      var _this33;
      _this33 = _Fn2.apply(this, arguments) || this, _this33.buildViewContext = Gt(Wn), _this33.buildViewPropTransformers = Gt(Ta), _this33.buildToolbarProps = Gt(_a), _this33.headerRef = {
        current: null
      }, _this33.footerRef = {
        current: null
      }, _this33.interactionsStore = {}, _this33.state = {
        viewLabelId: Le()
      }, _this33.registerInteractiveComponent = function (e, t) {
        var n = function (e, t) {
              return {
                component: e,
                el: t.el,
                useEventCenter: null == t.useEventCenter || t.useEventCenter,
                isHitComboAllowed: t.isHitComboAllowed || null
              };
            }(e, t),
            r = [Ca, Ra].concat(_this33.props.pluginHooks.componentInteractions).map(function (e) {
              return new e(n);
            });
        _this33.interactionsStore[e.uid] = r, Mi[e.uid] = n;
      }, _this33.unregisterInteractiveComponent = function (e) {
        var t = _this33.interactionsStore[e.uid];
        if (t) {
          for (var _iterator49 = _createForOfIteratorHelperLoose(t), _step49; !(_step49 = _iterator49()).done;) {
            var _e74 = _step49.value;
            _e74.destroy();
          }
          delete _this33.interactionsStore[e.uid];
        }
        delete Mi[e.uid];
      }, _this33.resizeRunner = new Me(function () {
        _this33.props.emitter.trigger("_resize", !0), _this33.props.emitter.trigger("windowResize", {
          view: _this33.props.viewApi
        });
      }), _this33.handleWindowResize = function (e) {
        var t = _this33.props.options;
        t.handleWindowResize && e.target === window && _this33.resizeRunner.request(t.windowResizeDelay);
      };
      return _this33;
    }

    _inheritsLoose(xa, _Fn2);
    var _proto54 = xa.prototype;
    _proto54.render = function render() {
      var _this34 = this;
      var e,
          t = this.props,
          n = t.toolbarConfig,
          r = t.options,
          i = !1,
          s = "";
      t.isHeightAuto || t.forPrint ? s = "" : null != r.height ? i = !0 : null != r.contentHeight ? s = r.contentHeight : e = Math.max(r.aspectRatio, .5);
      var o = this.buildViewContext(t.viewSpec, t.viewApi, t.options, t.dateProfileGenerator, t.dateEnv, t.nowManager, t.theme, t.pluginHooks, t.dispatch, t.getCurrentData, t.emitter, t.calendarApi, this.registerInteractiveComponent, this.unregisterInteractiveComponent),
          a = n.header && n.header.hasTitle ? this.state.viewLabelId : void 0;
      return p(Ln.Provider, {
        value: o
      }, p(Ii, {
        unit: "day"
      }, function (r) {
        var o = _this34.buildToolbarProps(t.viewSpec, t.dateProfile, t.dateProfileGenerator, t.currentDate, r, t.viewTitle);
        return p(y, null, n.header && p(Da, Object.assign({
          ref: _this34.headerRef,
          extraClassName: "fc-header-toolbar",
          model: n.header,
          titleId: a
        }, o)), p(wa, {
          liquid: i,
          height: s,
          aspectRatio: e,
          labeledById: a
        }, _this34.renderView(t), _this34.buildAppendContent()), n.footer && p(Da, Object.assign({
          ref: _this34.footerRef,
          extraClassName: "fc-footer-toolbar",
          model: n.footer,
          titleId: ""
        }, o)));
      }));
    };
    _proto54.componentDidMount = function componentDidMount() {
      var e = this.props;
      this.calendarInteractions = e.pluginHooks.calendarInteractions.map(function (t) {
        return new t(e);
      }), window.addEventListener("resize", this.handleWindowResize);
      var t = e.pluginHooks.propSetHandlers;
      for (var _n49 in t) t[_n49](e[_n49], e);
    };
    _proto54.componentDidUpdate = function componentDidUpdate(e) {
      var t = this.props,
          n = t.pluginHooks.propSetHandlers;
      for (var _r46 in n) t[_r46] !== e[_r46] && n[_r46](t[_r46], t);
    };
    _proto54.componentWillUnmount = function componentWillUnmount() {
      window.removeEventListener("resize", this.handleWindowResize), this.resizeRunner.clear();
      for (var _iterator50 = _createForOfIteratorHelperLoose(this.calendarInteractions), _step50; !(_step50 = _iterator50()).done;) {
        var _e75 = _step50.value;
        _e75.destroy();
      }
      this.props.emitter.trigger("_unmount");
    };
    _proto54.buildAppendContent = function buildAppendContent() {
      var e = this.props;
      return p.apply(void 0, [y, {}].concat(e.pluginHooks.viewContainerAppends.map(function (t) {
        return t(e);
      })));
    };
    _proto54.renderView = function renderView(e) {
      var t = e.pluginHooks,
          n = e.viewSpec,
          r = {
            dateProfile: e.dateProfile,
            businessHours: e.businessHours,
            eventStore: e.renderableEventStore,
            eventUiBases: e.eventUiBases,
            dateSelection: e.dateSelection,
            eventSelection: e.eventSelection,
            eventDrag: e.eventDrag,
            eventResize: e.eventResize,
            isHeightAuto: e.isHeightAuto,
            forPrint: e.forPrint
          },
          i = this.buildViewPropTransformers(t.viewPropsTransformers);
      for (var _iterator51 = _createForOfIteratorHelperLoose(i), _step51; !(_step51 = _iterator51()).done;) {
        var _t38 = _step51.value;
        Object.assign(r, _t38.transform(r, e));
      }
      return p(n.component, Object.assign({}, r));
    };
    return xa;
  }(Fn);

  function _a(e, t, n, r, i, s) {
    var o = n.build(i, void 0, !1),
        a = n.buildPrev(t, r, !1),
        l = n.buildNext(t, r, !1);
    return {
      title: s,
      activeButton: e.type,
      navUnit: e.singleUnit,
      isTodayEnabled: o.isValid && !ar(t.currentRange, i),
      isPrevEnabled: a.isValid,
      isNextEnabled: l.isValid
    };
  }

  function Ta(e) {
    return e.map(function (e) {
      return new e();
    });
  }

  function ka(e) {
    var t = Mo(e.locale || "en", ko([]).map);
    return new Pn(Object.assign(Object.assign({
      timeZone: cn.timeZone,
      calendarSystem: "gregory"
    }, e), {
      locale: t
    }));
  }

  vs.touchMouseIgnoreWait = 500;
  var Ma = 0,
      Ia = 0,
      Oa = !1;
  var Na = /*#__PURE__*/function () {
    function Na(e) {
      var _this35 = this;
      this.subjectEl = null, this.selector = "", this.handleSelector = "", this.shouldIgnoreMove = !1, this.shouldWatchScroll = !0, this.isDragging = !1, this.isTouchDragging = !1, this.wasTouchScroll = !1, this.handleMouseDown = function (e) {
        if (!_this35.shouldIgnoreMouse() && function (e) {
          return 0 === e.button && !e.ctrlKey;
        }(e) && _this35.tryStart(e)) {
          var _t39 = _this35.createEventFromMouse(e, !0);
          _this35.emitter.trigger("pointerdown", _t39), _this35.initScrollWatch(_t39), _this35.shouldIgnoreMove || document.addEventListener("mousemove", _this35.handleMouseMove), document.addEventListener("mouseup", _this35.handleMouseUp);
        }
      }, this.handleMouseMove = function (e) {
        var t = _this35.createEventFromMouse(e);
        _this35.recordCoords(t), _this35.emitter.trigger("pointermove", t);
      }, this.handleMouseUp = function (e) {
        document.removeEventListener("mousemove", _this35.handleMouseMove), document.removeEventListener("mouseup", _this35.handleMouseUp), _this35.emitter.trigger("pointerup", _this35.createEventFromMouse(e)), _this35.cleanup();
      }, this.handleTouchStart = function (e) {
        if (_this35.tryStart(e)) {
          _this35.isTouchDragging = !0;
          var _t40 = _this35.createEventFromTouch(e, !0);
          _this35.emitter.trigger("pointerdown", _t40), _this35.initScrollWatch(_t40);
          var _n50 = e.target;
          _this35.shouldIgnoreMove || _n50.addEventListener("touchmove", _this35.handleTouchMove), _n50.addEventListener("touchend", _this35.handleTouchEnd), _n50.addEventListener("touchcancel", _this35.handleTouchEnd), window.addEventListener("scroll", _this35.handleTouchScroll, !0);
        }
      }, this.handleTouchMove = function (e) {
        var t = _this35.createEventFromTouch(e);
        _this35.recordCoords(t), _this35.emitter.trigger("pointermove", t);
      }, this.handleTouchEnd = function (e) {
        if (_this35.isDragging) {
          var _t41 = e.target;
          _t41.removeEventListener("touchmove", _this35.handleTouchMove), _t41.removeEventListener("touchend", _this35.handleTouchEnd), _t41.removeEventListener("touchcancel", _this35.handleTouchEnd), window.removeEventListener("scroll", _this35.handleTouchScroll, !0), _this35.emitter.trigger("pointerup", _this35.createEventFromTouch(e)), _this35.cleanup(), _this35.isTouchDragging = !1, Ma += 1, setTimeout(function () {
            Ma -= 1;
          }, vs.touchMouseIgnoreWait);
        }
      }, this.handleTouchScroll = function () {
        _this35.wasTouchScroll = !0;
      }, this.handleScroll = function (e) {
        if (!_this35.shouldIgnoreMove) {
          var _t42 = window.scrollX - _this35.prevScrollX + _this35.prevPageX,
              _n51 = window.scrollY - _this35.prevScrollY + _this35.prevPageY;
          _this35.emitter.trigger("pointermove", {
            origEvent: e,
            isTouch: _this35.isTouchDragging,
            subjectEl: _this35.subjectEl,
            pageX: _t42,
            pageY: _n51,
            deltaX: _t42 - _this35.origPageX,
            deltaY: _n51 - _this35.origPageY
          });
        }
      }, this.containerEl = e, this.emitter = new Fr(), e.addEventListener("mousedown", this.handleMouseDown), e.addEventListener("touchstart", this.handleTouchStart, {
        passive: !0
      }), Ia += 1, 1 === Ia && window.addEventListener("touchmove", Pa, {
        passive: !1
      });
    }

    var _proto55 = Na.prototype;
    _proto55.destroy = function destroy() {
      this.containerEl.removeEventListener("mousedown", this.handleMouseDown), this.containerEl.removeEventListener("touchstart", this.handleTouchStart, {
        passive: !0
      }), Ia -= 1, Ia || window.removeEventListener("touchmove", Pa, {
        passive: !1
      });
    };
    _proto55.tryStart = function tryStart(e) {
      var t = this.querySubjectEl(e),
          n = e.target;
      return !(!t || this.handleSelector && !Oe(n, this.handleSelector)) && (this.subjectEl = t, this.isDragging = !0, this.wasTouchScroll = !1, !0);
    };
    _proto55.cleanup = function cleanup() {
      Oa = !1, this.isDragging = !1, this.subjectEl = null, this.destroyScrollWatch();
    };
    _proto55.querySubjectEl = function querySubjectEl(e) {
      return this.selector ? Oe(e.target, this.selector) : this.containerEl;
    };
    _proto55.shouldIgnoreMouse = function shouldIgnoreMouse() {
      return Ma || this.isTouchDragging;
    };
    _proto55.cancelTouchScroll = function cancelTouchScroll() {
      this.isDragging && (Oa = !0);
    };
    _proto55.initScrollWatch = function initScrollWatch(e) {
      this.shouldWatchScroll && (this.recordCoords(e), window.addEventListener("scroll", this.handleScroll, !0));
    };
    _proto55.recordCoords = function recordCoords(e) {
      this.shouldWatchScroll && (this.prevPageX = e.pageX, this.prevPageY = e.pageY, this.prevScrollX = window.scrollX, this.prevScrollY = window.scrollY);
    };
    _proto55.destroyScrollWatch = function destroyScrollWatch() {
      this.shouldWatchScroll && window.removeEventListener("scroll", this.handleScroll, !0);
    };
    _proto55.createEventFromMouse = function createEventFromMouse(e, t) {
      var n = 0,
          r = 0;
      return t ? (this.origPageX = e.pageX, this.origPageY = e.pageY) : (n = e.pageX - this.origPageX, r = e.pageY - this.origPageY), {
        origEvent: e,
        isTouch: !1,
        subjectEl: this.subjectEl,
        pageX: e.pageX,
        pageY: e.pageY,
        deltaX: n,
        deltaY: r
      };
    };
    _proto55.createEventFromTouch = function createEventFromTouch(e, t) {
      var n,
          r,
          i = e.touches,
          s = 0,
          o = 0;
      return i && i.length ? (n = i[0].pageX, r = i[0].pageY) : (n = e.pageX, r = e.pageY), t ? (this.origPageX = n, this.origPageY = r) : (s = n - this.origPageX, o = r - this.origPageY), {
        origEvent: e,
        isTouch: !0,
        subjectEl: this.subjectEl,
        pageX: n,
        pageY: r,
        deltaX: s,
        deltaY: o
      };
    };
    return Na;
  }();

  function Pa(e) {
    Oa && e.preventDefault();
  }

  var Ha = /*#__PURE__*/function () {
    function Ha() {
      this.isVisible = !1, this.sourceEl = null, this.mirrorEl = null, this.sourceElRect = null, this.parentNode = document.body, this.zIndex = 9999, this.revertDuration = 0;
    }

    var _proto56 = Ha.prototype;
    _proto56.start = function start(e, t, n) {
      this.sourceEl = e, this.sourceElRect = this.sourceEl.getBoundingClientRect(), this.origScreenX = t - window.scrollX, this.origScreenY = n - window.scrollY, this.deltaX = 0, this.deltaY = 0, this.updateElPosition();
    };
    _proto56.handleMove = function handleMove(e, t) {
      this.deltaX = e - window.scrollX - this.origScreenX, this.deltaY = t - window.scrollY - this.origScreenY, this.updateElPosition();
    };
    _proto56.setIsVisible = function setIsVisible(e) {
      e ? this.isVisible || (this.mirrorEl && (this.mirrorEl.style.display = ""), this.isVisible = e, this.updateElPosition()) : this.isVisible && (this.mirrorEl && (this.mirrorEl.style.display = "none"), this.isVisible = e);
    };
    _proto56.stop = function stop(e, t) {
      var _this36 = this;
      var n = function n() {
        _this36.cleanup(), t();
      };
      e && this.mirrorEl && this.isVisible && this.revertDuration && (this.deltaX || this.deltaY) ? this.doRevertAnimation(n, this.revertDuration) : setTimeout(n, 0);
    };
    _proto56.doRevertAnimation = function doRevertAnimation(e, t) {
      var n = this.mirrorEl,
          r = this.sourceEl.getBoundingClientRect();
      n.style.transition = "top " + t + "ms,left " + t + "ms", Be(n, {
        left: r.left,
        top: r.top
      }), Ge(n, function () {
        n.style.transition = "", e();
      });
    };
    _proto56.cleanup = function cleanup() {
      this.mirrorEl && (Ie(this.mirrorEl), this.mirrorEl = null), this.sourceEl = null;
    };
    _proto56.updateElPosition = function updateElPosition() {
      this.sourceEl && this.isVisible && Be(this.getMirrorEl(), {
        left: this.sourceElRect.left + this.deltaX,
        top: this.sourceElRect.top + this.deltaY
      });
    };
    _proto56.getMirrorEl = function getMirrorEl() {
      var e = this.sourceElRect,
          t = this.mirrorEl;
      return t || (t = this.mirrorEl = this.sourceEl.cloneNode(!0), t.style.userSelect = "none", t.style.webkitUserSelect = "none", t.style.pointerEvents = "none", t.classList.add("fc-event-dragging"), Be(t, {
        position: "fixed",
        zIndex: this.zIndex,
        visibility: "",
        boxSizing: "border-box",
        width: e.right - e.left,
        height: e.bottom - e.top,
        right: "auto",
        bottom: "auto",
        margin: 0
      }), this.parentNode.appendChild(t)), t;
    };
    return Ha;
  }();
  var Ba = /*#__PURE__*/function (_ss3) {
    function Ba(e, t) {
      var _this37;
      _this37 = _ss3.call(this) || this, _this37.handleScroll = function () {
        _this37.scrollTop = _this37.scrollController.getScrollTop(), _this37.scrollLeft = _this37.scrollController.getScrollLeft(), _this37.handleScrollChange();
      }, _this37.scrollController = e, _this37.doesListening = t, _this37.scrollTop = _this37.origScrollTop = e.getScrollTop(), _this37.scrollLeft = _this37.origScrollLeft = e.getScrollLeft(), _this37.scrollWidth = e.getScrollWidth(), _this37.scrollHeight = e.getScrollHeight(), _this37.clientWidth = e.getClientWidth(), _this37.clientHeight = e.getClientHeight(), _this37.clientRect = _this37.computeClientRect(), _this37.doesListening && _this37.getEventTarget().addEventListener("scroll", _this37.handleScroll);
      return _this37;
    }

    _inheritsLoose(Ba, _ss3);
    var _proto57 = Ba.prototype;
    _proto57.destroy = function destroy() {
      this.doesListening && this.getEventTarget().removeEventListener("scroll", this.handleScroll);
    };
    _proto57.getScrollTop = function getScrollTop() {
      return this.scrollTop;
    };
    _proto57.getScrollLeft = function getScrollLeft() {
      return this.scrollLeft;
    };
    _proto57.setScrollTop = function setScrollTop(e) {
      this.scrollController.setScrollTop(e), this.doesListening || (this.scrollTop = Math.max(Math.min(e, this.getMaxScrollTop()), 0), this.handleScrollChange());
    };
    _proto57.setScrollLeft = function setScrollLeft(e) {
      this.scrollController.setScrollLeft(e), this.doesListening || (this.scrollLeft = Math.max(Math.min(e, this.getMaxScrollLeft()), 0), this.handleScrollChange());
    };
    _proto57.getClientWidth = function getClientWidth() {
      return this.clientWidth;
    };
    _proto57.getClientHeight = function getClientHeight() {
      return this.clientHeight;
    };
    _proto57.getScrollWidth = function getScrollWidth() {
      return this.scrollWidth;
    };
    _proto57.getScrollHeight = function getScrollHeight() {
      return this.scrollHeight;
    };
    _proto57.handleScrollChange = function handleScrollChange() {
    };
    return Ba;
  }(ss);
  var ja = /*#__PURE__*/function (_Ba) {
    function ja(e, t) {
      return _Ba.call(this, new os(e), t) || this;
    }

    _inheritsLoose(ja, _Ba);
    var _proto58 = ja.prototype;
    _proto58.getEventTarget = function getEventTarget() {
      return this.scrollController.el;
    };
    _proto58.computeClientRect = function computeClientRect() {
      return es(this.scrollController.el);
    };
    return ja;
  }(Ba);
  var za = /*#__PURE__*/function (_Ba2) {
    function za(e) {
      return _Ba2.call(this, new as(), e) || this;
    }

    _inheritsLoose(za, _Ba2);
    var _proto59 = za.prototype;
    _proto59.getEventTarget = function getEventTarget() {
      return window;
    };
    _proto59.computeClientRect = function computeClientRect() {
      return {
        left: this.scrollLeft,
        right: this.scrollLeft + this.clientWidth,
        top: this.scrollTop,
        bottom: this.scrollTop + this.clientHeight
      };
    };
    _proto59.handleScrollChange = function handleScrollChange() {
      this.clientRect = this.computeClientRect();
    };
    return za;
  }(Ba);
  var Ua = "function" == typeof performance ? performance.now : Date.now;
  var La = /*#__PURE__*/function () {
    function La() {
      var _this38 = this;
      this.isEnabled = !0, this.scrollQuery = [window, ".fc-scroller"], this.edgeThreshold = 50, this.maxVelocity = 300, this.pointerScreenX = null, this.pointerScreenY = null, this.isAnimating = !1, this.scrollCaches = null, this.everMovedUp = !1, this.everMovedDown = !1, this.everMovedLeft = !1, this.everMovedRight = !1, this.animate = function () {
        if (_this38.isAnimating) {
          var _e76 = _this38.computeBestEdge(_this38.pointerScreenX + window.scrollX, _this38.pointerScreenY + window.scrollY);
          if (_e76) {
            var _t43 = Ua();
            _this38.handleSide(_e76, (_t43 - _this38.msSinceRequest) / 1e3), _this38.requestAnimation(_t43);
          } else _this38.isAnimating = !1;
        }
      };
    }

    var _proto60 = La.prototype;
    _proto60.start = function start(e, t, n) {
      this.isEnabled && (this.scrollCaches = this.buildCaches(n), this.pointerScreenX = null, this.pointerScreenY = null, this.everMovedUp = !1, this.everMovedDown = !1, this.everMovedLeft = !1, this.everMovedRight = !1, this.handleMove(e, t));
    };
    _proto60.handleMove = function handleMove(e, t) {
      if (this.isEnabled) {
        var _n52 = e - window.scrollX,
            _r47 = t - window.scrollY,
            _i26 = null === this.pointerScreenY ? 0 : _r47 - this.pointerScreenY,
            _s24 = null === this.pointerScreenX ? 0 : _n52 - this.pointerScreenX;
        _i26 < 0 ? this.everMovedUp = !0 : _i26 > 0 && (this.everMovedDown = !0), _s24 < 0 ? this.everMovedLeft = !0 : _s24 > 0 && (this.everMovedRight = !0), this.pointerScreenX = _n52, this.pointerScreenY = _r47, this.isAnimating || (this.isAnimating = !0, this.requestAnimation(Ua()));
      }
    };
    _proto60.stop = function stop() {
      if (this.isEnabled) {
        this.isAnimating = !1;
        for (var _iterator52 = _createForOfIteratorHelperLoose(this.scrollCaches), _step52; !(_step52 = _iterator52()).done;) {
          var _e77 = _step52.value;
          _e77.destroy();
        }
        this.scrollCaches = null;
      }
    };
    _proto60.requestAnimation = function requestAnimation(e) {
      this.msSinceRequest = e, requestAnimationFrame(this.animate);
    };
    _proto60.handleSide = function handleSide(e, t) {
      var n = e.scrollCache,
          r = this.edgeThreshold,
          i = r - e.distance,
          s = i * i / (r * r) * this.maxVelocity * t,
          o = 1;
      switch (e.name) {
        case "left":
          o = -1;
        case "right":
          n.setScrollLeft(n.getScrollLeft() + s * o);
          break;
        case "top":
          o = -1;
        case "bottom":
          n.setScrollTop(n.getScrollTop() + s * o);
      }
    };
    _proto60.computeBestEdge = function computeBestEdge(e, t) {
      var n = this.edgeThreshold,
          r = null,
          i = this.scrollCaches || [];
      for (var _iterator53 = _createForOfIteratorHelperLoose(i), _step53; !(_step53 = _iterator53()).done;) {
        var _s25 = _step53.value;
        var _i27 = _s25.clientRect,
            _o18 = e - _i27.left,
            _a11 = _i27.right - e,
            _l9 = t - _i27.top,
            _c5 = _i27.bottom - t;
        _o18 >= 0 && _a11 >= 0 && _l9 >= 0 && _c5 >= 0 && (_l9 <= n && this.everMovedUp && _s25.canScrollUp() && (!r || r.distance > _l9) && (r = {
          scrollCache: _s25,
          name: "top",
          distance: _l9
        }), _c5 <= n && this.everMovedDown && _s25.canScrollDown() && (!r || r.distance > _c5) && (r = {
          scrollCache: _s25,
          name: "bottom",
          distance: _c5
        }), _o18 <= n && this.everMovedLeft && _s25.canScrollLeft() && (!r || r.distance > _o18) && (r = {
          scrollCache: _s25,
          name: "left",
          distance: _o18
        }), _a11 <= n && this.everMovedRight && _s25.canScrollRight() && (!r || r.distance > _a11) && (r = {
          scrollCache: _s25,
          name: "right",
          distance: _a11
        }));
      }
      return r;
    };
    _proto60.buildCaches = function buildCaches(e) {
      return this.queryScrollEls(e).map(function (e) {
        return e === window ? new za(!1) : new ja(e, !1);
      });
    };
    _proto60.queryScrollEls = function queryScrollEls(e) {
      var t = [];
      for (var _iterator54 = _createForOfIteratorHelperLoose(this.scrollQuery), _step54; !(_step54 = _iterator54()).done;) {
        var _n53 = _step54.value;
        "object" == typeof _n53 ? t.push(_n53) : t.push.apply(t, Array.prototype.slice.call(e.getRootNode().querySelectorAll(_n53)));
      }
      return t;
    };
    return La;
  }();
  var Wa = /*#__PURE__*/function (_ms) {
    function Wa(e, t) {
      var _this39;
      _this39 = _ms.call(this, e) || this, _this39.containerEl = e, _this39.delay = null, _this39.minDistance = 0, _this39.touchScrollAllowed = !0, _this39.mirrorNeedsRevert = !1, _this39.isInteracting = !1, _this39.isDragging = !1, _this39.isDelayEnded = !1, _this39.isDistanceSurpassed = !1, _this39.delayTimeoutId = null, _this39.onPointerDown = function (e) {
        _this39.isDragging || (_this39.isInteracting = !0, _this39.isDelayEnded = !1, _this39.isDistanceSurpassed = !1, Je(document.body), et(document.body), e.isTouch || e.origEvent.preventDefault(), _this39.emitter.trigger("pointerdown", e), _this39.isInteracting && !_this39.pointer.shouldIgnoreMove && (_this39.mirror.setIsVisible(!1), _this39.mirror.start(e.subjectEl, e.pageX, e.pageY), _this39.startDelay(e), _this39.minDistance || _this39.handleDistanceSurpassed(e)));
      }, _this39.onPointerMove = function (e) {
        if (_this39.isInteracting) {
          if (_this39.emitter.trigger("pointermove", e), !_this39.isDistanceSurpassed) {
            var _t44,
                _n54 = _this39.minDistance,
                _r48 = e.deltaX,
                _i28 = e.deltaY;
            _t44 = _r48 * _r48 + _i28 * _i28, _t44 >= _n54 * _n54 && _this39.handleDistanceSurpassed(e);
          }
          _this39.isDragging && ("scroll" !== e.origEvent.type && (_this39.mirror.handleMove(e.pageX, e.pageY), _this39.autoScroller.handleMove(e.pageX, e.pageY)), _this39.emitter.trigger("dragmove", e));
        }
      }, _this39.onPointerUp = function (e) {
        _this39.isInteracting && (_this39.isInteracting = !1, Ke(document.body), tt(document.body), _this39.emitter.trigger("pointerup", e), _this39.isDragging && (_this39.autoScroller.stop(), _this39.tryStopDrag(e)), _this39.delayTimeoutId && (clearTimeout(_this39.delayTimeoutId), _this39.delayTimeoutId = null));
      };
      var n = _this39.pointer = new Na(e);
      n.emitter.on("pointerdown", _this39.onPointerDown), n.emitter.on("pointermove", _this39.onPointerMove), n.emitter.on("pointerup", _this39.onPointerUp), t && (n.selector = t), _this39.mirror = new Ha(), _this39.autoScroller = new La();
      return _this39;
    }

    _inheritsLoose(Wa, _ms);
    var _proto61 = Wa.prototype;
    _proto61.destroy = function destroy() {
      this.pointer.destroy(), this.onPointerUp({});
    };
    _proto61.startDelay = function startDelay(e) {
      var _this40 = this;
      "number" == typeof this.delay ? this.delayTimeoutId = setTimeout(function () {
        _this40.delayTimeoutId = null, _this40.handleDelayEnd(e);
      }, this.delay) : this.handleDelayEnd(e);
    };
    _proto61.handleDelayEnd = function handleDelayEnd(e) {
      this.isDelayEnded = !0, this.tryStartDrag(e);
    };
    _proto61.handleDistanceSurpassed = function handleDistanceSurpassed(e) {
      this.isDistanceSurpassed = !0, this.tryStartDrag(e);
    };
    _proto61.tryStartDrag = function tryStartDrag(e) {
      this.isDelayEnded && this.isDistanceSurpassed && (this.pointer.wasTouchScroll && !this.touchScrollAllowed || (this.isDragging = !0, this.mirrorNeedsRevert = !1, this.autoScroller.start(e.pageX, e.pageY, this.containerEl), this.emitter.trigger("dragstart", e), !1 === this.touchScrollAllowed && this.pointer.cancelTouchScroll()));
    };
    _proto61.tryStopDrag = function tryStopDrag(e) {
      this.mirror.stop(this.mirrorNeedsRevert, this.stopDrag.bind(this, e));
    };
    _proto61.stopDrag = function stopDrag(e) {
      this.isDragging = !1, this.emitter.trigger("dragend", e);
    };
    _proto61.setIgnoreMove = function setIgnoreMove(e) {
      this.pointer.shouldIgnoreMove = e;
    };
    _proto61.setMirrorIsVisible = function setMirrorIsVisible(e) {
      this.mirror.setIsVisible(e);
    };
    _proto61.setMirrorNeedsRevert = function setMirrorNeedsRevert(e) {
      this.mirrorNeedsRevert = e;
    };
    _proto61.setAutoScrollEnabled = function setAutoScrollEnabled(e) {
      this.autoScroller.isEnabled = e;
    };
    return Wa;
  }(ms);
  var Fa = /*#__PURE__*/function () {
    function Fa(e) {
      this.el = e, this.origRect = ts(e), this.scrollCaches = ns(e).map(function (e) {
        return new ja(e, !0);
      });
    }

    var _proto62 = Fa.prototype;
    _proto62.destroy = function destroy() {
      for (var _iterator55 = _createForOfIteratorHelperLoose(this.scrollCaches), _step55; !(_step55 = _iterator55()).done;) {
        var _e78 = _step55.value;
        _e78.destroy();
      }
    };
    _proto62.computeLeft = function computeLeft() {
      var e = this.origRect.left;
      for (var _iterator56 = _createForOfIteratorHelperLoose(this.scrollCaches), _step56; !(_step56 = _iterator56()).done;) {
        var _t45 = _step56.value;
        e += _t45.origScrollLeft - _t45.getScrollLeft();
      }
      return e;
    };
    _proto62.computeTop = function computeTop() {
      var e = this.origRect.top;
      for (var _iterator57 = _createForOfIteratorHelperLoose(this.scrollCaches), _step57; !(_step57 = _iterator57()).done;) {
        var _t46 = _step57.value;
        e += _t46.origScrollTop - _t46.getScrollTop();
      }
      return e;
    };
    _proto62.isWithinClipping = function isWithinClipping(e, t) {
      var n = {
        left: e,
        top: t
      };
      for (var _iterator58 = _createForOfIteratorHelperLoose(this.scrollCaches), _step58; !(_step58 = _iterator58()).done;) {
        var _e79 = _step58.value;
        if (!Va(_e79.getEventTarget()) && !Pi(n, _e79.clientRect)) return !1;
      }
      return !0;
    };
    return Fa;
  }();

  function Va(e) {
    var t = e.tagName;
    return "HTML" === t || "BODY" === t;
  }

  var Ga = /*#__PURE__*/function () {
    function Ga(e, t) {
      var _this41 = this;
      this.useSubjectCenter = !1, this.requireInitial = !0, this.disablePointCheck = !1, this.initialHit = null, this.movingHit = null, this.finalHit = null, this.handlePointerDown = function (e) {
        var t = _this41.dragging;
        _this41.initialHit = null, _this41.movingHit = null, _this41.finalHit = null, _this41.prepareHits(), _this41.processFirstCoord(e), _this41.initialHit || !_this41.requireInitial ? (t.setIgnoreMove(!1), _this41.emitter.trigger("pointerdown", e)) : t.setIgnoreMove(!0);
      }, this.handleDragStart = function (e) {
        _this41.emitter.trigger("dragstart", e), _this41.handleMove(e, !0);
      }, this.handleDragMove = function (e) {
        _this41.emitter.trigger("dragmove", e), _this41.handleMove(e);
      }, this.handlePointerUp = function (e) {
        _this41.releaseHits(), _this41.emitter.trigger("pointerup", e);
      }, this.handleDragEnd = function (e) {
        _this41.movingHit && _this41.emitter.trigger("hitupdate", null, !0, e), _this41.finalHit = _this41.movingHit, _this41.movingHit = null, _this41.emitter.trigger("dragend", e);
      }, this.droppableStore = t, e.emitter.on("pointerdown", this.handlePointerDown), e.emitter.on("dragstart", this.handleDragStart), e.emitter.on("dragmove", this.handleDragMove), e.emitter.on("pointerup", this.handlePointerUp), e.emitter.on("dragend", this.handleDragEnd), this.dragging = e, this.emitter = new Fr();
    }

    var _proto63 = Ga.prototype;
    _proto63.processFirstCoord = function processFirstCoord(e) {
      var t,
          n = {
            left: e.pageX,
            top: e.pageY
          },
          r = n,
          i = e.subjectEl;
      i instanceof HTMLElement && (t = ts(i), r = Bi(r, t));
      var s = this.initialHit = this.queryHitForOffset(r.left, r.top);
      if (s) {
        if (this.useSubjectCenter && t) {
          var _e80 = Hi(t, s.rect);
          _e80 && (r = ji(_e80));
        }
        this.coordAdjust = zi(r, n);
      } else this.coordAdjust = {
        left: 0,
        top: 0
      };
    };
    _proto63.handleMove = function handleMove(e, t) {
      var n = this.queryHitForOffset(e.pageX + this.coordAdjust.left, e.pageY + this.coordAdjust.top);
      !t && Qa(this.movingHit, n) || (this.movingHit = n, this.emitter.trigger("hitupdate", n, !1, e));
    };
    _proto63.prepareHits = function prepareHits() {
      this.offsetTrackers = An(this.droppableStore, function (e) {
        return e.component.prepareHits(), new Fa(e.el);
      });
    };
    _proto63.releaseHits = function releaseHits() {
      var e = this.offsetTrackers;
      for (var _t47 in e) e[_t47].destroy();
      this.offsetTrackers = {};
    };
    _proto63.queryHitForOffset = function queryHitForOffset(e, t) {
      var n = this.droppableStore,
          r = this.offsetTrackers,
          i = null;
      for (var _s26 in n) {
        var _o19 = n[_s26].component,
            _a12 = r[_s26];
        if (_a12 && _a12.isWithinClipping(e, t)) {
          var _n55 = _a12.computeLeft(),
              _r49 = _a12.computeTop(),
              _l0 = e - _n55,
              _c6 = t - _r49,
              _d5 = _a12.origRect,
              _u4 = _d5.right - _d5.left,
              _h3 = _d5.bottom - _d5.top;
          if (_l0 >= 0 && _l0 < _u4 && _c6 >= 0 && _c6 < _h3) {
            var _e81 = _o19.queryHit(_l0, _c6, _u4, _h3);
            _e81 && or(_e81.dateProfile.activeRange, _e81.dateSpan.range) && (this.disablePointCheck || _a12.el.contains(_a12.el.getRootNode().elementFromPoint(_l0 + _n55 - window.scrollX, _c6 + _r49 - window.scrollY))) && (!i || _e81.layer > i.layer) && (_e81.componentId = _s26, _e81.context = _o19.context, _e81.rect.left += _n55, _e81.rect.right += _n55, _e81.rect.top += _r49, _e81.rect.bottom += _r49, i = _e81);
          }
        }
      }
      return i;
    };
    return Ga;
  }();

  function Qa(e, t) {
    return !e && !t || Boolean(e) === Boolean(t) && Ei(e.dateSpan, t.dateSpan);
  }

  function qa(e, t) {
    var n = {};
    for (var _iterator59 = _createForOfIteratorHelperLoose(t.pluginHooks.datePointTransforms), _step59; !(_step59 = _iterator59()).done;) {
      var _r50 = _step59.value;
      Object.assign(n, _r50(e, t));
    }
    var r, i;
    return Object.assign(n, (r = e, {
      date: (i = t.dateEnv).toDate(r.range.start),
      dateStr: i.formatIso(r.range.start, {
        omitTime: r.allDay
      }),
      allDay: r.allDay
    })), n;
  }

  var Ya = /*#__PURE__*/function (_Ti3) {
    function Ya(e) {
      var _this42;
      _this42 = _Ti3.call(this, e) || this, _this42.subjectEl = null, _this42.subjectSeg = null, _this42.isDragging = !1, _this42.eventRange = null, _this42.relevantEvents = null, _this42.receivingContext = null, _this42.validMutation = null, _this42.mutatedRelevantEvents = null, _this42.handlePointerDown = function (e) {
        var t = e.origEvent.target,
            _assertThisInitialize3 = _assertThisInitialized(_this42),
            n = _assertThisInitialize3.component,
            r = _assertThisInitialize3.dragging,
            i = r.mirror,
            s = n.context.options,
            o = n.context;
        _this42.subjectEl = e.subjectEl;
        var a = _this42.subjectSeg = si(e.subjectEl),
            l = (_this42.eventRange = a.eventRange).instance.instanceId;
        _this42.relevantEvents = Cr(o.getCurrentData().eventStore, l), r.minDistance = e.isTouch ? 0 : s.eventDragMinDistance, r.delay = e.isTouch && l !== n.props.eventSelection ? function (e) {
          var t = e.context.options,
              n = t.eventLongPressDelay;
          null == n && (n = t.longPressDelay);
          return n;
        }(n) : null, s.fixedMirrorParent ? i.parentNode = s.fixedMirrorParent : i.parentNode = Oe(t, ".fc"), i.revertDuration = s.dragRevertDuration;
        var c = n.isValidSegDownEl(t) && !Oe(t, ".fc-event-resizer");
        r.setIgnoreMove(!c), _this42.isDragging = c && e.subjectEl.classList.contains("fc-event-draggable");
      }, _this42.handleDragStart = function (e) {
        var t = _this42.component.context,
            n = _this42.eventRange,
            r = n.instance.instanceId;
        e.isTouch ? r !== _this42.component.props.eventSelection && t.dispatch({
          type: "SELECT_EVENT",
          eventInstanceId: r
        }) : t.dispatch({
          type: "UNSELECT_EVENT"
        }), _this42.isDragging && (t.calendarApi.unselect(e), t.emitter.trigger("eventDragStart", {
          el: _this42.subjectEl,
          event: new Kr(t, n.def, n.instance),
          jsEvent: e.origEvent,
          view: t.viewApi
        }));
      }, _this42.handleHitUpdate = function (e, t) {
        if (!_this42.isDragging) return;
        var n = _this42.relevantEvents,
            r = _this42.hitDragging.initialHit,
            i = _this42.component.context,
            s = null,
            o = null,
            a = null,
            l = !1,
            c = {
              affectedEvents: n,
              mutatedEvents: {
                defs: {},
                instances: {}
              },
              isEvent: !0
            };
        if (e) {
          s = e.context;
          var _t48 = s.options;
          i === s || _t48.editable && _t48.droppable ? (o = function (e, t, n, r) {
            var i = e.dateSpan,
                s = t.dateSpan,
                o = i.range.start,
                a = s.range.start,
                l = {};
            i.allDay !== s.allDay && (l.allDay = s.allDay, l.hasEnd = t.context.options.allDayMaintainDuration, o = s.allDay ? Mt(n) : n);
            var c = ur(o, a, e.context.dateEnv, e.componentId === t.componentId ? e.largeUnit : null);
            c.milliseconds && (l.allDay = !1);
            var d = {
              datesDelta: c,
              standardProps: l
            };
            for (var _iterator60 = _createForOfIteratorHelperLoose(r), _step60; !(_step60 = _iterator60()).done;) {
              var _n56 = _step60.value;
              _n56(d, e, t);
            }
            return d;
          }(r, e, _this42.eventRange.instance.range.start, s.getCurrentData().pluginHooks.eventDragMutationMassagers), o && (a = Zr(n, s.getCurrentData().eventUiBases, o, s), c.mutatedEvents = a, Is(c, e.dateProfile, s) || (l = !0, o = null, a = null, c.mutatedEvents = {
            defs: {},
            instances: {}
          }))) : s = null;
        }
        _this42.displayDrag(s, c), l ? Xe() : $e(), t || (i === s && Qa(r, e) && (o = null), _this42.dragging.setMirrorNeedsRevert(!o), _this42.dragging.setMirrorIsVisible(!e || !_this42.subjectEl.getRootNode().querySelector(".fc-event-mirror")), _this42.receivingContext = s, _this42.validMutation = o, _this42.mutatedRelevantEvents = a);
      }, _this42.handlePointerUp = function () {
        _this42.isDragging || _this42.cleanup();
      }, _this42.handleDragEnd = function (e) {
        if (_this42.isDragging) {
          var _t49 = _this42.component.context,
              _n57 = _t49.viewApi,
              _assertThisInitialize4 = _assertThisInitialized(_this42),
              _r51 = _assertThisInitialize4.receivingContext,
              _i29 = _assertThisInitialize4.validMutation,
              _s27 = _this42.eventRange.def,
              _o20 = _this42.eventRange.instance,
              _a13 = new Kr(_t49, _s27, _o20),
              _l1 = _this42.relevantEvents,
              _c7 = _this42.mutatedRelevantEvents,
              _d6 = _this42.hitDragging.finalHit;
          if (_this42.clearDrag(), _t49.emitter.trigger("eventDragStop", {
            el: _this42.subjectEl,
            event: _a13,
            jsEvent: e.origEvent,
            view: _n57
          }), _i29) {
            if (_r51 === _t49) {
              var _r52 = new Kr(_t49, _c7.defs[_s27.defId], _o20 ? _c7.instances[_o20.instanceId] : null);
              _t49.dispatch({
                type: "MERGE_EVENTS",
                eventStore: _c7
              });
              var _d7 = {
                    oldEvent: _a13,
                    event: _r52,
                    relatedEvents: ti(_c7, _t49, _o20),
                    revert: function revert() {
                      _t49.dispatch({
                        type: "MERGE_EVENTS",
                        eventStore: _l1
                      });
                    }
                  },
                  _u5 = {};
              for (var _iterator61 = _createForOfIteratorHelperLoose(_t49.getCurrentData().pluginHooks.eventDropTransformers), _step61; !(_step61 = _iterator61()).done;) {
                var _e82 = _step61.value;
                Object.assign(_u5, _e82(_i29, _t49));
              }
              _t49.emitter.trigger("eventDrop", Object.assign(Object.assign(Object.assign({}, _d7), _u5), {
                el: e.subjectEl,
                delta: _i29.datesDelta,
                jsEvent: e.origEvent,
                view: _n57
              })), _t49.emitter.trigger("eventChange", _d7);
            } else if (_r51) {
              var _i30 = {
                event: _a13,
                relatedEvents: ti(_l1, _t49, _o20),
                revert: function revert() {
                  _t49.dispatch({
                    type: "MERGE_EVENTS",
                    eventStore: _l1
                  });
                }
              };
              _t49.emitter.trigger("eventLeave", Object.assign(Object.assign({}, _i30), {
                draggedEl: e.subjectEl,
                view: _n57
              })), _t49.dispatch({
                type: "REMOVE_EVENTS",
                eventStore: _l1
              }), _t49.emitter.trigger("eventRemove", _i30);
              var _u6 = _c7.defs[_s27.defId],
                  _h4 = _c7.instances[_o20.instanceId],
                  _f3 = new Kr(_r51, _u6, _h4);
              _r51.dispatch({
                type: "MERGE_EVENTS",
                eventStore: _c7
              });
              var _g4 = {
                event: _f3,
                relatedEvents: ti(_c7, _r51, _h4),
                revert: function revert() {
                  _r51.dispatch({
                    type: "REMOVE_EVENTS",
                    eventStore: _c7
                  });
                }
              };
              _r51.emitter.trigger("eventAdd", _g4), e.isTouch && _r51.dispatch({
                type: "SELECT_EVENT",
                eventInstanceId: _o20.instanceId
              }), _r51.emitter.trigger("drop", Object.assign(Object.assign({}, qa(_d6.dateSpan, _r51)), {
                draggedEl: e.subjectEl,
                jsEvent: e.origEvent,
                view: _d6.context.viewApi
              })), _r51.emitter.trigger("eventReceive", Object.assign(Object.assign({}, _g4), {
                draggedEl: e.subjectEl,
                view: _d6.context.viewApi
              }));
            }
          } else _t49.emitter.trigger("_noEventDrop");
        }
        _this42.cleanup();
      };
      var _this43 = _this42,
          t = _this43.component,
          n = t.context.options,
          r = _this42.dragging = new Wa(e.el);
      r.pointer.selector = Ya.SELECTOR, r.touchScrollAllowed = !1, r.autoScroller.isEnabled = n.dragScroll;
      var i = _this42.hitDragging = new Ga(_this42.dragging, Mi);
      i.useSubjectCenter = e.useEventCenter, i.emitter.on("pointerdown", _this42.handlePointerDown), i.emitter.on("dragstart", _this42.handleDragStart), i.emitter.on("hitupdate", _this42.handleHitUpdate), i.emitter.on("pointerup", _this42.handlePointerUp), i.emitter.on("dragend", _this42.handleDragEnd);
      return _this42;
    }

    _inheritsLoose(Ya, _Ti3);
    var _proto64 = Ya.prototype;
    _proto64.destroy = function destroy() {
      this.dragging.destroy();
    };
    _proto64.displayDrag = function displayDrag(e, t) {
      var n = this.component.context,
          r = this.receivingContext;
      r && r !== e && (r === n ? r.dispatch({
        type: "SET_EVENT_DRAG",
        state: {
          affectedEvents: t.affectedEvents,
          mutatedEvents: {
            defs: {},
            instances: {}
          },
          isEvent: !0
        }
      }) : r.dispatch({
        type: "UNSET_EVENT_DRAG"
      })), e && e.dispatch({
        type: "SET_EVENT_DRAG",
        state: t
      });
    };
    _proto64.clearDrag = function clearDrag() {
      var e = this.component.context,
          t = this.receivingContext;
      t && t.dispatch({
        type: "UNSET_EVENT_DRAG"
      }), e !== t && e.dispatch({
        type: "UNSET_EVENT_DRAG"
      });
    };
    _proto64.cleanup = function cleanup() {
      this.subjectSeg = null, this.isDragging = !1, this.eventRange = null, this.relevantEvents = null, this.receivingContext = null, this.validMutation = null, this.mutatedRelevantEvents = null;
    };
    return Ya;
  }(Ti);
  Ya.SELECTOR = ".fc-event-draggable, .fc-event-resizable";
  var Za = {
        fixedMirrorParent: yn
      },
      Xa = {
        dateClick: yn,
        eventDragStart: yn,
        eventDragStop: yn,
        eventDrop: yn,
        eventResizeStart: yn,
        eventResizeStop: yn,
        eventResize: yn,
        drop: yn,
        eventReceive: yn,
        eventLeave: yn
      };
  var $a = /*#__PURE__*/function () {
    function $a(e, t) {
      var _this44 = this;
      this.receivingContext = null, this.droppableEvent = null, this.suppliedDragMeta = null, this.dragMeta = null, this.handleDragStart = function (e) {
        _this44.dragMeta = _this44.buildDragMeta(e.subjectEl);
      }, this.handleHitUpdate = function (e, t, n) {
        var r = _this44.hitDragging.dragging,
            i = null,
            s = null,
            o = !1,
            a = {
              affectedEvents: {
                defs: {},
                instances: {}
              },
              mutatedEvents: {
                defs: {},
                instances: {}
              },
              isEvent: _this44.dragMeta.create
            };
        e && (i = e.context, _this44.canDropElOnCalendar(n.subjectEl, i) && (s = function (e, t, n) {
          var r = Object.assign({}, t.leftoverProps);
          for (var _iterator62 = _createForOfIteratorHelperLoose(n.pluginHooks.externalDefTransforms), _step62; !(_step62 = _iterator62()).done;) {
            var _i31 = _step62.value;
            Object.assign(r, _i31(e, t));
          }
          var _Er2 = Er(r, n),
              i = _Er2.refined,
              s = _Er2.extra,
              o = Ar(i, s, t.sourceId, e.allDay, n.options.forceEventDuration || Boolean(t.duration), n),
              a = e.range.start;
          e.allDay && t.startTime && (a = n.dateEnv.add(a, t.startTime));
          var l = t.duration ? n.dateEnv.add(a, t.duration) : Yr(e.allDay, a, n),
              c = fr(o.defId, {
                start: a,
                end: l
              });
          return {
            def: o,
            instance: c
          };
        }(e.dateSpan, _this44.dragMeta, i), a.mutatedEvents = wr(s), o = !Is(a, e.dateProfile, i), o && (a.mutatedEvents = {
          defs: {},
          instances: {}
        }, s = null))), _this44.displayDrag(i, a), r.setMirrorIsVisible(t || !s || !document.querySelector(".fc-event-mirror")), o ? Xe() : $e(), t || (r.setMirrorNeedsRevert(!s), _this44.receivingContext = i, _this44.droppableEvent = s);
      }, this.handleDragEnd = function (e) {
        var t = _this44.receivingContext,
            n = _this44.droppableEvent;
        if (_this44.clearDrag(), t && n) {
          var _r53 = _this44.hitDragging.finalHit,
              _i32 = _r53.context.viewApi,
              _s28 = _this44.dragMeta;
          if (t.emitter.trigger("drop", Object.assign(Object.assign({}, qa(_r53.dateSpan, t)), {
            draggedEl: e.subjectEl,
            jsEvent: e.origEvent,
            view: _i32
          })), _s28.create) {
            var _r54 = wr(n);
            t.dispatch({
              type: "MERGE_EVENTS",
              eventStore: _r54
            }), e.isTouch && t.dispatch({
              type: "SELECT_EVENT",
              eventInstanceId: n.instance.instanceId
            }), t.emitter.trigger("eventReceive", {
              event: new Kr(t, n.def, n.instance),
              relatedEvents: [],
              revert: function revert() {
                t.dispatch({
                  type: "REMOVE_EVENTS",
                  eventStore: _r54
                });
              },
              draggedEl: e.subjectEl,
              view: _i32
            });
          }
        }
        _this44.receivingContext = null, _this44.droppableEvent = null;
      };
      var n = this.hitDragging = new Ga(e, Mi);
      n.requireInitial = !1, n.emitter.on("dragstart", this.handleDragStart), n.emitter.on("hitupdate", this.handleHitUpdate), n.emitter.on("dragend", this.handleDragEnd), this.suppliedDragMeta = t;
    }

    var _proto65 = $a.prototype;
    _proto65.buildDragMeta = function buildDragMeta(e) {
      return "object" == typeof this.suppliedDragMeta ? bs(this.suppliedDragMeta) : "function" == typeof this.suppliedDragMeta ? bs(this.suppliedDragMeta(e)) : function (e) {
        var t = function (e, t) {
          var n = vs.dataAttrPrefix,
              r = (n ? n + "-" : "") + t;
          return e.getAttribute("data-" + r) || "";
        }(e, "event");
        return bs(t ? JSON.parse(t) : {
          create: !1
        });
      }(e);
    };
    _proto65.displayDrag = function displayDrag(e, t) {
      var n = this.receivingContext;
      n && n !== e && n.dispatch({
        type: "UNSET_EVENT_DRAG"
      }), e && e.dispatch({
        type: "SET_EVENT_DRAG",
        state: t
      });
    };
    _proto65.clearDrag = function clearDrag() {
      this.receivingContext && this.receivingContext.dispatch({
        type: "UNSET_EVENT_DRAG"
      });
    };
    _proto65.canDropElOnCalendar = function canDropElOnCalendar(e, t) {
      var n = t.options.dropAccept;
      return "function" == typeof n ? n.call(t.calendarApi, e) : "string" != typeof n || !n || Boolean(Ne(e, n));
    };
    return $a;
  }();
  vs.dataAttrPrefix = "";
  var Ja = /*#__PURE__*/function (_ms2) {
    function Ja(e) {
      var _this45;
      _this45 = _ms2.call(this, e) || this, _this45.shouldIgnoreMove = !1, _this45.mirrorSelector = "", _this45.currentMirrorEl = null, _this45.handlePointerDown = function (e) {
        _this45.emitter.trigger("pointerdown", e), _this45.shouldIgnoreMove || _this45.emitter.trigger("dragstart", e);
      }, _this45.handlePointerMove = function (e) {
        _this45.shouldIgnoreMove || _this45.emitter.trigger("dragmove", e);
      }, _this45.handlePointerUp = function (e) {
        _this45.emitter.trigger("pointerup", e), _this45.shouldIgnoreMove || _this45.emitter.trigger("dragend", e);
      };
      var t = _this45.pointer = new Na(e);
      t.emitter.on("pointerdown", _this45.handlePointerDown), t.emitter.on("pointermove", _this45.handlePointerMove), t.emitter.on("pointerup", _this45.handlePointerUp);
      return _this45;
    }

    _inheritsLoose(Ja, _ms2);
    var _proto66 = Ja.prototype;
    _proto66.destroy = function destroy() {
      this.pointer.destroy();
    };
    _proto66.setIgnoreMove = function setIgnoreMove(e) {
      this.shouldIgnoreMove = e;
    };
    _proto66.setMirrorIsVisible = function setMirrorIsVisible(e) {
      if (e) this.currentMirrorEl && (this.currentMirrorEl.style.visibility = "", this.currentMirrorEl = null); else {
        var _e83 = this.mirrorSelector ? document.querySelector(this.mirrorSelector) : null;
        _e83 && (this.currentMirrorEl = _e83, _e83.style.visibility = "hidden");
      }
    };
    return Ja;
  }(ms);
  var Ka = Oo({
    name: "@fullcalendar/interaction",
    componentInteractions: [/*#__PURE__*/function (_Ti4) {
      function _class2(e) {
        var _this46;
        _this46 = _Ti4.call(this, e) || this, _this46.handlePointerDown = function (e) {
          var _assertThisInitialize5 = _assertThisInitialized(_this46),
              t = _assertThisInitialize5.dragging,
              n = e.origEvent.target;
          t.setIgnoreMove(!_this46.component.isValidDateDownEl(n));
        }, _this46.handleDragEnd = function (e) {
          var _assertThisInitialize6 = _assertThisInitialized(_this46),
              t = _assertThisInitialize6.component,
              n = _this46.dragging.pointer;
          if (!n.wasTouchScroll) {
            var _this46$hitDragging = _this46.hitDragging,
                _n58 = _this46$hitDragging.initialHit,
                _r55 = _this46$hitDragging.finalHit;
            if (_n58 && _r55 && Qa(_n58, _r55)) {
              var _r56 = t.context,
                  _i33 = Object.assign(Object.assign({}, qa(_n58.dateSpan, _r56)), {
                    dayEl: _n58.dayEl,
                    jsEvent: e.origEvent,
                    view: _r56.viewApi || _r56.calendarApi.view
                  });
              _r56.emitter.trigger("dateClick", _i33);
            }
          }
        }, _this46.dragging = new Wa(e.el), _this46.dragging.autoScroller.isEnabled = !1;
        var t = _this46.hitDragging = new Ga(_this46.dragging, ki(e));
        t.emitter.on("pointerdown", _this46.handlePointerDown), t.emitter.on("dragend", _this46.handleDragEnd);
        return _this46;
      }

      _inheritsLoose(_class2, _Ti4);
      var _proto67 = _class2.prototype;
      _proto67.destroy = function destroy() {
        this.dragging.destroy();
      };
      return _class2;
    }(Ti), /*#__PURE__*/function (_Ti5) {
      function _class3(e) {
        var _this47;
        _this47 = _Ti5.call(this, e) || this, _this47.dragSelection = null, _this47.handlePointerDown = function (e) {
          var _assertThisInitialize7 = _assertThisInitialized(_this47),
              t = _assertThisInitialize7.component,
              n = _assertThisInitialize7.dragging,
              r = t.context.options,
              i = r.selectable && t.isValidDateDownEl(e.origEvent.target);
          n.setIgnoreMove(!i), n.delay = e.isTouch ? function (e) {
            var t = e.context.options,
                n = t.selectLongPressDelay;
            null == n && (n = t.longPressDelay);
            return n;
          }(t) : null;
        }, _this47.handleDragStart = function (e) {
          _this47.component.context.calendarApi.unselect(e);
        }, _this47.handleHitUpdate = function (e, t) {
          var n = _this47.component.context,
              r = null,
              i = !1;
          if (e) {
            var _t50 = _this47.hitDragging.initialHit;
            e.componentId === _t50.componentId && _this47.isHitComboAllowed && !_this47.isHitComboAllowed(_t50, e) || (r = function (e, t, n) {
              var r = e.dateSpan,
                  i = t.dateSpan,
                  s = [r.range.start, r.range.end, i.range.start, i.range.end];
              s.sort(lt);
              var o = {};
              for (var _iterator63 = _createForOfIteratorHelperLoose(n), _step63; !(_step63 = _iterator63()).done;) {
                var _r57 = _step63.value;
                var _n59 = _r57(e, t);
                if (!1 === _n59) return null;
                _n59 && Object.assign(o, _n59);
              }
              return o.range = {
                start: s[0],
                end: s[3]
              }, o.allDay = r.allDay, o;
            }(_t50, e, n.pluginHooks.dateSelectionTransformers)), r && Os(r, e.dateProfile, n) || (i = !0, r = null);
          }
          r ? n.dispatch({
            type: "SELECT_DATES",
            selection: r
          }) : t || n.dispatch({
            type: "UNSELECT_DATES"
          }), i ? Xe() : $e(), t || (_this47.dragSelection = r);
        }, _this47.handlePointerUp = function (e) {
          _this47.dragSelection && (Qr(_this47.dragSelection, e, _this47.component.context), _this47.dragSelection = null);
        };
        var t = e.component,
            n = t.context.options,
            r = _this47.dragging = new Wa(e.el);
        r.touchScrollAllowed = !1, r.minDistance = n.selectMinDistance || 0, r.autoScroller.isEnabled = n.dragScroll;
        var i = _this47.hitDragging = new Ga(_this47.dragging, ki(e));
        i.emitter.on("pointerdown", _this47.handlePointerDown), i.emitter.on("dragstart", _this47.handleDragStart), i.emitter.on("hitupdate", _this47.handleHitUpdate), i.emitter.on("pointerup", _this47.handlePointerUp);
        return _this47;
      }

      _inheritsLoose(_class3, _Ti5);
      var _proto68 = _class3.prototype;
      _proto68.destroy = function destroy() {
        this.dragging.destroy();
      };
      return _class3;
    }(Ti), Ya, /*#__PURE__*/function (_Ti6) {
      function _class4(e) {
        var _this48;
        _this48 = _Ti6.call(this, e) || this, _this48.draggingSegEl = null, _this48.draggingSeg = null, _this48.eventRange = null, _this48.relevantEvents = null, _this48.validMutation = null, _this48.mutatedRelevantEvents = null, _this48.handlePointerDown = function (e) {
          var _assertThisInitialize8 = _assertThisInitialized(_this48),
              t = _assertThisInitialize8.component,
              n = si(_this48.querySegEl(e)),
              r = _this48.eventRange = n.eventRange;
          _this48.dragging.minDistance = t.context.options.eventDragMinDistance, _this48.dragging.setIgnoreMove(!_this48.component.isValidSegDownEl(e.origEvent.target) || e.isTouch && _this48.component.props.eventSelection !== r.instance.instanceId);
        }, _this48.handleDragStart = function (e) {
          var t = _this48.component.context,
              n = _this48.eventRange;
          _this48.relevantEvents = Cr(t.getCurrentData().eventStore, _this48.eventRange.instance.instanceId);
          var r = _this48.querySegEl(e);
          _this48.draggingSegEl = r, _this48.draggingSeg = si(r), t.calendarApi.unselect(), t.emitter.trigger("eventResizeStart", {
            el: r,
            event: new Kr(t, n.def, n.instance),
            jsEvent: e.origEvent,
            view: t.viewApi
          });
        }, _this48.handleHitUpdate = function (e, t, n) {
          var r = _this48.component.context,
              i = _this48.relevantEvents,
              s = _this48.hitDragging.initialHit,
              o = _this48.eventRange.instance,
              a = null,
              l = null,
              c = !1,
              d = {
                affectedEvents: i,
                mutatedEvents: {
                  defs: {},
                  instances: {}
                },
                isEvent: !0
              };
          if (e) {
            e.componentId === s.componentId && _this48.isHitComboAllowed && !_this48.isHitComboAllowed(s, e) || (a = function (e, t, n, r) {
              var i = e.context.dateEnv,
                  s = e.dateSpan.range.start,
                  o = t.dateSpan.range.start,
                  a = ur(s, o, i, e.largeUnit);
              if (n) {
                if (i.add(r.start, a) < r.end) return {
                  startDelta: a
                };
              } else if (i.add(r.end, a) > r.start) return {
                endDelta: a
              };
              return null;
            }(s, e, n.subjectEl.classList.contains("fc-event-resizer-start"), o.range));
          }
          a && (l = Zr(i, r.getCurrentData().eventUiBases, a, r), d.mutatedEvents = l, Is(d, e.dateProfile, r) || (c = !0, a = null, l = null, d.mutatedEvents = null)), l ? r.dispatch({
            type: "SET_EVENT_RESIZE",
            state: d
          }) : r.dispatch({
            type: "UNSET_EVENT_RESIZE"
          }), c ? Xe() : $e(), t || (a && Qa(s, e) && (a = null), _this48.validMutation = a, _this48.mutatedRelevantEvents = l);
        }, _this48.handleDragEnd = function (e) {
          var t = _this48.component.context,
              n = _this48.eventRange.def,
              r = _this48.eventRange.instance,
              i = new Kr(t, n, r),
              s = _this48.relevantEvents,
              o = _this48.mutatedRelevantEvents;
          if (t.emitter.trigger("eventResizeStop", {
            el: _this48.draggingSegEl,
            event: i,
            jsEvent: e.origEvent,
            view: t.viewApi
          }), _this48.validMutation) {
            var _a14 = new Kr(t, o.defs[n.defId], r ? o.instances[r.instanceId] : null);
            t.dispatch({
              type: "MERGE_EVENTS",
              eventStore: o
            });
            var _l10 = {
              oldEvent: i,
              event: _a14,
              relatedEvents: ti(o, t, r),
              revert: function revert() {
                t.dispatch({
                  type: "MERGE_EVENTS",
                  eventStore: s
                });
              }
            };
            t.emitter.trigger("eventResize", Object.assign(Object.assign({}, _l10), {
              el: _this48.draggingSegEl,
              startDelta: _this48.validMutation.startDelta || ft(0),
              endDelta: _this48.validMutation.endDelta || ft(0),
              jsEvent: e.origEvent,
              view: t.viewApi
            })), t.emitter.trigger("eventChange", _l10);
          } else t.emitter.trigger("_noEventResize");
          _this48.draggingSeg = null, _this48.relevantEvents = null, _this48.validMutation = null;
        };
        var t = e.component,
            n = _this48.dragging = new Wa(e.el);
        n.pointer.selector = ".fc-event-resizer", n.touchScrollAllowed = !1, n.autoScroller.isEnabled = t.context.options.dragScroll;
        var r = _this48.hitDragging = new Ga(_this48.dragging, ki(e));
        r.emitter.on("pointerdown", _this48.handlePointerDown), r.emitter.on("dragstart", _this48.handleDragStart), r.emitter.on("hitupdate", _this48.handleHitUpdate), r.emitter.on("dragend", _this48.handleDragEnd);
        return _this48;
      }

      _inheritsLoose(_class4, _Ti6);
      var _proto69 = _class4.prototype;
      _proto69.destroy = function destroy() {
        this.dragging.destroy();
      };
      _proto69.querySegEl = function querySegEl(e) {
        return Oe(e.subjectEl, ".fc-event");
      };
      return _class4;
    }(Ti)],
    calendarInteractions: [/*#__PURE__*/function () {
      function _class5(e) {
        var _this49 = this;
        this.context = e, this.isRecentPointerDateSelect = !1, this.matchesCancel = !1, this.matchesEvent = !1, this.onSelect = function (e) {
          e.jsEvent && (_this49.isRecentPointerDateSelect = !0);
        }, this.onDocumentPointerDown = function (e) {
          var t = _this49.context.options.unselectCancel,
              n = ze(e.origEvent);
          _this49.matchesCancel = !!Oe(n, t), _this49.matchesEvent = !!Oe(n, Ya.SELECTOR);
        }, this.onDocumentPointerUp = function (e) {
          var t = _this49.context,
              n = _this49.documentPointer,
              r = t.getCurrentData();
          if (!n.wasTouchScroll) {
            if (r.dateSelection && !_this49.isRecentPointerDateSelect) {
              var _n60 = t.options.unselectAuto;
              !_n60 || _n60 && _this49.matchesCancel || t.calendarApi.unselect(e);
            }
            r.eventSelection && !_this49.matchesEvent && t.dispatch({
              type: "UNSELECT_EVENT"
            });
          }
          _this49.isRecentPointerDateSelect = !1;
        };
        var t = this.documentPointer = new Na(document);
        t.shouldIgnoreMove = !0, t.shouldWatchScroll = !1, t.emitter.on("pointerdown", this.onDocumentPointerDown), t.emitter.on("pointerup", this.onDocumentPointerUp), e.emitter.on("select", this.onSelect);
      }

      var _proto70 = _class5.prototype;
      _proto70.destroy = function destroy() {
        this.context.emitter.off("select", this.onSelect), this.documentPointer.destroy();
      };
      return _class5;
    }()],
    elementDraggingImpl: Wa,
    optionRefiners: Za,
    listenerRefiners: Xa
  });
  var el = /*#__PURE__*/function (_ls2) {
    function el() {
      var _this50;
      _this50 = _ls2.apply(this, arguments) || this, _this50.headerElRef = {
        current: null
      };
      return _this50;
    }

    _inheritsLoose(el, _ls2);
    var _proto71 = el.prototype;
    _proto71.renderSimpleLayout = function renderSimpleLayout(e, t) {
      var n = this.props,
          r = this.context,
          i = [],
          s = eo(r.options);
      return e && i.push({
        type: "header",
        key: "header",
        isSticky: s,
        chunk: {
          elRef: this.headerElRef,
          tableClassName: "fc-col-header",
          rowContent: e
        }
      }), i.push({
        type: "body",
        key: "body",
        liquid: !0,
        chunk: {
          content: t
        }
      }), p(Kn, {
        elClasses: ["fc-daygrid"],
        viewSpec: r.viewSpec
      }, p(no, {
        liquid: !n.isHeightAuto && !n.forPrint,
        collapsibleWidth: n.forPrint,
        cols: [],
        sections: i
      }));
    };
    _proto71.renderHScrollLayout = function renderHScrollLayout(e, t, n, r) {
      var i = this.context.pluginHooks.scrollGridImpl;
      if (!i) throw new Error("No ScrollGrid implementation");
      var s = this.props,
          o = this.context,
          a = !s.forPrint && eo(o.options),
          l = !s.forPrint && to(o.options),
          c = [];
      return e && c.push({
        type: "header",
        key: "header",
        isSticky: a,
        chunks: [{
          key: "main",
          elRef: this.headerElRef,
          tableClassName: "fc-col-header",
          rowContent: e
        }]
      }), c.push({
        type: "body",
        key: "body",
        liquid: !0,
        chunks: [{
          key: "main",
          content: t
        }]
      }), l && c.push({
        type: "footer",
        key: "footer",
        isSticky: !0,
        chunks: [{
          key: "main",
          content: Ks
        }]
      }), p(Kn, {
        elClasses: ["fc-daygrid"],
        viewSpec: o.viewSpec
      }, p(i, {
        liquid: !s.isHeightAuto && !s.forPrint,
        forPrint: s.forPrint,
        collapsibleWidth: s.forPrint,
        colGroups: [{
          cols: [{
            span: n,
            minWidth: r
          }]
        }],
        sections: c
      }));
    };
    return el;
  }(ls);

  function tl(e, t) {
    var n = [];
    for (var _e84 = 0; _e84 < t; _e84 += 1) n[_e84] = [];
    for (var _iterator64 = _createForOfIteratorHelperLoose(e), _step64; !(_step64 = _iterator64()).done;) {
      var _t51 = _step64.value;
      n[_t51.row].push(_t51);
    }
    return n;
  }

  function nl(e, t) {
    var n = [];
    for (var _e85 = 0; _e85 < t; _e85 += 1) n[_e85] = [];
    for (var _iterator65 = _createForOfIteratorHelperLoose(e), _step65; !(_step65 = _iterator65()).done;) {
      var _t52 = _step65.value;
      n[_t52.firstCol].push(_t52);
    }
    return n;
  }

  function rl(e, t) {
    var n = [];
    if (e) {
      for (var _r58 = 0; _r58 < t; _r58 += 1) n[_r58] = {
        affectedInstances: e.affectedInstances,
        isEvent: e.isEvent,
        segs: []
      };
      for (var _iterator66 = _createForOfIteratorHelperLoose(e.segs), _step66; !(_step66 = _iterator66()).done;) {
        var _t53 = _step66.value;
        n[_t53.row].segs.push(_t53);
      }
    } else for (var _e86 = 0; _e86 < t; _e86 += 1) n[_e86] = null;
    return n;
  }

  var il = an({
    hour: "numeric",
    minute: "2-digit",
    omitZeroMinute: !0,
    meridiem: "narrow"
  });

  function sl(e) {
    var t = e.eventRange.ui.display;
    return "list-item" === t || "auto" === t && !e.eventRange.def.allDay && e.firstCol === e.lastCol && e.isStart && e.isEnd;
  }

  var ol = /*#__PURE__*/function (_Vn17) {
    function ol() {
      return _Vn17.apply(this, arguments) || this;
    }

    _inheritsLoose(ol, _Vn17);
    var _proto72 = ol.prototype;
    _proto72.render = function render() {
      var e = this.props;
      return p(io, Object.assign({}, e, {
        elClasses: ["fc-daygrid-event", "fc-daygrid-block-event", "fc-h-event"],
        defaultTimeFormat: il,
        defaultDisplayEventEnd: e.defaultDisplayEventEnd,
        disableResizing: !e.seg.eventRange.def.allDay
      }));
    };
    return ol;
  }(Vn);
  var al = /*#__PURE__*/function (_Vn18) {
    function al() {
      return _Vn18.apply(this, arguments) || this;
    }

    _inheritsLoose(al, _Vn18);
    var _proto73 = al.prototype;
    _proto73.render = function render() {
      var e = this.props,
          t = this.context,
          n = t.options,
          r = e.seg,
          i = fi(r, n.eventTimeFormat || il, t, !0, e.defaultDisplayEventEnd);
      return p(ro, Object.assign({}, e, {
        elTag: "a",
        elClasses: ["fc-daygrid-event", "fc-daygrid-dot-event"],
        elAttrs: vi(e.seg, t),
        defaultGenerator: ll,
        timeText: i,
        isResizing: !1,
        isDateSelecting: !1
      }));
    };
    return al;
  }(Vn);

  function ll(e) {
    return p(y, null, p("div", {
      className: "fc-daygrid-event-dot",
      style: {
        borderColor: e.borderColor || e.backgroundColor
      }
    }), e.timeText && p("div", {
      className: "fc-event-time"
    }, e.timeText), p("div", {
      className: "fc-event-title"
    }, e.event.title || p(y, null, " ")));
  }

  var cl = /*#__PURE__*/function (_Vn19) {
    function cl() {
      var _this51;
      _this51 = _Vn19.apply(this, arguments) || this, _this51.compileSegs = Gt(dl);
      return _this51;
    }

    _inheritsLoose(cl, _Vn19);
    var _proto74 = cl.prototype;
    _proto74.render = function render() {
      var e = this.props,
          _this$compileSegs = this.compileSegs(e.singlePlacements),
          t = _this$compileSegs.allSegs,
          n = _this$compileSegs.invisibleSegs;
      return p(bo, {
        elClasses: ["fc-daygrid-more-link"],
        dateProfile: e.dateProfile,
        todayRange: e.todayRange,
        allDayDate: e.allDayDate,
        moreCnt: e.moreCnt,
        allSegs: t,
        hiddenSegs: n,
        alignmentElRef: e.alignmentElRef,
        alignGridTop: e.alignGridTop,
        extraDateSpan: e.extraDateSpan,
        popoverContent: function popoverContent() {
          var n = (e.eventDrag ? e.eventDrag.affectedInstances : null) || (e.eventResize ? e.eventResize.affectedInstances : null) || {};
          return p(y, null, t.map(function (t) {
            var r = t.eventRange.instance.instanceId;
            return p("div", {
              className: "fc-daygrid-event-harness",
              key: r,
              style: {
                visibility: n[r] ? "hidden" : ""
              }
            }, sl(t) ? p(al, Object.assign({
              seg: t,
              isDragging: !1,
              isSelected: r === e.eventSelection,
              defaultDisplayEventEnd: !1
            }, gi(t, e.todayRange))) : p(ol, Object.assign({
              seg: t,
              isDragging: !1,
              isResizing: !1,
              isDateSelecting: !1,
              isSelected: r === e.eventSelection,
              defaultDisplayEventEnd: !1
            }, gi(t, e.todayRange))));
          }));
        }
      });
    };
    return cl;
  }(Vn);

  function dl(e) {
    var t = [],
        n = [];
    for (var _iterator67 = _createForOfIteratorHelperLoose(e), _step67; !(_step67 = _iterator67()).done;) {
      var _r59 = _step67.value;
      t.push(_r59.seg), _r59.isVisible || n.push(_r59.seg);
    }
    return {
      allSegs: t,
      invisibleSegs: n
    };
  }

  var ul = an({
    week: "narrow"
  });
  var hl = /*#__PURE__*/function (_ls3) {
    function hl() {
      var _this52;
      _this52 = _ls3.apply(this, arguments) || this, _this52.rootElRef = {
        current: null
      }, _this52.state = {
        dayNumberId: Le()
      }, _this52.handleRootEl = function (e) {
        Gn(_this52.rootElRef, e), Gn(_this52.props.elRef, e);
      };
      return _this52;
    }

    _inheritsLoose(hl, _ls3);
    var _proto75 = hl.prototype;
    _proto75.render = function render() {
      var e = this.context,
          t = this.props,
          n = this.state,
          r = this.rootElRef,
          i = e.options,
          s = e.dateEnv,
          o = t.date,
          a = t.dateProfile;
      var l = t.showDayNumber && function (e, t, n) {
        var r = t.start,
            i = t.end,
            s = Ct(i, -1),
            o = n.getYear(r),
            a = n.getMonth(r),
            l = n.getYear(s),
            c = n.getMonth(s);
        return !(o === l && a === c) && Boolean(e.valueOf() === r.valueOf() || 1 === n.getDay(e) && e.valueOf() < i.valueOf());
      }(o, a.currentRange, s);
      return p(lo, {
        elTag: "td",
        elRef: this.handleRootEl,
        elClasses: ["fc-daygrid-day"].concat(t.extraClassNames || []),
        elAttrs: Object.assign(Object.assign(Object.assign({}, t.extraDataAttrs), t.showDayNumber ? {
          "aria-labelledby": n.dayNumberId
        } : {}), {
          role: "gridcell"
        }),
        defaultGenerator: fl,
        date: o,
        dateProfile: a,
        todayRange: t.todayRange,
        showDayNumber: t.showDayNumber,
        isMonthStart: l,
        extraRenderProps: t.extraRenderProps
      }, function (s, a) {
        return p("div", {
          ref: t.innerElRef,
          className: "fc-daygrid-day-frame fc-scrollgrid-sync-inner",
          style: {
            minHeight: t.minHeight
          }
        }, t.showWeekNumber && p(po, {
          elTag: "a",
          elClasses: ["fc-daygrid-week-number"],
          elAttrs: qi(e, o, "week"),
          date: o,
          defaultFormat: ul
        }), !a.isDisabled && (t.showDayNumber || co(i) || t.forceDayTop) ? p("div", {
          className: "fc-daygrid-day-top"
        }, p(s, {
          elTag: "a",
          elClasses: ["fc-daygrid-day-number", l && "fc-daygrid-month-start"],
          elAttrs: Object.assign(Object.assign({}, qi(e, o)), {
            id: n.dayNumberId
          })
        })) : t.showDayNumber ? p("div", {
          className: "fc-daygrid-day-top",
          style: {
            visibility: "hidden"
          }
        }, p("a", {
          className: "fc-daygrid-day-number"
        }, " ")) : void 0, p("div", {
          className: "fc-daygrid-day-events",
          ref: t.fgContentElRef
        }, t.fgContent, p("div", {
          className: "fc-daygrid-day-bottom",
          style: {
            marginTop: t.moreMarginTop
          }
        }, p(cl, {
          allDayDate: o,
          singlePlacements: t.singlePlacements,
          moreCnt: t.moreCnt,
          alignmentElRef: r,
          alignGridTop: !t.showDayNumber,
          extraDateSpan: t.extraDateSpan,
          dateProfile: t.dateProfile,
          eventSelection: t.eventSelection,
          eventDrag: t.eventDrag,
          eventResize: t.eventResize,
          todayRange: t.todayRange
        }))), p("div", {
          className: "fc-daygrid-day-bg"
        }, t.bgContent));
      });
    };
    return hl;
  }(ls);

  function fl(e) {
    return e.dayNumberText || p(y, null, " ");
  }

  function gl(e) {
    return e.eventRange.instance.instanceId + ":" + e.firstCol;
  }

  function pl(e) {
    return gl(e) + ":" + e.lastCol;
  }

  function ml(e, t, n, r, i, s, o) {
    var a = new yl(function (t) {
      var n = e[t.index].eventRange.instance.instanceId + ":" + t.span.start + ":" + (t.span.end - 1);
      return i[n] || 1;
    });
    a.allowReslicing = !0, a.strictOrder = r, !0 === t || !0 === n ? (a.maxCoord = s, a.hiddenConsumes = !0) : "number" == typeof t ? a.maxStackCnt = t : "number" == typeof n && (a.maxStackCnt = n, a.hiddenConsumes = !0);
    var l = [],
        c = [];
    for (var _t54 = 0; _t54 < e.length; _t54 += 1) {
      var _n61 = e[_t54],
          _r60 = pl(_n61);
      null != i[_r60] ? l.push({
        index: _t54,
        span: {
          start: _n61.firstCol,
          end: _n61.lastCol + 1
        }
      }) : c.push(_n61);
    }
    var d = a.addSegs(l),
        u = a.toRects(),
        _ref7 = function (e, t, n) {
          var r = function (e, t) {
                var n = [];
                for (var _e87 = 0; _e87 < t; _e87 += 1) n.push([]);
                for (var _iterator68 = _createForOfIteratorHelperLoose(e), _step68; !(_step68 = _iterator68()).done;) {
                  var _t55 = _step68.value;
                  for (var _e88 = _t55.span.start; _e88 < _t55.span.end; _e88 += 1) n[_e88].push(_t55);
                }
                return n;
              }(e, n.length),
              i = [],
              s = [],
              o = [];
          for (var _e89 = 0; _e89 < n.length; _e89 += 1) {
            var _a15 = r[_e89],
                _l11 = [],
                _c8 = 0,
                _d8 = 0;
            for (var _iterator69 = _createForOfIteratorHelperLoose(_a15), _step69; !(_step69 = _iterator69()).done;) {
              var _r61 = _step69.value;
              var _i34 = t[_r61.index];
              _l11.push({
                seg: vl(_i34, _e89, _e89 + 1, n),
                isVisible: !0,
                isAbsolute: !1,
                absoluteTop: _r61.levelCoord,
                marginTop: _r61.levelCoord - _c8
              }), _c8 = _r61.levelCoord + _r61.thickness;
            }
            var _u7 = [];
            _c8 = 0, _d8 = 0;
            for (var _iterator70 = _createForOfIteratorHelperLoose(_a15), _step70; !(_step70 = _iterator70()).done;) {
              var _r62 = _step70.value;
              var _i35 = t[_r62.index],
                  _s29 = _r62.span.end - _r62.span.start > 1,
                  _o21 = _r62.span.start === _e89;
              _d8 += _r62.levelCoord - _c8, _c8 = _r62.levelCoord + _r62.thickness, _s29 ? (_d8 += _r62.thickness, _o21 && _u7.push({
                seg: vl(_i35, _r62.span.start, _r62.span.end, n),
                isVisible: !0,
                isAbsolute: !0,
                absoluteTop: _r62.levelCoord,
                marginTop: 0
              })) : _o21 && (_u7.push({
                seg: vl(_i35, _r62.span.start, _r62.span.end, n),
                isVisible: !0,
                isAbsolute: !1,
                absoluteTop: _r62.levelCoord,
                marginTop: _d8
              }), _d8 = 0);
            }
            i.push(_l11), s.push(_u7), o.push(_d8);
          }
          return {
            singleColPlacements: i,
            multiColPlacements: s,
            leftoverMargins: o
          };
        }(u, e, o),
        h = _ref7.singleColPlacements,
        f = _ref7.multiColPlacements,
        g = _ref7.leftoverMargins,
        p = [],
        m = [];
    for (var _i36 = 0, _c9 = c; _i36 < _c9.length; _i36++) {
      var _e90 = _c9[_i36];
      f[_e90.firstCol].push({
        seg: _e90,
        isVisible: !1,
        isAbsolute: !0,
        absoluteTop: 0,
        marginTop: 0
      });
      for (var _t56 = _e90.firstCol; _t56 <= _e90.lastCol; _t56 += 1) h[_t56].push({
        seg: vl(_e90, _t56, _t56 + 1, o),
        isVisible: !1,
        isAbsolute: !1,
        absoluteTop: 0,
        marginTop: 0
      });
    }
    for (var _e91 = 0; _e91 < o.length; _e91 += 1) p.push(0);
    for (var _iterator71 = _createForOfIteratorHelperLoose(d), _step71; !(_step71 = _iterator71()).done;) {
      var _t57 = _step71.value;
      var _n62 = e[_t57.index],
          _r63 = _t57.span;
      f[_r63.start].push({
        seg: vl(_n62, _r63.start, _r63.end, o),
        isVisible: !1,
        isAbsolute: !0,
        absoluteTop: 0,
        marginTop: 0
      });
      for (var _e93 = _r63.start; _e93 < _r63.end; _e93 += 1) p[_e93] += 1, h[_e93].push({
        seg: vl(_n62, _e93, _e93 + 1, o),
        isVisible: !1,
        isAbsolute: !1,
        absoluteTop: 0,
        marginTop: 0
      });
    }
    for (var _e92 = 0; _e92 < o.length; _e92 += 1) m.push(g[_e92]);
    return {
      singleColPlacements: h,
      multiColPlacements: f,
      moreCnts: p,
      moreMarginTops: m
    };
  }

  function vl(e, t, n, r) {
    if (e.firstCol === t && e.lastCol === n - 1) return e;
    var i = e.eventRange,
        s = i.range,
        o = rr(s, {
          start: r[t].date,
          end: wt(r[n - 1].date, 1)
        });
    return Object.assign(Object.assign({}, e), {
      firstCol: t,
      lastCol: n - 1,
      eventRange: {
        def: i.def,
        ui: Object.assign(Object.assign({}, i.ui), {
          durationEditable: !1
        }),
        instance: i.instance,
        range: o
      },
      isStart: e.isStart && o.start.valueOf() === s.start.valueOf(),
      isEnd: e.isEnd && o.end.valueOf() === s.end.valueOf()
    });
  }

  var yl = /*#__PURE__*/function (_cs) {
    function yl() {
      var _this53;
      _this53 = _cs.apply(this, arguments) || this, _this53.hiddenConsumes = !1, _this53.forceHidden = {};
      return _this53;
    }

    _inheritsLoose(yl, _cs);
    var _proto76 = yl.prototype;
    _proto76.addSegs = function addSegs(e) {
      var _this54 = this;
      var t = _cs.prototype.addSegs.call(this, e),
          n = this.entriesByLevel,
          r = function r(e) {
            return !_this54.forceHidden[us(e)];
          };
      for (var _e94 = 0; _e94 < n.length; _e94 += 1) n[_e94] = n[_e94].filter(r);
      return t;
    };
    _proto76.handleInvalidInsertion = function handleInvalidInsertion(e, t, n) {
      var r = this.entriesByLevel,
          i = this.forceHidden,
          s = e.touchingEntry,
          o = e.touchingLevel,
          a = e.touchingLateral;
      if (this.hiddenConsumes && s) {
        var _e95 = us(s);
        if (!i[_e95]) if (this.allowReslicing) {
          var _e96 = Object.assign(Object.assign({}, s), {
            span: fs(s.span, t.span)
          });
          i[us(_e96)] = !0, r[o][a] = _e96, n.push(_e96), this.splitEntry(s, t, n);
        } else i[_e95] = !0, n.push(s);
      }
      _cs.prototype.handleInvalidInsertion.call(this, e, t, n);
    };
    return yl;
  }(cs);
  var bl = /*#__PURE__*/function (_ls4) {
    function bl() {
      var _this55;
      _this55 = _ls4.apply(this, arguments) || this, _this55.cellElRefs = new Ws(), _this55.frameElRefs = new Ws(), _this55.fgElRefs = new Ws(), _this55.segHarnessRefs = new Ws(), _this55.rootElRef = {
        current: null
      }, _this55.state = {
        framePositions: null,
        maxContentHeight: null,
        segHeights: {}
      }, _this55.handleResize = function (e) {
        e && _this55.updateSizing(!0);
      };
      return _this55;
    }

    _inheritsLoose(bl, _ls4);
    var _proto77 = bl.prototype;
    _proto77.render = function render() {
      var _this56 = this;
      var e = this.props,
          t = this.state,
          n = this.context,
          r = n.options,
          i = e.cells.length,
          s = nl(e.businessHourSegs, i),
          o = nl(e.bgEventSegs, i),
          a = nl(this.getHighlightSegs(), i),
          l = nl(this.getMirrorSegs(), i),
          _ml = ml(li(e.fgEventSegs, r.eventOrder), e.dayMaxEvents, e.dayMaxEventRows, r.eventOrderStrict, t.segHeights, t.maxContentHeight, e.cells),
          c = _ml.singleColPlacements,
          d = _ml.multiColPlacements,
          u = _ml.moreCnts,
          h = _ml.moreMarginTops,
          f = e.eventDrag && e.eventDrag.affectedInstances || e.eventResize && e.eventResize.affectedInstances || {};
      return p("tr", {
        ref: this.rootElRef,
        role: "row"
      }, e.renderIntro && e.renderIntro(), e.cells.map(function (t, n) {
        var r = _this56.renderFgSegs(n, e.forPrint ? c[n] : d[n], e.todayRange, f),
            i = _this56.renderFgSegs(n, function (e, t) {
              if (!e.length) return [];
              var n = function (e) {
                var t = {};
                for (var _iterator72 = _createForOfIteratorHelperLoose(e), _step72; !(_step72 = _iterator72()).done;) {
                  var _n63 = _step72.value;
                  for (var _iterator73 = _createForOfIteratorHelperLoose(_n63), _step73; !(_step73 = _iterator73()).done;) {
                    var _e97 = _step73.value;
                    t[_e97.seg.eventRange.instance.instanceId] = _e97.absoluteTop;
                  }
                }
                return t;
              }(t);
              return e.map(function (e) {
                return {
                  seg: e,
                  isVisible: !0,
                  isAbsolute: !0,
                  absoluteTop: n[e.eventRange.instance.instanceId],
                  marginTop: 0
                };
              });
            }(l[n], d), e.todayRange, {}, Boolean(e.eventDrag), Boolean(e.eventResize), !1);
        return p(hl, {
          key: t.key,
          elRef: _this56.cellElRefs.createRef(t.key),
          innerElRef: _this56.frameElRefs.createRef(t.key),
          dateProfile: e.dateProfile,
          date: t.date,
          showDayNumber: e.showDayNumbers,
          showWeekNumber: e.showWeekNumbers && 0 === n,
          forceDayTop: e.showWeekNumbers,
          todayRange: e.todayRange,
          eventSelection: e.eventSelection,
          eventDrag: e.eventDrag,
          eventResize: e.eventResize,
          extraRenderProps: t.extraRenderProps,
          extraDataAttrs: t.extraDataAttrs,
          extraClassNames: t.extraClassNames,
          extraDateSpan: t.extraDateSpan,
          moreCnt: u[n],
          moreMarginTop: h[n],
          singlePlacements: c[n],
          fgContentElRef: _this56.fgElRefs.createRef(t.key),
          fgContent: p(y, null, p(y, null, r), p(y, null, i)),
          bgContent: p(y, null, _this56.renderFillSegs(a[n], "highlight"), _this56.renderFillSegs(s[n], "non-business"), _this56.renderFillSegs(o[n], "bg-event")),
          minHeight: e.cellMinHeight
        });
      }));
    };
    _proto77.componentDidMount = function componentDidMount() {
      this.updateSizing(!0), this.context.addResizeHandler(this.handleResize);
    };
    _proto77.componentDidUpdate = function componentDidUpdate(e, t) {
      var n = this.props;
      this.updateSizing(!Cn(e, n));
    };
    _proto77.componentWillUnmount = function componentWillUnmount() {
      this.context.removeResizeHandler(this.handleResize);
    };
    _proto77.getHighlightSegs = function getHighlightSegs() {
      var e = this.props;
      return e.eventDrag && e.eventDrag.segs.length ? e.eventDrag.segs : e.eventResize && e.eventResize.segs.length ? e.eventResize.segs : e.dateSelectionSegs;
    };
    _proto77.getMirrorSegs = function getMirrorSegs() {
      var e = this.props;
      return e.eventResize && e.eventResize.segs.length ? e.eventResize.segs : [];
    };
    _proto77.renderFgSegs = function renderFgSegs(e, t, n, r, i, s, o) {
      var a = this.context,
          l = this.props.eventSelection,
          c = this.state.framePositions,
          d = 1 === this.props.cells.length,
          u = i || s || o,
          h = [];
      if (c) {
        for (var _iterator74 = _createForOfIteratorHelperLoose(t), _step74; !(_step74 = _iterator74()).done;) {
          var _e98 = _step74.value;
          var _t58 = _e98.seg,
              _f4 = _t58.eventRange.instance.instanceId,
              _g5 = _e98.isVisible && !r[_f4],
              _m2 = _e98.isAbsolute,
              _v2 = "",
              _y2 = "";
          _m2 && (a.isRtl ? (_y2 = 0, _v2 = c.lefts[_t58.lastCol] - c.lefts[_t58.firstCol]) : (_v2 = 0, _y2 = c.rights[_t58.firstCol] - c.rights[_t58.lastCol])), h.push(p("div", {
            className: "fc-daygrid-event-harness" + (_m2 ? " fc-daygrid-event-harness-abs" : ""),
            key: gl(_t58),
            ref: u ? null : this.segHarnessRefs.createRef(pl(_t58)),
            style: {
              visibility: _g5 ? "" : "hidden",
              marginTop: _m2 ? "" : _e98.marginTop,
              top: _m2 ? _e98.absoluteTop : "",
              left: _v2,
              right: _y2
            }
          }, sl(_t58) ? p(al, Object.assign({
            seg: _t58,
            isDragging: i,
            isSelected: _f4 === l,
            defaultDisplayEventEnd: d
          }, gi(_t58, n))) : p(ol, Object.assign({
            seg: _t58,
            isDragging: i,
            isResizing: s,
            isDateSelecting: o,
            isSelected: _f4 === l,
            defaultDisplayEventEnd: d
          }, gi(_t58, n)))));
        }
      }
      return h;
    };
    _proto77.renderFillSegs = function renderFillSegs(e, t) {
      var n = this.context.isRtl,
          r = this.props.todayRange,
          i = this.state.framePositions,
          s = [];
      if (i) {
        for (var _iterator75 = _createForOfIteratorHelperLoose(e), _step75; !(_step75 = _iterator75()).done;) {
          var _o22 = _step75.value;
          var _e99 = n ? {
            right: 0,
            left: i.lefts[_o22.lastCol] - i.lefts[_o22.firstCol]
          } : {
            left: 0,
            right: i.rights[_o22.firstCol] - i.rights[_o22.lastCol]
          };
          s.push(p("div", {
            key: mi(_o22.eventRange),
            className: "fc-daygrid-bg-harness",
            style: _e99
          }, "bg-event" === t ? p(ho, Object.assign({
            seg: _o22
          }, gi(_o22, r))) : go(t)));
        }
      }
      return p.apply(void 0, [y, {}].concat(s));
    };
    _proto77.updateSizing = function updateSizing(e) {
      var t = this.props,
          n = this.state,
          r = this.frameElRefs;
      if (!t.forPrint && null !== t.clientWidth) {
        if (e) {
          var _e100 = t.cells.map(function (e) {
            return r.currentMap[e.key];
          });
          if (_e100.length) {
            var _t59 = this.rootElRef.current,
                _r64 = new rs(_t59, _e100, !0, !1);
            n.framePositions && n.framePositions.similarTo(_r64) || this.setState({
              framePositions: new rs(_t59, _e100, !0, !1)
            });
          }
        }
        var _i37 = this.state.segHeights,
            _s30 = this.querySegHeights(),
            _o23 = !0 === t.dayMaxEvents || !0 === t.dayMaxEventRows;
        this.safeSetState({
          segHeights: Object.assign(Object.assign({}, _i37), _s30),
          maxContentHeight: _o23 ? this.computeMaxContentHeight() : null
        });
      }
    };
    _proto77.querySegHeights = function querySegHeights() {
      var e = this.segHarnessRefs.currentMap,
          t = {};
      for (var _n64 in e) {
        var _r65 = Math.round(e[_n64].getBoundingClientRect().height);
        t[_n64] = Math.max(t[_n64] || 0, _r65);
      }
      return t;
    };
    _proto77.computeMaxContentHeight = function computeMaxContentHeight() {
      var e = this.props.cells[0].key,
          t = this.cellElRefs.currentMap[e],
          n = this.fgElRefs.currentMap[e];
      return t.getBoundingClientRect().bottom - n.getBoundingClientRect().top;
    };
    _proto77.getCellEls = function getCellEls() {
      var e = this.cellElRefs.currentMap;
      return this.props.cells.map(function (t) {
        return e[t.key];
      });
    };
    return bl;
  }(ls);
  bl.addStateEquality({
    segHeights: Cn
  });
  var El = /*#__PURE__*/function (_ls5) {
    function El() {
      var _this57;
      _this57 = _ls5.apply(this, arguments) || this, _this57.splitBusinessHourSegs = Gt(tl), _this57.splitBgEventSegs = Gt(Sl), _this57.splitFgEventSegs = Gt(tl), _this57.splitDateSelectionSegs = Gt(tl), _this57.splitEventDrag = Gt(rl), _this57.splitEventResize = Gt(rl), _this57.rowRefs = new Ws();
      return _this57;
    }

    _inheritsLoose(El, _ls5);
    var _proto78 = El.prototype;
    _proto78.render = function render() {
      var _this58 = this;
      var e = this.props,
          t = this.context,
          n = e.cells.length,
          r = this.splitBusinessHourSegs(e.businessHourSegs, n),
          i = this.splitBgEventSegs(e.bgEventSegs, n),
          s = this.splitFgEventSegs(e.fgEventSegs, n),
          o = this.splitDateSelectionSegs(e.dateSelectionSegs, n),
          a = this.splitEventDrag(e.eventDrag, n),
          l = this.splitEventResize(e.eventResize, n),
          c = n >= 7 && e.clientWidth ? e.clientWidth / t.options.aspectRatio / 6 : null;
      return p(Ii, {
        unit: "day"
      }, function (t, d) {
        return p(y, null, e.cells.map(function (t, u) {
          return p(bl, {
            ref: _this58.rowRefs.createRef(u),
            key: t.length ? t[0].date.toISOString() : u,
            showDayNumbers: n > 1,
            showWeekNumbers: e.showWeekNumbers,
            todayRange: d,
            dateProfile: e.dateProfile,
            cells: t,
            renderIntro: e.renderRowIntro,
            businessHourSegs: r[u],
            eventSelection: e.eventSelection,
            bgEventSegs: i[u],
            fgEventSegs: s[u],
            dateSelectionSegs: o[u],
            eventDrag: a[u],
            eventResize: l[u],
            dayMaxEvents: e.dayMaxEvents,
            dayMaxEventRows: e.dayMaxEventRows,
            clientWidth: e.clientWidth,
            clientHeight: e.clientHeight,
            cellMinHeight: c,
            forPrint: e.forPrint
          });
        }));
      });
    };
    _proto78.componentDidMount = function componentDidMount() {
      this.registerInteractiveComponent();
    };
    _proto78.componentDidUpdate = function componentDidUpdate() {
      this.registerInteractiveComponent();
    };
    _proto78.registerInteractiveComponent = function registerInteractiveComponent() {
      if (!this.rootEl) {
        var _e101 = this.rowRefs.currentMap[0].getCellEls()[0],
            _t60 = _e101 ? _e101.closest(".fc-daygrid-body") : null;
        _t60 && (this.rootEl = _t60, this.context.registerInteractiveComponent(this, {
          el: _t60,
          isHitComboAllowed: this.props.isHitComboAllowed
        }));
      }
    };
    _proto78.componentWillUnmount = function componentWillUnmount() {
      this.rootEl && (this.context.unregisterInteractiveComponent(this), this.rootEl = null);
    };
    _proto78.prepareHits = function prepareHits() {
      this.rowPositions = new rs(this.rootEl, this.rowRefs.collect().map(function (e) {
        return e.getCellEls()[0];
      }), !1, !0), this.colPositions = new rs(this.rootEl, this.rowRefs.currentMap[0].getCellEls(), !0, !1);
    };
    _proto78.queryHit = function queryHit(e, t) {
      var n = this.colPositions,
          r = this.rowPositions,
          i = n.leftToIndex(e),
          s = r.topToIndex(t);
      if (null != s && null != i) {
        var _e102 = this.props.cells[s][i];
        return {
          dateProfile: this.props.dateProfile,
          dateSpan: Object.assign({
            range: this.getCellRange(s, i),
            allDay: !0
          }, _e102.extraDateSpan),
          dayEl: this.getCellEl(s, i),
          rect: {
            left: n.lefts[i],
            right: n.rights[i],
            top: r.tops[s],
            bottom: r.bottoms[s]
          },
          layer: 0
        };
      }
      return null;
    };
    _proto78.getCellEl = function getCellEl(e, t) {
      return this.rowRefs.currentMap[e].getCellEls()[t];
    };
    _proto78.getCellRange = function getCellRange(e, t) {
      var n = this.props.cells[e][t].date;
      return {
        start: n,
        end: wt(n, 1)
      };
    };
    return El;
  }(ls);

  function Sl(e, t) {
    return tl(e.filter(Al), t);
  }

  function Al(e) {
    return e.eventRange.def.allDay;
  }

  var Dl = /*#__PURE__*/function (_ls6) {
    function Dl() {
      var _this59;
      _this59 = _ls6.apply(this, arguments) || this, _this59.elRef = {
        current: null
      }, _this59.needsScrollReset = !1;
      return _this59;
    }

    _inheritsLoose(Dl, _ls6);
    var _proto79 = Dl.prototype;
    _proto79.render = function render() {
      var e = this.props,
          t = e.dayMaxEventRows,
          n = e.dayMaxEvents,
          r = e.expandRows,
          i = !0 === n || !0 === t;
      i && !r && (i = !1, t = null, n = null);
      var s = ["fc-daygrid-body", i ? "fc-daygrid-body-balanced" : "fc-daygrid-body-unbalanced", r ? "" : "fc-daygrid-body-natural"];
      return p("div", {
        ref: this.elRef,
        className: s.join(" "),
        style: {
          width: e.clientWidth,
          minWidth: e.tableMinWidth
        }
      }, p("table", {
        role: "presentation",
        className: "fc-scrollgrid-sync-table",
        style: {
          width: e.clientWidth,
          minWidth: e.tableMinWidth,
          height: r ? e.clientHeight : ""
        }
      }, e.colGroupNode, p("tbody", {
        role: "presentation"
      }, p(El, {
        dateProfile: e.dateProfile,
        cells: e.cells,
        renderRowIntro: e.renderRowIntro,
        showWeekNumbers: e.showWeekNumbers,
        clientWidth: e.clientWidth,
        clientHeight: e.clientHeight,
        businessHourSegs: e.businessHourSegs,
        bgEventSegs: e.bgEventSegs,
        fgEventSegs: e.fgEventSegs,
        dateSelectionSegs: e.dateSelectionSegs,
        eventSelection: e.eventSelection,
        eventDrag: e.eventDrag,
        eventResize: e.eventResize,
        dayMaxEvents: n,
        dayMaxEventRows: t,
        forPrint: e.forPrint,
        isHitComboAllowed: e.isHitComboAllowed
      }))));
    };
    _proto79.componentDidMount = function componentDidMount() {
      this.requestScrollReset();
    };
    _proto79.componentDidUpdate = function componentDidUpdate(e) {
      e.dateProfile !== this.props.dateProfile ? this.requestScrollReset() : this.flushScrollReset();
    };
    _proto79.requestScrollReset = function requestScrollReset() {
      this.needsScrollReset = !0, this.flushScrollReset();
    };
    _proto79.flushScrollReset = function flushScrollReset() {
      if (this.needsScrollReset && this.props.clientWidth) {
        var _e103 = function (e, t) {
          var n;
          t.currentRangeUnit.match(/year|month/) && (n = e.querySelector("[data-date=\"" + Wt(t.currentDate) + "-01\"]"));
          n || (n = e.querySelector("[data-date=\"" + Lt(t.currentDate) + "\"]"));
          return n;
        }(this.elRef.current, this.props.dateProfile);
        if (_e103) {
          var _t61 = _e103.closest(".fc-daygrid-body"),
              _n65 = _t61.closest(".fc-scroller"),
              _r66 = _e103.getBoundingClientRect().top - _t61.getBoundingClientRect().top;
          _n65.scrollTop = _r66 ? _r66 + 1 : 0;
        }
        this.needsScrollReset = !1;
      }
    };
    return Dl;
  }(ls);
  var wl = /*#__PURE__*/function (_ks) {
    function wl() {
      var _this60;
      _this60 = _ks.apply(this, arguments) || this, _this60.forceDayIfListItem = !0;
      return _this60;
    }

    _inheritsLoose(wl, _ks);
    var _proto80 = wl.prototype;
    _proto80.sliceRange = function sliceRange(e, t) {
      return t.sliceRange(e);
    };
    return wl;
  }(ks);
  var Cl = /*#__PURE__*/function (_ls7) {
    function Cl() {
      var _this61;
      _this61 = _ls7.apply(this, arguments) || this, _this61.slicer = new wl(), _this61.tableRef = {
        current: null
      };
      return _this61;
    }

    _inheritsLoose(Cl, _ls7);
    var _proto81 = Cl.prototype;
    _proto81.render = function render() {
      var e = this.props,
          t = this.context;
      return p(Dl, Object.assign({
        ref: this.tableRef
      }, this.slicer.sliceProps(e, e.dateProfile, e.nextDayThreshold, t, e.dayTableModel), {
        dateProfile: e.dateProfile,
        cells: e.dayTableModel.cells,
        colGroupNode: e.colGroupNode,
        tableMinWidth: e.tableMinWidth,
        renderRowIntro: e.renderRowIntro,
        dayMaxEvents: e.dayMaxEvents,
        dayMaxEventRows: e.dayMaxEventRows,
        showWeekNumbers: e.showWeekNumbers,
        expandRows: e.expandRows,
        headerAlignElRef: e.headerAlignElRef,
        clientWidth: e.clientWidth,
        clientHeight: e.clientHeight,
        forPrint: e.forPrint
      }));
    };
    return Cl;
  }(ls);

  function Rl(e, t) {
    var n = new _s(e.renderRange, t);
    return new Ts(n, /year|month|week/.test(e.currentRangeUnit));
  }

  var xl = /*#__PURE__*/function (_hr) {
    function xl() {
      return _hr.apply(this, arguments) || this;
    }

    _inheritsLoose(xl, _hr);
    var _proto82 = xl.prototype;
    _proto82.buildRenderRange = function buildRenderRange(e, t, n) {
      var r = _hr.prototype.buildRenderRange.call(this, e, t, n),
          i = this.props;
      return _l({
        currentRange: r,
        snapToWeek: /^(year|month)$/.test(t),
        fixedWeekCount: i.fixedWeekCount,
        dateEnv: i.dateEnv
      });
    };
    return xl;
  }(hr);

  function _l(e) {
    var t,
        n = e.dateEnv,
        r = e.currentRange,
        i = r.start,
        s = r.end;
    if (e.snapToWeek && (i = n.startOfWeek(i), t = n.startOfWeek(s), t.valueOf() !== s.valueOf() && (s = Dt(t, 1))), e.fixedWeekCount) {
      var _e104 = n.startOfWeek(n.startOfMonth(wt(r.end, -1)));
      s = Dt(s, 6 - Math.ceil(Rt(_e104, s)));
    }
    return {
      start: i,
      end: s
    };
  }

  xe(':root{--fc-daygrid-event-dot-width:8px}.fc-daygrid-day-events:after,.fc-daygrid-day-events:before,.fc-daygrid-day-frame:after,.fc-daygrid-day-frame:before,.fc-daygrid-event-harness:after,.fc-daygrid-event-harness:before{clear:both;content:"";display:table}.fc .fc-daygrid-body{position:relative;z-index:1}.fc .fc-daygrid-day.fc-day-today{background-color:var(--fc-today-bg-color)}.fc .fc-daygrid-day-frame{min-height:100%;position:relative}.fc .fc-daygrid-day-top{display:flex;flex-direction:row-reverse}.fc .fc-day-other .fc-daygrid-day-top{opacity:.3}.fc .fc-daygrid-day-number{padding:4px;position:relative;z-index:4}.fc .fc-daygrid-month-start{font-size:1.1em;font-weight:700}.fc .fc-daygrid-day-events{margin-top:1px}.fc .fc-daygrid-body-balanced .fc-daygrid-day-events{left:0;position:absolute;right:0}.fc .fc-daygrid-body-unbalanced .fc-daygrid-day-events{min-height:2em;position:relative}.fc .fc-daygrid-body-natural .fc-daygrid-day-events{margin-bottom:1em}.fc .fc-daygrid-event-harness{position:relative}.fc .fc-daygrid-event-harness-abs{left:0;position:absolute;right:0;top:0}.fc .fc-daygrid-bg-harness{bottom:0;position:absolute;top:0}.fc .fc-daygrid-day-bg .fc-non-business{z-index:1}.fc .fc-daygrid-day-bg .fc-bg-event{z-index:2}.fc .fc-daygrid-day-bg .fc-highlight{z-index:3}.fc .fc-daygrid-event{margin-top:1px;z-index:6}.fc .fc-daygrid-event.fc-event-mirror{z-index:7}.fc .fc-daygrid-day-bottom{font-size:.85em;margin:0 2px}.fc .fc-daygrid-day-bottom:after,.fc .fc-daygrid-day-bottom:before{clear:both;content:"";display:table}.fc .fc-daygrid-more-link{border-radius:3px;cursor:pointer;line-height:1;margin-top:1px;max-width:100%;overflow:hidden;padding:2px;position:relative;white-space:nowrap;z-index:4}.fc .fc-daygrid-more-link:hover{background-color:rgba(0,0,0,.1)}.fc .fc-daygrid-week-number{background-color:var(--fc-neutral-bg-color);color:var(--fc-neutral-text-color);min-width:1.5em;padding:2px;position:absolute;text-align:center;top:0;z-index:5}.fc .fc-more-popover .fc-popover-body{min-width:220px;padding:10px}.fc-direction-ltr .fc-daygrid-event.fc-event-start,.fc-direction-rtl .fc-daygrid-event.fc-event-end{margin-left:2px}.fc-direction-ltr .fc-daygrid-event.fc-event-end,.fc-direction-rtl .fc-daygrid-event.fc-event-start{margin-right:2px}.fc-direction-ltr .fc-daygrid-more-link{float:left}.fc-direction-ltr .fc-daygrid-week-number{border-radius:0 0 3px 0;left:0}.fc-direction-rtl .fc-daygrid-more-link{float:right}.fc-direction-rtl .fc-daygrid-week-number{border-radius:0 0 0 3px;right:0}.fc-liquid-hack .fc-daygrid-day-frame{position:static}.fc-daygrid-event{border-radius:3px;font-size:var(--fc-small-font-size);position:relative;white-space:nowrap}.fc-daygrid-block-event .fc-event-time{font-weight:700}.fc-daygrid-block-event .fc-event-time,.fc-daygrid-block-event .fc-event-title{padding:1px}.fc-daygrid-dot-event{align-items:center;display:flex;padding:2px 0}.fc-daygrid-dot-event .fc-event-title{flex-grow:1;flex-shrink:1;font-weight:700;min-width:0;overflow:hidden}.fc-daygrid-dot-event.fc-event-mirror,.fc-daygrid-dot-event:hover{background:rgba(0,0,0,.1)}.fc-daygrid-dot-event.fc-event-selected:before{bottom:-10px;top:-10px}.fc-daygrid-event-dot{border:calc(var(--fc-daygrid-event-dot-width)/2) solid var(--fc-event-border-color);border-radius:calc(var(--fc-daygrid-event-dot-width)/2);box-sizing:content-box;height:0;margin:0 4px;width:0}.fc-direction-ltr .fc-daygrid-event .fc-event-time{margin-right:3px}.fc-direction-rtl .fc-daygrid-event .fc-event-time{margin-left:3px}');
  var Tl = Oo({
    name: "@fullcalendar/daygrid",
    initialView: "dayGridMonth",
    views: {
      dayGrid: {
        component: /*#__PURE__*/function (_el) {
          function component() {
            var _this62;
            _this62 = _el.apply(this, arguments) || this, _this62.buildDayTableModel = Gt(Rl), _this62.headerRef = {
              current: null
            }, _this62.tableRef = {
              current: null
            };
            return _this62;
          }

          _inheritsLoose(component, _el);
          var _proto83 = component.prototype;
          _proto83.render = function render() {
            var _this63 = this;
            var _this$context5 = this.context,
                e = _this$context5.options,
                t = _this$context5.dateProfileGenerator,
                n = this.props,
                r = this.buildDayTableModel(n.dateProfile, t),
                i = e.dayHeaders && p(Rs, {
                  ref: this.headerRef,
                  dateProfile: n.dateProfile,
                  dates: r.headerDates,
                  datesRepDistinctDays: 1 === r.rowCnt
                }),
                s = function s(t) {
                  return p(Cl, {
                    ref: _this63.tableRef,
                    dateProfile: n.dateProfile,
                    dayTableModel: r,
                    businessHours: n.businessHours,
                    dateSelection: n.dateSelection,
                    eventStore: n.eventStore,
                    eventUiBases: n.eventUiBases,
                    eventSelection: n.eventSelection,
                    eventDrag: n.eventDrag,
                    eventResize: n.eventResize,
                    nextDayThreshold: e.nextDayThreshold,
                    colGroupNode: t.tableColGroupNode,
                    tableMinWidth: t.tableMinWidth,
                    dayMaxEvents: e.dayMaxEvents,
                    dayMaxEventRows: e.dayMaxEventRows,
                    showWeekNumbers: e.weekNumbers,
                    expandRows: !n.isHeightAuto,
                    headerAlignElRef: _this63.headerElRef,
                    clientWidth: t.clientWidth,
                    clientHeight: t.clientHeight,
                    forPrint: n.forPrint
                  });
                };
            return e.dayMinWidth ? this.renderHScrollLayout(i, s, r.colCnt, e.dayMinWidth) : this.renderSimpleLayout(i, s);
          };
          return component;
        }(el),
        dateProfileGeneratorClass: xl
      },
      dayGridDay: {
        type: "dayGrid",
        duration: {
          days: 1
        }
      },
      dayGridWeek: {
        type: "dayGrid",
        duration: {
          weeks: 1
        }
      },
      dayGridMonth: {
        type: "dayGrid",
        duration: {
          months: 1
        },
        fixedWeekCount: !0
      },
      dayGridYear: {
        type: "dayGrid",
        duration: {
          years: 1
        }
      }
    }
  });
  var kl = /*#__PURE__*/function (_Li) {
    function kl() {
      return _Li.apply(this, arguments) || this;
    }

    _inheritsLoose(kl, _Li);
    var _proto84 = kl.prototype;
    _proto84.getKeyInfo = function getKeyInfo() {
      return {
        allDay: {},
        timed: {}
      };
    };
    _proto84.getKeysForDateSpan = function getKeysForDateSpan(e) {
      return e.allDay ? ["allDay"] : ["timed"];
    };
    _proto84.getKeysForEventDef = function getKeysForEventDef(e) {
      return e.allDay ? ri(e) ? ["timed", "allDay"] : ["allDay"] : ["timed"];
    };
    return kl;
  }(Li);
  var Ml = an({
    hour: "numeric",
    minute: "2-digit",
    omitZeroMinute: !0,
    meridiem: "short"
  });

  function Il(e) {
    var t = ["fc-timegrid-slot", "fc-timegrid-slot-label", e.isLabeled ? "fc-scrollgrid-shrink" : "fc-timegrid-slot-minor"];
    return p(Ln.Consumer, null, function (n) {
      if (!e.isLabeled) return p("td", {
        className: t.join(" "),
        "data-time": e.isoTimeStr
      });
      var r = n.dateEnv,
          i = n.options,
          s = n.viewApi,
          o = null == i.slotLabelFormat ? Ml : Array.isArray(i.slotLabelFormat) ? an(i.slotLabelFormat[0]) : an(i.slotLabelFormat),
          a = {
            level: 0,
            time: e.time,
            date: r.toDate(e.date),
            view: s,
            text: r.format(e.date, o)
          };
      return p($n, {
        elTag: "td",
        elClasses: t,
        elAttrs: {
          "data-time": e.isoTimeStr
        },
        renderProps: a,
        generatorName: "slotLabelContent",
        customGenerator: i.slotLabelContent,
        defaultGenerator: Ol,
        classNameGenerator: i.slotLabelClassNames,
        didMount: i.slotLabelDidMount,
        willUnmount: i.slotLabelWillUnmount
      }, function (e) {
        return p("div", {
          className: "fc-timegrid-slot-label-frame fc-scrollgrid-shrink-frame"
        }, p(e, {
          elTag: "div",
          elClasses: ["fc-timegrid-slot-label-cushion", "fc-scrollgrid-shrink-cushion"]
        }));
      });
    });
  }

  function Ol(e) {
    return e.text;
  }

  var Nl = /*#__PURE__*/function (_Vn20) {
    function Nl() {
      return _Vn20.apply(this, arguments) || this;
    }

    _inheritsLoose(Nl, _Vn20);
    var _proto85 = Nl.prototype;
    _proto85.render = function render() {
      return this.props.slatMetas.map(function (e) {
        return p("tr", {
          key: e.key
        }, p(Il, Object.assign({}, e)));
      });
    };
    return Nl;
  }(Vn);
  var Pl = an({
    week: "short"
  });
  var Hl = /*#__PURE__*/function (_ls8) {
    function Hl() {
      var _this64;
      _this64 = _ls8.apply(this, arguments) || this, _this64.allDaySplitter = new kl(), _this64.headerElRef = {
        current: null
      }, _this64.rootElRef = {
        current: null
      }, _this64.scrollerElRef = {
        current: null
      }, _this64.state = {
        slatCoords: null
      }, _this64.handleScrollTopRequest = function (e) {
        var t = _this64.scrollerElRef.current;
        t && (t.scrollTop = e);
      }, _this64.renderHeadAxis = function (e, t) {
        if (t === void 0) {
          t = "";
        }
        var n = _this64.context.options,
            r = _this64.props.dateProfile,
            i = r.renderRange,
            s = 1 === xt(i.start, i.end) ? qi(_this64.context, i.start, "week") : {};
        return n.weekNumbers && "day" === e ? p(po, {
          elTag: "th",
          elClasses: ["fc-timegrid-axis", "fc-scrollgrid-shrink"],
          elAttrs: {
            "aria-hidden": !0
          },
          date: i.start,
          defaultFormat: Pl
        }, function (e) {
          return p("div", {
            className: ["fc-timegrid-axis-frame", "fc-scrollgrid-shrink-frame", "fc-timegrid-axis-frame-liquid"].join(" "),
            style: {
              height: t
            }
          }, p(e, {
            elTag: "a",
            elClasses: ["fc-timegrid-axis-cushion", "fc-scrollgrid-shrink-cushion", "fc-scrollgrid-sync-inner"],
            elAttrs: s
          }));
        }) : p("th", {
          "aria-hidden": !0,
          className: "fc-timegrid-axis"
        }, p("div", {
          className: "fc-timegrid-axis-frame",
          style: {
            height: t
          }
        }));
      }, _this64.renderTableRowAxis = function (e) {
        var _this64$context = _this64.context,
            t = _this64$context.options,
            n = _this64$context.viewApi,
            r = {
              text: t.allDayText,
              view: n
            };
        return p($n, {
          elTag: "td",
          elClasses: ["fc-timegrid-axis", "fc-scrollgrid-shrink"],
          elAttrs: {
            "aria-hidden": !0
          },
          renderProps: r,
          generatorName: "allDayContent",
          customGenerator: t.allDayContent,
          defaultGenerator: Bl,
          classNameGenerator: t.allDayClassNames,
          didMount: t.allDayDidMount,
          willUnmount: t.allDayWillUnmount
        }, function (t) {
          return p("div", {
            className: ["fc-timegrid-axis-frame", "fc-scrollgrid-shrink-frame", null == e ? " fc-timegrid-axis-frame-liquid" : ""].join(" "),
            style: {
              height: e
            }
          }, p(t, {
            elTag: "span",
            elClasses: ["fc-timegrid-axis-cushion", "fc-scrollgrid-shrink-cushion", "fc-scrollgrid-sync-inner"]
          }));
        });
      }, _this64.handleSlatCoords = function (e) {
        _this64.setState({
          slatCoords: e
        });
      };
      return _this64;
    }

    _inheritsLoose(Hl, _ls8);
    var _proto86 = Hl.prototype;
    _proto86.renderSimpleLayout = function renderSimpleLayout(e, t, n) {
      var r = this.context,
          i = this.props,
          s = [],
          o = eo(r.options);
      return e && s.push({
        type: "header",
        key: "header",
        isSticky: o,
        chunk: {
          elRef: this.headerElRef,
          tableClassName: "fc-col-header",
          rowContent: e
        }
      }), t && (s.push({
        type: "body",
        key: "all-day",
        chunk: {
          content: t
        }
      }), s.push({
        type: "body",
        key: "all-day-divider",
        outerContent: p("tr", {
          role: "presentation",
          className: "fc-scrollgrid-section"
        }, p("td", {
          className: "fc-timegrid-divider " + r.theme.getClass("tableCellShaded")
        }))
      })), s.push({
        type: "body",
        key: "body",
        liquid: !0,
        expandRows: Boolean(r.options.expandRows),
        chunk: {
          scrollerElRef: this.scrollerElRef,
          content: n
        }
      }), p(Kn, {
        elRef: this.rootElRef,
        elClasses: ["fc-timegrid"],
        viewSpec: r.viewSpec
      }, p(no, {
        liquid: !i.isHeightAuto && !i.forPrint,
        collapsibleWidth: i.forPrint,
        cols: [{
          width: "shrink"
        }],
        sections: s
      }));
    };
    _proto86.renderHScrollLayout = function renderHScrollLayout(e, t, n, r, i, s, o) {
      var _this65 = this;
      var a = this.context.pluginHooks.scrollGridImpl;
      if (!a) throw new Error("No ScrollGrid implementation");
      var l = this.context,
          c = this.props,
          d = !c.forPrint && eo(l.options),
          u = !c.forPrint && to(l.options),
          h = [];
      e && h.push({
        type: "header",
        key: "header",
        isSticky: d,
        syncRowHeights: !0,
        chunks: [{
          key: "axis",
          rowContent: function rowContent(e) {
            return p("tr", {
              role: "presentation"
            }, _this65.renderHeadAxis("day", e.rowSyncHeights[0]));
          }
        }, {
          key: "cols",
          elRef: this.headerElRef,
          tableClassName: "fc-col-header",
          rowContent: e
        }]
      }), t && (h.push({
        type: "body",
        key: "all-day",
        syncRowHeights: !0,
        chunks: [{
          key: "axis",
          rowContent: function rowContent(e) {
            return p("tr", {
              role: "presentation"
            }, _this65.renderTableRowAxis(e.rowSyncHeights[0]));
          }
        }, {
          key: "cols",
          content: t
        }]
      }), h.push({
        key: "all-day-divider",
        type: "body",
        outerContent: p("tr", {
          role: "presentation",
          className: "fc-scrollgrid-section"
        }, p("td", {
          colSpan: 2,
          className: "fc-timegrid-divider " + l.theme.getClass("tableCellShaded")
        }))
      }));
      var f = l.options.nowIndicator;
      return h.push({
        type: "body",
        key: "body",
        liquid: !0,
        expandRows: Boolean(l.options.expandRows),
        chunks: [{
          key: "axis",
          content: function content(e) {
            return p("div", {
              className: "fc-timegrid-axis-chunk"
            }, p("table", {
              "aria-hidden": !0,
              style: {
                height: e.expandRows ? e.clientHeight : ""
              }
            }, e.tableColGroupNode, p("tbody", null, p(Nl, {
              slatMetas: s
            }))), p("div", {
              className: "fc-timegrid-now-indicator-container"
            }, p(Ii, {
              unit: f ? "minute" : "day"
            }, function (e) {
              var t = f && o && o.safeComputeTop(e);
              return "number" == typeof t ? p(oo, {
                elClasses: ["fc-timegrid-now-indicator-arrow"],
                elStyle: {
                  top: t
                },
                isAxis: !0,
                date: e
              }) : null;
            })));
          }
        }, {
          key: "cols",
          scrollerElRef: this.scrollerElRef,
          content: n
        }]
      }), u && h.push({
        key: "footer",
        type: "footer",
        isSticky: !0,
        chunks: [{
          key: "axis",
          content: Ks
        }, {
          key: "cols",
          content: Ks
        }]
      }), p(Kn, {
        elRef: this.rootElRef,
        elClasses: ["fc-timegrid"],
        viewSpec: l.viewSpec
      }, p(a, {
        liquid: !c.isHeightAuto && !c.forPrint,
        forPrint: c.forPrint,
        collapsibleWidth: !1,
        colGroups: [{
          width: "shrink",
          cols: [{
            width: "shrink"
          }]
        }, {
          cols: [{
            span: r,
            minWidth: i
          }]
        }],
        sections: h
      }));
    };
    _proto86.getAllDayMaxEventProps = function getAllDayMaxEventProps() {
      var _this$context$options = this.context.options,
          e = _this$context$options.dayMaxEvents,
          t = _this$context$options.dayMaxEventRows;
      return !0 !== e && !0 !== t || (e = void 0, t = 5), {
        dayMaxEvents: e,
        dayMaxEventRows: t
      };
    };
    return Hl;
  }(ls);

  function Bl(e) {
    return e.text;
  }

  var jl = /*#__PURE__*/function () {
    function jl(e, t, n) {
      this.positions = e, this.dateProfile = t, this.slotDuration = n;
    }

    var _proto87 = jl.prototype;
    _proto87.safeComputeTop = function safeComputeTop(e) {
      var t = this.dateProfile;
      if (ar(t.currentRange, e)) {
        var _n66 = Mt(e),
            _r67 = e.valueOf() - _n66.valueOf();
        if (_r67 >= yt(t.slotMinTime) && _r67 < yt(t.slotMaxTime)) return this.computeTimeTop(ft(_r67));
      }
      return null;
    };
    _proto87.computeDateTop = function computeDateTop(e, t) {
      return t || (t = Mt(e)), this.computeTimeTop(ft(e.valueOf() - t.valueOf()));
    };
    _proto87.computeTimeTop = function computeTimeTop(e) {
      var t,
          n,
          r = this.positions,
          i = this.dateProfile,
          s = r.els.length,
          o = (e.milliseconds - yt(i.slotMinTime)) / yt(this.slotDuration);
      return o = Math.max(0, o), o = Math.min(s, o), t = Math.floor(o), t = Math.min(t, s - 1), n = o - t, r.tops[t] + r.getHeight(t) * n;
    };
    return jl;
  }();
  var zl = /*#__PURE__*/function (_Vn21) {
    function zl() {
      return _Vn21.apply(this, arguments) || this;
    }

    _inheritsLoose(zl, _Vn21);
    var _proto88 = zl.prototype;
    _proto88.render = function render() {
      var e = this.props,
          t = this.context,
          n = t.options,
          r = e.slatElRefs;
      return p("tbody", null, e.slatMetas.map(function (i, s) {
        var o = {
          time: i.time,
          date: t.dateEnv.toDate(i.date),
          view: t.viewApi
        };
        return p("tr", {
          key: i.key,
          ref: r.createRef(i.key)
        }, e.axis && p(Il, Object.assign({}, i)), p($n, {
          elTag: "td",
          elClasses: ["fc-timegrid-slot", "fc-timegrid-slot-lane", !i.isLabeled && "fc-timegrid-slot-minor"],
          elAttrs: {
            "data-time": i.isoTimeStr
          },
          renderProps: o,
          generatorName: "slotLaneContent",
          customGenerator: n.slotLaneContent,
          classNameGenerator: n.slotLaneClassNames,
          didMount: n.slotLaneDidMount,
          willUnmount: n.slotLaneWillUnmount
        }));
      }));
    };
    return zl;
  }(Vn);
  var Ul = /*#__PURE__*/function (_Vn22) {
    function Ul() {
      var _this66;
      _this66 = _Vn22.apply(this, arguments) || this, _this66.rootElRef = {
        current: null
      }, _this66.slatElRefs = new Ws();
      return _this66;
    }

    _inheritsLoose(Ul, _Vn22);
    var _proto89 = Ul.prototype;
    _proto89.render = function render() {
      var e = this.props,
          t = this.context;
      return p("div", {
        ref: this.rootElRef,
        className: "fc-timegrid-slots"
      }, p("table", {
        "aria-hidden": !0,
        className: t.theme.getClass("table"),
        style: {
          minWidth: e.tableMinWidth,
          width: e.clientWidth,
          height: e.minHeight
        }
      }, e.tableColGroupNode, p(zl, {
        slatElRefs: this.slatElRefs,
        axis: e.axis,
        slatMetas: e.slatMetas
      })));
    };
    _proto89.componentDidMount = function componentDidMount() {
      this.updateSizing();
    };
    _proto89.componentDidUpdate = function componentDidUpdate() {
      this.updateSizing();
    };
    _proto89.componentWillUnmount = function componentWillUnmount() {
      this.props.onCoords && this.props.onCoords(null);
    };
    _proto89.updateSizing = function updateSizing() {
      var e = this.context,
          t = this.props;
      if (t.onCoords && null !== t.clientWidth) {
        this.rootElRef.current.offsetHeight && t.onCoords(new jl(new rs(this.rootElRef.current, (n = this.slatElRefs.currentMap, t.slatMetas.map(function (e) {
          return n[e.key];
        })), !1, !0), this.props.dateProfile, e.options.slotDuration));
      }
      var n;
    };
    return Ul;
  }(Vn);

  function Ll(e, t) {
    var n,
        r = [];
    for (n = 0; n < t; n += 1) r.push([]);
    if (e) for (n = 0; n < e.length; n += 1) r[e[n].col].push(e[n]);
    return r;
  }

  function Wl(e, t) {
    var n = [];
    if (e) {
      for (var _r68 = 0; _r68 < t; _r68 += 1) n[_r68] = {
        affectedInstances: e.affectedInstances,
        isEvent: e.isEvent,
        segs: []
      };
      for (var _iterator76 = _createForOfIteratorHelperLoose(e.segs), _step76; !(_step76 = _iterator76()).done;) {
        var _t62 = _step76.value;
        n[_t62.col].segs.push(_t62);
      }
    } else for (var _e105 = 0; _e105 < t; _e105 += 1) n[_e105] = null;
    return n;
  }

  var Fl = /*#__PURE__*/function (_Vn23) {
    function Fl() {
      return _Vn23.apply(this, arguments) || this;
    }

    _inheritsLoose(Fl, _Vn23);
    var _proto90 = Fl.prototype;
    _proto90.render = function render() {
      var e = this.props;
      return p(bo, {
        elClasses: ["fc-timegrid-more-link"],
        elStyle: {
          top: e.top,
          bottom: e.bottom
        },
        allDayDate: null,
        moreCnt: e.hiddenSegs.length,
        allSegs: e.hiddenSegs,
        hiddenSegs: e.hiddenSegs,
        extraDateSpan: e.extraDateSpan,
        dateProfile: e.dateProfile,
        todayRange: e.todayRange,
        popoverContent: function popoverContent() {
          return ec(e.hiddenSegs, e);
        },
        defaultGenerator: Vl,
        forceTimed: !0
      }, function (e) {
        return p(e, {
          elTag: "div",
          elClasses: ["fc-timegrid-more-link-inner", "fc-sticky"]
        });
      });
    };
    return Fl;
  }(Vn);

  function Vl(e) {
    return e.shortText;
  }

  function Gl(e, t, n) {
    var r = new cs();
    null != t && (r.strictOrder = t), null != n && (r.maxStackCnt = n);
    var i = hs(r.addSegs(e)),
        s = function (e) {
          var t = e.entriesByLevel,
              n = Zl(function (e, t) {
                return e + ":" + t;
              }, function (r, i) {
                var s = Ql(function (e, t, n) {
                      var r = e.levelCoords,
                          i = e.entriesByLevel,
                          s = i[t][n],
                          o = r[t] + s.thickness,
                          a = r.length,
                          l = t;
                      for (; l < a && r[l] < o; l += 1) ;
                      for (; l < a; l += 1) {
                        var _e106 = void 0,
                            _t63 = i[l],
                            _n67 = ps(_t63, s.span.start, ds),
                            _r69 = _n67[0] + _n67[1],
                            _o24 = _r69;
                        for (; (_e106 = _t63[_o24]) && _e106.span.start < s.span.end;) _o24 += 1;
                        if (_r69 < _o24) return {
                          level: l,
                          lateralStart: _r69,
                          lateralEnd: _o24
                        };
                      }
                      return null;
                    }(e, r, i), n),
                    o = t[r][i];
                return [Object.assign(Object.assign({}, o), {
                  nextLevelNodes: s[0]
                }), o.thickness + s[1]];
              });
          return Ql(t.length ? {
            level: 0,
            lateralStart: 0,
            lateralEnd: t[0].length
          } : null, n)[0];
        }(r);
    return s = function (e, t) {
      var n = Zl(function (e, t, n) {
        return us(e);
      }, function (e, r, i) {
        var s,
            o = e.nextLevelNodes,
            a = e.thickness,
            l = a + i,
            c = a / l,
            d = [];
        if (o.length) {
          for (var _iterator77 = _createForOfIteratorHelperLoose(o), _step77; !(_step77 = _iterator77()).done;) {
            var _e107 = _step77.value;
            if (void 0 === s) {
              var _t64 = n(_e107, r, l);
              s = _t64[0], d.push(_t64[1]);
            } else {
              var _t65 = n(_e107, s, 0);
              d.push(_t65[1]);
            }
          }
        } else s = t;
        var u = (s - r) * c;
        return [s - u, Object.assign(Object.assign({}, e), {
          thickness: u,
          nextLevelNodes: d
        })];
      });
      return e.map(function (e) {
        return n(e, 0, 0)[1];
      });
    }(s, 1), {
      segRects: function (e) {
        var t = [];
        var n = Zl(function (e, t, n) {
          return us(e);
        }, function (e, n, i) {
          var s = Object.assign(Object.assign({}, e), {
            levelCoord: n,
            stackDepth: i,
            stackForward: 0
          });
          return t.push(s), s.stackForward = r(e.nextLevelNodes, n + e.thickness, i + 1) + 1;
        });

        function r(e, t, r) {
          var i = 0;
          for (var _iterator78 = _createForOfIteratorHelperLoose(e), _step78; !(_step78 = _iterator78()).done;) {
            var _s31 = _step78.value;
            i = Math.max(n(_s31, t, r), i);
          }
          return i;
        }

        return r(e, 0, 0), t;
      }(s),
      hiddenGroups: i
    };
  }

  function Ql(e, t) {
    if (!e) return [[], 0];
    var n = e.level,
        r = e.lateralStart,
        i = e.lateralEnd,
        s = r,
        o = [];
    for (; s < i;) o.push(t(n, s)), s += 1;
    return o.sort(ql), [o.map(Yl), o[0][1]];
  }

  function ql(e, t) {
    return t[1] - e[1];
  }

  function Yl(e) {
    return e[0];
  }

  function Zl(e, t) {
    var n = {};
    return function () {
      var i = e.apply(void 0, arguments);
      return i in n ? n[i] : n[i] = t.apply(void 0, arguments);
    };
  }

  function Xl(e, t, n, r) {
    if (n === void 0) {
      n = null;
    }
    if (r === void 0) {
      r = 0;
    }
    var i = [];
    if (n) for (var _s32 = 0; _s32 < e.length; _s32 += 1) {
      var _o25 = e[_s32],
          _a16 = n.computeDateTop(_o25.start, t),
          _l12 = Math.max(_a16 + (r || 0), n.computeDateTop(_o25.end, t));
      i.push({
        start: Math.round(_a16),
        end: Math.round(_l12)
      });
    }
    return i;
  }

  var $l = an({
    hour: "numeric",
    minute: "2-digit",
    meridiem: !1
  });
  var Jl = /*#__PURE__*/function (_Vn24) {
    function Jl() {
      return _Vn24.apply(this, arguments) || this;
    }

    _inheritsLoose(Jl, _Vn24);
    var _proto91 = Jl.prototype;
    _proto91.render = function render() {
      return p(io, Object.assign({}, this.props, {
        elClasses: ["fc-timegrid-event", "fc-v-event", this.props.isShort && "fc-timegrid-event-short"],
        defaultTimeFormat: $l
      }));
    };
    return Jl;
  }(Vn);
  var Kl = /*#__PURE__*/function (_Vn25) {
    function Kl() {
      var _this67;
      _this67 = _Vn25.apply(this, arguments) || this, _this67.sortEventSegs = Gt(li);
      return _this67;
    }

    _inheritsLoose(Kl, _Vn25);
    var _proto92 = Kl.prototype;
    _proto92.render = function render() {
      var _this68 = this;
      var e = this.props,
          t = this.context,
          n = t.options,
          r = n.selectMirror,
          i = e.eventDrag && e.eventDrag.segs || e.eventResize && e.eventResize.segs || r && e.dateSelectionSegs || [],
          s = e.eventDrag && e.eventDrag.affectedInstances || e.eventResize && e.eventResize.affectedInstances || {},
          o = this.sortEventSegs(e.fgEventSegs, n.eventOrder);
      return p(lo, {
        elTag: "td",
        elRef: e.elRef,
        elClasses: ["fc-timegrid-col"].concat(e.extraClassNames || []),
        elAttrs: Object.assign({
          role: "gridcell"
        }, e.extraDataAttrs),
        date: e.date,
        dateProfile: e.dateProfile,
        todayRange: e.todayRange,
        extraRenderProps: e.extraRenderProps
      }, function (t) {
        return p("div", {
          className: "fc-timegrid-col-frame"
        }, p("div", {
          className: "fc-timegrid-col-bg"
        }, _this68.renderFillSegs(e.businessHourSegs, "non-business"), _this68.renderFillSegs(e.bgEventSegs, "bg-event"), _this68.renderFillSegs(e.dateSelectionSegs, "highlight")), p("div", {
          className: "fc-timegrid-col-events"
        }, _this68.renderFgSegs(o, s, !1, !1, !1)), p("div", {
          className: "fc-timegrid-col-events"
        }, _this68.renderFgSegs(i, {}, Boolean(e.eventDrag), Boolean(e.eventResize), Boolean(r), "mirror")), p("div", {
          className: "fc-timegrid-now-indicator-container"
        }, _this68.renderNowIndicator(e.nowIndicatorSegs)), co(n) && p(t, {
          elTag: "div",
          elClasses: ["fc-timegrid-col-misc"]
        }));
      });
    };
    _proto92.renderFgSegs = function renderFgSegs(e, t, n, r, i, s) {
      var o = this.props;
      return o.forPrint ? ec(e, o) : this.renderPositionedFgSegs(e, t, n, r, i, s);
    };
    _proto92.renderPositionedFgSegs = function renderPositionedFgSegs(e, t, n, r, i, s) {
      var _this69 = this;
      var _this$context$options2 = this.context.options,
          o = _this$context$options2.eventMaxStack,
          a = _this$context$options2.eventShortHeight,
          l = _this$context$options2.eventOrderStrict,
          c = _this$context$options2.eventMinHeight,
          _this$props7 = this.props,
          d = _this$props7.date,
          u = _this$props7.slatCoords,
          h = _this$props7.eventSelection,
          f = _this$props7.todayRange,
          g = _this$props7.nowDate,
          m = n || r || i,
          v = Xl(e, d, u, c),
          _ref8 = function (e, t, n, r) {
            var i = [],
                s = [];
            for (var _n68 = 0; _n68 < e.length; _n68 += 1) {
              var _r70 = t[_n68];
              _r70 ? i.push({
                index: _n68,
                thickness: 1,
                span: _r70
              }) : s.push(e[_n68]);
            }
            var _Gl = Gl(i, n, r),
                o = _Gl.segRects,
                a = _Gl.hiddenGroups,
                l = [];
            for (var _iterator79 = _createForOfIteratorHelperLoose(o), _step79; !(_step79 = _iterator79()).done;) {
              var _t66 = _step79.value;
              l.push({
                seg: e[_t66.index],
                rect: _t66
              });
            }
            for (var _i38 = 0, _s33 = s; _i38 < _s33.length; _i38++) {
              var _e108 = _s33[_i38];
              l.push({
                seg: _e108,
                rect: null
              });
            }
            return {
              segPlacements: l,
              hiddenGroups: a
            };
          }(e, v, l, o),
          b = _ref8.segPlacements,
          E = _ref8.hiddenGroups;
      return p(y, null, this.renderHiddenGroups(E, e), b.map(function (e) {
        var o = e.seg,
            l = e.rect,
            c = o.eventRange.instance.instanceId,
            d = m || Boolean(!t[c] && l),
            u = tc(l && l.span),
            v = !m && l ? _this69.computeSegHStyle(l) : {
              left: 0,
              right: 0
            },
            y = Boolean(l) && l.stackForward > 0,
            b = Boolean(l) && l.span.end - l.span.start < a;
        return p("div", {
          className: "fc-timegrid-event-harness" + (y ? " fc-timegrid-event-harness-inset" : ""),
          key: s || c,
          style: Object.assign(Object.assign({
            visibility: d ? "" : "hidden"
          }, u), v)
        }, p(Jl, Object.assign({
          seg: o,
          isDragging: n,
          isResizing: r,
          isDateSelecting: i,
          isSelected: c === h,
          isShort: b
        }, gi(o, f, g))));
      }));
    };
    _proto92.renderHiddenGroups = function renderHiddenGroups(e, t) {
      var _this$props8 = this.props,
          n = _this$props8.extraDateSpan,
          r = _this$props8.dateProfile,
          i = _this$props8.todayRange,
          s = _this$props8.nowDate,
          o = _this$props8.eventSelection,
          a = _this$props8.eventDrag,
          l = _this$props8.eventResize;
      return p(y, null, e.map(function (e) {
        var c = tc(e.span),
            d = (u = e.entries, h = t, u.map(function (e) {
              return h[e.index];
            }));
        var u, h;
        return p(Fl, {
          key: Ut(Ao(d)),
          hiddenSegs: d,
          top: c.top,
          bottom: c.bottom,
          extraDateSpan: n,
          dateProfile: r,
          todayRange: i,
          nowDate: s,
          eventSelection: o,
          eventDrag: a,
          eventResize: l
        });
      }));
    };
    _proto92.renderFillSegs = function renderFillSegs(e, t) {
      var n = this.props,
          r = this.context,
          i = Xl(e, n.date, n.slatCoords, r.options.eventMinHeight).map(function (r, i) {
            var s = e[i];
            return p("div", {
              key: mi(s.eventRange),
              className: "fc-timegrid-bg-harness",
              style: tc(r)
            }, "bg-event" === t ? p(ho, Object.assign({
              seg: s
            }, gi(s, n.todayRange, n.nowDate))) : go(t));
          });
      return p(y, null, i);
    };
    _proto92.renderNowIndicator = function renderNowIndicator(e) {
      var _this$props9 = this.props,
          t = _this$props9.slatCoords,
          n = _this$props9.date;
      return t ? e.map(function (e, r) {
        return p(oo, {
          key: r,
          elClasses: ["fc-timegrid-now-indicator-line"],
          elStyle: {
            top: t.computeDateTop(e.start, n)
          },
          isAxis: !1,
          date: n
        });
      }) : null;
    };
    _proto92.computeSegHStyle = function computeSegHStyle(e) {
      var t,
          n,
          _this$context6 = this.context,
          r = _this$context6.isRtl,
          i = _this$context6.options,
          s = i.slotEventOverlap,
          o = e.levelCoord,
          a = e.levelCoord + e.thickness;
      s && (a = Math.min(1, o + 2 * (a - o))), r ? (t = 1 - a, n = o) : (t = o, n = 1 - a);
      var l = {
        zIndex: e.stackDepth + 1,
        left: 100 * t + "%",
        right: 100 * n + "%"
      };
      return s && !e.stackForward && (l[r ? "marginLeft" : "marginRight"] = 20), l;
    };
    return Kl;
  }(Vn);

  function ec(e, _ref9) {
    var t = _ref9.todayRange,
        n = _ref9.nowDate,
        r = _ref9.eventSelection,
        i = _ref9.eventDrag,
        s = _ref9.eventResize;
    var o = (i ? i.affectedInstances : null) || (s ? s.affectedInstances : null) || {};
    return p(y, null, e.map(function (e) {
      var i = e.eventRange.instance.instanceId;
      return p("div", {
        key: i,
        style: {
          visibility: o[i] ? "hidden" : ""
        }
      }, p(Jl, Object.assign({
        seg: e,
        isDragging: !1,
        isResizing: !1,
        isDateSelecting: !1,
        isSelected: i === r,
        isShort: !1
      }, gi(e, t, n))));
    }));
  }

  function tc(e) {
    return e ? {
      top: e.start,
      bottom: -e.end
    } : {
      top: "",
      bottom: ""
    };
  }

  var nc = /*#__PURE__*/function (_Vn26) {
    function nc() {
      var _this70;
      _this70 = _Vn26.apply(this, arguments) || this, _this70.splitFgEventSegs = Gt(Ll), _this70.splitBgEventSegs = Gt(Ll), _this70.splitBusinessHourSegs = Gt(Ll), _this70.splitNowIndicatorSegs = Gt(Ll), _this70.splitDateSelectionSegs = Gt(Ll), _this70.splitEventDrag = Gt(Wl), _this70.splitEventResize = Gt(Wl), _this70.rootElRef = {
        current: null
      }, _this70.cellElRefs = new Ws();
      return _this70;
    }

    _inheritsLoose(nc, _Vn26);
    var _proto93 = nc.prototype;
    _proto93.render = function render() {
      var _this71 = this;
      var e = this.props,
          t = this.context,
          n = t.options.nowIndicator && e.slatCoords && e.slatCoords.safeComputeTop(e.nowDate),
          r = e.cells.length,
          i = this.splitFgEventSegs(e.fgEventSegs, r),
          s = this.splitBgEventSegs(e.bgEventSegs, r),
          o = this.splitBusinessHourSegs(e.businessHourSegs, r),
          a = this.splitNowIndicatorSegs(e.nowIndicatorSegs, r),
          l = this.splitDateSelectionSegs(e.dateSelectionSegs, r),
          c = this.splitEventDrag(e.eventDrag, r),
          d = this.splitEventResize(e.eventResize, r);
      return p("div", {
        className: "fc-timegrid-cols",
        ref: this.rootElRef
      }, p("table", {
        role: "presentation",
        style: {
          minWidth: e.tableMinWidth,
          width: e.clientWidth
        }
      }, e.tableColGroupNode, p("tbody", {
        role: "presentation"
      }, p("tr", {
        role: "row"
      }, e.axis && p("td", {
        "aria-hidden": !0,
        className: "fc-timegrid-col fc-timegrid-axis"
      }, p("div", {
        className: "fc-timegrid-col-frame"
      }, p("div", {
        className: "fc-timegrid-now-indicator-container"
      }, "number" == typeof n && p(oo, {
        elClasses: ["fc-timegrid-now-indicator-arrow"],
        elStyle: {
          top: n
        },
        isAxis: !0,
        date: e.nowDate
      })))), e.cells.map(function (t, n) {
        return p(Kl, {
          key: t.key,
          elRef: _this71.cellElRefs.createRef(t.key),
          dateProfile: e.dateProfile,
          date: t.date,
          nowDate: e.nowDate,
          todayRange: e.todayRange,
          extraRenderProps: t.extraRenderProps,
          extraDataAttrs: t.extraDataAttrs,
          extraClassNames: t.extraClassNames,
          extraDateSpan: t.extraDateSpan,
          fgEventSegs: i[n],
          bgEventSegs: s[n],
          businessHourSegs: o[n],
          nowIndicatorSegs: a[n],
          dateSelectionSegs: l[n],
          eventDrag: c[n],
          eventResize: d[n],
          slatCoords: e.slatCoords,
          eventSelection: e.eventSelection,
          forPrint: e.forPrint
        });
      })))));
    };
    _proto93.componentDidMount = function componentDidMount() {
      this.updateCoords();
    };
    _proto93.componentDidUpdate = function componentDidUpdate() {
      this.updateCoords();
    };
    _proto93.updateCoords = function updateCoords() {
      var e = this.props;
      var t;
      e.onColCoords && null !== e.clientWidth && e.onColCoords(new rs(this.rootElRef.current, (t = this.cellElRefs.currentMap, e.cells.map(function (e) {
        return t[e.key];
      })), !0, !1));
    };
    return nc;
  }(Vn);
  var rc = /*#__PURE__*/function (_ls9) {
    function rc() {
      var _this72;
      _this72 = _ls9.apply(this, arguments) || this, _this72.processSlotOptions = Gt(ic), _this72.state = {
        slatCoords: null
      }, _this72.handleRootEl = function (e) {
        e ? _this72.context.registerInteractiveComponent(_assertThisInitialized(_this72), {
          el: e,
          isHitComboAllowed: _this72.props.isHitComboAllowed
        }) : _this72.context.unregisterInteractiveComponent(_assertThisInitialized(_this72));
      }, _this72.handleScrollRequest = function (e) {
        var t = _this72.props.onScrollTopRequest,
            n = _this72.state.slatCoords;
        if (t && n) {
          if (e.time) {
            var _r71 = n.computeTimeTop(e.time);
            _r71 = Math.ceil(_r71), _r71 && (_r71 += 1), t(_r71);
          }
          return !0;
        }
        return !1;
      }, _this72.handleColCoords = function (e) {
        _this72.colCoords = e;
      }, _this72.handleSlatCoords = function (e) {
        _this72.setState({
          slatCoords: e
        }), _this72.props.onSlatCoords && _this72.props.onSlatCoords(e);
      };
      return _this72;
    }

    _inheritsLoose(rc, _ls9);
    var _proto94 = rc.prototype;
    _proto94.render = function render() {
      var e = this.props,
          t = this.state;
      return p("div", {
        className: "fc-timegrid-body",
        ref: this.handleRootEl,
        style: {
          width: e.clientWidth,
          minWidth: e.tableMinWidth
        }
      }, p(Ul, {
        axis: e.axis,
        dateProfile: e.dateProfile,
        slatMetas: e.slatMetas,
        clientWidth: e.clientWidth,
        minHeight: e.expandRows ? e.clientHeight : "",
        tableMinWidth: e.tableMinWidth,
        tableColGroupNode: e.axis ? e.tableColGroupNode : null,
        onCoords: this.handleSlatCoords
      }), p(nc, {
        cells: e.cells,
        axis: e.axis,
        dateProfile: e.dateProfile,
        businessHourSegs: e.businessHourSegs,
        bgEventSegs: e.bgEventSegs,
        fgEventSegs: e.fgEventSegs,
        dateSelectionSegs: e.dateSelectionSegs,
        eventSelection: e.eventSelection,
        eventDrag: e.eventDrag,
        eventResize: e.eventResize,
        todayRange: e.todayRange,
        nowDate: e.nowDate,
        nowIndicatorSegs: e.nowIndicatorSegs,
        clientWidth: e.clientWidth,
        tableMinWidth: e.tableMinWidth,
        tableColGroupNode: e.tableColGroupNode,
        slatCoords: t.slatCoords,
        onColCoords: this.handleColCoords,
        forPrint: e.forPrint
      }));
    };
    _proto94.componentDidMount = function componentDidMount() {
      this.scrollResponder = this.context.createScrollResponder(this.handleScrollRequest);
    };
    _proto94.componentDidUpdate = function componentDidUpdate(e) {
      this.scrollResponder.update(e.dateProfile !== this.props.dateProfile);
    };
    _proto94.componentWillUnmount = function componentWillUnmount() {
      this.scrollResponder.detach();
    };
    _proto94.queryHit = function queryHit(e, t) {
      var _this$context7 = this.context,
          n = _this$context7.dateEnv,
          r = _this$context7.options,
          i = this.colCoords,
          s = this.props.dateProfile,
          o = this.state.slatCoords,
          _this$processSlotOpti = this.processSlotOptions(this.props.slotDuration, r.snapDuration),
          a = _this$processSlotOpti.snapDuration,
          l = _this$processSlotOpti.snapsPerSlot,
          c = i.leftToIndex(e),
          d = o.positions.topToIndex(t);
      if (null != c && null != d) {
        var _e109 = this.props.cells[c],
            _r72 = o.positions.tops[d],
            _u8 = o.positions.getHeight(d),
            _h5 = (t - _r72) / _u8,
            _f5 = d * l + Math.floor(_h5 * l),
            _g6 = this.props.cells[c].date,
            _p3 = pt(s.slotMinTime, mt(a, _f5)),
            _m3 = n.add(_g6, _p3),
            _v3 = n.add(_m3, a);
        return {
          dateProfile: s,
          dateSpan: Object.assign({
            range: {
              start: _m3,
              end: _v3
            },
            allDay: !1
          }, _e109.extraDateSpan),
          dayEl: i.els[c],
          rect: {
            left: i.lefts[c],
            right: i.rights[c],
            top: _r72,
            bottom: _r72 + _u8
          },
          layer: 0
        };
      }
      return null;
    };
    return rc;
  }(ls);

  function ic(e, t) {
    var n = t || e,
        r = bt(e, n);
    return null === r && (n = e, r = 1), {
      snapDuration: n,
      snapsPerSlot: r
    };
  }

  var sc = /*#__PURE__*/function (_ks2) {
    function sc() {
      return _ks2.apply(this, arguments) || this;
    }

    _inheritsLoose(sc, _ks2);
    var _proto95 = sc.prototype;
    _proto95.sliceRange = function sliceRange(e, t) {
      var n = [];
      for (var _r73 = 0; _r73 < t.length; _r73 += 1) {
        var _i39 = rr(e, t[_r73]);
        _i39 && n.push({
          start: _i39.start,
          end: _i39.end,
          isStart: _i39.start.valueOf() === e.start.valueOf(),
          isEnd: _i39.end.valueOf() === e.end.valueOf(),
          col: _r73
        });
      }
      return n;
    };
    return sc;
  }(ks);
  var oc = /*#__PURE__*/function (_ls0) {
    function oc() {
      var _this73;
      _this73 = _ls0.apply(this, arguments) || this, _this73.buildDayRanges = Gt(ac), _this73.slicer = new sc(), _this73.timeColsRef = {
        current: null
      };
      return _this73;
    }

    _inheritsLoose(oc, _ls0);
    var _proto96 = oc.prototype;
    _proto96.render = function render() {
      var _this74 = this;
      var e = this.props,
          t = this.context,
          n = e.dateProfile,
          r = e.dayTableModel,
          _t$options = t.options,
          i = _t$options.nowIndicator,
          s = _t$options.nextDayThreshold,
          o = this.buildDayRanges(r, n, t.dateEnv);
      return p(Ii, {
        unit: i ? "minute" : "day"
      }, function (a, l) {
        return p(rc, Object.assign({
          ref: _this74.timeColsRef
        }, _this74.slicer.sliceProps(e, n, null, t, o), {
          forPrint: e.forPrint,
          axis: e.axis,
          dateProfile: n,
          slatMetas: e.slatMetas,
          slotDuration: e.slotDuration,
          cells: r.cells[0],
          tableColGroupNode: e.tableColGroupNode,
          tableMinWidth: e.tableMinWidth,
          clientWidth: e.clientWidth,
          clientHeight: e.clientHeight,
          expandRows: e.expandRows,
          nowDate: a,
          nowIndicatorSegs: i && _this74.slicer.sliceNowDate(a, n, s, t, o),
          todayRange: l,
          onScrollTopRequest: e.onScrollTopRequest,
          onSlatCoords: e.onSlatCoords
        }));
      });
    };
    return oc;
  }(ls);

  function ac(e, t, n) {
    var r = [];
    for (var _iterator80 = _createForOfIteratorHelperLoose(e.headerDates), _step80; !(_step80 = _iterator80()).done;) {
      var _i40 = _step80.value;
      r.push({
        start: n.add(_i40, t.slotMinTime),
        end: n.add(_i40, t.slotMaxTime)
      });
    }
    return r;
  }

  var lc = [{
    hours: 1
  }, {
    minutes: 30
  }, {
    minutes: 15
  }, {
    seconds: 30
  }, {
    seconds: 15
  }];

  function cc(e, t, n, r, i) {
    var s = new Date(0),
        o = e,
        a = ft(0),
        l = n || function (e) {
          var t, n, r;
          for (t = lc.length - 1; t >= 0; t -= 1) if (n = ft(lc[t]), r = bt(n, e), null !== r && r > 1) return n;
          return e;
        }(r),
        c = [];
    for (; yt(o) < yt(t);) {
      var _e110 = i.add(s, o),
          _t67 = null !== bt(a, l);
      c.push({
        date: _e110,
        time: o,
        key: _e110.toISOString(),
        isoTimeStr: Ft(_e110),
        isLabeled: _t67
      }), o = pt(o, r), a = pt(a, r);
    }
    return c;
  }

  function dc(e, t) {
    var n = new _s(e.renderRange, t);
    return new Ts(n, !1);
  }

  xe('.fc-v-event{background-color:var(--fc-event-bg-color);border:1px solid var(--fc-event-border-color);display:block}.fc-v-event .fc-event-main{color:var(--fc-event-text-color);height:100%}.fc-v-event .fc-event-main-frame{display:flex;flex-direction:column;height:100%}.fc-v-event .fc-event-time{flex-grow:0;flex-shrink:0;max-height:100%;overflow:hidden}.fc-v-event .fc-event-title-container{flex-grow:1;flex-shrink:1;min-height:0}.fc-v-event .fc-event-title{bottom:0;max-height:100%;overflow:hidden;top:0}.fc-v-event:not(.fc-event-start){border-top-left-radius:0;border-top-right-radius:0;border-top-width:0}.fc-v-event:not(.fc-event-end){border-bottom-left-radius:0;border-bottom-right-radius:0;border-bottom-width:0}.fc-v-event.fc-event-selected:before{left:-10px;right:-10px}.fc-v-event .fc-event-resizer-start{cursor:n-resize}.fc-v-event .fc-event-resizer-end{cursor:s-resize}.fc-v-event:not(.fc-event-selected) .fc-event-resizer{height:var(--fc-event-resizer-thickness);left:0;right:0}.fc-v-event:not(.fc-event-selected) .fc-event-resizer-start{top:calc(var(--fc-event-resizer-thickness)/-2)}.fc-v-event:not(.fc-event-selected) .fc-event-resizer-end{bottom:calc(var(--fc-event-resizer-thickness)/-2)}.fc-v-event.fc-event-selected .fc-event-resizer{left:50%;margin-left:calc(var(--fc-event-resizer-dot-total-width)/-2)}.fc-v-event.fc-event-selected .fc-event-resizer-start{top:calc(var(--fc-event-resizer-dot-total-width)/-2)}.fc-v-event.fc-event-selected .fc-event-resizer-end{bottom:calc(var(--fc-event-resizer-dot-total-width)/-2)}.fc .fc-timegrid .fc-daygrid-body{z-index:2}.fc .fc-timegrid-divider{padding:0 0 2px}.fc .fc-timegrid-body{min-height:100%;position:relative;z-index:1}.fc .fc-timegrid-axis-chunk{position:relative}.fc .fc-timegrid-axis-chunk>table,.fc .fc-timegrid-slots{position:relative;z-index:1}.fc .fc-timegrid-slot{border-bottom:0;height:1.5em}.fc .fc-timegrid-slot:empty:before{content:"\\00a0"}.fc .fc-timegrid-slot-minor{border-top-style:dotted}.fc .fc-timegrid-slot-label-cushion{display:inline-block;white-space:nowrap}.fc .fc-timegrid-slot-label{vertical-align:middle}.fc .fc-timegrid-axis-cushion,.fc .fc-timegrid-slot-label-cushion{padding:0 4px}.fc .fc-timegrid-axis-frame-liquid{height:100%}.fc .fc-timegrid-axis-frame{align-items:center;display:flex;justify-content:flex-end;overflow:hidden}.fc .fc-timegrid-axis-cushion{flex-shrink:0;max-width:60px}.fc-direction-ltr .fc-timegrid-slot-label-frame{text-align:right}.fc-direction-rtl .fc-timegrid-slot-label-frame{text-align:left}.fc-liquid-hack .fc-timegrid-axis-frame-liquid{bottom:0;height:auto;left:0;position:absolute;right:0;top:0}.fc .fc-timegrid-col.fc-day-today{background-color:var(--fc-today-bg-color)}.fc .fc-timegrid-col-frame{min-height:100%;position:relative}.fc-media-screen.fc-liquid-hack .fc-timegrid-col-frame{bottom:0;height:auto;left:0;position:absolute;right:0;top:0}.fc-media-screen .fc-timegrid-cols{bottom:0;left:0;position:absolute;right:0;top:0}.fc-media-screen .fc-timegrid-cols>table{height:100%}.fc-media-screen .fc-timegrid-col-bg,.fc-media-screen .fc-timegrid-col-events,.fc-media-screen .fc-timegrid-now-indicator-container{left:0;position:absolute;right:0;top:0}.fc .fc-timegrid-col-bg{z-index:2}.fc .fc-timegrid-col-bg .fc-non-business{z-index:1}.fc .fc-timegrid-col-bg .fc-bg-event{z-index:2}.fc .fc-timegrid-col-bg .fc-highlight{z-index:3}.fc .fc-timegrid-bg-harness{left:0;position:absolute;right:0}.fc .fc-timegrid-col-events{z-index:3}.fc .fc-timegrid-now-indicator-container{bottom:0;overflow:hidden}.fc-direction-ltr .fc-timegrid-col-events{margin:0 2.5% 0 2px}.fc-direction-rtl .fc-timegrid-col-events{margin:0 2px 0 2.5%}.fc-timegrid-event-harness{position:absolute}.fc-timegrid-event-harness>.fc-timegrid-event{bottom:0;left:0;position:absolute;right:0;top:0}.fc-timegrid-event-harness-inset .fc-timegrid-event,.fc-timegrid-event.fc-event-mirror,.fc-timegrid-more-link{box-shadow:0 0 0 1px var(--fc-page-bg-color)}.fc-timegrid-event,.fc-timegrid-more-link{border-radius:3px;font-size:var(--fc-small-font-size)}.fc-timegrid-event{margin-bottom:1px}.fc-timegrid-event .fc-event-main{padding:1px 1px 0}.fc-timegrid-event .fc-event-time{font-size:var(--fc-small-font-size);margin-bottom:1px;white-space:nowrap}.fc-timegrid-event-short .fc-event-main-frame{flex-direction:row;overflow:hidden}.fc-timegrid-event-short .fc-event-time:after{content:"\\00a0-\\00a0"}.fc-timegrid-event-short .fc-event-title{font-size:var(--fc-small-font-size)}.fc-timegrid-more-link{background:var(--fc-more-link-bg-color);color:var(--fc-more-link-text-color);cursor:pointer;margin-bottom:1px;position:absolute;z-index:9999}.fc-timegrid-more-link-inner{padding:3px 2px;top:0}.fc-direction-ltr .fc-timegrid-more-link{right:0}.fc-direction-rtl .fc-timegrid-more-link{left:0}.fc .fc-timegrid-now-indicator-arrow,.fc .fc-timegrid-now-indicator-line{pointer-events:none}.fc .fc-timegrid-now-indicator-line{border-color:var(--fc-now-indicator-color);border-style:solid;border-width:1px 0 0;left:0;position:absolute;right:0;z-index:4}.fc .fc-timegrid-now-indicator-arrow{border-color:var(--fc-now-indicator-color);border-style:solid;margin-top:-5px;position:absolute;z-index:4}.fc-direction-ltr .fc-timegrid-now-indicator-arrow{border-bottom-color:transparent;border-top-color:transparent;border-width:5px 0 5px 6px;left:0}.fc-direction-rtl .fc-timegrid-now-indicator-arrow{border-bottom-color:transparent;border-top-color:transparent;border-width:5px 6px 5px 0;right:0}');
  var uc = Oo({
    name: "@fullcalendar/timegrid",
    initialView: "timeGridWeek",
    optionRefiners: {
      allDaySlot: Boolean
    },
    views: {
      timeGrid: {
        component: /*#__PURE__*/function (_Hl) {
          function component() {
            var _this75;
            _this75 = _Hl.apply(this, arguments) || this, _this75.buildTimeColsModel = Gt(dc), _this75.buildSlatMetas = Gt(cc);
            return _this75;
          }

          _inheritsLoose(component, _Hl);
          var _proto97 = component.prototype;
          _proto97.render = function render() {
            var _this76 = this;
            var _this$context8 = this.context,
                e = _this$context8.options,
                t = _this$context8.dateEnv,
                n = _this$context8.dateProfileGenerator,
                r = this.props,
                i = r.dateProfile,
                s = this.buildTimeColsModel(i, n),
                o = this.allDaySplitter.splitProps(r),
                a = this.buildSlatMetas(i.slotMinTime, i.slotMaxTime, e.slotLabelInterval, e.slotDuration, t),
                l = e.dayMinWidth,
                c = !l,
                d = l,
                u = e.dayHeaders && p(Rs, {
                  dates: s.headerDates,
                  dateProfile: i,
                  datesRepDistinctDays: !0,
                  renderIntro: c ? this.renderHeadAxis : null
                }),
                h = !1 !== e.allDaySlot && function (t) {
                  return p(Cl, Object.assign({}, o.allDay, {
                    dateProfile: i,
                    dayTableModel: s,
                    nextDayThreshold: e.nextDayThreshold,
                    tableMinWidth: t.tableMinWidth,
                    colGroupNode: t.tableColGroupNode,
                    renderRowIntro: c ? _this76.renderTableRowAxis : null,
                    showWeekNumbers: !1,
                    expandRows: !1,
                    headerAlignElRef: _this76.headerElRef,
                    clientWidth: t.clientWidth,
                    clientHeight: t.clientHeight,
                    forPrint: r.forPrint
                  }, _this76.getAllDayMaxEventProps()));
                },
                f = function f(t) {
                  return p(oc, Object.assign({}, o.timed, {
                    dayTableModel: s,
                    dateProfile: i,
                    axis: c,
                    slotDuration: e.slotDuration,
                    slatMetas: a,
                    forPrint: r.forPrint,
                    tableColGroupNode: t.tableColGroupNode,
                    tableMinWidth: t.tableMinWidth,
                    clientWidth: t.clientWidth,
                    clientHeight: t.clientHeight,
                    onSlatCoords: _this76.handleSlatCoords,
                    expandRows: t.expandRows,
                    onScrollTopRequest: _this76.handleScrollTopRequest
                  }));
                };
            return d ? this.renderHScrollLayout(u, h, f, s.colCnt, l, a, this.state.slatCoords) : this.renderSimpleLayout(u, h, f);
          };
          return component;
        }(Hl),
        usesMinMaxTime: !0,
        allDaySlot: !0,
        slotDuration: "00:30:00",
        slotEventOverlap: !0
      },
      timeGridDay: {
        type: "timeGrid",
        duration: {
          days: 1
        }
      },
      timeGridWeek: {
        type: "timeGrid",
        duration: {
          weeks: 1
        }
      }
    }
  });
  var hc = /*#__PURE__*/function (_Vn27) {
    function hc() {
      var _this77;
      _this77 = _Vn27.apply(this, arguments) || this, _this77.state = {
        textId: Le()
      };
      return _this77;
    }

    _inheritsLoose(hc, _Vn27);
    var _proto98 = hc.prototype;
    _proto98.render = function render() {
      var _this$context9 = this.context,
          e = _this$context9.theme,
          t = _this$context9.dateEnv,
          n = _this$context9.options,
          r = _this$context9.viewApi,
          _this$props0 = this.props,
          i = _this$props0.cellId,
          s = _this$props0.dayDate,
          o = _this$props0.todayRange,
          a = this.state.textId,
          l = Fi(s, o),
          c = n.listDayFormat ? t.format(s, n.listDayFormat) : "",
          d = n.listDaySideFormat ? t.format(s, n.listDaySideFormat) : "",
          u = Object.assign({
            date: t.toDate(s),
            view: r,
            textId: a,
            text: c,
            sideText: d,
            navLinkAttrs: qi(this.context, s),
            sideNavLinkAttrs: qi(this.context, s, "day", !1)
          }, l);
      return p($n, {
        elTag: "tr",
        elClasses: ["fc-list-day"].concat(Vi(l, e)),
        elAttrs: {
          "data-date": Lt(s)
        },
        renderProps: u,
        generatorName: "dayHeaderContent",
        customGenerator: n.dayHeaderContent,
        defaultGenerator: fc,
        classNameGenerator: n.dayHeaderClassNames,
        didMount: n.dayHeaderDidMount,
        willUnmount: n.dayHeaderWillUnmount
      }, function (t) {
        return p("th", {
          scope: "colgroup",
          colSpan: 3,
          id: i,
          "aria-labelledby": a
        }, p(t, {
          elTag: "div",
          elClasses: ["fc-list-day-cushion", e.getClass("tableCellShaded")]
        }));
      });
    };
    return hc;
  }(Vn);

  function fc(e) {
    return p(y, null, e.text && p("a", Object.assign({
      id: e.textId,
      className: "fc-list-day-text"
    }, e.navLinkAttrs), e.text), e.sideText && p("a", Object.assign({
      "aria-hidden": !0,
      className: "fc-list-day-side-text"
    }, e.sideNavLinkAttrs), e.sideText));
  }

  var gc = an({
    hour: "numeric",
    minute: "2-digit",
    meridiem: "short"
  });
  var pc = /*#__PURE__*/function (_Vn28) {
    function pc() {
      return _Vn28.apply(this, arguments) || this;
    }

    _inheritsLoose(pc, _Vn28);
    var _proto99 = pc.prototype;
    _proto99.render = function render() {
      var e = this.props,
          t = this.context,
          n = t.options,
          r = e.seg,
          i = e.timeHeaderId,
          s = e.eventHeaderId,
          o = e.dateHeaderId,
          a = n.eventTimeFormat || gc;
      return p(ro, Object.assign({}, e, {
        elTag: "tr",
        elClasses: ["fc-list-event", r.eventRange.def.url && "fc-event-forced-url"],
        defaultGenerator: function defaultGenerator() {
          return function (e, t) {
            var n = vi(e, t);
            return p("a", Object.assign({}, n), e.eventRange.def.title);
          }(r, t);
        },
        seg: r,
        timeText: "",
        disableDragging: !0,
        disableResizing: !0
      }), function (e, n) {
        return p(y, null, function (e, t, n, r, i) {
          var s = n.options;
          if (!1 !== s.displayEventTime) {
            var _o26,
                _a17 = e.eventRange.def,
                _l13 = e.eventRange.instance,
                _c0 = !1;
            if (_a17.allDay ? _c0 = !0 : dr(e.eventRange.range) ? e.isStart ? _o26 = fi(e, t, n, null, null, _l13.range.start, e.end) : e.isEnd ? _o26 = fi(e, t, n, null, null, e.start, _l13.range.end) : _c0 = !0 : _o26 = fi(e, t, n), _c0) {
              var _e111 = {
                text: n.options.allDayText,
                view: n.viewApi
              };
              return p($n, {
                elTag: "td",
                elClasses: ["fc-list-event-time"],
                elAttrs: {
                  headers: r + " " + i
                },
                renderProps: _e111,
                generatorName: "allDayContent",
                customGenerator: s.allDayContent,
                defaultGenerator: mc,
                classNameGenerator: s.allDayClassNames,
                didMount: s.allDayDidMount,
                willUnmount: s.allDayWillUnmount
              });
            }
            return p("td", {
              className: "fc-list-event-time"
            }, _o26);
          }
          return null;
        }(r, a, t, i, o), p("td", {
          "aria-hidden": !0,
          className: "fc-list-event-graphic"
        }, p("span", {
          className: "fc-list-event-dot",
          style: {
            borderColor: n.borderColor || n.backgroundColor
          }
        })), p(e, {
          elTag: "td",
          elClasses: ["fc-list-event-title"],
          elAttrs: {
            headers: s + " " + o
          }
        }));
      });
    };
    return pc;
  }(Vn);

  function mc(e) {
    return e.text;
  }

  function vc(e) {
    return e.text;
  }

  function yc(e) {
    var t = Mt(e.renderRange.start),
        n = e.renderRange.end,
        r = [],
        i = [];
    for (; t < n;) r.push(t), i.push({
      start: t,
      end: wt(t, 1)
    }), t = wt(t, 1);
    return {
      dayDates: r,
      dayRanges: i
    };
  }

  xe(':root{--fc-list-event-dot-width:10px;--fc-list-event-hover-bg-color:#f5f5f5}.fc-theme-standard .fc-list{border:1px solid var(--fc-border-color)}.fc .fc-list-empty{align-items:center;background-color:var(--fc-neutral-bg-color);display:flex;height:100%;justify-content:center}.fc .fc-list-empty-cushion{margin:5em 0}.fc .fc-list-table{border-style:hidden;width:100%}.fc .fc-list-table tr>*{border-left:0;border-right:0}.fc .fc-list-sticky .fc-list-day>*{background:var(--fc-page-bg-color);position:sticky;top:0}.fc .fc-list-table thead{left:-10000px;position:absolute}.fc .fc-list-table tbody>tr:first-child th{border-top:0}.fc .fc-list-table th{padding:0}.fc .fc-list-day-cushion,.fc .fc-list-table td{padding:8px 14px}.fc .fc-list-day-cushion:after{clear:both;content:"";display:table}.fc-theme-standard .fc-list-day-cushion{background-color:var(--fc-neutral-bg-color)}.fc-direction-ltr .fc-list-day-text,.fc-direction-rtl .fc-list-day-side-text{float:left}.fc-direction-ltr .fc-list-day-side-text,.fc-direction-rtl .fc-list-day-text{float:right}.fc-direction-ltr .fc-list-table .fc-list-event-graphic{padding-right:0}.fc-direction-rtl .fc-list-table .fc-list-event-graphic{padding-left:0}.fc .fc-list-event.fc-event-forced-url{cursor:pointer}.fc .fc-list-event:hover td{background-color:var(--fc-list-event-hover-bg-color)}.fc .fc-list-event-graphic,.fc .fc-list-event-time{white-space:nowrap;width:1px}.fc .fc-list-event-dot{border:calc(var(--fc-list-event-dot-width)/2) solid var(--fc-event-border-color);border-radius:calc(var(--fc-list-event-dot-width)/2);box-sizing:content-box;display:inline-block;height:0;width:0}.fc .fc-list-event-title a{color:inherit;text-decoration:none}.fc .fc-list-event.fc-event-forced-url:hover a{text-decoration:underline}');

  function bc(e) {
    return !1 === e ? null : an(e);
  }

  var Ec = Oo({
    name: "@fullcalendar/list",
    optionRefiners: {
      listDayFormat: bc,
      listDaySideFormat: bc,
      noEventsClassNames: yn,
      noEventsContent: yn,
      noEventsDidMount: yn,
      noEventsWillUnmount: yn
    },
    views: {
      list: {
        component: /*#__PURE__*/function (_ls1) {
          function component() {
            var _this78;
            _this78 = _ls1.apply(this, arguments) || this, _this78.computeDateVars = Gt(yc), _this78.eventStoreToSegs = Gt(_this78._eventStoreToSegs), _this78.state = {
              timeHeaderId: Le(),
              eventHeaderId: Le(),
              dateHeaderIdRoot: Le()
            }, _this78.setRootEl = function (e) {
              e ? _this78.context.registerInteractiveComponent(_assertThisInitialized(_this78), {
                el: e
              }) : _this78.context.unregisterInteractiveComponent(_assertThisInitialized(_this78));
            };
            return _this78;
          }

          _inheritsLoose(component, _ls1);
          var _proto100 = component.prototype;
          _proto100.render = function render() {
            var e = this.props,
                t = this.context,
                _this$computeDateVars = this.computeDateVars(e.dateProfile),
                n = _this$computeDateVars.dayDates,
                r = _this$computeDateVars.dayRanges,
                i = this.eventStoreToSegs(e.eventStore, e.eventUiBases, r);
            return p(Kn, {
              elRef: this.setRootEl,
              elClasses: ["fc-list", t.theme.getClass("table"), !1 !== t.options.stickyHeaderDates ? "fc-list-sticky" : ""],
              viewSpec: t.viewSpec
            }, p(Ls, {
              liquid: !e.isHeightAuto,
              overflowX: e.isHeightAuto ? "visible" : "hidden",
              overflowY: e.isHeightAuto ? "visible" : "auto"
            }, i.length > 0 ? this.renderSegList(i, n) : this.renderEmptyMessage()));
          };
          _proto100.renderEmptyMessage = function renderEmptyMessage() {
            var _this$context0 = this.context,
                e = _this$context0.options,
                t = _this$context0.viewApi,
                n = {
                  text: e.noEventsText,
                  view: t
                };
            return p($n, {
              elTag: "div",
              elClasses: ["fc-list-empty"],
              renderProps: n,
              generatorName: "noEventsContent",
              customGenerator: e.noEventsContent,
              defaultGenerator: vc,
              classNameGenerator: e.noEventsClassNames,
              didMount: e.noEventsDidMount,
              willUnmount: e.noEventsWillUnmount
            }, function (e) {
              return p(e, {
                elTag: "div",
                elClasses: ["fc-list-empty-cushion"]
              });
            });
          };
          _proto100.renderSegList = function renderSegList(e, t) {
            var _this$context1 = this.context,
                n = _this$context1.theme,
                r = _this$context1.options,
                _this$state2 = this.state,
                i = _this$state2.timeHeaderId,
                s = _this$state2.eventHeaderId,
                o = _this$state2.dateHeaderIdRoot,
                a = function (e) {
                  var t,
                      n,
                      r = [];
                  for (t = 0; t < e.length; t += 1) n = e[t], (r[n.dayIndex] || (r[n.dayIndex] = [])).push(n);
                  return r;
                }(e);
            return p(Ii, {
              unit: "day"
            }, function (e, l) {
              var c = [];
              for (var _n69 = 0; _n69 < a.length; _n69 += 1) {
                var _d9 = a[_n69];
                if (_d9) {
                  var _a18 = Lt(t[_n69]),
                      _u9 = o + "-" + _a18;
                  c.push(p(hc, {
                    key: _a18,
                    cellId: _u9,
                    dayDate: t[_n69],
                    todayRange: l
                  })), _d9 = li(_d9, r.eventOrder);
                  for (var _iterator81 = _createForOfIteratorHelperLoose(_d9), _step81; !(_step81 = _iterator81()).done;) {
                    var _t68 = _step81.value;
                    c.push(p(pc, Object.assign({
                      key: _a18 + ":" + _t68.eventRange.instance.instanceId,
                      seg: _t68,
                      isDragging: !1,
                      isResizing: !1,
                      isDateSelecting: !1,
                      isSelected: !1,
                      timeHeaderId: i,
                      eventHeaderId: s,
                      dateHeaderId: _u9
                    }, gi(_t68, l, e))));
                  }
                }
              }
              return p("table", {
                className: "fc-list-table " + n.getClass("table")
              }, p("thead", null, p("tr", null, p("th", {
                scope: "col",
                id: i
              }, r.timeHint), p("th", {
                scope: "col",
                "aria-hidden": !0
              }), p("th", {
                scope: "col",
                id: s
              }, r.eventHint))), p("tbody", null, c));
            });
          };
          _proto100._eventStoreToSegs = function _eventStoreToSegs(e, t, n) {
            return this.eventRangesToSegs(ni(e, t, this.props.dateProfile.activeRange, this.context.options.nextDayThreshold).fg, n);
          };
          _proto100.eventRangesToSegs = function eventRangesToSegs(e, t) {
            var n = [];
            for (var _iterator82 = _createForOfIteratorHelperLoose(e), _step82; !(_step82 = _iterator82()).done;) {
              var _r74 = _step82.value;
              n.push.apply(n, this.eventRangeToSegs(_r74, t));
            }
            return n;
          };
          _proto100.eventRangeToSegs = function eventRangeToSegs(e, t) {
            var n,
                r,
                i,
                s = this.context.dateEnv,
                o = this.context.options.nextDayThreshold,
                a = e.range,
                l = e.def.allDay,
                c = [];
            for (n = 0; n < t.length; n += 1) if (r = rr(a, t[n]), r && (i = {
              component: this,
              eventRange: e,
              start: r.start,
              end: r.end,
              isStart: e.isStart && r.start.valueOf() === a.start.valueOf(),
              isEnd: e.isEnd && r.end.valueOf() === a.end.valueOf(),
              dayIndex: n
            }, c.push(i), !i.isEnd && !l && n + 1 < t.length && a.end < s.add(t[n + 1].start, o))) {
              i.end = a.end, i.isEnd = !0;
              break;
            }
            return c;
          };
          return component;
        }(ls),
        buttonTextKey: "list",
        listDayFormat: {
          month: "long",
          day: "numeric",
          year: "numeric"
        }
      },
      listDay: {
        type: "list",
        duration: {
          days: 1
        },
        listDayFormat: {
          weekday: "long"
        }
      },
      listWeek: {
        type: "list",
        duration: {
          weeks: 1
        },
        listDayFormat: {
          weekday: "long"
        },
        listDaySideFormat: {
          month: "long",
          day: "numeric",
          year: "numeric"
        }
      },
      listMonth: {
        type: "list",
        duration: {
          month: 1
        },
        listDaySideFormat: {
          weekday: "long"
        }
      },
      listYear: {
        type: "list",
        duration: {
          year: 1
        },
        listDaySideFormat: {
          weekday: "long"
        }
      }
    }
  });
  var Sc = /*#__PURE__*/function (_ls10) {
    function Sc() {
      var _this79;
      _this79 = _ls10.apply(this, arguments) || this, _this79.buildDayTableModel = Gt(Rl), _this79.slicer = new wl(), _this79.state = {
        labelId: Le()
      };
      return _this79;
    }

    _inheritsLoose(Sc, _ls10);
    var _proto101 = Sc.prototype;
    _proto101.render = function render() {
      var e = this.props,
          t = this.state,
          n = this.context,
          r = e.dateProfile,
          i = e.forPrint,
          s = n.options,
          o = this.buildDayTableModel(r, n.dateProfileGenerator),
          a = this.slicer.sliceProps(e, r, s.nextDayThreshold, n, o),
          l = null != e.tableWidth ? e.tableWidth / s.aspectRatio : null,
          c = o.cells.length,
          d = null != l ? l / c : null;
      return p("div", {
        ref: e.elRef,
        "data-date": e.isoDateStr,
        className: "fc-multimonth-month",
        style: {
          width: e.width
        },
        role: "grid",
        "aria-labelledby": t.labelId
      }, p("div", {
        className: "fc-multimonth-header",
        style: {
          marginBottom: d
        },
        role: "presentation"
      }, p("div", {
        className: "fc-multimonth-title",
        id: t.labelId
      }, n.dateEnv.format(e.dateProfile.currentRange.start, e.titleFormat)), p("table", {
        className: ["fc-multimonth-header-table", n.theme.getClass("table")].join(" "),
        role: "presentation"
      }, p("thead", {
        role: "rowgroup"
      }, p(Rs, {
        dateProfile: e.dateProfile,
        dates: o.headerDates,
        datesRepDistinctDays: !1
      })))), p("div", {
        className: ["fc-multimonth-daygrid", "fc-daygrid", "fc-daygrid-body", !i && "fc-daygrid-body-balanced", i && "fc-daygrid-body-unbalanced", i && "fc-daygrid-body-natural"].join(" "),
        style: {
          marginTop: -d
        }
      }, p("table", {
        className: ["fc-multimonth-daygrid-table", n.theme.getClass("table")].join(" "),
        style: {
          height: i ? "" : l
        },
        role: "presentation"
      }, p("tbody", {
        role: "rowgroup"
      }, p(El, Object.assign({}, a, {
        dateProfile: r,
        cells: o.cells,
        eventSelection: e.eventSelection,
        dayMaxEvents: !i,
        dayMaxEventRows: !i,
        showWeekNumbers: s.weekNumbers,
        clientWidth: e.clientWidth,
        clientHeight: e.clientHeight,
        forPrint: i
      }))))));
    };
    return Sc;
  }(ls);
  var Ac = ft(1, "month");

  function Dc(e, t, n, r, i) {
    var _t$currentRange = t.currentRange,
        s = _t$currentRange.start,
        o = _t$currentRange.end;
    var a = s;
    var l = [];
    for (; a.valueOf() < o.valueOf();) {
      var _s34 = n.add(a, Ac),
          _o27 = {
            start: e.skipHiddenDays(a),
            end: e.skipHiddenDays(_s34, -1, !0)
          };
      var _c1 = _l({
        currentRange: _o27,
        snapToWeek: !0,
        fixedWeekCount: r,
        dateEnv: n
      });
      _c1 = {
        start: e.skipHiddenDays(_c1.start),
        end: e.skipHiddenDays(_c1.end, -1, !0)
      };
      var _d0 = t.activeRange ? rr(t.activeRange, i ? _c1 : _o27) : null;
      l.push({
        currentDate: t.currentDate,
        isValid: t.isValid,
        validRange: t.validRange,
        renderRange: _c1,
        activeRange: _d0,
        currentRange: _o27,
        currentRangeUnit: "month",
        isRangeAllDay: !0,
        dateIncrement: t.dateIncrement,
        slotMinTime: t.slotMaxTime,
        slotMaxTime: t.slotMinTime
      }), a = _s34;
    }
    return l;
  }

  var wc = an({
        year: "numeric",
        month: "long"
      }),
      Cc = an({
        month: "long"
      });

  function Rc(e, t) {
    return e || (t[0].currentRange.start.getUTCFullYear() !== t[t.length - 1].currentRange.start.getUTCFullYear() ? wc : Cc);
  }

  var xc = {
    multiMonthTitleFormat: an,
    multiMonthMaxColumns: Number,
    multiMonthMinWidth: Number
  };
  xe(".fc .fc-multimonth{border:1px solid var(--fc-border-color);display:flex;flex-wrap:wrap;overflow-x:hidden;overflow-y:auto}.fc .fc-multimonth-title{font-size:1.2em;font-weight:700;padding:1em 0;text-align:center}.fc .fc-multimonth-daygrid{background:var(--fc-page-bg-color)}.fc .fc-multimonth-daygrid-table,.fc .fc-multimonth-header-table{table-layout:fixed;width:100%}.fc .fc-multimonth-daygrid-table{border-top-style:hidden!important}.fc .fc-multimonth-singlecol .fc-multimonth{position:relative}.fc .fc-multimonth-singlecol .fc-multimonth-header{background:var(--fc-page-bg-color);position:relative;top:0;z-index:2}.fc .fc-multimonth-singlecol .fc-multimonth-daygrid{position:relative;z-index:1}.fc .fc-multimonth-singlecol .fc-multimonth-daygrid-table,.fc .fc-multimonth-singlecol .fc-multimonth-header-table{border-left-style:hidden;border-right-style:hidden}.fc .fc-multimonth-singlecol .fc-multimonth-month:last-child .fc-multimonth-daygrid-table{border-bottom-style:hidden}.fc .fc-multimonth-multicol{line-height:1}.fc .fc-multimonth-multicol .fc-multimonth-month{padding:0 1.2em 1.2em}.fc .fc-multimonth-multicol .fc-daygrid-more-link{border:1px solid var(--fc-event-border-color);display:block;float:none;padding:1px}.fc .fc-multimonth-compact{line-height:1}.fc .fc-multimonth-compact .fc-multimonth-daygrid-table,.fc .fc-multimonth-compact .fc-multimonth-header-table{font-size:.9em}.fc-media-screen .fc-multimonth-singlecol .fc-multimonth-header{position:sticky}.fc-media-print .fc-multimonth{overflow:visible}");
  var _c = Oo({
    name: "@fullcalendar/multimonth",
    initialView: "multiMonthYear",
    optionRefiners: xc,
    views: {
      multiMonth: {
        component: /*#__PURE__*/function (_ls11) {
          function component() {
            var _this80;
            _this80 = _ls11.apply(this, arguments) || this, _this80.splitDateProfileByMonth = Gt(Dc), _this80.buildMonthFormat = Gt(Rc), _this80.scrollElRef = {
              current: null
            }, _this80.firstMonthElRef = {
              current: null
            }, _this80.needsScrollReset = !1, _this80.handleSizing = function (e) {
              e && _this80.updateSize();
            };
            return _this80;
          }

          _inheritsLoose(component, _ls11);
          var _proto102 = component.prototype;
          _proto102.render = function render() {
            var _this81 = this;
            var e = this.context,
                t = this.props,
                n = this.state,
                r = e.options,
                i = n.clientWidth,
                s = n.clientHeight,
                o = n.monthHPadding || 0,
                a = Math.min(null != i ? Math.floor(i / (r.multiMonthMinWidth + o)) : 1, r.multiMonthMaxColumns) || 1,
                l = 100 / a + "%",
                c = null == i ? null : i / a - o,
                d = null != i && 1 === a,
                u = this.splitDateProfileByMonth(e.dateProfileGenerator, t.dateProfile, e.dateEnv, !d && r.fixedWeekCount, r.showNonCurrentDates),
                h = this.buildMonthFormat(r.multiMonthTitleFormat, u),
                f = ["fc-multimonth", d ? "fc-multimonth-singlecol" : "fc-multimonth-multicol", null != c && c < 400 ? "fc-multimonth-compact" : "", t.isHeightAuto ? "" : "fc-scroller"];
            return p(Kn, {
              elRef: this.scrollElRef,
              elClasses: f,
              viewSpec: e.viewSpec
            }, u.map(function (e, n) {
              var r = Wt(e.currentRange.start);
              return p(Sc, Object.assign({}, t, {
                key: r,
                isoDateStr: r,
                elRef: 0 === n ? _this81.firstMonthElRef : void 0,
                titleFormat: h,
                dateProfile: e,
                width: l,
                tableWidth: c,
                clientWidth: i,
                clientHeight: s
              }));
            }));
          };
          _proto102.componentDidMount = function componentDidMount() {
            this.updateSize(), this.context.addResizeHandler(this.handleSizing), this.requestScrollReset();
          };
          _proto102.componentDidUpdate = function componentDidUpdate(e) {
            Cn(e, this.props) || this.handleSizing(!1), e.dateProfile !== this.props.dateProfile ? this.requestScrollReset() : this.flushScrollReset();
          };
          _proto102.componentWillUnmount = function componentWillUnmount() {
            this.context.removeResizeHandler(this.handleSizing);
          };
          _proto102.updateSize = function updateSize() {
            var e = this.scrollElRef.current,
                t = this.firstMonthElRef.current;
            e && this.setState({
              clientWidth: e.clientWidth,
              clientHeight: e.clientHeight
            }), t && e && null == this.state.monthHPadding && this.setState({
              monthHPadding: e.clientWidth - t.firstChild.offsetWidth
            });
          };
          _proto102.requestScrollReset = function requestScrollReset() {
            this.needsScrollReset = !0, this.flushScrollReset();
          };
          _proto102.flushScrollReset = function flushScrollReset() {
            if (this.needsScrollReset && null != this.state.monthHPadding) {
              var _e112 = this.props.dateProfile.currentDate,
                  _t69 = this.scrollElRef.current,
                  _n70 = _t69.querySelector("[data-date=\"" + Wt(_e112) + "\"]");
              _t69.scrollTop = _n70.getBoundingClientRect().top - this.firstMonthElRef.current.getBoundingClientRect().top, this.needsScrollReset = !1;
            }
          };
          _proto102.shouldComponentUpdate = function shouldComponentUpdate() {
            return !0;
          };
          return component;
        }(ls),
        dateProfileGeneratorClass: xl,
        multiMonthMinWidth: 350,
        multiMonthMaxColumns: 3
      },
      multiMonthYear: {
        type: "multiMonth",
        duration: {
          years: 1
        },
        fixedWeekCount: !0,
        showNonCurrentDates: !1
      }
    }
  });
  return aa.push(Ka, Tl, uc, Ec, _c), e.Calendar = /*#__PURE__*/function (_Ni) {
    function _class6(e, t) {
      var _this82;
      if (t === void 0) {
        t = {};
      }
      _this82 = _Ni.call(this) || this, _this82.isRendering = !1, _this82.isRendered = !1, _this82.currentClassNames = [], _this82.customContentRenderId = 0, _this82.handleAction = function (e) {
        switch (e.type) {
          case "SET_EVENT_DRAG":
          case "SET_EVENT_RESIZE":
            _this82.renderRunner.tryDrain();
        }
      }, _this82.handleData = function (e) {
        _this82.currentData = e, _this82.renderRunner.request(e.calendarOptions.rerenderDelay);
      }, _this82.handleRenderRequest = function () {
        if (_this82.isRendering) {
          _this82.isRendered = !0;
          var _assertThisInitialize9 = _assertThisInitialized(_this82),
              _e113 = _assertThisInitialize9.currentData;
          Bn(function () {
            U(p(_i, {
              options: _e113.calendarOptions,
              theme: _e113.theme,
              emitter: _e113.emitter
            }, function (t, n, r, i) {
              return _this82.setClassNames(t), _this82.setHeight(n), p(Xn.Provider, {
                value: _this82.customContentRenderId
              }, p(xa, Object.assign({
                isHeightAuto: r,
                forPrint: i
              }, _e113)));
            }), _this82.el);
          });
        } else _this82.isRendered && (_this82.isRendered = !1, U(null, _this82.el), _this82.setClassNames([]), _this82.setHeight(""));
      }, function (e) {
        e.isConnected && e.getRootNode && _e(e.getRootNode());
      }(e), _this82.el = e, _this82.renderRunner = new Me(_this82.handleRenderRequest), new ua({
        optionOverrides: t,
        calendarApi: _assertThisInitialized(_this82),
        onAction: _this82.handleAction,
        onData: _this82.handleData
      });
      return _this82;
    }

    _inheritsLoose(_class6, _Ni);
    var _proto103 = _class6.prototype;
    _proto103.render = function render() {
      var e = this.isRendering;
      e ? this.customContentRenderId += 1 : this.isRendering = !0, this.renderRunner.request(), e && this.updateSize();
    };
    _proto103.destroy = function destroy() {
      this.isRendering && (this.isRendering = !1, this.renderRunner.request());
    };
    _proto103.updateSize = function updateSize() {
      var _this83 = this;
      Bn(function () {
        _Ni.prototype.updateSize.call(_this83);
      });
    };
    _proto103.batchRendering = function batchRendering(e) {
      this.renderRunner.pause("batchRendering"), e(), this.renderRunner.resume("batchRendering");
    };
    _proto103.pauseRendering = function pauseRendering() {
      this.renderRunner.pause("pauseRendering");
    };
    _proto103.resumeRendering = function resumeRendering() {
      this.renderRunner.resume("pauseRendering", !0);
    };
    _proto103.resetOptions = function resetOptions(e, t) {
      this.currentDataManager.resetOptions(e, t);
    };
    _proto103.setClassNames = function setClassNames(e) {
      if (!St(e, this.currentClassNames)) {
        var _t70 = this.el.classList;
        for (var _iterator83 = _createForOfIteratorHelperLoose(this.currentClassNames), _step83; !(_step83 = _iterator83()).done;) {
          var _e114 = _step83.value;
          _t70.remove(_e114);
        }
        for (var _iterator84 = _createForOfIteratorHelperLoose(e), _step84; !(_step84 = _iterator84()).done;) {
          var _n71 = _step84.value;
          _t70.add(_n71);
        }
        this.currentClassNames = e;
      }
    };
    _proto103.setHeight = function setHeight(e) {
      je(this.el, "height", e);
    };
    return _class6;
  }(Ni), e.Draggable = /*#__PURE__*/function () {
    function _class7(e, t) {
      var _this84 = this;
      if (t === void 0) {
        t = {};
      }
      this.handlePointerDown = function (e) {
        var t = _this84.dragging,
            _this84$settings = _this84.settings,
            n = _this84$settings.minDistance,
            r = _this84$settings.longPressDelay;
        t.minDistance = null != n ? n : e.isTouch ? 0 : cn.eventDragMinDistance, t.delay = e.isTouch ? null != r ? r : cn.longPressDelay : 0;
      }, this.handleDragStart = function (e) {
        e.isTouch && _this84.dragging.delay && e.subjectEl.classList.contains("fc-event") && _this84.dragging.mirror.getMirrorEl().classList.add("fc-event-selected");
      }, this.settings = t;
      var n = this.dragging = new Wa(e);
      n.touchScrollAllowed = !1, null != t.itemSelector && (n.pointer.selector = t.itemSelector), null != t.appendTo && (n.mirror.parentNode = t.appendTo), n.emitter.on("pointerdown", this.handlePointerDown), n.emitter.on("dragstart", this.handleDragStart), new $a(n, t.eventData);
    }

    var _proto104 = _class7.prototype;
    _proto104.destroy = function destroy() {
      this.dragging.destroy();
    };
    return _class7;
  }(), e.Internal = Co, e.JsonRequestError = wi, e.Preact = Ro, e.ThirdPartyDraggable = /*#__PURE__*/function () {
    function _class8(e, t) {
      var n = document;
      e === document || e instanceof Element ? (n = e, t = t || {}) : t = e || {};
      var r = this.dragging = new Ja(n);
      "string" == typeof t.itemSelector ? r.pointer.selector = t.itemSelector : n === document && (r.pointer.selector = "[data-event]"), "string" == typeof t.mirrorSelector && (r.mirrorSelector = t.mirrorSelector), new $a(r, t.eventData).hitDragging.disablePointCheck = !0;
    }

    var _proto105 = _class8.prototype;
    _proto105.destroy = function destroy() {
      this.dragging.destroy();
    };
    return _class8;
  }(), e.createPlugin = Oo, e.formatDate = function (e, t) {
    if (t === void 0) {
      t = {};
    }
    var n = ka(t),
        r = an(t),
        i = n.createMarkerMeta(e);
    return i ? n.format(i.marker, r, {
      forcedTzo: i.forcedTzo
    }) : "";
  }, e.formatRange = function (e, t, n) {
    var r = ka("object" == typeof n && n ? n : {}),
        i = an(n),
        s = r.createMarkerMeta(e),
        o = r.createMarkerMeta(t);
    return s && o ? r.formatRange(s.marker, o.marker, i, {
      forcedStartTzo: s.forcedTzo,
      forcedEndTzo: o.forcedTzo,
      isEndExclusive: n.isEndExclusive,
      defaultSeparator: cn.defaultRangeSeparator
    }) : "";
  }, e.globalLocales = xo, e.globalPlugins = aa, e.sliceEvents = function (e, t) {
    return ni(e.eventStore, e.eventUiBases, e.dateProfile.activeRange, t ? e.nextDayThreshold : null).fg;
  }, e.version = "6.1.19", Object.defineProperty(e, "__esModule", {
    value: !0
  }), e;
}({});