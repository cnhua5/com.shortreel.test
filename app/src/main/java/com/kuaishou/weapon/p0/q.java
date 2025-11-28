package com.kuaishou.weapon.p0;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.kuaishou.weapon.p0.jni.Engine;
import java.io.File;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes3.dex */
public class q {
    public static final int a = 3;
    public static q b = null;
    public static final String g = "1";
    public volatile boolean c = false;
    public dn d;
    public Context e;
    public t f;

    /* renamed from: com.kuaishou.weapon.p0.q$1 */
    public class AnonymousClass1 implements Runnable {
        public final /* synthetic */ String a;

        /* renamed from: com.kuaishou.weapon.p0.q$1$1 */
        public class C03341 extends TimerTask {
            public final /* synthetic */ r a;
            public final /* synthetic */ s b;

            public C03341(r rVar, s sVar) {
                rVar = rVar;
                sVar = sVar;
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                rVar.b(str);
                q.this.f.a(str);
                File file = new File(sVar.e);
                if (file.exists()) {
                    file.delete();
                }
            }
        }

        public AnonymousClass1(String str) {
            str = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            r rVarA;
            try {
                if (!TextUtils.isEmpty(str) && (rVarA = r.a(q.this.e.getApplicationContext(), true)) != null) {
                    s sVarD = rVarA.d(str);
                    if (sVarD == null) {
                        s sVarB = q.this.f.b(str);
                        if (sVarB != null) {
                            q.this.a(str, sVarB.e);
                            return;
                        }
                        return;
                    }
                    new Timer().schedule(new TimerTask() { // from class: com.kuaishou.weapon.p0.q.1.1
                        public final /* synthetic */ r a;
                        public final /* synthetic */ s b;

                        public C03341(r rVarA2, s sVarD2) {
                            rVar = rVarA2;
                            sVar = sVarD2;
                        }

                        @Override // java.util.TimerTask, java.lang.Runnable
                        public void run() {
                            rVar.b(str);
                            q.this.f.a(str);
                            File file = new File(sVar.e);
                            if (file.exists()) {
                                file.delete();
                            }
                        }
                    }, TTAdConstant.AD_MAX_EVENT_TIME);
                    rVarA2.b(str);
                    q.this.f.a(str);
                    File file = new File(sVarD2.e);
                    if (file.exists()) {
                        file.delete();
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public q(Context context) {
        this.e = context;
        this.d = dn.a(context);
        this.f = t.a(context);
    }

    public static void d() {
        try {
            dn dnVarA = dn.a();
            if (dnVarA != null) {
                dnVarA.b("W_S_V", "1");
            }
        } catch (Exception unused) {
        }
    }

    public void c() {
        for (s sVar : this.f.a()) {
            r rVarA = r.a();
            if ((rVarA != null ? rVarA.d(sVar.c) : null) == null) {
                a(sVar.a, sVar.d, (PackageInfo) null);
            }
        }
    }

    public static synchronized q a(Context context) {
        try {
            if (b == null) {
                b = new q(context);
            }
        } catch (Exception unused) {
            return null;
        } catch (Throwable th) {
            throw th;
        }
        return b;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public synchronized void b() {
        String canonicalPath;
        if (this.c) {
            return;
        }
        this.c = true;
        for (s sVar : this.f.a()) {
            try {
                canonicalPath = this.e.getFilesDir().getCanonicalPath();
            } catch (Throwable unused) {
                canonicalPath = null;
            }
            if (canonicalPath != null) {
                sVar.m = canonicalPath + bg.j + sVar.a;
                StringBuilder sb = new StringBuilder();
                sb.append(sVar.m);
                sb.append("/lib");
                dl.c(sb.toString());
                dl.c(sVar.m);
                dl.c(canonicalPath + "/.tmp");
            }
        }
        this.f.b();
        if (this.d.b(dn.d)) {
            this.f.c();
        } else {
            this.d.a(dn.d, Boolean.TRUE, true);
        }
        n.a().a(new u(this.e, 1, false));
    }

    public void a() {
        d();
        Engine.getInstance(this.e);
        WeaponHI.iD();
    }

    public void b(String str) {
        r rVarA;
        try {
            if (!TextUtils.isEmpty(str) && (rVarA = r.a()) != null) {
                rVarA.b(str);
            }
        } catch (Throwable unused) {
        }
    }

    public void a(String str) {
        try {
            n.a().a(new Runnable() { // from class: com.kuaishou.weapon.p0.q.1
                public final /* synthetic */ String a;

                /* renamed from: com.kuaishou.weapon.p0.q$1$1 */
                public class C03341 extends TimerTask {
                    public final /* synthetic */ r a;
                    public final /* synthetic */ s b;

                    public C03341(r rVarA2, s sVarD2) {
                        rVar = rVarA2;
                        sVar = sVarD2;
                    }

                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        rVar.b(str);
                        q.this.f.a(str);
                        File file = new File(sVar.e);
                        if (file.exists()) {
                            file.delete();
                        }
                    }
                }

                public AnonymousClass1(String str2) {
                    str = str2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    r rVarA2;
                    try {
                        if (!TextUtils.isEmpty(str) && (rVarA2 = r.a(q.this.e.getApplicationContext(), true)) != null) {
                            s sVarD2 = rVarA2.d(str);
                            if (sVarD2 == null) {
                                s sVarB = q.this.f.b(str);
                                if (sVarB != null) {
                                    q.this.a(str, sVarB.e);
                                    return;
                                }
                                return;
                            }
                            new Timer().schedule(new TimerTask() { // from class: com.kuaishou.weapon.p0.q.1.1
                                public final /* synthetic */ r a;
                                public final /* synthetic */ s b;

                                public C03341(r rVarA22, s sVarD22) {
                                    rVar = rVarA22;
                                    sVar = sVarD22;
                                }

                                @Override // java.util.TimerTask, java.lang.Runnable
                                public void run() {
                                    rVar.b(str);
                                    q.this.f.a(str);
                                    File file = new File(sVar.e);
                                    if (file.exists()) {
                                        file.delete();
                                    }
                                }
                            }, TTAdConstant.AD_MAX_EVENT_TIME);
                            rVarA22.b(str);
                            q.this.f.a(str);
                            File file = new File(sVarD22.e);
                            if (file.exists()) {
                                file.delete();
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    public void a(String str, String str2) {
        this.f.a(str);
        File file = new File(str2);
        if (file.exists()) {
            file.delete();
        }
    }

    public synchronized boolean a(int i, String str, PackageInfo packageInfo) {
        return a(i, str, null, false, packageInfo);
    }

    private synchronized boolean a(int i, String str, String str2, boolean z, PackageInfo packageInfo) {
        if (z) {
            if (this.f.c(i) != 1) {
                return false;
            }
        }
        s sVarA = this.f.a(i);
        if (sVarA == null) {
            this.f.b(i, -1);
            return false;
        }
        if (!dl.a(new File(sVarA.e))) {
            this.f.b(i, -1);
            return false;
        }
        if (packageInfo != null) {
            sVarA.r = packageInfo;
        }
        r rVarA = r.a(this.e.getApplicationContext(), true);
        if (!rVarA.a(sVarA, false)) {
            this.f.b(i, -1);
            rVarA.a(sVarA.e);
            return false;
        }
        s sVarC = rVarA.c(sVarA.e);
        sVarC.b = 1;
        sVarC.p = 1;
        this.f.a(sVarC);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.kuaishou.weapon.p0.q] */
    public boolean a(s sVar, String str, String str2) {
        q qVar;
        r rVarA;
        if (sVar == null) {
            return false;
        }
        File file = new File(sVar.e);
        if (!dl.a(file)) {
            return false;
        }
        try {
            if (!this.f.b(sVar.a)) {
                this.f.a(sVar);
            }
            rVarA = r.a(this.e.getApplicationContext(), true);
            t tVar = this.f;
            qVar = sVar.a;
            tVar.a(qVar, 1);
            b(sVar.c);
        } catch (Throwable unused) {
            qVar = this;
        }
        if (!rVarA.a(sVar, true)) {
            file.delete();
            a(sVar.a, sVar.d, null, true, null);
            this.f.a(sVar.a, 0);
            return false;
        }
        qVar = this;
        sVar = rVarA.c(sVar.e);
        if (sVar == null) {
            qVar.f.a(sVar.a, 0);
            return false;
        }
        try {
            s sVarA = qVar.f.a(sVar.a);
            File file2 = (sVarA == null || sVarA.d.equals(sVar.d)) ? null : new File(sVarA.e);
            sVar.b = 1;
            sVar.p = 1;
            if (qVar.f.a(sVar) > 0 && file2 != null && file2.exists()) {
                file2.delete();
            }
            qVar.f.a(sVar.a, 0);
            return true;
        } catch (Throwable unused2) {
            return false;
        }
    }
}
