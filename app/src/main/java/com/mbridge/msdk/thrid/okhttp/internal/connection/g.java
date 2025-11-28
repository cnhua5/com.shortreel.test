package com.mbridge.msdk.thrid.okhttp.internal.connection;

import com.mbridge.msdk.thrid.okhttp.a0;
import com.mbridge.msdk.thrid.okhttp.h;
import com.mbridge.msdk.thrid.okhttp.internal.connection.f;
import com.mbridge.msdk.thrid.okhttp.n;
import com.mbridge.msdk.thrid.okhttp.r;
import com.mbridge.msdk.thrid.okhttp.t;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.List;

/* loaded from: classes6.dex */
public final class g {
    static final /* synthetic */ boolean o = true;
    public final com.mbridge.msdk.thrid.okhttp.a a;
    private f.a b;
    private a0 c;
    private final h d;
    public final com.mbridge.msdk.thrid.okhttp.d e;
    public final n f;
    private final Object g;
    private final f h;
    private int i;
    private c j;
    private boolean k;
    private boolean l;
    private boolean m;
    private com.mbridge.msdk.thrid.okhttp.internal.http.c n;

    public static final class a extends WeakReference<g> {
        public final Object a;

        public a(g gVar, Object obj) {
            super(gVar);
            this.a = obj;
        }
    }

    public g(h hVar, com.mbridge.msdk.thrid.okhttp.a aVar, com.mbridge.msdk.thrid.okhttp.d dVar, n nVar, Object obj) {
        this.d = hVar;
        this.a = aVar;
        this.e = dVar;
        this.f = nVar;
        this.h = new f(aVar, i(), dVar, nVar);
        this.g = obj;
    }

    private Socket g() {
        if (!o && !Thread.holdsLock(this.d)) {
            throw new AssertionError();
        }
        c cVar = this.j;
        if (cVar == null || !cVar.k) {
            return null;
        }
        return a(false, false, true);
    }

    private d i() {
        return com.mbridge.msdk.thrid.okhttp.internal.a.a.a(this.d);
    }

    public com.mbridge.msdk.thrid.okhttp.internal.http.c a(t tVar, r.a aVar, boolean z) {
        try {
            com.mbridge.msdk.thrid.okhttp.internal.http.c cVarA = a(aVar.a(), aVar.b(), aVar.c(), tVar.t(), tVar.z(), z).a(tVar, aVar, this);
            synchronized (this.d) {
                this.n = cVarA;
            }
            return cVarA;
        } catch (IOException e) {
            throw new e(e);
        }
    }

    public com.mbridge.msdk.thrid.okhttp.internal.http.c b() {
        com.mbridge.msdk.thrid.okhttp.internal.http.c cVar;
        synchronized (this.d) {
            cVar = this.n;
        }
        return cVar;
    }

    public synchronized c c() {
        return this.j;
    }

    public boolean d() {
        if (this.c != null) {
            return true;
        }
        f.a aVar = this.b;
        return (aVar != null && aVar.b()) || this.h.a();
    }

    public void e() throws IOException {
        c cVar;
        Socket socketA;
        synchronized (this.d) {
            cVar = this.j;
            socketA = a(true, false, false);
            if (this.j != null) {
                cVar = null;
            }
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a(socketA);
        if (cVar != null) {
            this.f.connectionReleased(this.e, cVar);
        }
    }

    public void f() throws IOException {
        c cVar;
        Socket socketA;
        synchronized (this.d) {
            cVar = this.j;
            socketA = a(false, true, false);
            if (this.j != null) {
                cVar = null;
            }
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a(socketA);
        if (cVar != null) {
            com.mbridge.msdk.thrid.okhttp.internal.a.a.a(this.e, (IOException) null);
            this.f.connectionReleased(this.e, cVar);
            this.f.callEnd(this.e);
        }
    }

    public a0 h() {
        return this.c;
    }

    public String toString() {
        c cVarC = c();
        return cVarC != null ? cVarC.toString() : this.a.toString();
    }

    public Socket b(c cVar) {
        if (!o && !Thread.holdsLock(this.d)) {
            throw new AssertionError();
        }
        if (this.n == null && this.j.n.size() == 1) {
            Reference<g> reference = this.j.n.get(0);
            Socket socketA = a(true, false, false);
            this.j = cVar;
            cVar.n.add(reference);
            return socketA;
        }
        throw new IllegalStateException();
    }

    private c a(int i, int i2, int i3, int i4, boolean z, boolean z2) throws Throwable {
        while (true) {
            c cVarA = a(i, i2, i3, i4, z);
            boolean z3 = z;
            int i5 = i4;
            int i6 = i3;
            int i7 = i2;
            int i8 = i;
            synchronized (this.d) {
                try {
                    if (cVarA.l == 0 && !cVarA.f()) {
                        return cVarA;
                    }
                    if (cVarA.a(z2)) {
                        return cVarA;
                    }
                    e();
                    i = i8;
                    i2 = i7;
                    i3 = i6;
                    i4 = i5;
                    z = z3;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private c a(int i, int i2, int i3, int i4, boolean z) throws Throwable {
        c cVar;
        Socket socketG;
        c cVar2;
        Socket socketA;
        a0 a0VarC;
        boolean z2;
        boolean z3;
        c cVar3;
        f.a aVar;
        synchronized (this.d) {
            try {
                if (!this.l) {
                    if (this.n == null) {
                        if (!this.m) {
                            cVar = this.j;
                            socketG = g();
                            cVar2 = this.j;
                            socketA = null;
                            if (cVar2 != null) {
                                cVar = null;
                            } else {
                                cVar2 = null;
                            }
                            if (!this.k) {
                                cVar = null;
                            }
                            if (cVar2 == null) {
                                com.mbridge.msdk.thrid.okhttp.internal.a.a.a(this.d, this.a, this, null);
                                c cVar4 = this.j;
                                if (cVar4 != null) {
                                    z2 = true;
                                    cVar2 = cVar4;
                                    a0VarC = null;
                                } else {
                                    a0VarC = this.c;
                                }
                            } else {
                                a0VarC = null;
                            }
                            z2 = false;
                        } else {
                            throw new IOException("Canceled");
                        }
                    } else {
                        throw new IllegalStateException("codec != null");
                    }
                } else {
                    throw new IllegalStateException("released");
                }
            } finally {
            }
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a(socketG);
        if (cVar != null) {
            this.f.connectionReleased(this.e, cVar);
        }
        if (z2) {
            this.f.connectionAcquired(this.e, cVar2);
        }
        if (cVar2 != null) {
            this.c = this.j.c();
            return cVar2;
        }
        if (a0VarC != null || ((aVar = this.b) != null && aVar.b())) {
            z3 = false;
        } else {
            this.b = this.h.c();
            z3 = true;
        }
        synchronized (this.d) {
            try {
                if (this.m) {
                    throw new IOException("Canceled");
                }
                if (z3) {
                    List<a0> listA = this.b.a();
                    int size = listA.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 >= size) {
                            break;
                        }
                        a0 a0Var = listA.get(i5);
                        com.mbridge.msdk.thrid.okhttp.internal.a.a.a(this.d, this.a, this, a0Var);
                        c cVar5 = this.j;
                        if (cVar5 != null) {
                            this.c = a0Var;
                            z2 = true;
                            cVar2 = cVar5;
                            break;
                        }
                        i5++;
                    }
                }
                if (!z2) {
                    if (a0VarC == null) {
                        a0VarC = this.b.c();
                    }
                    this.c = a0VarC;
                    this.i = 0;
                    cVar2 = new c(this.d, a0VarC);
                    a(cVar2, false);
                }
                cVar3 = cVar2;
            } finally {
            }
        }
        if (z2) {
            this.f.connectionAcquired(this.e, cVar3);
            return cVar3;
        }
        cVar3.a(i, i2, i3, i4, z, this.e, this.f);
        i().a(cVar3.c());
        synchronized (this.d) {
            try {
                this.k = true;
                com.mbridge.msdk.thrid.okhttp.internal.a.a.b(this.d, cVar3);
                if (cVar3.f()) {
                    socketA = com.mbridge.msdk.thrid.okhttp.internal.a.a.a(this.d, this.a, this);
                    cVar3 = this.j;
                }
            } finally {
            }
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a(socketA);
        this.f.connectionAcquired(this.e, cVar3);
        return cVar3;
    }

    public void a(boolean z, com.mbridge.msdk.thrid.okhttp.internal.http.c cVar, long j, IOException iOException) throws IOException {
        c cVar2;
        Socket socketA;
        boolean z2;
        this.f.responseBodyEnd(this.e, j);
        synchronized (this.d) {
            if (cVar != null) {
                try {
                    if (cVar == this.n) {
                        if (!z) {
                            this.j.l++;
                        }
                        cVar2 = this.j;
                        socketA = a(z, false, true);
                        if (this.j != null) {
                            cVar2 = null;
                        }
                        z2 = this.l;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            throw new IllegalStateException("expected " + this.n + " but was " + cVar);
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a(socketA);
        if (cVar2 != null) {
            this.f.connectionReleased(this.e, cVar2);
        }
        if (iOException != null) {
            this.f.callFailed(this.e, com.mbridge.msdk.thrid.okhttp.internal.a.a.a(this.e, iOException));
        } else if (z2) {
            com.mbridge.msdk.thrid.okhttp.internal.a.a.a(this.e, (IOException) null);
            this.f.callEnd(this.e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.net.Socket a(boolean r2, boolean r3, boolean r4) {
        /*
            r1 = this;
            boolean r0 = com.mbridge.msdk.thrid.okhttp.internal.connection.g.o
            if (r0 != 0) goto L13
            com.mbridge.msdk.thrid.okhttp.h r0 = r1.d
            boolean r0 = java.lang.Thread.holdsLock(r0)
            if (r0 == 0) goto Ld
            goto L13
        Ld:
            java.lang.AssertionError r2 = new java.lang.AssertionError
            r2.<init>()
            throw r2
        L13:
            r0 = 0
            if (r4 == 0) goto L18
            r1.n = r0
        L18:
            r4 = 1
            if (r3 == 0) goto L1d
            r1.l = r4
        L1d:
            com.mbridge.msdk.thrid.okhttp.internal.connection.c r3 = r1.j
            if (r3 == 0) goto L5d
            if (r2 == 0) goto L25
            r3.k = r4
        L25:
            com.mbridge.msdk.thrid.okhttp.internal.http.c r2 = r1.n
            if (r2 != 0) goto L5d
            boolean r2 = r1.l
            if (r2 != 0) goto L31
            boolean r2 = r3.k
            if (r2 == 0) goto L5d
        L31:
            r1.a(r3)
            com.mbridge.msdk.thrid.okhttp.internal.connection.c r2 = r1.j
            java.util.List<java.lang.ref.Reference<com.mbridge.msdk.thrid.okhttp.internal.connection.g>> r2 = r2.n
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L59
            com.mbridge.msdk.thrid.okhttp.internal.connection.c r2 = r1.j
            long r3 = java.lang.System.nanoTime()
            r2.o = r3
            com.mbridge.msdk.thrid.okhttp.internal.a r2 = com.mbridge.msdk.thrid.okhttp.internal.a.a
            com.mbridge.msdk.thrid.okhttp.h r3 = r1.d
            com.mbridge.msdk.thrid.okhttp.internal.connection.c r4 = r1.j
            boolean r2 = r2.a(r3, r4)
            if (r2 == 0) goto L59
            com.mbridge.msdk.thrid.okhttp.internal.connection.c r2 = r1.j
            java.net.Socket r2 = r2.g()
            goto L5a
        L59:
            r2 = r0
        L5a:
            r1.j = r0
            return r2
        L5d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.internal.connection.g.a(boolean, boolean, boolean):java.net.Socket");
    }

    public void a() throws IOException {
        com.mbridge.msdk.thrid.okhttp.internal.http.c cVar;
        c cVar2;
        synchronized (this.d) {
            this.m = true;
            cVar = this.n;
            cVar2 = this.j;
        }
        if (cVar != null) {
            cVar.cancel();
        } else if (cVar2 != null) {
            cVar2.d();
        }
    }

    public void a(IOException iOException) throws IOException {
        c cVar;
        boolean z;
        Socket socketA;
        synchronized (this.d) {
            try {
                cVar = null;
                if (iOException instanceof com.mbridge.msdk.thrid.okhttp.internal.http2.n) {
                    com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar = ((com.mbridge.msdk.thrid.okhttp.internal.http2.n) iOException).a;
                    if (bVar == com.mbridge.msdk.thrid.okhttp.internal.http2.b.REFUSED_STREAM) {
                        int i = this.i + 1;
                        this.i = i;
                        if (i > 1) {
                            this.c = null;
                            z = true;
                        }
                        z = false;
                    } else {
                        if (bVar != com.mbridge.msdk.thrid.okhttp.internal.http2.b.CANCEL) {
                            this.c = null;
                            z = true;
                        }
                        z = false;
                    }
                } else {
                    c cVar2 = this.j;
                    if (cVar2 != null && (!cVar2.f() || (iOException instanceof com.mbridge.msdk.thrid.okhttp.internal.http2.a))) {
                        if (this.j.l == 0) {
                            a0 a0Var = this.c;
                            if (a0Var != null && iOException != null) {
                                this.h.a(a0Var, iOException);
                            }
                            this.c = null;
                        }
                        z = true;
                    }
                    z = false;
                }
                c cVar3 = this.j;
                socketA = a(z, false, true);
                if (this.j == null && this.k) {
                    cVar = cVar3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a(socketA);
        if (cVar != null) {
            this.f.connectionReleased(this.e, cVar);
        }
    }

    public void a(c cVar, boolean z) {
        if (!o && !Thread.holdsLock(this.d)) {
            throw new AssertionError();
        }
        if (this.j == null) {
            this.j = cVar;
            this.k = z;
            cVar.n.add(new a(this, this.g));
            return;
        }
        throw new IllegalStateException();
    }

    private void a(c cVar) {
        int size = cVar.n.size();
        for (int i = 0; i < size; i++) {
            if (cVar.n.get(i).get() == this) {
                cVar.n.remove(i);
                return;
            }
        }
        throw new IllegalStateException();
    }
}
