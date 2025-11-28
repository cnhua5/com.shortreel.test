package androidx.camera.featurecombinationquery;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* renamed from: androidx.camera.featurecombinationquery.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes.dex */
public abstract /* synthetic */ class oOoOoOoO {
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ Map m4613oOooOoOooO(Map map) {
        HashMap map2 = new HashMap(map.size());
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Objects.requireNonNull(key);
            Object value = entry.getValue();
            Objects.requireNonNull(value);
            map2.put(key, value);
        }
        return Collections.unmodifiableMap(map2);
    }
}
