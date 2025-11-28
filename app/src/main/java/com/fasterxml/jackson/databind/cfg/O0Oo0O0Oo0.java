package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.annotation.O000oO000o;
import com.fasterxml.jackson.databind.introspect.InterfaceC4736O0oo0O0oo0;
import java.io.Serializable;
import java.util.Map;

/* renamed from: com.fasterxml.jackson.databind.cfg.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes4.dex */
public class O0Oo0O0Oo0 implements Serializable {
    private static final long serialVersionUID = 1;
    protected O000oO000o _defaultInclusion;
    protected Boolean _defaultLeniency;
    protected Boolean _defaultMergeable;
    protected com.fasterxml.jackson.annotation.O0Oo0O0Oo0 _defaultSetterInfo;
    protected Map<Class<?>, Object> _overrides;
    protected InterfaceC4736O0oo0O0oo0 _visibilityChecker;

    public O0Oo0O0Oo0() {
        this(null, O000oO000o.m8026oOooOoOooO(), com.fasterxml.jackson.annotation.O0Oo0O0Oo0.m8028oOooooOooo(), InterfaceC4736O0oo0O0oo0.oOooOoOooO.m8123oOooOoOooO(), null, null);
    }

    public O0Oo0O0Oo0(Map map, O000oO000o o000oO000o, com.fasterxml.jackson.annotation.O0Oo0O0Oo0 o0Oo0O0Oo0, InterfaceC4736O0oo0O0oo0 interfaceC4736O0oo0O0oo0, Boolean bool, Boolean bool2) {
        this._overrides = map;
        this._defaultInclusion = o000oO000o;
        this._defaultSetterInfo = o0Oo0O0Oo0;
        this._visibilityChecker = interfaceC4736O0oo0O0oo0;
        this._defaultMergeable = bool;
        this._defaultLeniency = bool2;
    }
}
