package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.core.O0o00O0o00;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p119Oo0oOOo0oO.InterfaceC1197oOooooOooo;
import p119Oo0oOOo0oO.oOoOoOoO;

/* renamed from: io.reactivex.rxjava3.internal.operators.flowable.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC5909oOooOoOooO extends AtomicInteger implements O0o00O0o00, oOoOoOoO {
    private static final long serialVersionUID = -5050301752721603566L;
    volatile boolean cancelled;
    volatile boolean done;
    final InterfaceC1197oOooooOooo downstream;
    Throwable error;
    oOoOoOoO upstream;
    final AtomicLong requested = new AtomicLong();
    final AtomicReference<Object> current = new AtomicReference<>();

    public AbstractC5909oOooOoOooO(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
        this.downstream = interfaceC1197oOooooOooo;
    }

    @Override // p119Oo0oOOo0oO.oOoOoOoO
    public void cancel() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.upstream.cancel();
        if (getAndIncrement() == 0) {
            this.current.lazySet(null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003e, code lost:
    
        if (r7 != r1.get()) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0040, code lost:
    
        r9 = r13.done;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0046, code lost:
    
        if (r2.get() != null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:
    
        r10 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004d, code lost:
    
        if (m13872oOooOoOooO(r9, r10, r0, r2) == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0052, code lost:
    
        if (r7 == 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0054, code lost:
    
        io.reactivex.rxjava3.internal.util.oOoOoOoO.m13953oOoOoOoO(r1, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0057, code lost:
    
        r4 = addAndGet(-r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:?, code lost:
    
        return;
     */
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m13871oOoOoOoO() {
        /*
            r13 = this;
            int r0 = r13.getAndIncrement()
            if (r0 == 0) goto L7
            goto L5e
        L7:
            Oo0oOΨOo0oOȖΨ.oOoooĚoOoooюĚ r0 = r13.downstream
            java.util.concurrent.atomic.AtomicLong r1 = r13.requested
            java.util.concurrent.atomic.AtomicReference<java.lang.Object> r2 = r13.current
            r3 = 1
            r4 = r3
        Lf:
            r5 = 0
            r7 = r5
        L12:
            long r9 = r1.get()
            int r9 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            r10 = 0
            if (r9 == 0) goto L38
            boolean r9 = r13.done
            r11 = 0
            java.lang.Object r11 = r2.getAndSet(r11)
            if (r11 != 0) goto L26
            r12 = r3
            goto L27
        L26:
            r12 = r10
        L27:
            boolean r9 = r13.m13872oOooOoOooO(r9, r12, r0, r2)
            if (r9 == 0) goto L2e
            goto L5e
        L2e:
            if (r12 == 0) goto L31
            goto L38
        L31:
            r0.onNext(r11)
            r9 = 1
            long r7 = r7 + r9
            goto L12
        L38:
            long r11 = r1.get()
            int r9 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r9 != 0) goto L50
            boolean r9 = r13.done
            java.lang.Object r11 = r2.get()
            if (r11 != 0) goto L49
            r10 = r3
        L49:
            boolean r9 = r13.m13872oOooOoOooO(r9, r10, r0, r2)
            if (r9 == 0) goto L50
            goto L5e
        L50:
            int r5 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r5 == 0) goto L57
            io.reactivex.rxjava3.internal.util.oOoOoOoO.m13953oOoOoOoO(r1, r7)
        L57:
            int r4 = -r4
            int r4 = r13.addAndGet(r4)
            if (r4 != 0) goto Lf
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.rxjava3.internal.operators.flowable.AbstractC5909oOooOoOooO.m13871oOoOoOoO():void");
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public boolean m13872oOooOoOooO(boolean z, boolean z2, InterfaceC1197oOooooOooo interfaceC1197oOooooOooo, AtomicReference atomicReference) {
        if (this.cancelled) {
            atomicReference.lazySet(null);
            return true;
        }
        if (!z) {
            return false;
        }
        Throwable th = this.error;
        if (th != null) {
            atomicReference.lazySet(null);
            interfaceC1197oOooooOooo.onError(th);
            return true;
        }
        if (!z2) {
            return false;
        }
        interfaceC1197oOooooOooo.onComplete();
        return true;
    }

    @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
    public void onComplete() {
        this.done = true;
        m13871oOoOoOoO();
    }

    @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
    public void onError(Throwable th) {
        this.error = th;
        this.done = true;
        m13871oOoOoOoO();
    }

    @Override // io.reactivex.rxjava3.core.O0o00O0o00, p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
    public void onSubscribe(oOoOoOoO oooooooo) {
        if (p114Oo0OOo0O.oOoOoOoO.m2541O0O0oO0O0o(this.upstream, oooooooo)) {
            this.upstream = oooooooo;
            this.downstream.onSubscribe(this);
            oooooooo.request(Long.MAX_VALUE);
        }
    }

    @Override // p119Oo0oOOo0oO.oOoOoOoO
    public void request(long j) {
        if (p114Oo0OOo0O.oOoOoOoO.m2540O00ooO00oo(j)) {
            io.reactivex.rxjava3.internal.util.oOoOoOoO.m13954oOooOoOooO(this.requested, j);
            m13871oOoOoOoO();
        }
    }
}
