package com.applovin.impl;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public class s0 {
    public static int c = -100;
    public static int d = -200;
    public static int e = -300;
    private final int a;
    private final String b;

    public s0(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public String toString() {
        return "AppLovinConsentFlowErrorImpl{code=" + this.a + ", message='" + this.b + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
