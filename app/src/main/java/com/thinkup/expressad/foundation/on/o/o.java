package com.thinkup.expressad.foundation.on.o;

import java.lang.ref.Reference;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* loaded from: classes7.dex */
public abstract class o<K, V> implements oo<K, V> {
    protected static final String o = "cache";
    private final Map<K, Reference<V>> m = Collections.synchronizedMap(new HashMap());

    @Override // com.thinkup.expressad.foundation.on.o.oo
    public final V m(K k) {
        Reference<V> reference = this.m.get(k);
        if (reference != null) {
            return reference.get();
        }
        return null;
    }

    public abstract Reference<V> n(V v);

    @Override // com.thinkup.expressad.foundation.on.o.oo
    public boolean o(K k, V v) {
        this.m.put(k, n(v));
        return true;
    }

    @Override // com.thinkup.expressad.foundation.on.o.oo
    public void o(K k) {
        this.m.remove(k);
    }

    @Override // com.thinkup.expressad.foundation.on.o.oo
    public void m() {
        this.m.clear();
    }

    @Override // com.thinkup.expressad.foundation.on.o.oo
    public final Collection<K> o() {
        HashSet hashSet;
        synchronized (this.m) {
            hashSet = new HashSet(this.m.keySet());
        }
        return hashSet;
    }
}
