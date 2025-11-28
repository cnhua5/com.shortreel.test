package com.mbridge.msdk.dycreator.error;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes6.dex */
public class a {
    private int a;
    private String b;

    public a(b bVar) {
        if (bVar != null) {
            this.a = bVar.a();
            this.b = bVar.b();
        }
    }

    public String toString() {
        return "DyError{errorCode=" + this.a + AbstractJsonLexerKt.END_OBJ;
    }

    public a(int i, String str) {
        this.a = i;
        this.b = str;
    }
}
