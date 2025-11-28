package com.kwai.network.a;

import androidx.annotation.Nullable;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public class rj<K, V> extends LinkedHashMap<K, V> {
    public int a;

    public rj(int i) {
        super(0, 0.75f, true);
        this.a = i;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    @Nullable
    public V put(K k, V v) {
        return v == null ? remove(k) : (V) super.put(k, v);
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<K, V> entry) {
        return size() > this.a;
    }
}
