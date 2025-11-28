package com.thinkup.expressad.foundation.on.om.om;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes7.dex */
public final class n {
    public final byte[] m;
    public final Map<String, String> n;
    public final int o;
    public final List<com.thinkup.expressad.foundation.on.om.n.n> o0;

    public n(int i, byte[] bArr, List<com.thinkup.expressad.foundation.on.om.n.n> list) {
        this(i, bArr, o(list), list);
    }

    private static Map<String, String> o(List<com.thinkup.expressad.foundation.on.om.n.n> list) {
        if (list == null) {
            return null;
        }
        if (list.isEmpty()) {
            return Collections.EMPTY_MAP;
        }
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (com.thinkup.expressad.foundation.on.om.n.n nVar : list) {
            treeMap.put(nVar.o(), nVar.m());
        }
        return treeMap;
    }

    private n(int i, byte[] bArr, Map<String, String> map, List<com.thinkup.expressad.foundation.on.om.n.n> list) {
        this.o = i;
        this.m = bArr;
        this.n = map;
        if (list == null) {
            this.o0 = null;
        } else {
            this.o0 = Collections.unmodifiableList(list);
        }
    }
}
