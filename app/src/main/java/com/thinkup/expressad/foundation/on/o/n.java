package com.thinkup.expressad.foundation.on.o;

import android.graphics.Bitmap;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* loaded from: classes7.dex */
public final class n implements oo<String, Bitmap> {
    private final int m;
    private int n;
    private final LinkedHashMap<String, Bitmap> o;

    public n(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.m = i;
        this.o = new LinkedHashMap<>(0, 0.75f, true);
    }

    @Override // com.thinkup.expressad.foundation.on.o.oo
    public final /* synthetic */ void o(String str) {
        String str2 = str;
        if (str2 == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                Bitmap bitmapRemove = this.o.remove(str2);
                if (bitmapRemove != null) {
                    this.n -= o(bitmapRemove);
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
                Bitmap bitmapRemove = this.o.remove(str);
                if (bitmapRemove != null) {
                    this.n -= o(bitmapRemove);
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

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.thinkup.expressad.foundation.on.o.oo
    /* renamed from: o, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public Bitmap m(String str) {
        if (str != null) {
            synchronized (this) {
                Bitmap bitmap = this.o.get(str);
                if (bitmap == null || bitmap.isRecycled()) {
                    return null;
                }
                return bitmap;
            }
        }
        throw new NullPointerException("key == null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.thinkup.expressad.foundation.on.o.oo
    public boolean o(String str, Bitmap bitmap) {
        if (str != null && bitmap != null) {
            synchronized (this) {
                try {
                    this.n += o(bitmap);
                    Bitmap bitmapPut = this.o.put(str, bitmap);
                    if (bitmapPut != null) {
                        this.n -= o(bitmapPut);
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

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0058, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0075, code lost:
    
        throw new java.lang.IllegalStateException(com.thinkup.expressad.foundation.on.o.n.class.getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void o(int r4) {
        /*
            r3 = this;
        L0:
            monitor-enter(r3)
            int r0 = r3.n     // Catch: java.lang.Throwable -> L12
            if (r0 < 0) goto L59
            java.util.LinkedHashMap<java.lang.String, android.graphics.Bitmap> r0 = r3.o     // Catch: java.lang.Throwable -> L12
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            int r0 = r3.n     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto L59
            goto L14
        L12:
            r4 = move-exception
            goto L76
        L14:
            int r0 = r3.n     // Catch: java.lang.Throwable -> L12
            if (r0 <= r4) goto L57
            java.util.LinkedHashMap<java.lang.String, android.graphics.Bitmap> r0 = r3.o     // Catch: java.lang.Throwable -> L12
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L21
            goto L57
        L21:
            java.util.LinkedHashMap<java.lang.String, android.graphics.Bitmap> r0 = r3.o     // Catch: java.lang.Throwable -> L12
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L12
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L12
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto L35
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            goto L58
        L35:
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L12
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0     // Catch: java.lang.Throwable -> L12
            int r0 = o(r0)     // Catch: java.lang.Throwable -> L55
            java.util.LinkedHashMap<java.lang.String, android.graphics.Bitmap> r2 = r3.o     // Catch: java.lang.Throwable -> L55
            java.lang.Object r1 = r2.remove(r1)     // Catch: java.lang.Throwable -> L55
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1     // Catch: java.lang.Throwable -> L55
            r1.recycle()     // Catch: java.lang.Throwable -> L55
            int r1 = r3.n     // Catch: java.lang.Throwable -> L55
            int r1 = r1 - r0
            r3.n = r1     // Catch: java.lang.Throwable -> L55
        L55:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
            goto L0
        L57:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L12
        L58:
            return
        L59:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L12
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L12
            r0.<init>()     // Catch: java.lang.Throwable -> L12
            java.lang.Class<com.thinkup.expressad.foundation.on.o.n> r1 = com.thinkup.expressad.foundation.on.o.n.class
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L12
            r0.append(r1)     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = ".sizeOf() is reporting inconsistent results!"
            r0.append(r1)     // Catch: java.lang.Throwable -> L12
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L12
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L12
            throw r4     // Catch: java.lang.Throwable -> L12
        L76:
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.foundation.on.o.n.o(int):void");
    }

    @Override // com.thinkup.expressad.foundation.on.o.oo
    public final Collection<String> o() {
        HashSet hashSet;
        synchronized (this) {
            hashSet = new HashSet(this.o.keySet());
        }
        return hashSet;
    }

    private static int o(Bitmap bitmap) {
        return bitmap.getRowBytes() * bitmap.getHeight();
    }
}
