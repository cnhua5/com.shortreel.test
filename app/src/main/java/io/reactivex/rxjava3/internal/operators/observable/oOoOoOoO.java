package io.reactivex.rxjava3.internal.operators.observable;

import androidx.camera.view.AbstractC1783O0oooO0ooo;
import io.reactivex.rxjava3.core.AbstractC5886O0oo0O0oo0;
import io.reactivex.rxjava3.core.InterfaceC5883O0oO0O0oO0;
import io.reactivex.rxjava3.core.InterfaceC5885O0oOoO0oOo;
import io.reactivex.rxjava3.core.OOOoOOOo;
import io.reactivex.rxjava3.core.OOo0OOo0;
import io.reactivex.rxjava3.internal.util.C5933oOooooOooo;
import io.reactivex.rxjava3.operators.O0OOoO0OOo;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p070OOOOoOOOOo.C1086oOooooOooo;
import p079OOOoOOOo.O000oO000o;
import p091OOoOOOoO.EnumC1125oOooooOooo;

/* renamed from: io.reactivex.rxjava3.internal.operators.observable.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes8.dex */
public final class oOoOoOoO extends AbstractC5913oOooOoOooO {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final boolean f15550oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final O000oO000o f15551oOooooOooo;

    /* renamed from: io.reactivex.rxjava3.internal.operators.observable.oOoOŞoOoO๓Ş$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO extends AtomicInteger implements OOo0OOo0, p070OOOOoOOOOo.oOoOoOoO {
        private static final long serialVersionUID = 8600231336733376951L;
        volatile boolean cancelled;
        final boolean delayErrors;
        final OOo0OOo0 downstream;
        final O000oO000o mapper;
        p070OOOOoOOOOo.oOoOoOoO upstream;
        final C1086oOooooOooo set = new C1086oOooooOooo();
        final C5933oOooooOooo errors = new C5933oOooooOooo();
        final AtomicInteger active = new AtomicInteger(1);
        final AtomicReference<O0OOoO0OOo> queue = new AtomicReference<>();

        /* renamed from: io.reactivex.rxjava3.internal.operators.observable.oOoOŞoOoO๓Ş$oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
        public final class C0666oOooOoOooO extends AtomicReference implements InterfaceC5883O0oO0O0oO0, p070OOOOoOOOOo.oOoOoOoO {
            private static final long serialVersionUID = -502562646270949838L;

            public C0666oOooOoOooO() {
            }

            @Override // p070OOOOoOOOOo.oOoOoOoO
            public void dispose() {
                EnumC1125oOooooOooo.m1898oOooOoOooO(this);
            }

            @Override // p070OOOOoOOOOo.oOoOoOoO
            public boolean isDisposed() {
                return EnumC1125oOooooOooo.m1899oOooooOooo((p070OOOOoOOOOo.oOoOoOoO) get());
            }

            @Override // io.reactivex.rxjava3.core.InterfaceC5883O0oO0O0oO0
            public void onComplete() {
                oOooOoOooO.this.m13882O0OOoO0OOo(this);
            }

            @Override // io.reactivex.rxjava3.core.InterfaceC5883O0oO0O0oO0
            public void onError(Throwable th) {
                oOooOoOooO.this.m13883O0Oo0O0Oo0(this, th);
            }

            @Override // io.reactivex.rxjava3.core.InterfaceC5883O0oO0O0oO0
            public void onSubscribe(p070OOOOoOOOOo.oOoOoOoO oooooooo) {
                EnumC1125oOooooOooo.m1895O0Oo0O0Oo0(this, oooooooo);
            }

            @Override // io.reactivex.rxjava3.core.InterfaceC5883O0oO0O0oO0
            public void onSuccess(Object obj) {
                oOooOoOooO.this.m13884O0OooO0Ooo(this, obj);
            }
        }

        public oOooOoOooO(OOo0OOo0 oOo0OOo0, O000oO000o o000oO000o, boolean z) {
            this.downstream = oOo0OOo0;
            this.mapper = o000oO000o;
            this.delayErrors = z;
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public O0OOoO0OOo m13881O0O0oO0O0o() {
            O0OOoO0OOo o0OOoO0OOo = this.queue.get();
            if (o0OOoO0OOo != null) {
                return o0OOoO0OOo;
            }
            O0OOoO0OOo o0OOoO0OOo2 = new O0OOoO0OOo(AbstractC5886O0oo0O0oo0.m13809oOooooOooo());
            return AbstractC1783O0oooO0ooo.m4742oOooOoOooO(this.queue, null, o0OOoO0OOo2) ? o0OOoO0OOo2 : this.queue.get();
        }

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public void m13882O0OOoO0OOo(C0666oOooOoOooO c0666oOooOoOooO) {
            this.set.mo1520oOooooOooo(c0666oOooOoOooO);
            if (get() == 0) {
                if (compareAndSet(0, 1)) {
                    boolean z = this.active.decrementAndGet() == 0;
                    O0OOoO0OOo o0OOoO0OOo = this.queue.get();
                    if (z && (o0OOoO0OOo == null || o0OOoO0OOo.isEmpty())) {
                        this.errors.m13960O00ooO00oo(this.downstream);
                        return;
                    } else {
                        if (decrementAndGet() == 0) {
                            return;
                        }
                        m13885oOoOoOoO();
                        return;
                    }
                }
            }
            this.active.decrementAndGet();
            m13887oOooooOooo();
        }

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public void m13883O0Oo0O0Oo0(C0666oOooOoOooO c0666oOooOoOooO, Throwable th) {
            this.set.mo1520oOooooOooo(c0666oOooOoOooO);
            if (this.errors.m13962oOoOoOoO(th)) {
                if (!this.delayErrors) {
                    this.upstream.dispose();
                    this.set.dispose();
                }
                this.active.decrementAndGet();
                m13887oOooooOooo();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0042  */
        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m13884O0OooO0Ooo(io.reactivex.rxjava3.internal.operators.observable.oOoOoOoO.oOooOoOooO.C0666oOooOoOooO r3, java.lang.Object r4) {
            /*
                r2 = this;
                OOOOoΊOOOOoඋΊ.oOoooĚoOoooюĚ r0 = r2.set
                r0.mo1520oOooooOooo(r3)
                int r3 = r2.get()
                if (r3 != 0) goto L42
                r3 = 0
                r0 = 1
                boolean r1 = r2.compareAndSet(r3, r0)
                if (r1 == 0) goto L42
                io.reactivex.rxjava3.core.OOo0ŻOOo0૭Ż r1 = r2.downstream
                r1.onNext(r4)
                java.util.concurrent.atomic.AtomicInteger r4 = r2.active
                int r4 = r4.decrementAndGet()
                if (r4 != 0) goto L21
                r3 = r0
            L21:
                java.util.concurrent.atomic.AtomicReference<io.reactivex.rxjava3.operators.O0OOoŨO0OOoચŨ> r4 = r2.queue
                java.lang.Object r4 = r4.get()
                io.reactivex.rxjava3.operators.O0OOoŨO0OOoચŨ r4 = (io.reactivex.rxjava3.operators.O0OOoO0OOo) r4
                if (r3 == 0) goto L3b
                if (r4 == 0) goto L33
                boolean r3 = r4.isEmpty()
                if (r3 == 0) goto L3b
            L33:
                io.reactivex.rxjava3.internal.util.oOoooĚoOoooюĚ r3 = r2.errors
                io.reactivex.rxjava3.core.OOo0ŻOOo0૭Ż r4 = r2.downstream
                r3.m13960O00ooO00oo(r4)
                return
            L3b:
                int r3 = r2.decrementAndGet()
                if (r3 != 0) goto L57
                goto L56
            L42:
                io.reactivex.rxjava3.operators.O0OOoŨO0OOoચŨ r3 = r2.m13881O0O0oO0O0o()
                monitor-enter(r3)
                r3.offer(r4)     // Catch: java.lang.Throwable -> L5b
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L5b
                java.util.concurrent.atomic.AtomicInteger r3 = r2.active
                r3.decrementAndGet()
                int r3 = r2.getAndIncrement()
                if (r3 == 0) goto L57
            L56:
                return
            L57:
                r2.m13885oOoOoOoO()
                return
            L5b:
                r4 = move-exception
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L5b
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.rxjava3.internal.operators.observable.oOoOoOoO.oOooOoOooO.m13884O0OooO0Ooo(io.reactivex.rxjava3.internal.operators.observable.oOoOŞoOoO๓Ş$oOooOęoOooOၑę$oOooOęoOooOၑę, java.lang.Object):void");
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public void dispose() {
            this.cancelled = true;
            this.upstream.dispose();
            this.set.dispose();
            this.errors.m13961oOOoooOOoo();
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public boolean isDisposed() {
            return this.cancelled;
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public void m13885oOoOoOoO() {
            OOo0OOo0 oOo0OOo0 = this.downstream;
            AtomicInteger atomicInteger = this.active;
            AtomicReference<O0OOoO0OOo> atomicReference = this.queue;
            int iAddAndGet = 1;
            while (!this.cancelled) {
                if (!this.delayErrors && ((Throwable) this.errors.get()) != null) {
                    m13886oOooOoOooO();
                    this.errors.m13960O00ooO00oo(oOo0OOo0);
                    return;
                }
                boolean z = atomicInteger.get() == 0;
                O0OOoO0OOo o0OOoO0OOo = atomicReference.get();
                Object objPoll = o0OOoO0OOo != null ? o0OOoO0OOo.poll() : null;
                boolean z2 = objPoll == null;
                if (z && z2) {
                    this.errors.m13960O00ooO00oo(oOo0OOo0);
                    return;
                } else if (z2) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    oOo0OOo0.onNext(objPoll);
                }
            }
            m13886oOooOoOooO();
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void m13886oOooOoOooO() {
            O0OOoO0OOo o0OOoO0OOo = this.queue.get();
            if (o0OOoO0OOo != null) {
                o0OOoO0OOo.clear();
            }
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public void m13887oOooooOooo() {
            if (getAndIncrement() == 0) {
                m13885oOoOoOoO();
            }
        }

        @Override // io.reactivex.rxjava3.core.OOo0OOo0
        public void onComplete() {
            this.active.decrementAndGet();
            m13887oOooooOooo();
        }

        @Override // io.reactivex.rxjava3.core.OOo0OOo0
        public void onError(Throwable th) {
            this.active.decrementAndGet();
            if (this.errors.m13962oOoOoOoO(th)) {
                if (!this.delayErrors) {
                    this.set.dispose();
                }
                m13887oOooooOooo();
            }
        }

        @Override // io.reactivex.rxjava3.core.OOo0OOo0
        public void onNext(Object obj) {
            try {
                Object objApply = this.mapper.apply(obj);
                Objects.requireNonNull(objApply, "The mapper returned a null MaybeSource");
                InterfaceC5885O0oOoO0oOo interfaceC5885O0oOoO0oOo = (InterfaceC5885O0oOoO0oOo) objApply;
                this.active.getAndIncrement();
                C0666oOooOoOooO c0666oOooOoOooO = new C0666oOooOoOooO();
                if (this.cancelled || !this.set.mo1518oOoOoOoO(c0666oOooOoOooO)) {
                    return;
                }
                interfaceC5885O0oOoO0oOo.mo13802oOooOoOooO(c0666oOooOoOooO);
            } catch (Throwable th) {
                p322ooOoooOo.oOooOoOooO.m19025oOooooOooo(th);
                this.upstream.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.rxjava3.core.OOo0OOo0
        public void onSubscribe(p070OOOOoOOOOo.oOoOoOoO oooooooo) {
            if (EnumC1125oOooooOooo.m1896O0OooO0Ooo(this.upstream, oooooooo)) {
                this.upstream = oooooooo;
                this.downstream.onSubscribe(this);
            }
        }
    }

    public oOoOoOoO(OOOoOOOo oOOoOOOo, O000oO000o o000oO000o, boolean z) {
        super(oOOoOOOo);
        this.f15551oOooooOooo = o000oO000o;
        this.f15550oOoOoOoO = z;
    }

    @Override // io.reactivex.rxjava3.core.AbstractC5886O0oo0O0oo0
    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public void mo13815O0o0OO0o0O(OOo0OOo0 oOo0OOo0) {
        this.f15552oOooOoOooO.mo13820oOooOoOooO(new oOooOoOooO(oOo0OOo0, this.f15551oOooooOooo, this.f15550oOoOoOoO));
    }
}
