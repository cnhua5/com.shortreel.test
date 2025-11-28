package com.thinkup.expressad.video.dynview.o0;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class o<K, V> extends HashMap<K, V> {
    private ReferenceQueue<V> o = new ReferenceQueue<>();
    private HashMap<K, o<K, V>.C0594o<K, V>> m = new HashMap<>();

    /* renamed from: com.thinkup.expressad.video.dynview.o0.o$o, reason: collision with other inner class name */
    public class C0594o<K, V> extends SoftReference<V> {
        K o;

        public C0594o(K k, V v, ReferenceQueue referenceQueue) {
            super(v, referenceQueue);
            this.o = k;
        }
    }

    private void o() {
        while (true) {
            C0594o c0594o = (C0594o) this.o.poll();
            if (c0594o == null) {
                return;
            } else {
                this.m.remove(c0594o.o);
            }
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        o();
        return this.m.containsKey(obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        o();
        o<K, V>.C0594o<K, V> c0594o = this.m.get(obj);
        if (c0594o == null) {
            return null;
        }
        return c0594o.get();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final V put(K k, V v) {
        o();
        o<K, V>.C0594o<K, V> c0594oPut = this.m.put(k, new C0594o<>(k, v, this.o));
        if (c0594oPut == null) {
            return null;
        }
        return c0594oPut.get();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        o();
        o<K, V>.C0594o<K, V> c0594oRemove = this.m.remove(obj);
        if (c0594oRemove == null) {
            return null;
        }
        return c0594oRemove.get();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final int size() {
        o();
        return this.m.size();
    }
}
