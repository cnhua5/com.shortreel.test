package com.facebook.ads.redexgen.core;

import android.os.Handler;

/* renamed from: com.facebook.ads.redexgen.X.Wd, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C3614Wd {
    public float A00;
    public float A01;
    public long A02;
    public boolean A03;
    public boolean A04;
    public final Handler A05;
    public final InterfaceC3613Wc A06;

    public C3614Wd(int i, float f, long j, Handler handler, InterfaceC3613Wc interfaceC3613Wc) {
        this(i, interfaceC3613Wc, handler);
        this.A02 = j;
        this.A01 = f;
    }

    public C3614Wd(int i, InterfaceC3613Wc interfaceC3613Wc) {
        this(i, interfaceC3613Wc, new Handler());
    }

    public C3614Wd(int i, InterfaceC3613Wc interfaceC3613Wc, Handler handler) {
        this.A04 = false;
        this.A00 = i;
        this.A06 = interfaceC3613Wc;
        this.A05 = handler;
        this.A02 = 250L;
        this.A01 = 0.25f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A02() {
        this.A00 -= this.A01;
        this.A06.AEn(this.A00);
        if (this.A00 <= 0.0f && !this.A03) {
            this.A03 = true;
            this.A06.ACp();
            this.A04 = false;
        }
    }

    public final boolean A04() {
        return this.A00 <= 0.0f;
    }

    public final boolean A05() {
        return this.A04;
    }

    public final boolean A06() {
        if (!A05()) {
            return false;
        }
        this.A04 = false;
        return true;
    }

    public final boolean A07() {
        if (A04() && !this.A03) {
            this.A03 = true;
            this.A06.ACp();
        }
        if (A04() || A05()) {
            return false;
        }
        this.A04 = true;
        this.A06.AEn(this.A00);
        this.A05.postDelayed(new C3431Oz(this), this.A02);
        return true;
    }
}
