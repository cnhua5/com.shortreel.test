package com.kwai.network.a;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes6.dex */
public class hc {
    public final fc a;
    public Executor b;
    public Executor c;
    public Executor d;
    public final Map<Integer, String> e = Collections.synchronizedMap(new HashMap());
    public final Map<String, ReentrantLock> f = new WeakHashMap();
    public final AtomicBoolean g = new AtomicBoolean(false);
    public final AtomicBoolean h = new AtomicBoolean(false);
    public final AtomicBoolean i = new AtomicBoolean(false);
    public final Object j = new Object();

    public hc(fc fcVar) {
        this.a = fcVar;
        this.b = fcVar.g;
        this.c = fcVar.h;
        this.d = fcVar.i;
    }

    public final void a() {
        if (!this.a.j && ((ExecutorService) this.b).isShutdown()) {
            fc fcVar = this.a;
            this.b = aa.a(fcVar.l, fcVar.m, fcVar.n);
        }
        if (this.a.k || !((ExecutorService) this.c).isShutdown()) {
            return;
        }
        fc fcVar2 = this.a;
        this.c = aa.a(fcVar2.l, fcVar2.m, fcVar2.n);
    }
}
