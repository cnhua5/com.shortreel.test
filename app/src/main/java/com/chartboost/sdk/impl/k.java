package com.chartboost.sdk.impl;

import androidx.annotation.NonNull;

/* loaded from: classes4.dex */
public final class k {
    public final zb a;

    public k(zb zbVar) {
        this.a = zbVar;
    }

    public static k a(p pVar) {
        zb zbVar = (zb) pVar;
        ld.a(pVar, "AdSession is null");
        ld.g(zbVar);
        ld.b(zbVar);
        k kVar = new k(zbVar);
        zbVar.f().a(kVar);
        return kVar;
    }

    public void b() {
        ld.a(this.a);
        ld.e(this.a);
        this.a.p();
    }

    public void a() {
        ld.b(this.a);
        ld.e(this.a);
        if (!this.a.j()) {
            try {
                this.a.b();
            } catch (Exception unused) {
            }
        }
        if (this.a.j()) {
            this.a.o();
        }
    }

    public void a(@NonNull cb cbVar) {
        ld.a(cbVar, "VastProperties is null");
        ld.a(this.a);
        ld.e(this.a);
        this.a.a(cbVar.a());
    }
}
