package com.fasterxml.jackson.databind.introspect;

import java.io.Serializable;

/* renamed from: com.fasterxml.jackson.databind.introspect.O0o0oůO0o0oͻů, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C4732O0o0oO0o0o extends AbstractC4737oOooOoOooO implements Serializable {
    private static final long serialVersionUID = 1;
    protected final InterfaceC4731O0o0OO0o0O _baseNameValidator;
    protected final String _getterPrefix;
    protected final String _isGetterPrefix;
    protected final String _setterPrefix;
    protected final String _withPrefix;

    public C4732O0o0oO0o0o() {
        this("set", "with", "get", "is", null);
    }

    public C4732O0o0oO0o0o(String str, String str2, String str3, String str4, InterfaceC4731O0o0OO0o0O interfaceC4731O0o0OO0o0O) {
        this._setterPrefix = str;
        this._withPrefix = str2;
        this._getterPrefix = str3;
        this._isGetterPrefix = str4;
    }
}
