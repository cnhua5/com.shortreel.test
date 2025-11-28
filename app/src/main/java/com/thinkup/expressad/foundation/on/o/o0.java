package com.thinkup.expressad.foundation.on.o;

import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class o0 implements oo<String, JSONObject> {
    private int n;
    private final int m = 1000;
    private final LinkedHashMap<String, JSONObject> o = new LinkedHashMap<>(0, 0.75f, true);

    private static int n() {
        return 1;
    }

    @Override // com.thinkup.expressad.foundation.on.o.oo
    public final /* synthetic */ void o(String str) {
        String str2 = str;
        if (str2 == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                if (this.o.remove(str2) != null) {
                    this.n--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized String toString() {
        return String.format("LruCache[maxSize=%d]", Integer.valueOf(this.m));
    }

    /* renamed from: m, reason: avoid collision after fix types in other method */
    private void m2(String str) {
        if (str == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                if (this.o.remove(str) != null) {
                    this.n--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.thinkup.expressad.foundation.on.o.oo
    public final void m() {
        o(-1);
    }

    @Override // com.thinkup.expressad.foundation.on.o.oo
    /* renamed from: o, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final JSONObject m(String str) {
        JSONObject jSONObject;
        if (str != null) {
            synchronized (this) {
                jSONObject = this.o.get(str);
            }
            return jSONObject;
        }
        throw new NullPointerException("key == null");
    }

    @Override // com.thinkup.expressad.foundation.on.o.oo
    public final boolean o(String str, JSONObject jSONObject) {
        if (str != null && jSONObject != null) {
            synchronized (this) {
                try {
                    this.n++;
                    if (this.o.put(str, jSONObject) != null) {
                        this.n--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            o(this.m);
            return true;
        }
        throw new NullPointerException("key == null || value == null");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x004c, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0069, code lost:
    
        throw new java.lang.IllegalStateException(com.thinkup.expressad.foundation.on.o.o0.class.getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void o(int r3) {
        /*
            r2 = this;
        L0:
            monitor-enter(r2)
            int r0 = r2.n     // Catch: java.lang.Throwable -> L12
            if (r0 < 0) goto L4d
            java.util.LinkedHashMap<java.lang.String, org.json.JSONObject> r0 = r2.o     // Catch: java.lang.Throwable -> L12
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            int r0 = r2.n     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto L4d
            goto L14
        L12:
            r3 = move-exception
            goto L6a
        L14:
            int r0 = r2.n     // Catch: java.lang.Throwable -> L12
            if (r0 <= r3) goto L4b
            java.util.LinkedHashMap<java.lang.String, org.json.JSONObject> r0 = r2.o     // Catch: java.lang.Throwable -> L12
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L21
            goto L4b
        L21:
            java.util.LinkedHashMap<java.lang.String, org.json.JSONObject> r0 = r2.o     // Catch: java.lang.Throwable -> L12
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L12
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L12
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto L35
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            goto L4c
        L35:
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L12
            r0.getValue()     // Catch: java.lang.Throwable -> L12
            java.util.LinkedHashMap<java.lang.String, org.json.JSONObject> r0 = r2.o     // Catch: java.lang.Throwable -> L49
            r0.remove(r1)     // Catch: java.lang.Throwable -> L49
            int r0 = r2.n     // Catch: java.lang.Throwable -> L49
            int r0 = r0 + (-1)
            r2.n = r0     // Catch: java.lang.Throwable -> L49
        L49:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            goto L0
        L4b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
        L4c:
            return
        L4d:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L12
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L12
            r0.<init>()     // Catch: java.lang.Throwable -> L12
            java.lang.Class<com.thinkup.expressad.foundation.on.o.o0> r1 = com.thinkup.expressad.foundation.on.o.o0.class
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L12
            r0.append(r1)     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = ".sizeOf() is reporting inconsistent results!"
            r0.append(r1)     // Catch: java.lang.Throwable -> L12
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L12
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L12
            throw r3     // Catch: java.lang.Throwable -> L12
        L6a:
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.foundation.on.o.o0.o(int):void");
    }

    @Override // com.thinkup.expressad.foundation.on.o.oo
    public final Collection<String> o() {
        HashSet hashSet;
        synchronized (this) {
            hashSet = new HashSet(this.o.keySet());
        }
        return hashSet;
    }
}
