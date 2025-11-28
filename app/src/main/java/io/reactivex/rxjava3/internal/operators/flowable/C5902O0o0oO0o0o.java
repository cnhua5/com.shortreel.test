package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.core.O0o00O0o00;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.operators.O000oO000o;
import io.reactivex.rxjava3.operators.O0O0oO0O0o;
import io.reactivex.rxjava3.operators.O0OOoO0OOo;
import java.util.concurrent.atomic.AtomicLong;
import p079OOOoOOOo.InterfaceC1097oOooOoOooO;
import p079OOOoOOOo.oOOoooOOoo;
import p119Oo0oOOo0oO.InterfaceC1197oOooooOooo;
import p119Oo0oOOo0oO.oOoOoOoO;

/* renamed from: io.reactivex.rxjava3.internal.operators.flowable.O0o0oůO0o0oͻů */
/* loaded from: classes8.dex */
public final class C5902O0o0oO0o0o extends AbstractC5910oOooooOooo {

    /* renamed from: O00ooťO00ooӂť */
    public final int f15504O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final boolean f15505O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final boolean f15506O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final InterfaceC1097oOooOoOooO f15507O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public final oOOoooOOoo f15508O0OooO0Ooo;

    /* renamed from: io.reactivex.rxjava3.internal.operators.flowable.O0o0oůO0o0oͻů$oOooOęoOooOၑę */
    public static final class oOooOoOooO extends p114Oo0OOo0O.oOooOoOooO implements O0o00O0o00 {
        private static final long serialVersionUID = -2514538129242366402L;
        volatile boolean cancelled;
        final boolean delayError;
        volatile boolean done;
        final InterfaceC1197oOooooOooo downstream;
        Throwable error;
        final oOOoooOOoo onDropped;
        final InterfaceC1097oOooOoOooO onOverflow;
        boolean outputFused;
        final O000oO000o queue;
        final AtomicLong requested = new AtomicLong();
        oOoOoOoO upstream;

        public oOooOoOooO(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo, int i, boolean z, boolean z2, InterfaceC1097oOooOoOooO interfaceC1097oOooOoOooO, oOOoooOOoo oooooooooo) {
            this.downstream = interfaceC1197oOooooOooo;
            this.onOverflow = interfaceC1097oOooOoOooO;
            this.delayError = z2;
            this.onDropped = oooooooooo;
            this.queue = z ? new O0OOoO0OOo(i) : new O0O0oO0O0o(i);
        }

        @Override // p119Oo0oOOo0oO.oOoOoOoO
        public void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.upstream.cancel();
            if (this.outputFused || getAndIncrement() != 0) {
                return;
            }
            this.queue.clear();
        }

        @Override // io.reactivex.rxjava3.operators.O00ooO00oo
        public void clear() {
            this.queue.clear();
        }

        @Override // io.reactivex.rxjava3.operators.O00ooO00oo
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        /* renamed from: oOOooşoOOooವş */
        public void m13860oOOoooOOoo() {
            if (getAndIncrement() == 0) {
                O000oO000o o000oO000o = this.queue;
                InterfaceC1197oOooooOooo interfaceC1197oOooooOooo = this.downstream;
                int iAddAndGet = 1;
                while (!m13861oOoOoOoO(this.done, o000oO000o.isEmpty(), interfaceC1197oOooooOooo)) {
                    long j = this.requested.get();
                    long j2 = 0;
                    while (j2 != j) {
                        boolean z = this.done;
                        Object objPoll = o000oO000o.poll();
                        boolean z2 = objPoll == null;
                        if (m13861oOoOoOoO(z, z2, interfaceC1197oOooooOooo)) {
                            return;
                        }
                        if (z2) {
                            break;
                        }
                        interfaceC1197oOooooOooo.onNext(objPoll);
                        j2++;
                    }
                    if (j2 == j && m13861oOoOoOoO(this.done, o000oO000o.isEmpty(), interfaceC1197oOooooOooo)) {
                        return;
                    }
                    if (j2 != 0 && j != Long.MAX_VALUE) {
                        this.requested.addAndGet(-j2);
                    }
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        /* renamed from: oOoOŞoOoO๓Ş */
        public boolean m13861oOoOoOoO(boolean z, boolean z2, InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
            if (this.cancelled) {
                this.queue.clear();
                return true;
            }
            if (!z) {
                return false;
            }
            if (this.delayError) {
                if (!z2) {
                    return false;
                }
                Throwable th = this.error;
                if (th != null) {
                    interfaceC1197oOooooOooo.onError(th);
                } else {
                    interfaceC1197oOooooOooo.onComplete();
                }
                return true;
            }
            Throwable th2 = this.error;
            if (th2 != null) {
                this.queue.clear();
                interfaceC1197oOooooOooo.onError(th2);
                return true;
            }
            if (!z2) {
                return false;
            }
            interfaceC1197oOooooOooo.onComplete();
            return true;
        }

        @Override // io.reactivex.rxjava3.operators.oOoOoOoO
        /* renamed from: oOooOęoOooOၑę */
        public int mo1892oOooOoOooO(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }

        @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
        public void onComplete() {
            this.done = true;
            if (this.outputFused) {
                this.downstream.onComplete();
            } else {
                m13860oOOoooOOoo();
            }
        }

        @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
        public void onError(Throwable th) {
            this.error = th;
            this.done = true;
            if (this.outputFused) {
                this.downstream.onError(th);
            } else {
                m13860oOOoooOOoo();
            }
        }

        @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
        public void onNext(Object obj) {
            if (this.queue.offer(obj)) {
                if (this.outputFused) {
                    this.downstream.onNext(null);
                    return;
                } else {
                    m13860oOOoooOOoo();
                    return;
                }
            }
            this.upstream.cancel();
            MissingBackpressureException missingBackpressureException = new MissingBackpressureException("Buffer is full");
            try {
                this.onOverflow.run();
                this.onDropped.accept(obj);
            } catch (Throwable th) {
                p322ooOoooOo.oOooOoOooO.m19025oOooooOooo(th);
                missingBackpressureException.initCause(th);
            }
            onError(missingBackpressureException);
        }

        @Override // io.reactivex.rxjava3.core.O0o00O0o00, p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
        public void onSubscribe(oOoOoOoO oooooooo) {
            if (p114Oo0OOo0O.oOoOoOoO.m2541O0O0oO0O0o(this.upstream, oooooooo)) {
                this.upstream = oooooooo;
                this.downstream.onSubscribe(this);
                oooooooo.request(Long.MAX_VALUE);
            }
        }

        @Override // io.reactivex.rxjava3.operators.O00ooO00oo
        public Object poll() {
            return this.queue.poll();
        }

        @Override // p119Oo0oOOo0oO.oOoOoOoO
        public void request(long j) {
            if (this.outputFused || !p114Oo0OOo0O.oOoOoOoO.m2540O00ooO00oo(j)) {
                return;
            }
            io.reactivex.rxjava3.internal.util.oOoOoOoO.m13954oOooOoOooO(this.requested, j);
            m13860oOOoooOOoo();
        }
    }

    public C5902O0o0oO0o0o(io.reactivex.rxjava3.core.O0OOoO0OOo o0OOoO0OOo, int i, boolean z, boolean z2, InterfaceC1097oOooOoOooO interfaceC1097oOooOoOooO, oOOoooOOoo oooooooooo) {
        super(o0OOoO0OOo);
        this.f15504O00ooO00oo = i;
        this.f15505O0O0oO0O0o = z;
        this.f15506O0OOoO0OOo = z2;
        this.f15507O0Oo0O0Oo0 = interfaceC1097oOooOoOooO;
        this.f15508O0OooO0Ooo = oooooooooo;
    }

    @Override // io.reactivex.rxjava3.core.O0OOoO0OOo
    /* renamed from: OOoOŽOOoOࣗŽ */
    public void mo13793OOoOOOoO(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
        this.f15535O000oO000o.m13792OOo0OOo0(new oOooOoOooO(interfaceC1197oOooooOooo, this.f15504O00ooO00oo, this.f15505O0O0oO0O0o, this.f15506O0OOoO0OOo, this.f15507O0Oo0O0Oo0, this.f15508O0OooO0Ooo));
    }
}
