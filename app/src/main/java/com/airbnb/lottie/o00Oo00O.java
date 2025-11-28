package com.airbnb.lottie;

/* renamed from: com.airbnb.lottie.o00OƦo00O॔Ʀ, reason: invalid class name */
/* loaded from: classes3.dex */
public enum o00Oo00O {
    AUTOMATIC,
    HARDWARE,
    SOFTWARE;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public boolean m6134oOooooOooo(int i, boolean z, int i2) {
        int iOrdinal = ordinal();
        if (iOrdinal == 1) {
            return false;
        }
        if (iOrdinal != 2) {
            return (z && i < 28) || i2 > 4 || i <= 25;
        }
        return true;
    }
}
