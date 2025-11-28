package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.core.EnumC5893oOooOoOooO;
import io.reactivex.rxjava3.core.InterfaceC5880O0OooO0Ooo;
import io.reactivex.rxjava3.core.O0Oo0O0Oo0;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p119Oo0oOOo0oO.InterfaceC1197oOooooOooo;
import p124Oo0oOo0o.oOooOoOooO;

/* renamed from: io.reactivex.rxjava3.internal.operators.flowable.oOoOŞoOoO๓Ş */
/* loaded from: classes8.dex */
public final class oOoOoOoO extends io.reactivex.rxjava3.core.O0OOoO0OOo {

    /* renamed from: O000oŠO000o͗Š */
    public final InterfaceC5880O0OooO0Ooo f15532O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final EnumC5893oOooOoOooO f15533O00ooO00oo;

    /* renamed from: io.reactivex.rxjava3.internal.operators.flowable.oOoOŞoOoO๓Ş$O000oŠO000o͗Š */
    public static final class O000oO000o extends O0OOoO0OOo {
        private static final long serialVersionUID = 338953216916120960L;

        public O000oO000o(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
            super(interfaceC1197oOooooOooo);
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.oOoOoOoO.O0OOoO0OOo
        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public void mo13863O0Oo0O0Oo0() {
            onError(new MissingBackpressureException("create: Could not emit value due to lack of requests"));
        }
    }

    /* renamed from: io.reactivex.rxjava3.internal.operators.flowable.oOoOŞoOoO๓Ş$O00ooťO00ooӂť */
    public static final class O00ooO00oo extends AbstractC5908oOooooOooo {
        private static final long serialVersionUID = 4023437720691792495L;
        volatile boolean done;
        Throwable error;
        final AtomicReference<Object> queue;
        final AtomicInteger wip;

        public O00ooO00oo(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
            super(interfaceC1197oOooooOooo);
            this.queue = new AtomicReference<>();
            this.wip = new AtomicInteger();
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.oOoOoOoO.AbstractC5908oOooooOooo
        /* renamed from: O00ooťO00ooӂť */
        public void mo13864O00ooO00oo() {
            m13867O0Oo0O0Oo0();
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.oOoOoOoO.AbstractC5908oOooooOooo
        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public void mo13865O0O0oO0O0o() {
            if (this.wip.getAndIncrement() == 0) {
                this.queue.lazySet(null);
            }
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.oOoOoOoO.AbstractC5908oOooooOooo
        /* renamed from: O0OOoŨO0OOoચŨ */
        public boolean mo13866O0OOoO0OOo(Throwable th) {
            if (this.done || isCancelled()) {
                return false;
            }
            this.error = th;
            this.done = true;
            m13867O0Oo0O0Oo0();
            return true;
        }

        /* JADX WARN: Code restructure failed: missing block: B:100:0x0070, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:101:0x0071, code lost:
        
            m13870oOOoooOOoo();
         */
        /* JADX WARN: Code restructure failed: missing block: B:102:0x0074, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:104:0x0077, code lost:
        
            if (r9 == 0) goto L106;
         */
        /* JADX WARN: Code restructure failed: missing block: B:105:0x0079, code lost:
        
            io.reactivex.rxjava3.internal.util.oOoOoOoO.m13953oOoOoOoO(r17, r9);
         */
        /* JADX WARN: Code restructure failed: missing block: B:106:0x007c, code lost:
        
            r4 = r17.wip.addAndGet(-r4);
         */
        /* JADX WARN: Code restructure failed: missing block: B:87:0x0050, code lost:
        
            if (r9 != r5) goto L103;
         */
        /* JADX WARN: Code restructure failed: missing block: B:89:0x0056, code lost:
        
            if (isCancelled() == false) goto L92;
         */
        /* JADX WARN: Code restructure failed: missing block: B:90:0x0058, code lost:
        
            r2.lazySet(null);
         */
        /* JADX WARN: Code restructure failed: missing block: B:91:0x005b, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:92:0x005c, code lost:
        
            r5 = r17.done;
         */
        /* JADX WARN: Code restructure failed: missing block: B:93:0x0062, code lost:
        
            if (r2.get() != null) goto L95;
         */
        /* JADX WARN: Code restructure failed: missing block: B:94:0x0064, code lost:
        
            r12 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:95:0x0065, code lost:
        
            if (r5 == false) goto L103;
         */
        /* JADX WARN: Code restructure failed: missing block: B:96:0x0067, code lost:
        
            if (r12 == false) goto L103;
         */
        /* JADX WARN: Code restructure failed: missing block: B:97:0x0069, code lost:
        
            r1 = r17.error;
         */
        /* JADX WARN: Code restructure failed: missing block: B:98:0x006b, code lost:
        
            if (r1 == null) goto L101;
         */
        /* JADX WARN: Code restructure failed: missing block: B:99:0x006d, code lost:
        
            m13869O000oO000o(r1);
         */
        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m13867O0Oo0O0Oo0() {
            /*
                r17 = this;
                r0 = r17
                java.util.concurrent.atomic.AtomicInteger r1 = r0.wip
                int r1 = r1.getAndIncrement()
                if (r1 == 0) goto Lc
                goto L85
            Lc:
                Oo0oOΨOo0oOȖΨ.oOoooĚoOoooюĚ r1 = r0.downstream
                java.util.concurrent.atomic.AtomicReference<java.lang.Object> r2 = r0.queue
                r3 = 1
                r4 = r3
            L12:
                long r5 = r0.get()
                r7 = 0
                r9 = r7
            L19:
                int r11 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
                r12 = 0
                r13 = 0
                if (r11 == 0) goto L50
                boolean r14 = r0.isCancelled()
                if (r14 == 0) goto L29
                r2.lazySet(r13)
                return
            L29:
                boolean r14 = r0.done
                java.lang.Object r15 = r2.getAndSet(r13)
                if (r15 != 0) goto L34
                r16 = r3
                goto L36
            L34:
                r16 = r12
            L36:
                if (r14 == 0) goto L46
                if (r16 == 0) goto L46
                java.lang.Throwable r1 = r0.error
                if (r1 == 0) goto L42
                r0.m13869O000oO000o(r1)
                return
            L42:
                r0.m13870oOOoooOOoo()
                return
            L46:
                if (r16 == 0) goto L49
                goto L50
            L49:
                r1.onNext(r15)
                r11 = 1
                long r9 = r9 + r11
                goto L19
            L50:
                if (r11 != 0) goto L75
                boolean r5 = r0.isCancelled()
                if (r5 == 0) goto L5c
                r2.lazySet(r13)
                return
            L5c:
                boolean r5 = r0.done
                java.lang.Object r6 = r2.get()
                if (r6 != 0) goto L65
                r12 = r3
            L65:
                if (r5 == 0) goto L75
                if (r12 == 0) goto L75
                java.lang.Throwable r1 = r0.error
                if (r1 == 0) goto L71
                r0.m13869O000oO000o(r1)
                return
            L71:
                r0.m13870oOOoooOOoo()
                return
            L75:
                int r5 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
                if (r5 == 0) goto L7c
                io.reactivex.rxjava3.internal.util.oOoOoOoO.m13953oOoOoOoO(r0, r9)
            L7c:
                java.util.concurrent.atomic.AtomicInteger r5 = r0.wip
                int r4 = -r4
                int r4 = r5.addAndGet(r4)
                if (r4 != 0) goto L12
            L85:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.rxjava3.internal.operators.flowable.oOoOoOoO.O00ooO00oo.m13867O0Oo0O0Oo0():void");
        }

        @Override // io.reactivex.rxjava3.core.O0O0oO0O0o
        public void onNext(Object obj) {
            if (this.done || isCancelled()) {
                return;
            }
            if (obj == null) {
                onError(io.reactivex.rxjava3.internal.util.oOOoooOOoo.m13952oOooooOooo("onNext called with a null value."));
            } else {
                this.queue.set(obj);
                m13867O0Oo0O0Oo0();
            }
        }
    }

    /* renamed from: io.reactivex.rxjava3.internal.operators.flowable.oOoOŞoOoO๓Ş$O0O0oŦO0O0oࢼŦ */
    public static final class O0O0oO0O0o extends AbstractC5908oOooooOooo {
        private static final long serialVersionUID = 3776720187248809713L;

        public O0O0oO0O0o(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
            super(interfaceC1197oOooooOooo);
        }

        @Override // io.reactivex.rxjava3.core.O0O0oO0O0o
        public void onNext(Object obj) {
            long j;
            if (isCancelled()) {
                return;
            }
            if (obj == null) {
                onError(io.reactivex.rxjava3.internal.util.oOOoooOOoo.m13952oOooooOooo("onNext called with a null value."));
                return;
            }
            this.downstream.onNext(obj);
            do {
                j = get();
                if (j == 0) {
                    return;
                }
            } while (!compareAndSet(j, j - 1));
        }
    }

    /* renamed from: io.reactivex.rxjava3.internal.operators.flowable.oOoOŞoOoO๓Ş$O0OOoŨO0OOoચŨ */
    public static abstract class O0OOoO0OOo extends AbstractC5908oOooooOooo {
        private static final long serialVersionUID = 4127754106204442833L;

        public O0OOoO0OOo(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
            super(interfaceC1197oOooooOooo);
        }

        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public abstract void mo13863O0Oo0O0Oo0();

        @Override // io.reactivex.rxjava3.core.O0O0oO0O0o
        public final void onNext(Object obj) {
            if (isCancelled()) {
                return;
            }
            if (obj == null) {
                onError(io.reactivex.rxjava3.internal.util.oOOoooOOoo.m13952oOooooOooo("onNext called with a null value."));
            } else if (get() == 0) {
                mo13863O0Oo0O0Oo0();
            } else {
                this.downstream.onNext(obj);
                io.reactivex.rxjava3.internal.util.oOoOoOoO.m13953oOoOoOoO(this, 1L);
            }
        }
    }

    /* renamed from: io.reactivex.rxjava3.internal.operators.flowable.oOoOŞoOoO๓Ş$oOOooşoOOooವş */
    public static final class oOOoooOOoo extends O0OOoO0OOo {
        private static final long serialVersionUID = 8360058422307496563L;

        public oOOoooOOoo(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
            super(interfaceC1197oOooooOooo);
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.oOoOoOoO.O0OOoO0OOo
        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public void mo13863O0Oo0O0Oo0() {
        }
    }

    /* renamed from: io.reactivex.rxjava3.internal.operators.flowable.oOoOŞoOoO๓Ş$oOoOŞoOoO๓Ş */
    public static final class C0663oOoOoOoO extends AbstractC5908oOooooOooo {
        private static final long serialVersionUID = 2427151001689639875L;
        volatile boolean done;
        Throwable error;
        final io.reactivex.rxjava3.operators.O0OOoO0OOo queue;
        final AtomicInteger wip;

        public C0663oOoOoOoO(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo, int i) {
            super(interfaceC1197oOooooOooo);
            this.queue = new io.reactivex.rxjava3.operators.O0OOoO0OOo(i);
            this.wip = new AtomicInteger();
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.oOoOoOoO.AbstractC5908oOooooOooo
        /* renamed from: O00ooťO00ooӂť */
        public void mo13864O00ooO00oo() {
            m13868O0Oo0O0Oo0();
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.oOoOoOoO.AbstractC5908oOooooOooo
        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public void mo13865O0O0oO0O0o() {
            if (this.wip.getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.oOoOoOoO.AbstractC5908oOooooOooo
        /* renamed from: O0OOoŨO0OOoચŨ */
        public boolean mo13866O0OOoO0OOo(Throwable th) {
            if (this.done || isCancelled()) {
                return false;
            }
            this.error = th;
            this.done = true;
            m13868O0Oo0O0Oo0();
            return true;
        }

        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public void m13868O0Oo0O0Oo0() {
            if (this.wip.getAndIncrement() != 0) {
                return;
            }
            InterfaceC1197oOooooOooo interfaceC1197oOooooOooo = this.downstream;
            io.reactivex.rxjava3.operators.O0OOoO0OOo o0OOoO0OOo = this.queue;
            int iAddAndGet = 1;
            do {
                long j = get();
                long j2 = 0;
                while (j2 != j) {
                    if (isCancelled()) {
                        o0OOoO0OOo.clear();
                        return;
                    }
                    boolean z = this.done;
                    Object objPoll = o0OOoO0OOo.poll();
                    boolean z2 = objPoll == null;
                    if (z && z2) {
                        Throwable th = this.error;
                        if (th != null) {
                            m13869O000oO000o(th);
                            return;
                        } else {
                            m13870oOOoooOOoo();
                            return;
                        }
                    }
                    if (z2) {
                        break;
                    }
                    interfaceC1197oOooooOooo.onNext(objPoll);
                    j2++;
                }
                if (j2 == j) {
                    if (isCancelled()) {
                        o0OOoO0OOo.clear();
                        return;
                    }
                    boolean z3 = this.done;
                    boolean zIsEmpty = o0OOoO0OOo.isEmpty();
                    if (z3 && zIsEmpty) {
                        Throwable th2 = this.error;
                        if (th2 != null) {
                            m13869O000oO000o(th2);
                            return;
                        } else {
                            m13870oOOoooOOoo();
                            return;
                        }
                    }
                }
                if (j2 != 0) {
                    io.reactivex.rxjava3.internal.util.oOoOoOoO.m13953oOoOoOoO(this, j2);
                }
                iAddAndGet = this.wip.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // io.reactivex.rxjava3.core.O0O0oO0O0o
        public void onNext(Object obj) {
            if (this.done || isCancelled()) {
                return;
            }
            if (obj == null) {
                onError(io.reactivex.rxjava3.internal.util.oOOoooOOoo.m13952oOooooOooo("onNext called with a null value."));
            } else {
                this.queue.offer(obj);
                m13868O0Oo0O0Oo0();
            }
        }
    }

    /* renamed from: io.reactivex.rxjava3.internal.operators.flowable.oOoOŞoOoO๓Ş$oOooOęoOooOၑę */
    public static /* synthetic */ class C5907oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę */
        public static final /* synthetic */ int[] f15534oOooOoOooO;

        static {
            int[] iArr = new int[EnumC5893oOooOoOooO.values().length];
            f15534oOooOoOooO = iArr;
            try {
                iArr[EnumC5893oOooOoOooO.MISSING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15534oOooOoOooO[EnumC5893oOooOoOooO.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15534oOooOoOooO[EnumC5893oOooOoOooO.DROP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15534oOooOoOooO[EnumC5893oOooOoOooO.LATEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: io.reactivex.rxjava3.internal.operators.flowable.oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ */
    public static abstract class AbstractC5908oOooooOooo extends AtomicLong implements O0Oo0O0Oo0, p119Oo0oOOo0oO.oOoOoOoO {
        private static final long serialVersionUID = 7326289992464377023L;
        final InterfaceC1197oOooooOooo downstream;
        final p091OOoOOOoO.O000oO000o serial = new p091OOoOOOoO.O000oO000o();

        public AbstractC5908oOooooOooo(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
            this.downstream = interfaceC1197oOooooOooo;
        }

        /* renamed from: O000oŠO000o͗Š */
        public boolean m13869O000oO000o(Throwable th) {
            if (isCancelled()) {
                return false;
            }
            try {
                this.downstream.onError(th);
                this.serial.dispose();
                return true;
            } catch (Throwable th2) {
                this.serial.dispose();
                throw th2;
            }
        }

        /* renamed from: O00ooťO00ooӂť */
        public void mo13864O00ooO00oo() {
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public void mo13865O0O0oO0O0o() {
        }

        /* renamed from: O0OOoŨO0OOoચŨ */
        public boolean mo13866O0OOoO0OOo(Throwable th) {
            return m13869O000oO000o(th);
        }

        @Override // p119Oo0oOOo0oO.oOoOoOoO
        public final void cancel() {
            this.serial.dispose();
            mo13865O0O0oO0O0o();
        }

        @Override // io.reactivex.rxjava3.core.O0Oo0O0Oo0
        public final boolean isCancelled() {
            return this.serial.isDisposed();
        }

        /* renamed from: oOOooşoOOooವş */
        public void m13870oOOoooOOoo() {
            if (isCancelled()) {
                return;
            }
            try {
                this.downstream.onComplete();
            } finally {
                this.serial.dispose();
            }
        }

        @Override // io.reactivex.rxjava3.core.O0Oo0O0Oo0
        /* renamed from: oOoOŞoOoO๓Ş */
        public final void mo13798oOoOoOoO(p070OOOOoOOOOo.oOoOoOoO oooooooo) {
            this.serial.m1890oOooooOooo(oooooooo);
        }

        @Override // io.reactivex.rxjava3.core.O0O0oO0O0o
        public final void onError(Throwable th) {
            if (th == null) {
                th = io.reactivex.rxjava3.internal.util.oOOoooOOoo.m13952oOooooOooo("onError called with a null Throwable.");
            }
            if (mo13866O0OOoO0OOo(th)) {
                return;
            }
            oOooOoOooO.m2817O0oOoO0oOo(th);
        }

        @Override // p119Oo0oOOo0oO.oOoOoOoO
        public final void request(long j) {
            if (p114Oo0OOo0O.oOoOoOoO.m2540O00ooO00oo(j)) {
                io.reactivex.rxjava3.internal.util.oOoOoOoO.m13954oOooOoOooO(this, j);
                mo13864O00ooO00oo();
            }
        }

        @Override // java.util.concurrent.atomic.AtomicLong
        public String toString() {
            return String.format("%s{%s}", getClass().getSimpleName(), super.toString());
        }
    }

    public oOoOoOoO(InterfaceC5880O0OooO0Ooo interfaceC5880O0OooO0Ooo, EnumC5893oOooOoOooO enumC5893oOooOoOooO) {
        this.f15532O000oO000o = interfaceC5880O0OooO0Ooo;
        this.f15533O00ooO00oo = enumC5893oOooOoOooO;
    }

    @Override // io.reactivex.rxjava3.core.O0OOoO0OOo
    /* renamed from: OOoOŽOOoOࣗŽ */
    public void mo13793OOoOOOoO(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
        int i = C5907oOooOoOooO.f15534oOooOoOooO[this.f15533O00ooO00oo.ordinal()];
        AbstractC5908oOooooOooo c0663oOoOoOoO = i != 1 ? i != 2 ? i != 3 ? i != 4 ? new C0663oOoOoOoO(interfaceC1197oOooooOooo, io.reactivex.rxjava3.core.O0OOoO0OOo.m13779oOooOoOooO()) : new O00ooO00oo(interfaceC1197oOooooOooo) : new oOOoooOOoo(interfaceC1197oOooooOooo) : new O000oO000o(interfaceC1197oOooooOooo) : new O0O0oO0O0o(interfaceC1197oOooooOooo);
        interfaceC1197oOooooOooo.onSubscribe(c0663oOoOoOoO);
        try {
            this.f15532O000oO000o.mo5654oOooOoOooO(c0663oOoOoOoO);
        } catch (Throwable th) {
            p322ooOoooOo.oOooOoOooO.m19025oOooooOooo(th);
            c0663oOoOoOoO.onError(th);
        }
    }
}
