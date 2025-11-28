package io.reactivex.rxjava3.internal.schedulers;

import io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO;
import java.util.concurrent.ThreadFactory;

/* renamed from: io.reactivex.rxjava3.internal.schedulers.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class O0O0oO0O0o extends AbstractC5888OOoOOOoO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final O0Oo0O0Oo0 f15581O000oO000o = new O0Oo0O0Oo0("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.newthread-priority", 5).intValue())));

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final ThreadFactory f15582oOOoooOOoo;

    public O0O0oO0O0o() {
        this(f15581O000oO000o);
    }

    @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO
    public AbstractC5888OOoOOOoO.oOoOoOoO createWorker() {
        return new O0OOoO0OOo(this.f15582oOOoooOOoo);
    }

    public O0O0oO0O0o(ThreadFactory threadFactory) {
        this.f15582oOOoooOOoo = threadFactory;
    }
}
