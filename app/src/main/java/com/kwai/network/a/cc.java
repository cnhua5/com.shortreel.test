package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class cc implements Runnable {
    public final String a;
    public final cd b;
    public final String c;
    public final zc d;
    public final ob e;
    public final hc f;
    public final qc g;
    public final nb h;

    public cc(nb nbVar, ic icVar, hc hcVar, qc qcVar) {
        this.h = nbVar;
        this.a = icVar.a;
        this.b = icVar.c;
        this.c = icVar.b;
        this.d = icVar.e.b();
        this.e = icVar.f;
        this.f = hcVar;
        this.g = qcVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.b.a()) {
            jd.a("ImageAware was collected by GC. Task is cancelled. [%s]", this.c);
            this.e.a(this.a, this.b.d());
            return;
        }
        if (!this.c.equals(this.f.e.get(Integer.valueOf(this.b.b())))) {
            jd.a("ImageAware is reused for another image. Task is cancelled. [%s]", this.c);
            this.e.a(this.a, this.b.d());
            return;
        }
        jd.a("Display image in ImageAware (loaded from %1$s) [%2$s]", this.g, this.c);
        zc zcVar = this.d;
        nb nbVar = this.h;
        cd cdVar = this.b;
        zcVar.getClass();
        cdVar.a(nbVar.a);
        this.f.e.remove(Integer.valueOf(this.b.b()));
        this.e.a(this.a, this.b.d(), this.h);
    }
}
