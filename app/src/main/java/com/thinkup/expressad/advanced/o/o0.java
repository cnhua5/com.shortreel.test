package com.thinkup.expressad.advanced.o;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public final class o0 {
    private static Map<String, Boolean> o = new HashMap();

    public static boolean m(String str) {
        if (o.containsKey(str)) {
            return o.get(str).booleanValue();
        }
        return false;
    }

    public static void n(String str) {
        o.remove(str);
    }

    public static void o(String str) {
        o.put(str, Boolean.TRUE);
    }

    private static void o() {
        o.clear();
    }
}
