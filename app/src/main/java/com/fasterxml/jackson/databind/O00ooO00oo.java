package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.databind.cfg.O0o00O0o00;
import com.fasterxml.jackson.databind.deser.O000oO000o;
import com.fasterxml.jackson.databind.util.O0O0oO0O0o;
import java.io.Serializable;
import java.util.Objects;

/* renamed from: com.fasterxml.jackson.databind.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class O00ooO00oo extends oOOoooOOoo implements Serializable {
    private static final long serialVersionUID = 1;
    protected final O000oO000o _cache;
    protected final O000oO000o _config;
    protected O0O0oO0O0o _currentType;
    protected final com.fasterxml.jackson.databind.deser.O00ooO00oo _factory;
    protected final int _featureFlags;
    protected final O0Oo0O0Oo0 _injectableValues;
    protected final com.fasterxml.jackson.core.util.O000oO000o _readCapabilities;
    protected final Class<?> _view;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public transient O0o00O0o00 f9573oOOoooOOoo;

    public O00ooO00oo(com.fasterxml.jackson.databind.deser.O00ooO00oo o00ooO00oo, O000oO000o o000oO000o) {
        Objects.requireNonNull(o00ooO00oo);
        this._factory = o00ooO00oo;
        this._cache = o000oO000o == null ? new O000oO000o() : o000oO000o;
        this._featureFlags = 0;
        this._config = null;
        this._view = null;
        this.f9573oOOoooOOoo = null;
    }
}
