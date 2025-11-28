package com.google.protobuf;

/* renamed from: com.google.protobuf.OoOO0ƏOoOO0ҞƏ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class OoOO0OoOO0 {
    private static final InterfaceC5381OoO0oOoO0o FULL_SCHEMA = loadSchemaForFullRuntime();
    private static final InterfaceC5381OoO0oOoO0o LITE_SCHEMA = new OoO0OOoO0O();

    public static InterfaceC5381OoO0oOoO0o full() {
        return FULL_SCHEMA;
    }

    public static InterfaceC5381OoO0oOoO0o lite() {
        return LITE_SCHEMA;
    }

    private static InterfaceC5381OoO0oOoO0o loadSchemaForFullRuntime() {
        try {
            return (InterfaceC5381OoO0oOoO0o) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
