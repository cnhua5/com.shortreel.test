package com.tramini.plugin.o.m0;

import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class o0 {
    public static JSONObject o;

    private static void o(String str) {
        try {
            o = new JSONObject(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
