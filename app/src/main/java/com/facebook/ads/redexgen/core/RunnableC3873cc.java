package com.facebook.ads.redexgen.core;

import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.cc */
/* loaded from: assets/audience_network.dex */
public class RunnableC3873cc implements Runnable {
    public static byte[] A01;
    public final /* synthetic */ C28983s A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 17);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{22, 41, 36, 37, 47, 16, 44, 33, 57, 34, 33, 35, 43, 5, 50, 50, 47, 50};
    }

    public RunnableC3873cc(C28983s c28983s) {
        this.A00 = c28983s;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC3596Vl.A02(this)) {
            return;
        }
        try {
            this.A00.A00.A0R(A00(0, 18, 81));
        } catch (Throwable th) {
            AbstractC3596Vl.A00(th, this);
        }
    }
}
