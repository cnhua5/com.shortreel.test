package com.google.protobuf;

/* renamed from: com.google.protobuf.O0o0OŮO0o0OࢎŮ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5369O0o0OO0o0O {
    private static final AbstractC5368O0OooO0Ooo LITE_SCHEMA = new O0o00O0o00();
    private static final AbstractC5368O0OooO0Ooo FULL_SCHEMA = loadSchemaForFullRuntime();

    public static AbstractC5368O0OooO0Ooo full() {
        AbstractC5368O0OooO0Ooo abstractC5368O0OooO0Ooo = FULL_SCHEMA;
        if (abstractC5368O0OooO0Ooo != null) {
            return abstractC5368O0OooO0Ooo;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    public static AbstractC5368O0OooO0Ooo lite() {
        return LITE_SCHEMA;
    }

    private static AbstractC5368O0OooO0Ooo loadSchemaForFullRuntime() {
        try {
            return (AbstractC5368O0OooO0Ooo) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
