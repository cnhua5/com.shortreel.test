package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.np */
/* loaded from: assets/audience_network.dex */
public final class C4533np implements InterfaceC29013v {
    public static final List<C4534nq> A01 = new ArrayList(50);
    public final Handler A00;

    public C4533np(Handler handler) {
        this.A00 = handler;
    }

    public static C4534nq A00() {
        C4534nq c4534nq;
        synchronized (A01) {
            c4534nq = A01.isEmpty() ? new C4534nq() : A01.remove(A01.size() - 1);
        }
        return c4534nq;
    }

    public static void A01(C4534nq c4534nq) {
        synchronized (A01) {
            if (A01.size() < 50) {
                A01.add(c4534nq);
            }
        }
    }

    public final boolean A03(Runnable runnable) {
        return this.A00.post(runnable);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC29013v
    public final Looper A8J() {
        return this.A00.getLooper();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC29013v
    public final boolean A9f(int i) {
        return this.A00.hasMessages(i);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC29013v
    public final C4534nq AC7(int i) {
        return A00().A01(this.A00.obtainMessage(i), this);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC29013v
    public final C4534nq AC8(int i, int i2, int i3) {
        return A00().A01(this.A00.obtainMessage(i, i2, i3), this);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC29013v
    public final C4534nq AC9(int i, int i2, int i3, Object obj) {
        return A00().A01(this.A00.obtainMessage(i, i2, i3, obj), this);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC29013v
    public final C4534nq ACA(int i, Object obj) {
        return A00().A01(this.A00.obtainMessage(i, obj), this);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC29013v
    public final void AHj(int i) {
        this.A00.removeMessages(i);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC29013v
    public final boolean AIQ(int i) {
        return this.A00.sendEmptyMessage(i);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC29013v
    public final boolean AIR(int i, long j) {
        return this.A00.sendEmptyMessageAtTime(i, j);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC29013v
    public final boolean AIT(InterfaceC29003u interfaceC29003u) {
        return ((C4534nq) interfaceC29003u).A03(this.A00);
    }
}
