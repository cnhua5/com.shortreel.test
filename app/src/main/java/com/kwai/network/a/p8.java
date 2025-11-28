package com.kwai.network.a;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public class p8<K, V> extends LinkedHashMap<K, V> {
    public final long a;

    public p8(long j) {
        super(((int) Math.ceil(j / 0.75f)) + 1, 0.75f, true);
        this.a = j;
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<K, V> entry) {
        return ((long) size()) > this.a;
    }
}
