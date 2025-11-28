package com.facebook.ads.redexgen.core;

/* loaded from: assets/audience_network.dex */
public class QA implements Runnable {
    public final /* synthetic */ C29646g A00;

    public QA(C29646g c29646g) {
        this.A00 = c29646g;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.A00.A05 != null) {
            this.A00.A05.A0I();
        }
        this.A00.A0K = false;
    }
}
