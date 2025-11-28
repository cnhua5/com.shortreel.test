package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.core.util.oOOoooOOoo;

/* renamed from: com.fasterxml.jackson.databind.cfg.O0oOOŲO0oOOࢲŲ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public enum EnumC4721O0oOOO0oOO implements oOOoooOOoo {
    READ_ENUM_KEYS_USING_INDEX(false),
    WRITE_ENUMS_TO_LOWERCASE(false);

    private final boolean _enabledByDefault;
    private final int _mask = 1 << ordinal();

    EnumC4721O0oOOO0oOO(boolean z) {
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
