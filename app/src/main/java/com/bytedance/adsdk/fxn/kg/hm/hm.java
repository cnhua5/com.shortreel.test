package com.bytedance.adsdk.fxn.kg.hm;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public enum hm implements rb {
    LEFT_PAREN("("),
    RIGHT_PAREN(")"),
    LEFT_BRACKET("["),
    RIGHT_BRACKET("]"),
    COMMA(",");

    private static final Map<String, hm> bh;

    /* renamed from: sg, reason: collision with root package name */
    private final String f19863sg;

    static {
        HashMap map = new HashMap(128);
        bh = map;
        for (hm hmVar : map.values()) {
            bh.put(hmVar.fxn(), hmVar);
        }
    }

    hm(String str) {
        this.f19863sg = str;
    }

    public static boolean fxn(rb rbVar) {
        return rbVar instanceof hm;
    }

    public String fxn() {
        return this.f19863sg;
    }
}
