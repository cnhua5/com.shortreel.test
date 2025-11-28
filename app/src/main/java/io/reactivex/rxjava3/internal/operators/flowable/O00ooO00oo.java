package io.reactivex.rxjava3.internal.operators.flowable;

import androidx.camera.view.AbstractC1783O0oooO0ooo;
import io.reactivex.rxjava3.core.InterfaceC5883O0oO0O0oO0;
import io.reactivex.rxjava3.core.InterfaceC5885O0oOoO0oOo;
import io.reactivex.rxjava3.core.O0o00O0o00;
import io.reactivex.rxjava3.internal.util.C5933oOooooOooo;
import io.reactivex.rxjava3.operators.O0OOoO0OOo;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p070OOOOoOOOOo.C1086oOooooOooo;
import p079OOOoOOOo.O000oO000o;
import p091OOoOOOoO.EnumC1125oOooooOooo;
import p119Oo0oOOo0oO.InterfaceC1197oOooooOooo;
import p119Oo0oOOo0oO.oOoOoOoO;

/* renamed from: io.reactivex.rxjava3.internal.operators.flowable.O00ooťO00ooӂť */
/* loaded from: classes8.dex */
public final class O00ooO00oo extends AbstractC5910oOooooOooo {

    /* renamed from: O00ooťO00ooӂť */
    public final O000oO000o f15483O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final boolean f15484O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final int f15485O0OOoO0OOo;

    /* renamed from: io.reactivex.rxjava3.internal.operators.flowable.O00ooťO00ooӂť$oOooOęoOooOၑę */
    public static final class oOooOoOooO extends AtomicInteger implements O0o00O0o00, oOoOoOoO {
        private static final long serialVersionUID = 8600231336733376951L;
        volatile boolean cancelled;
        final boolean delayErrors;
        final InterfaceC1197oOooooOooo downstream;
        final O000oO000o mapper;
        final int maxConcurrency;
        oOoOoOoO upstream;
        final AtomicLong requested = new AtomicLong();
        final C1086oOooooOooo set = new C1086oOooooOooo();
        final C5933oOooooOooo errors = new C5933oOooooOooo();
        final AtomicInteger active = new AtomicInteger(1);
        final AtomicReference<O0OOoO0OOo> queue = new AtomicReference<>();

        /* renamed from: io.reactivex.rxjava3.internal.operators.flowable.O00ooťO00ooӂť$oOooOęoOooOၑę$oOooOęoOooOၑę */
        public final class C0659oOooOoOooO extends AtomicReference implements InterfaceC5883O0oO0O0oO0, p070OOOOoOOOOo.oOoOoOoO {
            private static final long serialVersionUID = -502562646270949838L;

            public C0659oOooOoOooO() {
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
                oOooOoOooO.this.m13847O0O0oO0O0o(this);
            }

            @Override // io.reactivex.rxjava3.core.InterfaceC5883O0oO0O0oO0
            public void onError(Throwable th) {
                oOooOoOooO.this.m13848O0OOoO0OOo(this, th);
            }

            @Override // io.reactivex.rxjava3.core.InterfaceC5883O0oO0O0oO0
            public void onSubscribe(p070OOOOoOOOOo.oOoOoOoO oooooooo) {
                EnumC1125oOooooOooo.m1895O0Oo0O0Oo0(this, oooooooo);
            }

            @Override // io.reactivex.rxjava3.core.InterfaceC5883O0oO0O0oO0
            public void onSuccess(Object obj) {
                oOooOoOooO.this.m13849O0Oo0O0Oo0(this, obj);
            }
        }

        public oOooOoOooO(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo, O000oO000o o000oO000o, boolean z, int i) {
            this.downstream = interfaceC1197oOooooOooo;
            this.mapper = o000oO000o;
            this.delayErrors = z;
            this.maxConcurrency = i;
        }

        /* renamed from: oOooOęoOooOၑę */
        public static boolean m13844oOooOoOooO(boolean z, O0OOoO0OOo o0OOoO0OOo) {
            if (z) {
                return o0OOoO0OOo == null || o0OOoO0OOo.isEmpty();
            }
            return false;
        }

        /* JADX WARN: Code restructure failed: missing block: B:110:0x0069, code lost:
        
            if (r10 != r6) goto L134;
         */
        /* JADX WARN: Code restructure failed: missing block: B:112:0x006d, code lost:
        
            if (r17.cancelled == false) goto L115;
         */
        /* JADX WARN: Code restructure failed: missing block: B:113:0x006f, code lost:
        
            m13851oOoOoOoO();
         */
        /* JADX WARN: Code restructure failed: missing block: B:114:0x0072, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:116:0x0075, code lost:
        
            if (r17.delayErrors != false) goto L121;
         */
        /* JADX WARN: Code restructure failed: missing block: B:118:0x007f, code lost:
        
            if (((java.lang.Throwable) r17.errors.get()) == null) goto L121;
         */
        /* JADX WARN: Code restructure failed: missing block: B:119:0x0081, code lost:
        
            m13851oOoOoOoO();
            r17.errors.m13959O000oO000o(r1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:120:0x0089, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:122:0x008e, code lost:
        
            if (r2.get() != 0) goto L124;
         */
        /* JADX WARN: Code restructure failed: missing block: B:123:0x0090, code lost:
        
            r6 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:124:0x0092, code lost:
        
            r6 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:125:0x0093, code lost:
        
            r7 = r3.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:126:0x0099, code lost:
        
            if (r7 == null) goto L129;
         */
        /* JADX WARN: Code restructure failed: missing block: B:128:0x009f, code lost:
        
            if (r7.isEmpty() == false) goto L130;
         */
        /* JADX WARN: Code restructure failed: missing block: B:129:0x00a1, code lost:
        
            r13 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:130:0x00a2, code lost:
        
            if (r6 == false) goto L134;
         */
        /* JADX WARN: Code restructure failed: missing block: B:131:0x00a4, code lost:
        
            if (r13 == false) goto L134;
         */
        /* JADX WARN: Code restructure failed: missing block: B:132:0x00a6, code lost:
        
            r17.errors.m13959O000oO000o(r1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:133:0x00ab, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:135:0x00ae, code lost:
        
            if (r10 == 0) goto L139;
         */
        /* JADX WARN: Code restructure failed: missing block: B:136:0x00b0, code lost:
        
            io.reactivex.rxjava3.internal.util.oOoOoOoO.m13953oOoOoOoO(r17.requested, r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:137:0x00ba, code lost:
        
            if (r17.maxConcurrency == Integer.MAX_VALUE) goto L139;
         */
        /* JADX WARN: Code restructure failed: missing block: B:138:0x00bc, code lost:
        
            r17.upstream.request(r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:139:0x00c1, code lost:
        
            r5 = addAndGet(-r5);
         */
        /* renamed from: O000oŠO000o͗Š */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m13845O000oO000o() {
            /*
                r17 = this;
                r0 = r17
                Oo0oOΨOo0oOȖΨ.oOoooĚoOoooюĚ r1 = r0.downstream
                java.util.concurrent.atomic.AtomicInteger r2 = r0.active
                java.util.concurrent.atomic.AtomicReference<io.reactivex.rxjava3.operators.O0OOoŨO0OOoચŨ> r3 = r0.queue
                r4 = 1
                r5 = r4
            La:
                java.util.concurrent.atomic.AtomicLong r6 = r0.requested
                long r6 = r6.get()
                r8 = 0
                r10 = r8
            L13:
                int r12 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
                r13 = 0
                if (r12 == 0) goto L69
                boolean r14 = r0.cancelled
                if (r14 == 0) goto L20
                r0.m13851oOoOoOoO()
                return
            L20:
                boolean r14 = r0.delayErrors
                if (r14 != 0) goto L37
                io.reactivex.rxjava3.internal.util.oOoooĚoOoooюĚ r14 = r0.errors
                java.lang.Object r14 = r14.get()
                java.lang.Throwable r14 = (java.lang.Throwable) r14
                if (r14 == 0) goto L37
                r0.m13851oOoOoOoO()
                io.reactivex.rxjava3.internal.util.oOoooĚoOoooюĚ r2 = r0.errors
                r2.m13959O000oO000o(r1)
                return
            L37:
                int r14 = r2.get()
                if (r14 != 0) goto L3f
                r14 = r4
                goto L40
            L3f:
                r14 = r13
            L40:
                java.lang.Object r15 = r3.get()
                io.reactivex.rxjava3.operators.O0OOoŨO0OOoચŨ r15 = (io.reactivex.rxjava3.operators.O0OOoO0OOo) r15
                if (r15 == 0) goto L4d
                java.lang.Object r15 = r15.poll()
                goto L4e
            L4d:
                r15 = 0
            L4e:
                if (r15 != 0) goto L53
                r16 = r4
                goto L55
            L53:
                r16 = r13
            L55:
                if (r14 == 0) goto L5f
                if (r16 == 0) goto L5f
                io.reactivex.rxjava3.internal.util.oOoooĚoOoooюĚ r2 = r0.errors
                r2.m13959O000oO000o(r1)
                return
            L5f:
                if (r16 == 0) goto L62
                goto L69
            L62:
                r1.onNext(r15)
                r12 = 1
                long r10 = r10 + r12
                goto L13
            L69:
                if (r12 != 0) goto Lac
                boolean r6 = r0.cancelled
                if (r6 == 0) goto L73
                r0.m13851oOoOoOoO()
                return
            L73:
                boolean r6 = r0.delayErrors
                if (r6 != 0) goto L8a
                io.reactivex.rxjava3.internal.util.oOoooĚoOoooюĚ r6 = r0.errors
                java.lang.Object r6 = r6.get()
                java.lang.Throwable r6 = (java.lang.Throwable) r6
                if (r6 == 0) goto L8a
                r0.m13851oOoOoOoO()
                io.reactivex.rxjava3.internal.util.oOoooĚoOoooюĚ r2 = r0.errors
                r2.m13959O000oO000o(r1)
                return
            L8a:
                int r6 = r2.get()
                if (r6 != 0) goto L92
                r6 = r4
                goto L93
            L92:
                r6 = r13
            L93:
                java.lang.Object r7 = r3.get()
                io.reactivex.rxjava3.operators.O0OOoŨO0OOoચŨ r7 = (io.reactivex.rxjava3.operators.O0OOoO0OOo) r7
                if (r7 == 0) goto La1
                boolean r7 = r7.isEmpty()
                if (r7 == 0) goto La2
            La1:
                r13 = r4
            La2:
                if (r6 == 0) goto Lac
                if (r13 == 0) goto Lac
                io.reactivex.rxjava3.internal.util.oOoooĚoOoooюĚ r2 = r0.errors
                r2.m13959O000oO000o(r1)
                return
            Lac:
                int r6 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
                if (r6 == 0) goto Lc1
                java.util.concurrent.atomic.AtomicLong r6 = r0.requested
                io.reactivex.rxjava3.internal.util.oOoOoOoO.m13953oOoOoOoO(r6, r10)
                int r6 = r0.maxConcurrency
                r7 = 2147483647(0x7fffffff, float:NaN)
                if (r6 == r7) goto Lc1
                Oo0oOΨOo0oOȖΨ.oOoOŞoOoO๓Ş r6 = r0.upstream
                r6.request(r10)
            Lc1:
                int r5 = -r5
                int r5 = r0.addAndGet(r5)
                if (r5 != 0) goto La
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.rxjava3.internal.operators.flowable.O00ooO00oo.oOooOoOooO.m13845O000oO000o():void");
        }

        /* renamed from: O00ooťO00ooӂť */
        public O0OOoO0OOo m13846O00ooO00oo() {
            O0OOoO0OOo o0OOoO0OOo = this.queue.get();
            if (o0OOoO0OOo != null) {
                return o0OOoO0OOo;
            }
            O0OOoO0OOo o0OOoO0OOo2 = new O0OOoO0OOo(io.reactivex.rxjava3.core.O0OOoO0OOo.m13779oOooOoOooO());
            return AbstractC1783O0oooO0ooo.m4742oOooOoOooO(this.queue, null, o0OOoO0OOo2) ? o0OOoO0OOo2 : this.queue.get();
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public void m13847O0O0oO0O0o(C0659oOooOoOooO c0659oOooOoOooO) {
            this.set.mo1520oOooooOooo(c0659oOooOoOooO);
            if (get() == 0) {
                if (compareAndSet(0, 1)) {
                    if (m13844oOooOoOooO(this.active.decrementAndGet() == 0, this.queue.get())) {
                        this.errors.m13959O000oO000o(this.downstream);
                        return;
                    }
                    if (this.maxConcurrency != Integer.MAX_VALUE) {
                        this.upstream.request(1L);
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                    m13845O000oO000o();
                    return;
                }
            }
            this.active.decrementAndGet();
            if (this.maxConcurrency != Integer.MAX_VALUE) {
                this.upstream.request(1L);
            }
            m13850oOOoooOOoo();
        }

        /* renamed from: O0OOoŨO0OOoચŨ */
        public void m13848O0OOoO0OOo(C0659oOooOoOooO c0659oOooOoOooO, Throwable th) {
            this.set.mo1520oOooooOooo(c0659oOooOoOooO);
            if (this.errors.m13962oOoOoOoO(th)) {
                if (!this.delayErrors) {
                    this.upstream.cancel();
                    this.set.dispose();
                } else if (this.maxConcurrency != Integer.MAX_VALUE) {
                    this.upstream.request(1L);
                }
                this.active.decrementAndGet();
                m13850oOOoooOOoo();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:73:0x006a  */
        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m13849O0Oo0O0Oo0(io.reactivex.rxjava3.internal.operators.flowable.O00ooO00oo.oOooOoOooO.C0659oOooOoOooO r5, java.lang.Object r6) {
            /*
                r4 = this;
                OOOOoΊOOOOoඋΊ.oOoooĚoOoooюĚ r0 = r4.set
                r0.mo1520oOooooOooo(r5)
                int r5 = r4.get()
                if (r5 != 0) goto L6a
                r5 = 0
                r0 = 1
                boolean r1 = r4.compareAndSet(r5, r0)
                if (r1 == 0) goto L6a
                java.util.concurrent.atomic.AtomicInteger r1 = r4.active
                int r1 = r1.decrementAndGet()
                if (r1 != 0) goto L1c
                r5 = r0
            L1c:
                java.util.concurrent.atomic.AtomicLong r0 = r4.requested
                long r0 = r0.get()
                r2 = 0
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 == 0) goto L57
                Oo0oOΨOo0oOȖΨ.oOoooĚoOoooюĚ r0 = r4.downstream
                r0.onNext(r6)
                java.util.concurrent.atomic.AtomicReference<io.reactivex.rxjava3.operators.O0OOoŨO0OOoચŨ> r6 = r4.queue
                java.lang.Object r6 = r6.get()
                io.reactivex.rxjava3.operators.O0OOoŨO0OOoચŨ r6 = (io.reactivex.rxjava3.operators.O0OOoO0OOo) r6
                boolean r5 = m13844oOooOoOooO(r5, r6)
                if (r5 == 0) goto L43
                io.reactivex.rxjava3.internal.util.oOoooĚoOoooюĚ r5 = r4.errors
                Oo0oOΨOo0oOȖΨ.oOoooĚoOoooюĚ r6 = r4.downstream
                r5.m13959O000oO000o(r6)
                return
            L43:
                java.util.concurrent.atomic.AtomicLong r5 = r4.requested
                r0 = 1
                io.reactivex.rxjava3.internal.util.oOoOoOoO.m13953oOoOoOoO(r5, r0)
                int r5 = r4.maxConcurrency
                r6 = 2147483647(0x7fffffff, float:NaN)
                if (r5 == r6) goto L60
                Oo0oOΨOo0oOȖΨ.oOoOŞoOoO๓Ş r5 = r4.upstream
                r5.request(r0)
                goto L60
            L57:
                io.reactivex.rxjava3.operators.O0OOoŨO0OOoચŨ r5 = r4.m13846O00ooO00oo()
                monitor-enter(r5)
                r5.offer(r6)     // Catch: java.lang.Throwable -> L67
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L67
            L60:
                int r5 = r4.decrementAndGet()
                if (r5 != 0) goto L7f
                goto L7e
            L67:
                r6 = move-exception
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L67
                throw r6
            L6a:
                io.reactivex.rxjava3.operators.O0OOoŨO0OOoચŨ r5 = r4.m13846O00ooO00oo()
                monitor-enter(r5)
                r5.offer(r6)     // Catch: java.lang.Throwable -> L83
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L83
                java.util.concurrent.atomic.AtomicInteger r5 = r4.active
                r5.decrementAndGet()
                int r5 = r4.getAndIncrement()
                if (r5 == 0) goto L7f
            L7e:
                return
            L7f:
                r4.m13845O000oO000o()
                return
            L83:
                r6 = move-exception
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L83
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.rxjava3.internal.operators.flowable.O00ooO00oo.oOooOoOooO.m13849O0Oo0O0Oo0(io.reactivex.rxjava3.internal.operators.flowable.O00ooťO00ooӂť$oOooOęoOooOၑę$oOooOęoOooOၑę, java.lang.Object):void");
        }

        @Override // p119Oo0oOOo0oO.oOoOoOoO
        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
            this.set.dispose();
            this.errors.m13961oOOoooOOoo();
        }

        /* renamed from: oOOooşoOOooವş */
        public void m13850oOOoooOOoo() {
            if (getAndIncrement() == 0) {
                m13845O000oO000o();
            }
        }

        /* renamed from: oOoOŞoOoO๓Ş */
        public void m13851oOoOoOoO() {
            O0OOoO0OOo o0OOoO0OOo = this.queue.get();
            if (o0OOoO0OOo != null) {
                o0OOoO0OOo.clear();
            }
        }

        @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
        public void onComplete() {
            this.active.decrementAndGet();
            m13850oOOoooOOoo();
        }

        @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
        public void onError(Throwable th) {
            this.active.decrementAndGet();
            if (this.errors.m13962oOoOoOoO(th)) {
                if (!this.delayErrors) {
                    this.set.dispose();
                }
                m13850oOOoooOOoo();
            }
        }

        @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
        public void onNext(Object obj) {
            try {
                Object objApply = this.mapper.apply(obj);
                Objects.requireNonNull(objApply, "The mapper returned a null MaybeSource");
                InterfaceC5885O0oOoO0oOo interfaceC5885O0oOoO0oOo = (InterfaceC5885O0oOoO0oOo) objApply;
                this.active.getAndIncrement();
                C0659oOooOoOooO c0659oOooOoOooO = new C0659oOooOoOooO();
                if (this.cancelled || !this.set.mo1518oOoOoOoO(c0659oOooOoOooO)) {
                    return;
                }
                interfaceC5885O0oOoO0oOo.mo13802oOooOoOooO(c0659oOooOoOooO);
            } catch (Throwable th) {
                p322ooOoooOo.oOooOoOooO.m19025oOooooOooo(th);
                this.upstream.cancel();
                onError(th);
            }
        }

        @Override // io.reactivex.rxjava3.core.O0o00O0o00, p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
        public void onSubscribe(oOoOoOoO oooooooo) {
            if (p114Oo0OOo0O.oOoOoOoO.m2541O0O0oO0O0o(this.upstream, oooooooo)) {
                this.upstream = oooooooo;
                this.downstream.onSubscribe(this);
                int i = this.maxConcurrency;
                if (i == Integer.MAX_VALUE) {
                    oooooooo.request(Long.MAX_VALUE);
                } else {
                    oooooooo.request(i);
                }
            }
        }

        @Override // p119Oo0oOOo0oO.oOoOoOoO
        public void request(long j) {
            if (p114Oo0OOo0O.oOoOoOoO.m2540O00ooO00oo(j)) {
                io.reactivex.rxjava3.internal.util.oOoOoOoO.m13954oOooOoOooO(this.requested, j);
                m13850oOOoooOOoo();
            }
        }
    }

    public O00ooO00oo(io.reactivex.rxjava3.core.O0OOoO0OOo o0OOoO0OOo, O000oO000o o000oO000o, boolean z, int i) {
        super(o0OOoO0OOo);
        this.f15483O00ooO00oo = o000oO000o;
        this.f15484O0O0oO0O0o = z;
        this.f15485O0OOoO0OOo = i;
    }

    @Override // io.reactivex.rxjava3.core.O0OOoO0OOo
    /* renamed from: OOoOŽOOoOࣗŽ */
    public void mo13793OOoOOOoO(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
        this.f15535O000oO000o.m13792OOo0OOo0(new oOooOoOooO(interfaceC1197oOooooOooo, this.f15483O00ooO00oo, this.f15484O0O0oO0O0o, this.f15485O0OOoO0OOo));
    }
}
