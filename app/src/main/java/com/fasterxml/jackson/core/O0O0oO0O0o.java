package com.fasterxml.jackson.core;

/* renamed from: com.fasterxml.jackson.core.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes4.dex */
public enum O0O0oO0O0o {
    AUTO_CLOSE_SOURCE(true),
    ALLOW_COMMENTS(false),
    ALLOW_YAML_COMMENTS(false),
    ALLOW_UNQUOTED_FIELD_NAMES(false),
    ALLOW_SINGLE_QUOTES(false),
    ALLOW_UNQUOTED_CONTROL_CHARS(false),
    ALLOW_RS_CONTROL_CHAR(false),
    ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER(false),
    ALLOW_NUMERIC_LEADING_ZEROS(false),
    ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS(false),
    ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS(false),
    ALLOW_TRAILING_DECIMAL_POINT_FOR_NUMBERS(false),
    ALLOW_NON_NUMERIC_NUMBERS(false),
    ALLOW_MISSING_VALUES(false),
    ALLOW_TRAILING_COMMA(false),
    STRICT_DUPLICATE_DETECTION(false),
    IGNORE_UNDEFINED(false),
    INCLUDE_SOURCE_IN_LOCATION(false),
    USE_FAST_DOUBLE_PARSER(false),
    USE_FAST_BIG_NUMBER_PARSER(false);

    private final boolean _defaultState;
    private final int _mask = 1 << ordinal();

    O0O0oO0O0o(boolean z) {
        this._defaultState = z;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static int m8039oOooOoOooO() {
        int iM8040oOoOoOoO = 0;
        for (O0O0oO0O0o o0O0oO0O0o : values()) {
            if (o0O0oO0O0o.m8041oOooooOooo()) {
                iM8040oOoOoOoO |= o0O0oO0O0o.m8040oOoOoOoO();
            }
        }
        return iM8040oOoOoOoO;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int m8040oOoOoOoO() {
        return this._mask;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public boolean m8041oOooooOooo() {
        return this._defaultState;
    }
}
