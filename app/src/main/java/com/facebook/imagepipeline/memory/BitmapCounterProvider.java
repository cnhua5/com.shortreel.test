package com.facebook.imagepipeline.memory;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p278oOoOOoOoOO.C6537oOooooOooo;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\f\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/facebook/imagepipeline/memory/BitmapCounterProvider;", "", "<init>", "()V", "LoOoOOǫoOoOOͧǫ/oOoooĚoOoooюĚ;", "oOooOęoOooOၑę", "()LoOoOOǫoOoOOͧǫ/oOoooĚoOoooюĚ;", "", "oOoooĚoOoooюĚ", "I", "MAX_BITMAP_TOTAL_SIZE", "oOoOŞoOoO๓Ş", "maxBitmapCount", "oOOooşoOOooವş", "LoOoOOǫoOoOOͧǫ/oOoooĚoOoooюĚ;", "bitmapCounter", "()I", "maxSizeHardCap", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class BitmapCounterProvider {

    /* renamed from: oOOooşoOOooವş, reason: from kotlin metadata */
    public static volatile C6537oOooooOooo bitmapCounter;

    /* renamed from: oOoOŞoOoO๓Ş, reason: from kotlin metadata */
    public static int maxBitmapCount;

    /* renamed from: oOooOęoOooOၑę */
    public static final BitmapCounterProvider f9094oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: from kotlin metadata */
    public static final int MAX_BITMAP_TOTAL_SIZE;

    static {
        BitmapCounterProvider bitmapCounterProvider = new BitmapCounterProvider();
        f9094oOooOoOooO = bitmapCounterProvider;
        MAX_BITMAP_TOTAL_SIZE = bitmapCounterProvider.m7645oOooooOooo();
        maxBitmapCount = 384;
    }

    private BitmapCounterProvider() {
    }

    /* renamed from: oOooOęoOooOၑę */
    public static final C6537oOooooOooo m7644oOooOoOooO() {
        if (bitmapCounter == null) {
            synchronized (BitmapCounterProvider.class) {
                try {
                    if (bitmapCounter == null) {
                        bitmapCounter = new C6537oOooooOooo(maxBitmapCount, MAX_BITMAP_TOTAL_SIZE);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        C6537oOooooOooo c6537oOooooOooo = bitmapCounter;
        Intrinsics.checkNotNull(c6537oOooooOooo);
        return c6537oOooooOooo;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public final int m7645oOooooOooo() {
        int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        return ((long) iMin) > 16777216 ? (iMin / 4) * 3 : iMin / 2;
    }
}
