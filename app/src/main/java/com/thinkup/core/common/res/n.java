package com.thinkup.core.common.res;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class n<K, V> {
    private int m;
    private int m0;
    private int n;
    private final LinkedHashMap<K, V> o;
    private int o0;
    private int om;
    private int on;
    private int oo;

    public n(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.n = i;
        this.o = new LinkedHashMap<>(0, 0.75f, true);
    }

    private static V m() {
        return null;
    }

    private synchronized int m0() {
        return this.o0;
    }

    private synchronized Map<K, V> mm() {
        return new LinkedHashMap(this.o);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0088, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void mn() {
        /*
            r6 = this;
            java.util.LinkedHashMap<K, V> r0 = r6.o
            monitor-enter(r0)
        L3:
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L47
            int r1 = r6.m     // Catch: java.lang.Throwable -> L15
            if (r1 < 0) goto L6a
            java.util.LinkedHashMap<K, V> r1 = r6.o     // Catch: java.lang.Throwable -> L15
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L15
            if (r1 == 0) goto L18
            int r1 = r6.m     // Catch: java.lang.Throwable -> L15
            if (r1 != 0) goto L6a
            goto L18
        L15:
            r1 = move-exception
            goto L89
        L18:
            int r1 = r6.m     // Catch: java.lang.Throwable -> L15
            if (r1 != 0) goto L1e
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L15
            goto L40
        L1e:
            java.util.LinkedHashMap<K, V> r1 = r6.o     // Catch: java.lang.Throwable -> L15
            java.util.Set r1 = r1.entrySet()     // Catch: java.lang.Throwable -> L15
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L15
            r2 = 0
            if (r1 <= 0) goto L3c
            java.util.LinkedHashMap<K, V> r1 = r6.o     // Catch: java.lang.Throwable -> L15
            java.util.Set r1 = r1.entrySet()     // Catch: java.lang.Throwable -> L15
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L15
            java.lang.Object r1 = r1.next()     // Catch: java.lang.Throwable -> L15
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Throwable -> L15
            goto L3d
        L3c:
            r1 = r2
        L3d:
            if (r1 != 0) goto L49
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L15
        L40:
            java.util.LinkedHashMap<K, V> r1 = r6.o     // Catch: java.lang.Throwable -> L47
            r1.clear()     // Catch: java.lang.Throwable -> L47
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L47
            return
        L47:
            r1 = move-exception
            goto L8b
        L49:
            java.lang.Object r3 = r1.getKey()     // Catch: java.lang.Throwable -> L15
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L15
            java.util.LinkedHashMap<K, V> r4 = r6.o     // Catch: java.lang.Throwable -> L15
            r4.remove(r3)     // Catch: java.lang.Throwable -> L15
            int r4 = r6.m     // Catch: java.lang.Throwable -> L15
            int r5 = r6.n(r3, r1)     // Catch: java.lang.Throwable -> L15
            int r4 = r4 - r5
            r6.m = r4     // Catch: java.lang.Throwable -> L15
            int r4 = r6.om     // Catch: java.lang.Throwable -> L15
            r5 = 1
            int r4 = r4 + r5
            r6.om = r4     // Catch: java.lang.Throwable -> L15
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L15
            r6.o(r5, r3, r1, r2)     // Catch: java.lang.Throwable -> L47
            goto L3
        L6a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L15
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L15
            r2.<init>()     // Catch: java.lang.Throwable -> L15
            java.lang.Class r3 = r6.getClass()     // Catch: java.lang.Throwable -> L15
            java.lang.String r3 = r3.getName()     // Catch: java.lang.Throwable -> L15
            r2.append(r3)     // Catch: java.lang.Throwable -> L15
            java.lang.String r3 = ".sizeOf() is reporting inconsistent results!"
            r2.append(r3)     // Catch: java.lang.Throwable -> L15
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L15
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L15
            throw r1     // Catch: java.lang.Throwable -> L15
        L89:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L47
            throw r1     // Catch: java.lang.Throwable -> L47
        L8b:
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.res.n.mn():void");
    }

    private synchronized int mo() {
        return this.om;
    }

    private int n(K k, V v) {
        int iO = o(k, v);
        if (iO >= 0) {
            return iO;
        }
        throw new IllegalStateException("Negative size: " + k + "=" + v);
    }

    private synchronized int o0() {
        return this.n;
    }

    private synchronized int om() {
        return this.m0;
    }

    private synchronized int on() {
        return this.oo;
    }

    private synchronized int oo() {
        return this.on;
    }

    public int o(K k, V v) {
        return 1;
    }

    public final synchronized String toString() {
        int i;
        int i2;
        try {
            i = this.on;
            i2 = this.m0 + i;
        } catch (Throwable th) {
            throw th;
        }
        return String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.n), Integer.valueOf(this.on), Integer.valueOf(this.m0), Integer.valueOf(i2 != 0 ? (i * 100) / i2 : 0));
    }

    public final V m(K k, V v) {
        V vPut;
        if (k == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            try {
                this.o0++;
                this.m += n(k, v);
                vPut = this.o.put(k, v);
                if (vPut != null) {
                    this.m -= n(k, vPut);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (vPut != null) {
            o(false, k, vPut, v);
        }
        m(this.n);
        return vPut;
    }

    public void o(boolean z, K k, V v, V v2) {
    }

    private synchronized int n() {
        return this.m;
    }

    private void o(int i) {
        if (i > 0) {
            synchronized (this) {
                this.n = i;
            }
            m(i);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    public final V o(K k) {
        if (k != null) {
            synchronized (this) {
                try {
                    V v = this.o.get(k);
                    if (v != null) {
                        this.on++;
                        return v;
                    }
                    this.m0++;
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new NullPointerException("key == null");
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0063, code lost:
    
        r5.m = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0096, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results! --> size: " + r5.m + ", map.isEmpty(): " + r5.o.isEmpty());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m(int r6) {
        /*
            r5 = this;
        L0:
            monitor-enter(r5)
            int r0 = r5.m     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            if (r0 < 0) goto L62
            java.util.LinkedHashMap<K, V> r0 = r5.o     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            if (r0 == 0) goto L18
            int r0 = r5.m     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            if (r0 != 0) goto L62
            goto L18
        L12:
            r6 = move-exception
            goto L9c
        L15:
            r6 = move-exception
            goto L97
        L18:
            int r0 = r5.m     // Catch: java.lang.Throwable -> L12
            if (r0 > r6) goto L1e
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            return
        L1e:
            java.util.LinkedHashMap<K, V> r0 = r5.o     // Catch: java.lang.Throwable -> L12
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L12
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L12
            r1 = 0
            if (r0 <= 0) goto L3c
            java.util.LinkedHashMap<K, V> r0 = r5.o     // Catch: java.lang.Throwable -> L12
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L12
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L12
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L12
            goto L3d
        L3c:
            r0 = r1
        L3d:
            if (r0 != 0) goto L41
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            return
        L41:
            java.lang.Object r2 = r0.getKey()     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L12
            java.util.LinkedHashMap<K, V> r3 = r5.o     // Catch: java.lang.Throwable -> L12
            r3.remove(r2)     // Catch: java.lang.Throwable -> L12
            int r3 = r5.m     // Catch: java.lang.Throwable -> L12
            int r4 = r5.n(r2, r0)     // Catch: java.lang.Throwable -> L12
            int r3 = r3 - r4
            r5.m = r3     // Catch: java.lang.Throwable -> L12
            int r3 = r5.om     // Catch: java.lang.Throwable -> L12
            r4 = 1
            int r3 = r3 + r4
            r5.om = r3     // Catch: java.lang.Throwable -> L12
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            r5.o(r4, r2, r0, r1)
            goto L0
        L62:
            r6 = 0
            r5.m = r6     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            r0.<init>()     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            java.lang.Class r1 = r5.getClass()     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            r0.append(r1)     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            java.lang.String r1 = ".sizeOf() is reporting inconsistent results! --> size: "
            r0.append(r1)     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            int r1 = r5.m     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            r0.append(r1)     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            java.lang.String r1 = ", map.isEmpty(): "
            r0.append(r1)     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            java.util.LinkedHashMap<K, V> r1 = r5.o     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            r0.append(r1)     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            throw r6     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
        L97:
            r6.printStackTrace()     // Catch: java.lang.Throwable -> L12
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            return
        L9c:
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.res.n.m(int):void");
    }

    public final void o() {
        m(-1);
    }

    private V m(K k) {
        V vRemove;
        if (k != null) {
            synchronized (this) {
                try {
                    vRemove = this.o.remove(k);
                    if (vRemove != null) {
                        this.m -= n(k, vRemove);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (vRemove != null) {
                o(false, k, vRemove, null);
            }
            return vRemove;
        }
        throw new NullPointerException("key == null");
    }
}
