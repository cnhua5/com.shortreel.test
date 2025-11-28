package com.fasterxml.jackson.databind.cfg;

import java.io.Serializable;

/* renamed from: com.fasterxml.jackson.databind.cfg.O0OooūO0Oooېū, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4717O0OooO0Ooo implements Serializable {
    private static final long serialVersionUID = 1;
    protected final boolean _allowJDKTypeCtors;
    protected final boolean _requireCtorAnnotation;
    protected final oOooOoOooO _singleArgMode;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final C4717O0OooO0Ooo f9703oOOoooOOoo = new C4717O0OooO0Ooo(oOooOoOooO.HEURISTIC);

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final C4717O0OooO0Ooo f9700O000oO000o = new C4717O0OooO0Ooo(oOooOoOooO.PROPERTIES);

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final C4717O0OooO0Ooo f9701O00ooO00oo = new C4717O0OooO0Ooo(oOooOoOooO.DELEGATING);

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final C4717O0OooO0Ooo f9702O0O0oO0O0o = new C4717O0OooO0Ooo(oOooOoOooO.REQUIRE_MODE);

    /* renamed from: com.fasterxml.jackson.databind.cfg.O0OooūO0Oooېū$oOooOęoOooOၑę, reason: invalid class name */
    public enum oOooOoOooO {
        DELEGATING,
        PROPERTIES,
        HEURISTIC,
        REQUIRE_MODE
    }

    public C4717O0OooO0Ooo(oOooOoOooO oooooooooo, boolean z, boolean z2) {
        this._singleArgMode = oooooooooo;
        this._requireCtorAnnotation = z;
        this._allowJDKTypeCtors = z2;
    }

    public C4717O0OooO0Ooo(oOooOoOooO oooooooooo) {
        this(oooooooooo, false, false);
    }
}
