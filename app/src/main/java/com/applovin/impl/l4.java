package com.applovin.impl;

import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public class l4 {
    private final String a;
    private Map b;

    private l4(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public static l4 a(String str) {
        return a(str, null);
    }

    public String b() {
        return this.a;
    }

    public String toString() {
        return "PendingReward{result='" + this.a + "'params='" + this.b + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    public static l4 a(String str, Map map) {
        return new l4(str, map);
    }

    public Map a() {
        return this.b;
    }
}
