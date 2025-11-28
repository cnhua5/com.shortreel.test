package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO;
import io.reactivex.rxjava3.core.OOOoOOOo;
import io.reactivex.rxjava3.core.OOo0OOo0;
import io.reactivex.rxjava3.internal.schedulers.C5923O0oOoO0oOo;
import io.reactivex.rxjava3.operators.InterfaceC5935oOooooOooo;
import io.reactivex.rxjava3.operators.O00ooO00oo;
import io.reactivex.rxjava3.operators.O0OOoO0OOo;
import p070OOOOoOOOOo.oOoOoOoO;
import p091OOoOOOoO.EnumC1125oOooooOooo;

/* renamed from: io.reactivex.rxjava3.internal.operators.observable.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes8.dex */
public final class O000oO000o extends AbstractC5913oOooOoOooO {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final int f15538oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final boolean f15539oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final AbstractC5888OOoOOOoO f15540oOooooOooo;

    /* renamed from: io.reactivex.rxjava3.internal.operators.observable.O000oŠO000o͗Š$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO extends io.reactivex.rxjava3.internal.observers.oOooOoOooO implements OOo0OOo0, Runnable {
        private static final long serialVersionUID = 6576896619930983584L;
        final int bufferSize;
        final boolean delayError;
        volatile boolean disposed;
        volatile boolean done;
        final OOo0OOo0 downstream;
        Throwable error;
        boolean outputFused;
        O00ooO00oo queue;
        int sourceMode;
        oOoOoOoO upstream;
        final AbstractC5888OOoOOOoO.oOoOoOoO worker;

        public oOooOoOooO(OOo0OOo0 oOo0OOo0, AbstractC5888OOoOOOoO.oOoOoOoO oooooooo, boolean z, int i) {
            this.downstream = oOo0OOo0;
            this.worker = oooooooo;
            this.delayError = z;
            this.bufferSize = i;
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
        
            r3 = addAndGet(-r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
        
            if (r3 != 0) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
        
            return;
         */
        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m13875O0O0oO0O0o() {
            /*
                r7 = this;
                io.reactivex.rxjava3.operators.O00ooťO00ooӂť r0 = r7.queue
                io.reactivex.rxjava3.core.OOo0ŻOOo0૭Ż r1 = r7.downstream
                r2 = 1
                r3 = r2
            L6:
                boolean r4 = r7.done
                boolean r5 = r0.isEmpty()
                boolean r4 = r7.m13878oOooooOooo(r4, r5, r1)
                if (r4 == 0) goto L13
                goto L2e
            L13:
                boolean r4 = r7.done
                java.lang.Object r5 = r0.poll()     // Catch: java.lang.Throwable -> L33
                if (r5 != 0) goto L1d
                r6 = r2
                goto L1e
            L1d:
                r6 = 0
            L1e:
                boolean r4 = r7.m13878oOooooOooo(r4, r6, r1)
                if (r4 == 0) goto L25
                goto L2e
            L25:
                if (r6 == 0) goto L2f
                int r3 = -r3
                int r3 = r7.addAndGet(r3)
                if (r3 != 0) goto L6
            L2e:
                return
            L2f:
                r1.onNext(r5)
                goto L13
            L33:
                r3 = move-exception
                p322ooOoooOo.oOooOoOooO.m19025oOooooOooo(r3)
                r7.disposed = r2
                OOOOoΊOOOOoඋΊ.oOoOŞoOoO๓Ş r2 = r7.upstream
                r2.dispose()
                r0.clear()
                r1.onError(r3)
                io.reactivex.rxjava3.core.OOoOŽOOoOࣗŽ$oOoOŞoOoO๓Ş r0 = r7.worker
                r0.dispose()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.rxjava3.internal.operators.observable.O000oO000o.oOooOoOooO.m13875O0O0oO0O0o():void");
        }

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public void m13876O0OOoO0OOo() {
            if (getAndIncrement() == 0) {
                this.worker.schedule(this);
            }
        }

        @Override // io.reactivex.rxjava3.operators.O00ooO00oo
        public void clear() {
            this.queue.clear();
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public void dispose() {
            if (this.disposed) {
                return;
            }
            this.disposed = true;
            this.upstream.dispose();
            this.worker.dispose();
            if (this.outputFused || getAndIncrement() != 0) {
                return;
            }
            this.queue.clear();
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public boolean isDisposed() {
            return this.disposed;
        }

        @Override // io.reactivex.rxjava3.operators.O00ooO00oo
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public void m13877oOoOoOoO() {
            int iAddAndGet = 1;
            while (!this.disposed) {
                boolean z = this.done;
                Throwable th = this.error;
                if (!this.delayError && z && th != null) {
                    this.disposed = true;
                    this.downstream.onError(this.error);
                    this.worker.dispose();
                    return;
                }
                this.downstream.onNext(null);
                if (z) {
                    this.disposed = true;
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        this.downstream.onError(th2);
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

        @Override // io.reactivex.rxjava3.operators.oOoOoOoO
        /* renamed from: oOooOęoOooOၑę */
        public int mo1892oOooOoOooO(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public boolean m13878oOooooOooo(boolean z, boolean z2, OOo0OOo0 oOo0OOo0) {
            if (this.disposed) {
                this.queue.clear();
                return true;
            }
            if (!z) {
                return false;
            }
            Throwable th = this.error;
            if (this.delayError) {
                if (!z2) {
                    return false;
                }
                this.disposed = true;
                if (th != null) {
                    oOo0OOo0.onError(th);
                } else {
                    oOo0OOo0.onComplete();
                }
                this.worker.dispose();
                return true;
            }
            if (th != null) {
                this.disposed = true;
                this.queue.clear();
                oOo0OOo0.onError(th);
                this.worker.dispose();
                return true;
            }
            if (!z2) {
                return false;
            }
            this.disposed = true;
            oOo0OOo0.onComplete();
            this.worker.dispose();
            return true;
        }

        @Override // io.reactivex.rxjava3.core.OOo0OOo0
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            m13876O0OOoO0OOo();
        }

        @Override // io.reactivex.rxjava3.core.OOo0OOo0
        public void onError(Throwable th) {
            if (this.done) {
                p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(th);
                return;
            }
            this.error = th;
            this.done = true;
            m13876O0OOoO0OOo();
        }

        @Override // io.reactivex.rxjava3.core.OOo0OOo0
        public void onNext(Object obj) {
            if (this.done) {
                return;
            }
            if (this.sourceMode != 2) {
                this.queue.offer(obj);
            }
            m13876O0OOoO0OOo();
        }

        @Override // io.reactivex.rxjava3.core.OOo0OOo0
        public void onSubscribe(oOoOoOoO oooooooo) {
            if (EnumC1125oOooooOooo.m1896O0OooO0Ooo(this.upstream, oooooooo)) {
                this.upstream = oooooooo;
                if (oooooooo instanceof InterfaceC5935oOooooOooo) {
                    InterfaceC5935oOooooOooo interfaceC5935oOooooOooo = (InterfaceC5935oOooooOooo) oooooooo;
                    int iMo1892oOooOoOooO = interfaceC5935oOooooOooo.mo1892oOooOoOooO(7);
                    if (iMo1892oOooOoOooO == 1) {
                        this.sourceMode = iMo1892oOooOoOooO;
                        this.queue = interfaceC5935oOooooOooo;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        m13876O0OOoO0OOo();
                        return;
                    }
                    if (iMo1892oOooOoOooO == 2) {
                        this.sourceMode = iMo1892oOooOoOooO;
                        this.queue = interfaceC5935oOooooOooo;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new O0OOoO0OOo(this.bufferSize);
                this.downstream.onSubscribe(this);
            }
        }

        @Override // io.reactivex.rxjava3.operators.O00ooO00oo
        public Object poll() {
            return this.queue.poll();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.outputFused) {
                m13877oOoOoOoO();
            } else {
                m13875O0O0oO0O0o();
            }
        }
    }

    public O000oO000o(OOOoOOOo oOOoOOOo, AbstractC5888OOoOOOoO abstractC5888OOoOOOoO, boolean z, int i) {
        super(oOOoOOOo);
        this.f15540oOooooOooo = abstractC5888OOoOOOoO;
        this.f15539oOoOoOoO = z;
        this.f15538oOOoooOOoo = i;
    }

    @Override // io.reactivex.rxjava3.core.AbstractC5886O0oo0O0oo0
    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public void mo13815O0o0OO0o0O(OOo0OOo0 oOo0OOo0) {
        AbstractC5888OOoOOOoO abstractC5888OOoOOOoO = this.f15540oOooooOooo;
        if (abstractC5888OOoOOOoO instanceof C5923O0oOoO0oOo) {
            this.f15552oOooOoOooO.mo13820oOooOoOooO(oOo0OOo0);
        } else {
            this.f15552oOooOoOooO.mo13820oOooOoOooO(new oOooOoOooO(oOo0OOo0, abstractC5888OOoOOOoO.createWorker(), this.f15539oOoOoOoO, this.f15538oOOoooOOoo));
        }
    }
}
