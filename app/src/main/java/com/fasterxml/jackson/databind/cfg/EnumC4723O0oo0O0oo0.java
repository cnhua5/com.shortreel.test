package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.core.util.oOOoooOOoo;

/* renamed from: com.fasterxml.jackson.databind.cfg.O0oo0ŴO0oo0ဉŴ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public enum EnumC4723O0oo0O0oo0 implements oOOoooOOoo {
    READ_NULL_PROPERTIES(true),
    WRITE_NULL_PROPERTIES(true),
    WRITE_PROPERTIES_SORTED(false),
    STRIP_TRAILING_BIGDECIMAL_ZEROES(true),
    FAIL_ON_NAN_TO_BIG_DECIMAL_COERCION(false),
    USE_BIG_DECIMAL_FOR_FLOATS(false);

    private final boolean _enabledByDefault;
    private final int _mask = 1 << ordinal();

    EnumC4723O0oo0O0oo0(boolean z) {
        this._enabledByDefault = z;
    }

    @Override // com.fasterxml.jackson.core.util.oOOoooOOoo
    public int getMask() {
        return this._mask;
    }

    @Override // com.fasterxml.jackson.core.util.oOOoooOOoo
    /* renamed from: oOooOęoOooOၑę */
    public boolean mo8072oOooOoOooO() {
        return this._enabledByDefault;
    }
}
