package com.facebook.ads.redexgen.core;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.facebook.ads.redexgen.X.Pn */
/* loaded from: assets/audience_network.dex */
public class RunnableC3445Pn implements Runnable {
    public final /* synthetic */ C29676j A00;
    public final /* synthetic */ ArrayList A01;

    public RunnableC3445Pn(C29676j c29676j, ArrayList arrayList) {
        this.A00 = c29676j;
        this.A01 = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = this.A01.iterator();
        while (it.hasNext()) {
            C3454Pw c3454Pw = (C3454Pw) it.next();
            this.A00.A0e(c3454Pw.A04, c3454Pw.A00, c3454Pw.A01, c3454Pw.A02, c3454Pw.A03);
        }
        this.A01.clear();
        this.A00.A05.remove(this.A01);
    }
}
