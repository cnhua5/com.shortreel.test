package com.kwai.network.a;

import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes6.dex */
public class zr implements a0 {
    @Override // com.kwai.network.a.a0
    public void a(Throwable th) {
        yr.a(th);
    }

    @Override // com.kwai.network.a.a0
    public void b() {
        try {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(f.b());
            f.a(arrayList, (CountDownLatch) null);
        } catch (Throwable th) {
            nd.c("KwaiSdkLaunch", "" + th);
        }
    }
}
