package com.kwai.network.a;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import com.kwai.network.a.bd;
import com.kwai.network.a.dc;
import com.kwai.network.a.mb;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes6.dex */
public final class kc implements Runnable, qb {
    public final hc a;
    public final ic b;
    public final Handler c;
    public final fc d;
    public final bd e;
    public final bd f;
    public final bd g;
    public final xc h;
    public final String i;
    public final String j;
    public final cd k;
    public final pc l;
    public final dc m;
    public final ob n;
    public final gd o;
    public final boolean p;
    public qc q = qc.NETWORK;

    public static class a implements Runnable {
        public WeakReference<kc> a;

        public a(kc kcVar) {
            this.a = new WeakReference<>(kcVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            kc kcVar = this.a.get();
            if (kcVar != null) {
                kcVar.n.a(kcVar.i, kcVar.k.d());
            }
        }
    }

    public static class b implements Runnable {
        public WeakReference<kc> a;
        public final mb.a b;
        public final Throwable c;

        public b(kc kcVar, mb.a aVar, Throwable th) {
            this.a = new WeakReference<>(kcVar);
            this.c = th;
            this.b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() throws Resources.NotFoundException {
            kc kcVar = this.a.get();
            if (kcVar != null) {
                dc dcVar = kcVar.m;
                Drawable drawable = dcVar.f;
                if (drawable != null || dcVar.c != 0) {
                    cd cdVar = kcVar.k;
                    Resources resources = kcVar.d.a;
                    int i = dcVar.c;
                    if (i != 0) {
                        drawable = resources.getDrawable(i);
                    }
                    cdVar.a(drawable);
                }
                kcVar.n.a(kcVar.i, kcVar.k.d(), new mb(this.b, this.c));
            }
        }
    }

    public class c extends Exception {
        public c(kc kcVar) {
        }
    }

    public kc(hc hcVar, ic icVar, Handler handler) {
        this.a = hcVar;
        this.b = icVar;
        this.c = handler;
        fc fcVar = hcVar.a;
        this.d = fcVar;
        this.e = fcVar.q;
        this.f = fcVar.t;
        this.g = fcVar.u;
        this.h = fcVar.r;
        this.i = icVar.a;
        this.j = icVar.b;
        this.k = icVar.c;
        this.l = icVar.d;
        dc dcVar = icVar.e;
        this.m = dcVar;
        this.n = icVar.f;
        this.o = icVar.g;
        this.p = dcVar.f();
    }

    public final nb a(String str) {
        return ((wc) this.h).a(new yc(this.j, str, this.i, this.l, this.k.c(), c(), this.m, this.n));
    }

    public final boolean b() {
        InputStream inputStreamA = c().a(this.i, this.m.n);
        if (inputStreamA == null) {
            jd.b("No stream for image [%s]", this.j);
            return false;
        }
        try {
            return this.d.p.a(this.i, inputStreamA, this);
        } finally {
            f.a(inputStreamA);
        }
    }

    public final bd c() {
        return this.a.h.get() ? this.f : this.a.i.get() ? this.g : this.e;
    }

    public final boolean d() {
        if (!Thread.interrupted()) {
            return false;
        }
        jd.a("Task was interrupted [%s]", this.j);
        return true;
    }

    public final boolean e() {
        return f() || g();
    }

    public final boolean f() {
        if (!this.k.a()) {
            return false;
        }
        jd.a("ImageAware was collected by GC. Task is cancelled. [%s]", this.j);
        return true;
    }

    public final boolean g() {
        if (this.j.equals(this.a.e.get(Integer.valueOf(this.k.b())))) {
            return false;
        }
        jd.a("ImageAware is reused for another image. Task is cancelled. [%s]", this.j);
        return true;
    }

    public final boolean h() {
        jd.a("Cache image on disk [%s]", this.j);
        try {
            boolean zB = b();
            if (zB) {
                fc fcVar = this.d;
                int i = fcVar.d;
                int i2 = fcVar.e;
                if (i > 0 || i2 > 0) {
                    jd.a("Resize image in disk cache [%s]", this.j);
                    a(i, i2);
                    return zB;
                }
            }
            return zB;
        } catch (IOException e) {
            jd.a(e);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.kwai.network.a.nb i() throws com.kwai.network.a.kc.c {
        /*
            r7 = this;
            r0 = 0
            com.kwai.network.a.fc r1 = r7.d     // Catch: java.lang.Throwable -> L3e java.lang.OutOfMemoryError -> L41 java.io.IOException -> L44 com.kwai.network.a.kc.c -> L47 java.lang.IllegalStateException -> Lc3
            com.kwai.network.a.rb r1 = r1.p     // Catch: java.lang.Throwable -> L3e java.lang.OutOfMemoryError -> L41 java.io.IOException -> L44 com.kwai.network.a.kc.c -> L47 java.lang.IllegalStateException -> Lc3
            java.lang.String r2 = r7.i     // Catch: java.lang.Throwable -> L3e java.lang.OutOfMemoryError -> L41 java.io.IOException -> L44 com.kwai.network.a.kc.c -> L47 java.lang.IllegalStateException -> Lc3
            java.io.File r1 = r1.a(r2)     // Catch: java.lang.Throwable -> L3e java.lang.OutOfMemoryError -> L41 java.io.IOException -> L44 com.kwai.network.a.kc.c -> L47 java.lang.IllegalStateException -> Lc3
            if (r1 == 0) goto L4a
            boolean r2 = r1.exists()     // Catch: java.lang.Throwable -> L3e java.lang.OutOfMemoryError -> L41 java.io.IOException -> L44 com.kwai.network.a.kc.c -> L47 java.lang.IllegalStateException -> Lc3
            if (r2 == 0) goto L4a
            long r2 = r1.length()     // Catch: java.lang.Throwable -> L3e java.lang.OutOfMemoryError -> L41 java.io.IOException -> L44 com.kwai.network.a.kc.c -> L47 java.lang.IllegalStateException -> Lc3
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L4a
            java.lang.String r2 = "Load image from disk cache [%s]"
            java.lang.String r3 = r7.j     // Catch: java.lang.Throwable -> L3e java.lang.OutOfMemoryError -> L41 java.io.IOException -> L44 com.kwai.network.a.kc.c -> L47 java.lang.IllegalStateException -> Lc3
            java.lang.Object[] r3 = new java.lang.Object[]{r3}     // Catch: java.lang.Throwable -> L3e java.lang.OutOfMemoryError -> L41 java.io.IOException -> L44 com.kwai.network.a.kc.c -> L47 java.lang.IllegalStateException -> Lc3
            com.kwai.network.a.jd.a(r2, r3)     // Catch: java.lang.Throwable -> L3e java.lang.OutOfMemoryError -> L41 java.io.IOException -> L44 com.kwai.network.a.kc.c -> L47 java.lang.IllegalStateException -> Lc3
            com.kwai.network.a.qc r2 = com.kwai.network.a.qc.DISC_CACHE     // Catch: java.lang.Throwable -> L3e java.lang.OutOfMemoryError -> L41 java.io.IOException -> L44 com.kwai.network.a.kc.c -> L47 java.lang.IllegalStateException -> Lc3
            r7.q = r2     // Catch: java.lang.Throwable -> L3e java.lang.OutOfMemoryError -> L41 java.io.IOException -> L44 com.kwai.network.a.kc.c -> L47 java.lang.IllegalStateException -> Lc3
            r7.a()     // Catch: java.lang.Throwable -> L3e java.lang.OutOfMemoryError -> L41 java.io.IOException -> L44 com.kwai.network.a.kc.c -> L47 java.lang.IllegalStateException -> Lc3
            com.kwai.network.a.bd$a r2 = com.kwai.network.a.bd.a.FILE     // Catch: java.lang.Throwable -> L3e java.lang.OutOfMemoryError -> L41 java.io.IOException -> L44 com.kwai.network.a.kc.c -> L47 java.lang.IllegalStateException -> Lc3
            java.lang.String r1 = r1.getAbsolutePath()     // Catch: java.lang.Throwable -> L3e java.lang.OutOfMemoryError -> L41 java.io.IOException -> L44 com.kwai.network.a.kc.c -> L47 java.lang.IllegalStateException -> Lc3
            java.lang.String r1 = r2.b(r1)     // Catch: java.lang.Throwable -> L3e java.lang.OutOfMemoryError -> L41 java.io.IOException -> L44 com.kwai.network.a.kc.c -> L47 java.lang.IllegalStateException -> Lc3
            com.kwai.network.a.nb r1 = r7.a(r1)     // Catch: java.lang.Throwable -> L3e java.lang.OutOfMemoryError -> L41 java.io.IOException -> L44 com.kwai.network.a.kc.c -> L47 java.lang.IllegalStateException -> Lc3
            goto L4b
        L3e:
            r1 = move-exception
            goto Lad
        L41:
            r1 = move-exception
            goto Lb6
        L44:
            r1 = move-exception
            goto Lbc
        L47:
            r0 = move-exception
            goto Lc2
        L4a:
            r1 = r0
        L4b:
            if (r1 == 0) goto L63
            boolean r2 = r1.a()     // Catch: com.kwai.network.a.kc.c -> L47 java.lang.Throwable -> L54 java.lang.OutOfMemoryError -> L59 java.io.IOException -> L5e java.lang.IllegalStateException -> Lc4
            if (r2 != 0) goto L9d
            goto L63
        L54:
            r0 = move-exception
            r6 = r1
            r1 = r0
            r0 = r6
            goto Lad
        L59:
            r0 = move-exception
            r6 = r1
            r1 = r0
            r0 = r6
            goto Lb6
        L5e:
            r0 = move-exception
            r6 = r1
            r1 = r0
            r0 = r6
            goto Lbc
        L63:
            java.lang.String r2 = "Load image from network [%s]"
            java.lang.String r3 = r7.j     // Catch: com.kwai.network.a.kc.c -> L47 java.lang.Throwable -> L54 java.lang.OutOfMemoryError -> L59 java.io.IOException -> L5e java.lang.IllegalStateException -> Lc4
            java.lang.Object[] r3 = new java.lang.Object[]{r3}     // Catch: com.kwai.network.a.kc.c -> L47 java.lang.Throwable -> L54 java.lang.OutOfMemoryError -> L59 java.io.IOException -> L5e java.lang.IllegalStateException -> Lc4
            com.kwai.network.a.jd.a(r2, r3)     // Catch: com.kwai.network.a.kc.c -> L47 java.lang.Throwable -> L54 java.lang.OutOfMemoryError -> L59 java.io.IOException -> L5e java.lang.IllegalStateException -> Lc4
            com.kwai.network.a.qc r2 = com.kwai.network.a.qc.NETWORK     // Catch: com.kwai.network.a.kc.c -> L47 java.lang.Throwable -> L54 java.lang.OutOfMemoryError -> L59 java.io.IOException -> L5e java.lang.IllegalStateException -> Lc4
            r7.q = r2     // Catch: com.kwai.network.a.kc.c -> L47 java.lang.Throwable -> L54 java.lang.OutOfMemoryError -> L59 java.io.IOException -> L5e java.lang.IllegalStateException -> Lc4
            java.lang.String r2 = r7.i     // Catch: com.kwai.network.a.kc.c -> L47 java.lang.Throwable -> L54 java.lang.OutOfMemoryError -> L59 java.io.IOException -> L5e java.lang.IllegalStateException -> Lc4
            com.kwai.network.a.dc r3 = r7.m     // Catch: com.kwai.network.a.kc.c -> L47 java.lang.Throwable -> L54 java.lang.OutOfMemoryError -> L59 java.io.IOException -> L5e java.lang.IllegalStateException -> Lc4
            boolean r3 = r3.i     // Catch: com.kwai.network.a.kc.c -> L47 java.lang.Throwable -> L54 java.lang.OutOfMemoryError -> L59 java.io.IOException -> L5e java.lang.IllegalStateException -> Lc4
            if (r3 == 0) goto L96
            boolean r3 = r7.h()     // Catch: com.kwai.network.a.kc.c -> L47 java.lang.Throwable -> L54 java.lang.OutOfMemoryError -> L59 java.io.IOException -> L5e java.lang.IllegalStateException -> Lc4
            if (r3 == 0) goto L96
            com.kwai.network.a.fc r3 = r7.d     // Catch: com.kwai.network.a.kc.c -> L47 java.lang.Throwable -> L54 java.lang.OutOfMemoryError -> L59 java.io.IOException -> L5e java.lang.IllegalStateException -> Lc4
            com.kwai.network.a.rb r3 = r3.p     // Catch: com.kwai.network.a.kc.c -> L47 java.lang.Throwable -> L54 java.lang.OutOfMemoryError -> L59 java.io.IOException -> L5e java.lang.IllegalStateException -> Lc4
            java.lang.String r4 = r7.i     // Catch: com.kwai.network.a.kc.c -> L47 java.lang.Throwable -> L54 java.lang.OutOfMemoryError -> L59 java.io.IOException -> L5e java.lang.IllegalStateException -> Lc4
            java.io.File r3 = r3.a(r4)     // Catch: com.kwai.network.a.kc.c -> L47 java.lang.Throwable -> L54 java.lang.OutOfMemoryError -> L59 java.io.IOException -> L5e java.lang.IllegalStateException -> Lc4
            if (r3 == 0) goto L96
            com.kwai.network.a.bd$a r2 = com.kwai.network.a.bd.a.FILE     // Catch: com.kwai.network.a.kc.c -> L47 java.lang.Throwable -> L54 java.lang.OutOfMemoryError -> L59 java.io.IOException -> L5e java.lang.IllegalStateException -> Lc4
            java.lang.String r3 = r3.getAbsolutePath()     // Catch: com.kwai.network.a.kc.c -> L47 java.lang.Throwable -> L54 java.lang.OutOfMemoryError -> L59 java.io.IOException -> L5e java.lang.IllegalStateException -> Lc4
            java.lang.String r2 = r2.b(r3)     // Catch: com.kwai.network.a.kc.c -> L47 java.lang.Throwable -> L54 java.lang.OutOfMemoryError -> L59 java.io.IOException -> L5e java.lang.IllegalStateException -> Lc4
        L96:
            r7.a()     // Catch: com.kwai.network.a.kc.c -> L47 java.lang.Throwable -> L54 java.lang.OutOfMemoryError -> L59 java.io.IOException -> L5e java.lang.IllegalStateException -> Lc4
            com.kwai.network.a.nb r1 = r7.a(r2)     // Catch: com.kwai.network.a.kc.c -> L47 java.lang.Throwable -> L54 java.lang.OutOfMemoryError -> L59 java.io.IOException -> L5e java.lang.IllegalStateException -> Lc4
        L9d:
            if (r1 == 0) goto La7
            boolean r2 = r1.a()     // Catch: com.kwai.network.a.kc.c -> L47 java.lang.Throwable -> L54 java.lang.OutOfMemoryError -> L59 java.io.IOException -> L5e java.lang.IllegalStateException -> Lc4
            if (r2 != 0) goto La6
            goto La7
        La6:
            return r1
        La7:
            com.kwai.network.a.mb$a r2 = com.kwai.network.a.mb.a.DECODING_ERROR     // Catch: com.kwai.network.a.kc.c -> L47 java.lang.Throwable -> L54 java.lang.OutOfMemoryError -> L59 java.io.IOException -> L5e java.lang.IllegalStateException -> Lc4
            r7.a(r2, r0)     // Catch: com.kwai.network.a.kc.c -> L47 java.lang.Throwable -> L54 java.lang.OutOfMemoryError -> L59 java.io.IOException -> L5e java.lang.IllegalStateException -> Lc4
            return r1
        Lad:
            com.kwai.network.a.jd.a(r1)
            com.kwai.network.a.mb$a r2 = com.kwai.network.a.mb.a.UNKNOWN
        Lb2:
            r7.a(r2, r1)
            goto Lca
        Lb6:
            com.kwai.network.a.jd.a(r1)
            com.kwai.network.a.mb$a r2 = com.kwai.network.a.mb.a.OUT_OF_MEMORY
            goto Lb2
        Lbc:
            com.kwai.network.a.jd.a(r1)
            com.kwai.network.a.mb$a r2 = com.kwai.network.a.mb.a.IO_ERROR
            goto Lb2
        Lc2:
            throw r0
        Lc3:
            r1 = r0
        Lc4:
            com.kwai.network.a.mb$a r2 = com.kwai.network.a.mb.a.NETWORK_DENIED
            r7.a(r2, r0)
            r0 = r1
        Lca:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.kc.i():com.kwai.network.a.nb");
    }

    public final boolean j() {
        AtomicBoolean atomicBoolean = this.a.g;
        if (atomicBoolean.get()) {
            synchronized (this.a.j) {
                if (atomicBoolean.get()) {
                    jd.a("ImageLoader is paused. Waiting...  [%s]", this.j);
                    try {
                        this.a.j.wait();
                        jd.a(".. Resume loading [%s]", this.j);
                    } catch (InterruptedException unused) {
                        jd.b("Task was interrupted [%s]", this.j);
                        return true;
                    }
                }
            }
        }
        return e();
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zE;
        if (j()) {
            return;
        }
        int i = this.m.l;
        if (i > 0) {
            jd.a("Delay %d ms before loading...  [%s]", Integer.valueOf(i), this.j);
            try {
                Thread.sleep(this.m.l);
                zE = e();
            } catch (InterruptedException unused) {
                jd.b("Task was interrupted [%s]", this.j);
                zE = true;
            }
        } else {
            zE = false;
        }
        if (zE) {
            return;
        }
        ReentrantLock reentrantLock = this.b.h;
        jd.a("Start display image task [%s]", this.j);
        if (reentrantLock.isLocked()) {
            jd.a("Image already is loading. Waiting... [%s]", this.j);
        }
        reentrantLock.lock();
        try {
            try {
                a();
                nb nbVarA = this.d.o.a(this.j);
                if (nbVarA == null || !nbVarA.a()) {
                    nbVarA = i();
                    if (nbVarA != null && nbVarA.a()) {
                        a();
                        if (d()) {
                            throw new c(this);
                        }
                        if (this.m.o != null) {
                            jd.a("PreProcess image before caching in memory [%s]", this.j);
                            Bitmap bitmap = nbVarA.a;
                            if (bitmap != null) {
                                nbVarA.a = this.m.o.a(bitmap);
                            }
                            if (nbVarA.a == null) {
                                jd.b("Pre-processor returned null [%s]", this.j);
                            }
                        }
                        if (this.m.h) {
                            jd.a("Cache image in memory [%s]", this.j);
                            this.d.o.a(this.j, nbVarA);
                        }
                    }
                    reentrantLock.unlock();
                    return;
                }
                this.q = qc.MEMORY_CACHE;
                jd.a("...Get cached bitmap from memory after waiting. [%s]", this.j);
                if (this.m.p != null) {
                    jd.a("PostProcess image before displaying [%s]", this.j);
                    Bitmap bitmapA = this.m.p.a(nbVarA.a);
                    nbVarA.a = bitmapA;
                    if (bitmapA == null) {
                        jd.b("Post-processor returned null [%s]", this.j);
                    }
                }
                a();
                if (d()) {
                    throw new c(this);
                }
                reentrantLock.unlock();
                a(new cc(nbVarA, this.b, this.a, this.q), this.p, this.c, this.a);
            } catch (c unused2) {
                if (!this.p && !d()) {
                    a(new a(this), false, this.c, this.a);
                }
                reentrantLock.unlock();
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void a(mb.a aVar, Throwable th) {
        if (this.p || d() || e()) {
            return;
        }
        a(new b(this, aVar, th), false, this.c, this.a);
    }

    public final void a() throws c {
        if (!f()) {
            if (g()) {
                throw new c(this);
            }
            return;
        }
        throw new c(this);
    }

    public final boolean a(int i, int i2) {
        File fileA = this.d.p.a(this.i);
        if (fileA == null || !fileA.exists()) {
            return false;
        }
        pc pcVar = new pc(i, i2);
        dc.a aVar = new dc.a();
        dc dcVar = this.m;
        aVar.a = dcVar.a;
        aVar.b = dcVar.b;
        aVar.c = dcVar.c;
        aVar.d = dcVar.d;
        aVar.e = dcVar.e;
        aVar.f = dcVar.f;
        aVar.g = dcVar.g;
        aVar.h = dcVar.h;
        aVar.i = dcVar.i;
        aVar.j = dcVar.j;
        aVar.k = dcVar.k;
        aVar.l = dcVar.l;
        aVar.m = dcVar.m;
        aVar.n = dcVar.n;
        aVar.o = dcVar.o;
        aVar.p = dcVar.p;
        aVar.q = dcVar.q;
        aVar.r = dcVar.r;
        aVar.s = dcVar.s;
        aVar.j = oc.IN_SAMPLE_INT;
        nb nbVarA = ((wc) this.h).a(new yc(this.j, bd.a.FILE.b(fileA.getAbsolutePath()), this.i, pcVar, sc.FIT_INSIDE, c(), new dc(aVar), this.n));
        Bitmap bitmapA = nbVarA != null ? nbVarA.a : null;
        if (bitmapA != null && this.d.f != null) {
            jd.a("Process image before cache on disk [%s]", this.j);
            bitmapA = this.d.f.a(bitmapA);
            if (bitmapA == null) {
                jd.b("Bitmap processor for disk cache returned null [%s]", this.j);
            }
        }
        if (bitmapA == null) {
            return false;
        }
        boolean zA = this.d.p.a(this.i, bitmapA);
        bitmapA.recycle();
        return zA;
    }

    public static void a(Runnable runnable, boolean z, Handler handler, hc hcVar) {
        if (z) {
            runnable.run();
        } else if (handler == null) {
            hcVar.d.execute(runnable);
        } else {
            handler.post(runnable);
        }
    }
}
