package com.kwai.network.a;

import android.graphics.Bitmap;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* loaded from: classes6.dex */
public class ac implements yb {
    public final LinkedHashMap<String, nb> a;
    public final int b;
    public int c;

    public ac(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.b = i;
        this.a = new LinkedHashMap<>(0, 0.75f, true);
    }

    @Override // com.kwai.network.a.yb
    public final nb a(String str) {
        nb nbVar;
        f.a(str, "key");
        synchronized (this) {
            nbVar = this.a.get(str);
        }
        return nbVar;
    }

    @Override // com.kwai.network.a.yb
    public final nb b(String str) {
        nb nbVarRemove;
        f.a(str, "key");
        synchronized (this) {
            try {
                nbVarRemove = this.a.remove(str);
                if (nbVarRemove != null) {
                    this.c -= a(nbVarRemove);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return nbVarRemove;
    }

    public final synchronized String toString() {
        return String.format("LruCache[maxSize=%d]", Integer.valueOf(this.b));
    }

    @Override // com.kwai.network.a.yb
    public Collection<String> a() {
        HashSet hashSet;
        synchronized (this) {
            hashSet = new HashSet(this.a.keySet());
        }
        return hashSet;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0070, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(int r4) {
        /*
            r3 = this;
        L0:
            monitor-enter(r3)
            int r0 = r3.c     // Catch: java.lang.Throwable -> L12
            if (r0 < 0) goto L52
            java.util.LinkedHashMap<java.lang.String, com.kwai.network.a.nb> r0 = r3.a     // Catch: java.lang.Throwable -> L12
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            int r0 = r3.c     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto L52
            goto L14
        L12:
            r4 = move-exception
            goto L71
        L14:
            int r0 = r3.c     // Catch: java.lang.Throwable -> L12
            if (r0 <= r4) goto L50
            java.util.LinkedHashMap<java.lang.String, com.kwai.network.a.nb> r0 = r3.a     // Catch: java.lang.Throwable -> L12
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L21
            goto L50
        L21:
            java.util.LinkedHashMap<java.lang.String, com.kwai.network.a.nb> r0 = r3.a     // Catch: java.lang.Throwable -> L12
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L12
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L12
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto L34
            goto L50
        L34:
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L12
            com.kwai.network.a.nb r0 = (com.kwai.network.a.nb) r0     // Catch: java.lang.Throwable -> L12
            java.util.LinkedHashMap<java.lang.String, com.kwai.network.a.nb> r2 = r3.a     // Catch: java.lang.Throwable -> L12
            r2.remove(r1)     // Catch: java.lang.Throwable -> L12
            int r1 = r3.c     // Catch: java.lang.Throwable -> L12
            int r0 = r3.a(r0)     // Catch: java.lang.Throwable -> L12
            int r1 = r1 - r0
            r3.c = r1     // Catch: java.lang.Throwable -> L12
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            goto L0
        L50:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            return
        L52:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L12
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L12
            r0.<init>()     // Catch: java.lang.Throwable -> L12
            java.lang.Class r1 = r3.getClass()     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L12
            r0.append(r1)     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = ".sizeOf() is reporting inconsistent results!"
            r0.append(r1)     // Catch: java.lang.Throwable -> L12
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L12
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L12
            throw r4     // Catch: java.lang.Throwable -> L12
        L71:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.ac.a(int):void");
    }

    @Override // com.kwai.network.a.yb
    public final boolean a(String str, nb nbVar) {
        f.a(str, "key");
        f.a(nbVar, "value");
        synchronized (this) {
            try {
                this.c += a(nbVar);
                nb nbVarPut = this.a.put(str, nbVar);
                if (nbVarPut != null) {
                    this.c -= a(nbVarPut);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        a(this.b);
        return true;
    }

    public final int a(nb nbVar) {
        Bitmap bitmap = nbVar.a;
        if (bitmap != null) {
            return bitmap.getRowBytes() * nbVar.a.getHeight();
        }
        return 0;
    }
}
