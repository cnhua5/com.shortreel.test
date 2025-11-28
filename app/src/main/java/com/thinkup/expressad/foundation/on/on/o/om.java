package com.thinkup.expressad.foundation.on.on.o;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public final class om {
    private Map<String, String> o = new HashMap();

    private Object m(String str) {
        return this.o.get(str);
    }

    private void n(String str) {
        if (this.o == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.o.remove(str);
    }

    public final void o(String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        try {
            if (!(obj instanceof String)) {
                this.o.put(str, String.valueOf(obj));
            } else {
                if (TextUtils.isEmpty((String) obj)) {
                    return;
                }
                this.o.put(str, (String) obj);
            }
        } catch (Exception unused) {
        }
    }

    private boolean o(String str) {
        return this.o.containsKey(str);
    }

    public final Map<String, String> o() {
        return this.o;
    }

    private void o(om omVar) {
        Map<String, String> map;
        Map<String, String> map2;
        if (omVar == null || (map = omVar.o) == null || (map2 = this.o) == null) {
            return;
        }
        map2.putAll(map);
    }

    private void o(Map map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        this.o.putAll(map);
    }
}
