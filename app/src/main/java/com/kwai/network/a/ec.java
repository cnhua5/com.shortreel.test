package com.kwai.network.a;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.ss.texturerender.TextureRenderKeys;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes6.dex */
public class ec {
    public static final String d = "ec";
    public static volatile ec e;
    public volatile fc a;
    public hc b;
    public ob c = new pb();

    public static ec a() {
        if (e == null) {
            synchronized (ec.class) {
                try {
                    if (e == null) {
                        e = new ec();
                    }
                } finally {
                }
            }
        }
        return e;
    }

    public synchronized void a(fc fcVar) {
        try {
            if (fcVar == null) {
                throw new IllegalArgumentException("ImageLoader configuration can not be initialized with null");
            }
            if (this.a == null) {
                jd.a("Initialize ImageLoader with configuration", new Object[0]);
                this.b = new hc(fcVar);
                this.a = fcVar;
            } else {
                jd.c("Try to initialize ImageLoader which had already been initialized before. To re-init ImageLoader with new configuration call ImageLoader.destroy() at first.", new Object[0]);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static Handler a(dc dcVar) {
        Handler handler = dcVar.r;
        if (dcVar.s) {
            return null;
        }
        return (handler == null && Looper.myLooper() == Looper.getMainLooper()) ? new Handler() : handler;
    }

    public void a(String str, cd cdVar, dc dcVar, ob obVar, gd gdVar) {
        if (this.a == null) {
            throw new IllegalStateException("ImageLoader must be init with configuration before using");
        }
        if (cdVar == null) {
            throw new IllegalArgumentException("Wrong arguments were passed to displayImage() method (ImageView reference must not be null)");
        }
        if (obVar == null) {
            obVar = this.c;
        }
        ob obVar2 = obVar;
        if (dcVar == null) {
            dcVar = this.a.s;
        }
        dc dcVar2 = dcVar;
        if (TextUtils.isEmpty(str)) {
            this.b.e.remove(Integer.valueOf(cdVar.b()));
            obVar2.b(str, cdVar.d());
            if (dcVar2.e == null && dcVar2.b == 0) {
                cdVar.a((Drawable) null);
            } else {
                Resources resources = this.a.a;
                int i = dcVar2.b;
                cdVar.a(i != 0 ? resources.getDrawable(i) : dcVar2.e);
            }
            obVar2.a(str, cdVar.d(), (nb) null);
            return;
        }
        pc pcVarA = id.a(cdVar, this.a.a());
        String str2 = str + "_" + pcVarA.a + TextureRenderKeys.KEY_IS_X + pcVarA.b;
        this.b.e.put(Integer.valueOf(cdVar.b()), str2);
        obVar2.b(str, cdVar.d());
        nb nbVarA = this.a.o.a(str2);
        if (nbVarA != null && nbVarA.a()) {
            jd.a("Load image from memory cache [%s]", str2);
            if (dcVar2.p != null) {
                hc hcVar = this.b;
                ReentrantLock reentrantLock = hcVar.f.get(str);
                if (reentrantLock == null) {
                    reentrantLock = new ReentrantLock();
                    hcVar.f.put(str, reentrantLock);
                }
                lc lcVar = new lc(this.b, nbVarA, new ic(str, cdVar, pcVarA, str2, dcVar2, obVar2, gdVar, reentrantLock), a(dcVar2));
                if (dcVar2.s) {
                    lcVar.run();
                    return;
                }
                hc hcVar2 = this.b;
                hcVar2.a();
                hcVar2.c.execute(lcVar);
                return;
            }
            zc zcVar = dcVar2.q;
            qc qcVar = qc.NETWORK;
            zcVar.getClass();
            cdVar.a(nbVarA.a);
            obVar2.a(str, cdVar.d(), nbVarA);
            return;
        }
        if (dcVar2.d == null && dcVar2.a == 0) {
            if (dcVar2.g) {
                cdVar.a((Drawable) null);
            }
        } else {
            Resources resources2 = this.a.a;
            int i2 = dcVar2.a;
            cdVar.a(i2 != 0 ? resources2.getDrawable(i2) : dcVar2.d);
        }
        hc hcVar3 = this.b;
        ReentrantLock reentrantLock2 = hcVar3.f.get(str);
        if (reentrantLock2 == null) {
            reentrantLock2 = new ReentrantLock();
            hcVar3.f.put(str, reentrantLock2);
        }
        kc kcVar = new kc(this.b, new ic(str, cdVar, pcVarA, str2, dcVar2, obVar2, gdVar, reentrantLock2), a(dcVar2));
        if (dcVar2.s) {
            kcVar.run();
        } else {
            hc hcVar4 = this.b;
            hcVar4.d.execute(new gc(hcVar4, kcVar));
        }
    }

    public void a(String str, pc pcVar, dc dcVar, ob obVar) {
        if (this.a == null) {
            throw new IllegalStateException("ImageLoader must be init with configuration before using");
        }
        if (pcVar == null) {
            pcVar = this.a.a();
        }
        if (dcVar == null) {
            dcVar = this.a.s;
        }
        a(str, new ed(str, pcVar, sc.CROP), dcVar, obVar, null);
    }
}
