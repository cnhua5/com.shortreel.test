package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO;
import io.reactivex.rxjava3.core.O0OOoO0OOo;
import io.reactivex.rxjava3.core.O0o00O0o00;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p119Oo0oOOo0oO.InterfaceC1197oOooooOooo;
import p119Oo0oOOo0oO.oOoOoOoO;

/* renamed from: io.reactivex.rxjava3.internal.operators.flowable.O0oo0ŴO0oo0ဉŴ */
/* loaded from: classes8.dex */
public final class C5906O0oo0O0oo0 extends AbstractC5910oOooooOooo {

    /* renamed from: O00ooťO00ooӂť */
    public final AbstractC5888OOoOOOoO f15511O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final boolean f15512O0O0oO0O0o;

    /* renamed from: io.reactivex.rxjava3.internal.operators.flowable.O0oo0ŴO0oo0ဉŴ$oOooOęoOooOၑę */
    public static final class oOooOoOooO extends AtomicReference implements O0o00O0o00, oOoOoOoO, Runnable {
        private static final long serialVersionUID = 8094547886072529208L;
        final InterfaceC1197oOooooOooo downstream;
        final boolean nonScheduledRequests;
        p119Oo0oOOo0oO.oOooOoOooO source;
        final AbstractC5888OOoOOOoO.oOoOoOoO worker;
        final AtomicReference<oOoOoOoO> upstream = new AtomicReference<>();
        final AtomicLong requested = new AtomicLong();

        /* renamed from: io.reactivex.rxjava3.internal.operators.flowable.O0oo0ŴO0oo0ဉŴ$oOooOęoOooOၑę$oOooOęoOooOၑę */
        public static final class RunnableC0660oOooOoOooO implements Runnable {

            /* renamed from: O000oŠO000o͗Š */
            public final long f15513O000oO000o;

            /* renamed from: oOOooşoOOooವş */
            public final oOoOoOoO f15514oOOoooOOoo;

            public RunnableC0660oOooOoOooO(oOoOoOoO oooooooo, long j) {
                this.f15514oOOoooOOoo = oooooooo;
                this.f15513O000oO000o = j;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f15514oOOoooOOoo.request(this.f15513O000oO000o);
            }
        }

        public oOooOoOooO(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo, AbstractC5888OOoOOOoO.oOoOoOoO oooooooo, p119Oo0oOOo0oO.oOooOoOooO oooooooooo, boolean z) {
            this.downstream = interfaceC1197oOooooOooo;
            this.worker = oooooooo;
            this.source = oooooooooo;
            this.nonScheduledRequests = !z;
        }

        @Override // p119Oo0oOOo0oO.oOoOoOoO
        public void cancel() {
            p114Oo0OOo0O.oOoOoOoO.m2544oOooOoOooO(this.upstream);
            this.worker.dispose();
        }

        /* renamed from: oOooOęoOooOၑę */
        public void m13862oOooOoOooO(long j, oOoOoOoO oooooooo) {
            if (this.nonScheduledRequests || Thread.currentThread() == get()) {
                oooooooo.request(j);
            } else {
                this.worker.schedule(new RunnableC0660oOooOoOooO(oooooooo, j));
            }
        }

        @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
        public void onComplete() {
            this.downstream.onComplete();
            this.worker.dispose();
        }

        @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
        public void onError(Throwable th) {
            this.downstream.onError(th);
            this.worker.dispose();
        }

        @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
        public void onNext(Object obj) {
            this.downstream.onNext(obj);
        }

        @Override // io.reactivex.rxjava3.core.O0o00O0o00, p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
        public void onSubscribe(oOoOoOoO oooooooo) {
            if (p114Oo0OOo0O.oOoOoOoO.m2539O000oO000o(this.upstream, oooooooo)) {
                long andSet = this.requested.getAndSet(0L);
                if (andSet != 0) {
                    m13862oOooOoOooO(andSet, oooooooo);
                }
            }
        }

        @Override // p119Oo0oOOo0oO.oOoOoOoO
        public void request(long j) {
            if (p114Oo0OOo0O.oOoOoOoO.m2540O00ooO00oo(j)) {
                oOoOoOoO oooooooo = this.upstream.get();
                if (oooooooo != null) {
                    m13862oOooOoOooO(j, oooooooo);
                    return;
                }
                io.reactivex.rxjava3.internal.util.oOoOoOoO.m13954oOooOoOooO(this.requested, j);
                oOoOoOoO oooooooo2 = this.upstream.get();
                if (oooooooo2 != null) {
                    long andSet = this.requested.getAndSet(0L);
                    if (andSet != 0) {
                        m13862oOooOoOooO(andSet, oooooooo2);
                    }
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            lazySet(Thread.currentThread());
            p119Oo0oOOo0oO.oOooOoOooO oooooooooo = this.source;
            this.source = null;
            oooooooooo.subscribe(this);
        }
    }

    public C5906O0oo0O0oo0(O0OOoO0OOo o0OOoO0OOo, AbstractC5888OOoOOOoO abstractC5888OOoOOOoO, boolean z) {
        super(o0OOoO0OOo);
        this.f15511O00ooO00oo = abstractC5888OOoOOOoO;
        this.f15512O0O0oO0O0o = z;
    }

    @Override // io.reactivex.rxjava3.core.O0OOoO0OOo
    /* renamed from: OOoOŽOOoOࣗŽ */
    public void mo13793OOoOOOoO(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
        AbstractC5888OOoOOOoO.oOoOoOoO ooooooooCreateWorker = this.f15511O00ooO00oo.createWorker();
        oOooOoOooO oooooooooo = new oOooOoOooO(interfaceC1197oOooooOooo, ooooooooCreateWorker, this.f15535O000oO000o, this.f15512O0O0oO0O0o);
        interfaceC1197oOooooOooo.onSubscribe(oooooooooo);
        ooooooooCreateWorker.schedule(oooooooooo);
    }
}
