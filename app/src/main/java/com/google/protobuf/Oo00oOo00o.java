package com.google.protobuf;

/* renamed from: com.google.protobuf.Oo00oƀOo00oરƀ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class Oo00oOo00o {
    private static final OOo0OOo0 FULL_SCHEMA = loadSchemaForFullRuntime();
    private static final OOo0OOo0 LITE_SCHEMA = new C5378OOoOOOoO();

    public static OOo0OOo0 full() {
        return FULL_SCHEMA;
    }

    public static OOo0OOo0 lite() {
        return LITE_SCHEMA;
    }

    private static OOo0OOo0 loadSchemaForFullRuntime() {
        try {
            return (OOo0OOo0) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
