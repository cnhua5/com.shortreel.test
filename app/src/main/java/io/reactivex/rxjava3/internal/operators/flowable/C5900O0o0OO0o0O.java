package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO;
import io.reactivex.rxjava3.core.O0OOoO0OOo;
import io.reactivex.rxjava3.core.O0o00O0o00;
import io.reactivex.rxjava3.exceptions.QueueOverflowException;
import io.reactivex.rxjava3.operators.InterfaceC5934oOooOoOooO;
import io.reactivex.rxjava3.operators.O00ooO00oo;
import io.reactivex.rxjava3.operators.O0O0oO0O0o;
import io.reactivex.rxjava3.operators.oOOoooOOoo;
import java.util.concurrent.atomic.AtomicLong;
import p119Oo0oOOo0oO.InterfaceC1197oOooooOooo;

/* renamed from: io.reactivex.rxjava3.internal.operators.flowable.O0o0OŮO0o0OࢎŮ */
/* loaded from: classes8.dex */
public final class C5900O0o0OO0o0O extends AbstractC5910oOooooOooo {

    /* renamed from: O00ooťO00ooӂť */
    public final AbstractC5888OOoOOOoO f15501O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final boolean f15502O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final int f15503O0OOoO0OOo;

    /* renamed from: io.reactivex.rxjava3.internal.operators.flowable.O0o0OŮO0o0OࢎŮ$oOoOŞoOoO๓Ş */
    public static final class oOoOoOoO extends oOooOoOooO {
        private static final long serialVersionUID = -4547113800637756442L;
        final InterfaceC1197oOooooOooo downstream;

        public oOoOoOoO(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo, AbstractC5888OOoOOOoO.oOoOoOoO oooooooo, boolean z, int i) {
            super(oooooooo, z, i);
            this.downstream = interfaceC1197oOooooOooo;
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.C5900O0o0OO0o0O.oOooOoOooO
        /* renamed from: O000oŠO000o͗Š */
        public void mo13855O000oO000o() {
            int iAddAndGet = 1;
            while (!this.cancelled) {
                boolean z = this.done;
                this.downstream.onNext(null);
                if (z) {
                    this.cancelled = true;
                    Throwable th = this.error;
                    if (th != null) {
                        this.downstream.onError(th);
                    } else {
                        this.downstream.onComplete();
                    }
                    this.worker.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.C5900O0o0OO0o0O.oOooOoOooO
        /* renamed from: O00ooťO00ooӂť */
        public void mo13856O00ooO00oo() {
            InterfaceC1197oOooooOooo interfaceC1197oOooooOooo = this.downstream;
            O00ooO00oo o00ooO00oo = this.queue;
            long j = this.produced;
            int iAddAndGet = 1;
            do {
                long j2 = this.requested.get();
                while (j != j2) {
                    try {
                        Object objPoll = o00ooO00oo.poll();
                        if (this.cancelled) {
                            return;
                        }
                        if (objPoll == null) {
                            this.cancelled = true;
                            interfaceC1197oOooooOooo.onComplete();
                            this.worker.dispose();
                            return;
                        }
                        interfaceC1197oOooooOooo.onNext(objPoll);
                        j++;
                    } catch (Throwable th) {
                        p322ooOoooOo.oOooOoOooO.m19025oOooooOooo(th);
                        this.cancelled = true;
                        this.upstream.cancel();
                        interfaceC1197oOooooOooo.onError(th);
                        this.worker.dispose();
                        return;
                    }
                }
                if (this.cancelled) {
                    return;
                }
                if (o00ooO00oo.isEmpty()) {
                    this.cancelled = true;
                    interfaceC1197oOooooOooo.onComplete();
                    this.worker.dispose();
                    return;
                }
                this.produced = j;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.C5900O0o0OO0o0O.oOooOoOooO
        /* renamed from: oOOooşoOOooವş */
        public void mo13857oOOoooOOoo() {
            InterfaceC1197oOooooOooo interfaceC1197oOooooOooo = this.downstream;
            O00ooO00oo o00ooO00oo = this.queue;
            long j = this.produced;
            int iAddAndGet = 1;
            while (true) {
                long jAddAndGet = this.requested.get();
                while (j != jAddAndGet) {
                    boolean z = this.done;
                    try {
                        Object objPoll = o00ooO00oo.poll();
                        boolean z2 = objPoll == null;
                        if (m13859oOoOoOoO(z, z2, interfaceC1197oOooooOooo)) {
                            return;
                        }
                        if (z2) {
                            break;
                        }
                        interfaceC1197oOooooOooo.onNext(objPoll);
                        j++;
                        if (j == this.limit) {
                            if (jAddAndGet != Long.MAX_VALUE) {
                                jAddAndGet = this.requested.addAndGet(-j);
                            }
                            this.upstream.request(j);
                            j = 0;
                        }
                    } catch (Throwable th) {
                        p322ooOoooOo.oOooOoOooO.m19025oOooooOooo(th);
                        this.cancelled = true;
                        this.upstream.cancel();
                        o00ooO00oo.clear();
                        interfaceC1197oOooooOooo.onError(th);
                        this.worker.dispose();
                        return;
                    }
                }
                if (j == jAddAndGet && m13859oOoOoOoO(this.done, o00ooO00oo.isEmpty(), interfaceC1197oOooooOooo)) {
                    return;
                }
                int i = get();
                if (iAddAndGet == i) {
                    this.produced = j;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i;
                }
            }
        }

        @Override // io.reactivex.rxjava3.core.O0o00O0o00, p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
        public void onSubscribe(p119Oo0oOOo0oO.oOoOoOoO oooooooo) {
            if (p114Oo0OOo0O.oOoOoOoO.m2541O0O0oO0O0o(this.upstream, oooooooo)) {
                this.upstream = oooooooo;
                if (oooooooo instanceof oOOoooOOoo) {
                    oOOoooOOoo oooooooooo = (oOOoooOOoo) oooooooo;
                    int iMo1892oOooOoOooO = oooooooooo.mo1892oOooOoOooO(7);
                    if (iMo1892oOooOoOooO == 1) {
                        this.sourceMode = 1;
                        this.queue = oooooooooo;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                    if (iMo1892oOooOoOooO == 2) {
                        this.sourceMode = 2;
                        this.queue = oooooooooo;
                        this.downstream.onSubscribe(this);
                        oooooooo.request(this.prefetch);
                        return;
                    }
                }
                this.queue = new O0O0oO0O0o(this.prefetch);
                this.downstream.onSubscribe(this);
                oooooooo.request(this.prefetch);
            }
        }

        @Override // io.reactivex.rxjava3.operators.O00ooO00oo
        public Object poll() {
            Object objPoll = this.queue.poll();
            if (objPoll != null && this.sourceMode != 1) {
                long j = this.produced + 1;
                if (j == this.limit) {
                    this.produced = 0L;
                    this.upstream.request(j);
                    return objPoll;
                }
                this.produced = j;
            }
            return objPoll;
        }
    }

    /* renamed from: io.reactivex.rxjava3.internal.operators.flowable.O0o0OŮO0o0OࢎŮ$oOooOęoOooOၑę */
    public static abstract class oOooOoOooO extends p114Oo0OOo0O.oOooOoOooO implements O0o00O0o00, Runnable {
        private static final long serialVersionUID = -8241002408341274697L;
        volatile boolean cancelled;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        final int limit;
        boolean outputFused;
        final int prefetch;
        long produced;
        O00ooO00oo queue;
        final AtomicLong requested = new AtomicLong();
        int sourceMode;
        p119Oo0oOOo0oO.oOoOoOoO upstream;
        final AbstractC5888OOoOOOoO.oOoOoOoO worker;

        public oOooOoOooO(AbstractC5888OOoOOOoO.oOoOoOoO oooooooo, boolean z, int i) {
            this.worker = oooooooo;
            this.delayError = z;
            this.prefetch = i;
            this.limit = i - (i >> 2);
        }

        /* renamed from: O000oŠO000o͗Š */
        public abstract void mo13855O000oO000o();

        /* renamed from: O00ooťO00ooӂť */
        public abstract void mo13856O00ooO00oo();

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public final void m13858O0O0oO0O0o() {
            if (getAndIncrement() != 0) {
                return;
            }
            this.worker.schedule(this);
        }

        @Override // p119Oo0oOOo0oO.oOoOoOoO
        public final void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.upstream.cancel();
            this.worker.dispose();
            if (this.outputFused || getAndIncrement() != 0) {
                return;
            }
            this.queue.clear();
        }

        @Override // io.reactivex.rxjava3.operators.O00ooO00oo
        public final void clear() {
            this.queue.clear();
        }

        @Override // io.reactivex.rxjava3.operators.O00ooO00oo
        public final boolean isEmpty() {
            return this.queue.isEmpty();
        }

        /* renamed from: oOOooşoOOooವş */
        public abstract void mo13857oOOoooOOoo();

        /* renamed from: oOoOŞoOoO๓Ş */
        public final boolean m13859oOoOoOoO(boolean z, boolean z2, InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
            if (this.cancelled) {
                clear();
                return true;
            }
            if (!z) {
                return false;
            }
            if (this.delayError) {
                if (!z2) {
                    return false;
                }
                this.cancelled = true;
                Throwable th = this.error;
                if (th != null) {
                    interfaceC1197oOooooOooo.onError(th);
                } else {
                    interfaceC1197oOooooOooo.onComplete();
                }
                this.worker.dispose();
                return true;
            }
            Throwable th2 = this.error;
            if (th2 != null) {
                this.cancelled = true;
                clear();
                interfaceC1197oOooooOooo.onError(th2);
                this.worker.dispose();
                return true;
            }
            if (!z2) {
                return false;
            }
            this.cancelled = true;
            interfaceC1197oOooooOooo.onComplete();
            this.worker.dispose();
            return true;
        }

        @Override // io.reactivex.rxjava3.operators.oOoOoOoO
        /* renamed from: oOooOęoOooOၑę */
        public final int mo1892oOooOoOooO(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }

        @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
        public final void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            m13858O0O0oO0O0o();
        }

        @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
        public final void onError(Throwable th) {
            if (this.done) {
                p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(th);
                return;
            }
            this.error = th;
            this.done = true;
            m13858O0O0oO0O0o();
        }

        @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
        public final void onNext(Object obj) {
            if (this.done) {
                return;
            }
            if (this.sourceMode == 2) {
                m13858O0O0oO0O0o();
                return;
            }
            if (!this.queue.offer(obj)) {
                this.upstream.cancel();
                this.error = new QueueOverflowException();
                this.done = true;
            }
            m13858O0O0oO0O0o();
        }

        @Override // p119Oo0oOOo0oO.oOoOoOoO
        public final void request(long j) {
            if (p114Oo0OOo0O.oOoOoOoO.m2540O00ooO00oo(j)) {
                io.reactivex.rxjava3.internal.util.oOoOoOoO.m13954oOooOoOooO(this.requested, j);
                m13858O0O0oO0O0o();
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.outputFused) {
                mo13855O000oO000o();
            } else if (this.sourceMode == 1) {
                mo13856O00ooO00oo();
            } else {
                mo13857oOOoooOOoo();
            }
        }
    }

    /* renamed from: io.reactivex.rxjava3.internal.operators.flowable.O0o0OŮO0o0OࢎŮ$oOoooĚoOoooюĚ */
    public static final class C5901oOooooOooo extends oOooOoOooO {
        private static final long serialVersionUID = 644624475404284533L;
        long consumed;
        final InterfaceC5934oOooOoOooO downstream;

        public C5901oOooooOooo(InterfaceC5934oOooOoOooO interfaceC5934oOooOoOooO, AbstractC5888OOoOOOoO.oOoOoOoO oooooooo, boolean z, int i) {
            super(oooooooo, z, i);
            this.downstream = interfaceC5934oOooOoOooO;
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.C5900O0o0OO0o0O.oOooOoOooO
        /* renamed from: O000oŠO000o͗Š */
        public void mo13855O000oO000o() {
            int iAddAndGet = 1;
            while (!this.cancelled) {
                boolean z = this.done;
                this.downstream.onNext(null);
                if (z) {
                    this.cancelled = true;
                    Throwable th = this.error;
                    if (th != null) {
                        this.downstream.onError(th);
                    } else {
                        this.downstream.onComplete();
                    }
                    this.worker.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.C5900O0o0OO0o0O.oOooOoOooO
        /* renamed from: O00ooťO00ooӂť */
        public void mo13856O00ooO00oo() {
            InterfaceC5934oOooOoOooO interfaceC5934oOooOoOooO = this.downstream;
            O00ooO00oo o00ooO00oo = this.queue;
            long j = this.produced;
            int iAddAndGet = 1;
            do {
                long j2 = this.requested.get();
                while (j != j2) {
                    try {
                        Object objPoll = o00ooO00oo.poll();
                        if (this.cancelled) {
                            return;
                        }
                        if (objPoll == null) {
                            this.cancelled = true;
                            interfaceC5934oOooOoOooO.onComplete();
                            this.worker.dispose();
                            return;
                        } else if (interfaceC5934oOooOoOooO.mo13854oOooooOooo(objPoll)) {
                            j++;
                        }
                    } catch (Throwable th) {
                        p322ooOoooOo.oOooOoOooO.m19025oOooooOooo(th);
                        this.cancelled = true;
                        this.upstream.cancel();
                        interfaceC5934oOooOoOooO.onError(th);
                        this.worker.dispose();
                        return;
                    }
                }
                if (this.cancelled) {
                    return;
                }
                if (o00ooO00oo.isEmpty()) {
                    this.cancelled = true;
                    interfaceC5934oOooOoOooO.onComplete();
                    this.worker.dispose();
                    return;
                }
                this.produced = j;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.C5900O0o0OO0o0O.oOooOoOooO
        /* renamed from: oOOooşoOOooವş */
        public void mo13857oOOoooOOoo() {
            InterfaceC5934oOooOoOooO interfaceC5934oOooOoOooO = this.downstream;
            O00ooO00oo o00ooO00oo = this.queue;
            long j = this.produced;
            long j2 = this.consumed;
            int iAddAndGet = 1;
            do {
                long j3 = this.requested.get();
                while (j != j3) {
                    boolean z = this.done;
                    try {
                        Object objPoll = o00ooO00oo.poll();
                        boolean z2 = objPoll == null;
                        if (m13859oOoOoOoO(z, z2, interfaceC5934oOooOoOooO)) {
                            return;
                        }
                        if (z2) {
                            break;
                        }
                        if (interfaceC5934oOooOoOooO.mo13854oOooooOooo(objPoll)) {
                            j++;
                        }
                        j2++;
                        if (j2 == this.limit) {
                            this.upstream.request(j2);
                            j2 = 0;
                        }
                    } catch (Throwable th) {
                        p322ooOoooOo.oOooOoOooO.m19025oOooooOooo(th);
                        this.cancelled = true;
                        this.upstream.cancel();
                        o00ooO00oo.clear();
                        interfaceC5934oOooOoOooO.onError(th);
                        this.worker.dispose();
                        return;
                    }
                }
                if (j == j3 && m13859oOoOoOoO(this.done, o00ooO00oo.isEmpty(), interfaceC5934oOooOoOooO)) {
                    return;
                }
                this.produced = j;
                this.consumed = j2;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // io.reactivex.rxjava3.core.O0o00O0o00, p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
        public void onSubscribe(p119Oo0oOOo0oO.oOoOoOoO oooooooo) {
            if (p114Oo0OOo0O.oOoOoOoO.m2541O0O0oO0O0o(this.upstream, oooooooo)) {
                this.upstream = oooooooo;
                if (oooooooo instanceof oOOoooOOoo) {
                    oOOoooOOoo oooooooooo = (oOOoooOOoo) oooooooo;
                    int iMo1892oOooOoOooO = oooooooooo.mo1892oOooOoOooO(7);
                    if (iMo1892oOooOoOooO == 1) {
                        this.sourceMode = 1;
                        this.queue = oooooooooo;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                    if (iMo1892oOooOoOooO == 2) {
                        this.sourceMode = 2;
                        this.queue = oooooooooo;
                        this.downstream.onSubscribe(this);
                        oooooooo.request(this.prefetch);
                        return;
                    }
                }
                this.queue = new O0O0oO0O0o(this.prefetch);
                this.downstream.onSubscribe(this);
                oooooooo.request(this.prefetch);
            }
        }

        @Override // io.reactivex.rxjava3.operators.O00ooO00oo
        public Object poll() {
            Object objPoll = this.queue.poll();
            if (objPoll != null && this.sourceMode != 1) {
                long j = this.consumed + 1;
                if (j == this.limit) {
                    this.consumed = 0L;
                    this.upstream.request(j);
                    return objPoll;
                }
                this.consumed = j;
            }
            return objPoll;
        }
    }

    public C5900O0o0OO0o0O(O0OOoO0OOo o0OOoO0OOo, AbstractC5888OOoOOOoO abstractC5888OOoOOOoO, boolean z, int i) {
        super(o0OOoO0OOo);
        this.f15501O00ooO00oo = abstractC5888OOoOOOoO;
        this.f15502O0O0oO0O0o = z;
        this.f15503O0OOoO0OOo = i;
    }

    @Override // io.reactivex.rxjava3.core.O0OOoO0OOo
    /* renamed from: OOoOŽOOoOࣗŽ */
    public void mo13793OOoOOOoO(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
        AbstractC5888OOoOOOoO.oOoOoOoO ooooooooCreateWorker = this.f15501O00ooO00oo.createWorker();
        if (interfaceC1197oOooooOooo instanceof InterfaceC5934oOooOoOooO) {
            this.f15535O000oO000o.m13792OOo0OOo0(new C5901oOooooOooo((InterfaceC5934oOooOoOooO) interfaceC1197oOooooOooo, ooooooooCreateWorker, this.f15502O0O0oO0O0o, this.f15503O0OOoO0OOo));
        } else {
            this.f15535O000oO000o.m13792OOo0OOo0(new oOoOoOoO(interfaceC1197oOooooOooo, ooooooooCreateWorker, this.f15502O0O0oO0O0o, this.f15503O0OOoO0OOo));
        }
    }
}
