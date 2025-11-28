package com.thinkup.basead.exoplayer.mm.o;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class mn {
    private final Map<String, Object> o = new HashMap();
    private final List<String> m = new ArrayList();

    public final Map<String, Object> m() {
        HashMap map = new HashMap(this.o);
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                entry.setValue(Arrays.copyOf(bArr, bArr.length));
            }
        }
        return Collections.unmodifiableMap(map);
    }

    public final mn o(String str, String str2) {
        return o(str, (Object) str2);
    }

    public final mn o(String str, long j) {
        return o(str, Long.valueOf(j));
    }

    private mn o(String str, byte[] bArr) {
        return o(str, (Object) Arrays.copyOf(bArr, bArr.length));
    }

    public final mn o(String str) {
        this.m.add(str);
        this.o.remove(str);
        return this;
    }

    public final List<String> o() {
        return Collections.unmodifiableList(new ArrayList(this.m));
    }

    private mn o(String str, Object obj) {
        this.o.put((String) com.thinkup.basead.exoplayer.mn.o.o(str), com.thinkup.basead.exoplayer.mn.o.o(obj));
        this.m.remove(str);
        return this;
    }
}
