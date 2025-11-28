package com.kwai.network.a;

import java.io.File;

/* loaded from: classes6.dex */
public class gc implements Runnable {
    public final /* synthetic */ kc a;
    public final /* synthetic */ hc b;

    public gc(hc hcVar, kc kcVar) {
        this.b = hcVar;
        this.a = kcVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        File fileA = this.b.a.p.a(this.a.i);
        boolean z = fileA != null && fileA.exists();
        this.b.a();
        (z ? this.b.c : this.b.b).execute(this.a);
    }
}
