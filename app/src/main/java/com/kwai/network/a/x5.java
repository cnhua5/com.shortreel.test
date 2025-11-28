package com.kwai.network.a;

import androidx.annotation.Nullable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public class x5 {
    public static final Map<String, Object> a = new ConcurrentHashMap();

    @Nullable
    public static <T> T a(@Nullable String str, @Nullable Class<T> cls) {
        if (str == null || cls == null) {
            return null;
        }
        Map<String, Object> map = a;
        if (!map.containsKey(str)) {
            return null;
        }
        synchronized (x5.class) {
            try {
                T t = (T) map.remove(str);
                if (t == null || t.getClass() != cls) {
                    return null;
                }
                return t;
            } finally {
            }
        }
    }

    public static <T> void a(@Nullable T t) {
        if (t != null) {
            String str = "" + t.hashCode();
            Map<String, Object> map = a;
            if (map.containsKey(str)) {
                return;
            }
            synchronized (x5.class) {
                map.put(str, t);
            }
        }
    }
}
