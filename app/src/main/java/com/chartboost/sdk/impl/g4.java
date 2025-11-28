package com.chartboost.sdk.impl;

import androidx.annotation.NonNull;
import com.chartboost.sdk.impl.ma;
import com.chartboost.sdk.internal.Model.CBError;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public class g4 {
    public final Executor a;
    public final g2 b;
    public final h2 c;
    public final AtomicReference<o9> d;
    public final ba e;
    public final f5 f;
    public int g = 1;
    public i1 h = null;
    public final PriorityQueue<h1> i = new PriorityQueue<>();
    public final l4 j;

    public g4(Executor executor, f5 f5Var, g2 g2Var, h2 h2Var, AtomicReference<o9> atomicReference, ba baVar, l4 l4Var) {
        this.a = executor;
        this.f = f5Var;
        this.b = g2Var;
        this.c = h2Var;
        this.d = atomicReference;
        this.e = baVar;
        this.j = l4Var;
    }

    public synchronized void a(AtomicInteger atomicInteger) {
        atomicInteger.set(-10000);
        if (this.g == 2) {
            i1 i1Var = this.h;
            if (i1Var.m.g == atomicInteger && i1Var.b()) {
                this.h = null;
                d();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0146 A[PHI: r9
  0x0146: PHI (r9v6 long) = (r9v3 long), (r9v2 long) binds: [B:68:0x016c, B:62:0x0143] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void b() {
        /*
            Method dump skipped, instructions count: 410
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.sdk.impl.g4.b():void");
    }

    public synchronized void c() {
        try {
            int i = this.g;
            if (i == 3) {
                b7.a("Change state to DOWNLOADING", null);
                this.g = 2;
            } else if (i == 4) {
                b7.a("Change state to IDLE", null);
                this.g = 1;
                d();
            }
        } finally {
        }
    }

    public final void d() throws IOException {
        h1 h1VarPoll;
        h1 h1VarPeek;
        if (this.h != null && (h1VarPeek = this.i.peek()) != null && this.h.m.b.getValue() > h1VarPeek.b.getValue() && this.h.b()) {
            this.i.add(this.h.m);
            this.h = null;
        }
        while (this.h == null && (h1VarPoll = this.i.poll()) != null) {
            if (h1VarPoll.g.get() > 0) {
                File file = new File(this.f.a().a, h1VarPoll.e);
                if (file.exists() || file.mkdirs() || file.isDirectory()) {
                    File file2 = new File(file, h1VarPoll.c);
                    if (file2.exists()) {
                        this.f.d(file2);
                        h1VarPoll.a(this.a, true);
                    } else {
                        i1 i1Var = new i1(this, this.c, h1VarPoll, file2, this.b.getAppId());
                        this.h = i1Var;
                        this.b.a(i1Var);
                    }
                } else {
                    b7.b("Unable to create directory " + file.getPath(), null);
                    h1VarPoll.a(this.a, false);
                }
            }
        }
        if (this.h != null) {
            if (this.g != 2) {
                b7.a("Change state to DOWNLOADING", null);
                this.g = 2;
                return;
            }
            return;
        }
        if (this.g != 1) {
            b7.a("Change state to IDLE", null);
            this.g = 1;
        }
    }

    public synchronized void a(k8 k8Var, @NonNull Map<String, c1> map, AtomicInteger atomicInteger, d1 d1Var, String str) {
        try {
            AtomicInteger atomicInteger2 = new AtomicInteger();
            AtomicReference atomicReference = new AtomicReference(d1Var);
            for (c1 c1Var : map.values()) {
                k8 k8Var2 = k8Var;
                AtomicInteger atomicInteger3 = atomicInteger;
                String str2 = str;
                this.i.add(new h1(k8Var2, c1Var.b, c1Var.c, c1Var.a, atomicInteger3, atomicReference, atomicInteger2, str2));
                k8Var = k8Var2;
                atomicInteger = atomicInteger3;
                str = str2;
            }
            int i = this.g;
            if (i == 1 || i == 2) {
                d();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void a(i1 i1Var, CBError cBError, CBNetworkServerResponse cBNetworkServerResponse) {
        String str;
        try {
            int i = this.g;
            if (i == 2 || i == 3) {
                if (i1Var != this.h) {
                    return;
                }
                this.h = null;
                long millis = TimeUnit.NANOSECONDS.toMillis(i1Var.processingNs);
                h1 h1Var = i1Var.m;
                h1Var.i.addAndGet((int) millis);
                h1Var.a(this.a, cBError == null);
                if (cBError == null) {
                    b7.a("Downloaded " + h1Var.d, null);
                } else {
                    String str2 = i1Var.m.f;
                    String errorDesc = cBError.getErrorDesc();
                    StringBuilder sb = new StringBuilder();
                    sb.append("Failed to download ");
                    sb.append(h1Var.d);
                    if (cBNetworkServerResponse != null) {
                        str = " Status code=" + cBNetworkServerResponse.getStatusCode();
                    } else {
                        str = "";
                    }
                    sb.append(str);
                    sb.append(" Error message=");
                    sb.append(errorDesc);
                    b7.a(sb.toString(), null);
                    this.j.mo7160track(new j4(ma.a.ASSET_DOWNLOAD_ERROR, "Name: " + h1Var.c + " Url: " + h1Var.d + " Error: " + errorDesc, str2, "", null));
                }
                if (this.g == 3) {
                    b7.a("Change state to PAUSED", null);
                    this.g = 4;
                } else {
                    d();
                }
            }
        } finally {
        }
    }

    public synchronized void a() {
        try {
            int i = this.g;
            if (i == 1) {
                b7.a("Change state to PAUSED", null);
                this.g = 4;
            } else if (i == 2) {
                if (this.h.b()) {
                    this.i.add(this.h.m);
                    this.h = null;
                    b7.a("Change state to PAUSED", null);
                    this.g = 4;
                } else {
                    b7.a("Change state to PAUSING", null);
                    this.g = 3;
                }
            }
        } finally {
        }
    }
}
