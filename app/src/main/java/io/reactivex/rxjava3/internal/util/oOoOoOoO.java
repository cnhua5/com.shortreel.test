package io.reactivex.rxjava3.internal.util;

import java.util.concurrent.atomic.AtomicLong;
import p124Oo0oOo0o.oOooOoOooO;

/* renamed from: io.reactivex.rxjava3.internal.util.oOoOŞoOoO๓Ş */
/* loaded from: classes8.dex */
public abstract class oOoOoOoO {
    /* renamed from: oOoOŞoOoO๓Ş */
    public static long m13953oOoOoOoO(AtomicLong atomicLong, long j) {
        long j2;
        long j3;
        do {
            j2 = atomicLong.get();
            if (j2 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
            j3 = j2 - j;
            if (j3 < 0) {
                oOooOoOooO.m2817O0oOoO0oOo(new IllegalStateException("More produced than requested: " + j3));
                j3 = 0L;
            }
        } while (!atomicLong.compareAndSet(j2, j3));
        return j3;
    }

    /* renamed from: oOooOęoOooOၑę */
    public static long m13954oOooOoOooO(AtomicLong atomicLong, long j) {
        long j2;
        do {
            j2 = atomicLong.get();
            if (j2 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
        } while (!atomicLong.compareAndSet(j2, m13955oOooooOooo(j2, j)));
        return j2;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static long m13955oOooooOooo(long j, long j2) {
        long j3 = j + j2;
        if (j3 < 0) {
            return Long.MAX_VALUE;
        }
        return j3;
    }
}
