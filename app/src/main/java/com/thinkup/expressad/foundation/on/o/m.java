package com.thinkup.expressad.foundation.on.o;

import android.util.Log;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes7.dex */
public abstract class m<K, V> extends o<K, V> {
    private static final int m = 16;
    private static final int n = 16777216;
    private final int o0;
    private final List<V> om = Collections.synchronizedList(new LinkedList());
    private final AtomicInteger oo = new AtomicInteger();

    private m(int i) {
        this.o0 = i;
        if (i > 16777216) {
            Log.w("cache", String.format("You set too large memory cache size (more than %1$d Mb)", 16));
        }
    }

    private int oo() {
        return this.o0;
    }

    @Override // com.thinkup.expressad.foundation.on.o.o, com.thinkup.expressad.foundation.on.o.oo
    public final void m() {
        this.om.clear();
        this.oo.set(0);
        super.m();
    }

    public abstract int n();

    @Override // com.thinkup.expressad.foundation.on.o.o, com.thinkup.expressad.foundation.on.o.oo
    public final boolean o(K k, V v) {
        boolean z;
        int iN = n();
        int i = this.o0;
        int iAddAndGet = this.oo.get();
        if (iN < i) {
            while (iAddAndGet + iN > i) {
                if (this.om.remove(o0())) {
                    iAddAndGet = this.oo.addAndGet(-n());
                }
            }
            this.om.add(v);
            this.oo.addAndGet(iN);
            z = true;
        } else {
            z = false;
        }
        super.o(k, v);
        return z;
    }

    public abstract V o0();

    @Override // com.thinkup.expressad.foundation.on.o.o, com.thinkup.expressad.foundation.on.o.oo
    public final void o(K k) {
        Object objM = super.m(k);
        if (objM != null && this.om.remove(objM)) {
            this.oo.addAndGet(-n());
        }
        super.o(k);
    }
}
