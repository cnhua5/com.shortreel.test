package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.databind.cfg.O0O0oO0O0o;

/* renamed from: com.fasterxml.jackson.databind.O0oOoųO0oOoৈų, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public enum EnumC4711O0oOoO0oOo implements O0O0oO0O0o {
    USE_ANNOTATIONS(true),
    USE_GETTERS_AS_SETTERS(true),
    PROPAGATE_TRANSIENT_MARKER(false),
    AUTO_DETECT_CREATORS(true),
    AUTO_DETECT_FIELDS(true),
    AUTO_DETECT_GETTERS(true),
    AUTO_DETECT_IS_GETTERS(true),
    AUTO_DETECT_SETTERS(true),
    REQUIRE_SETTERS_FOR_GETTERS(false),
    ALLOW_FINAL_FIELDS_AS_MUTATORS(true),
    INFER_PROPERTY_MUTATORS(true),
    INFER_CREATOR_FROM_CONSTRUCTOR_PROPERTIES(true),
    ALLOW_VOID_VALUED_PROPERTIES(false),
    CAN_OVERRIDE_ACCESS_MODIFIERS(true),
    OVERRIDE_PUBLIC_ACCESS_MODIFIERS(true),
    INVERSE_READ_WRITE_ACCESS(false),
    USE_STATIC_TYPING(false),
    USE_BASE_TYPE_AS_DEFAULT_IMPL(false),
    INFER_BUILDER_TYPE_BINDINGS(true),
    REQUIRE_TYPE_ID_FOR_SUBTYPES(true),
    DEFAULT_VIEW_INCLUSION(true),
    SORT_PROPERTIES_ALPHABETICALLY(false),
    SORT_CREATOR_PROPERTIES_FIRST(true),
    SORT_CREATOR_PROPERTIES_BY_DECLARATION_ORDER(false),
    ACCEPT_CASE_INSENSITIVE_PROPERTIES(false),
    ACCEPT_CASE_INSENSITIVE_ENUMS(false),
    ACCEPT_CASE_INSENSITIVE_VALUES(false),
    USE_WRAPPER_NAME_AS_PROPERTY_NAME(false),
    USE_STD_BEAN_NAMING(false),
    ALLOW_EXPLICIT_PROPERTY_RENAMING(false),
    ALLOW_IS_GETTERS_FOR_NON_BOOLEAN(false),
    ALLOW_COERCION_OF_SCALARS(true),
    IGNORE_DUPLICATE_MODULE_REGISTRATIONS(true),
    IGNORE_MERGE_FOR_UNMERGEABLE(true),
    BLOCK_UNSAFE_POLYMORPHIC_BASE_TYPES(false),
    APPLY_DEFAULT_VALUES(true),
    REQUIRE_HANDLERS_FOR_JAVA8_OPTIONALS(true),
    REQUIRE_HANDLERS_FOR_JAVA8_TIMES(true);

    private final boolean _defaultState;
    private final long _mask = 1 << ordinal();

    EnumC4711O0oOoO0oOo(boolean z) {
        this._defaultState = z;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static long m8099oOooooOooo() {
        long jM8100oOOoooOOoo = 0;
        for (EnumC4711O0oOoO0oOo enumC4711O0oOoO0oOo : values()) {
            if (enumC4711O0oOoO0oOo.mo8096oOooOoOooO()) {
                jM8100oOOoooOOoo |= enumC4711O0oOoO0oOo.m8100oOOoooOOoo();
            }
        }
        return jM8100oOOoooOOoo;
    }

    @Override // com.fasterxml.jackson.databind.cfg.O0O0oO0O0o
    public int getMask() {
        return (int) this._mask;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public long m8100oOOoooOOoo() {
        return this._mask;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean m8101oOoOoOoO(long j) {
        return (j & this._mask) != 0;
    }

    @Override // com.fasterxml.jackson.databind.cfg.O0O0oO0O0o
    /* renamed from: oOooOęoOooOၑę */
    public boolean mo8096oOooOoOooO() {
        return this._defaultState;
    }
}
