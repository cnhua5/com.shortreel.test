package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class g {
    public static final int[] a = new int[0];
    public static final float[] b = new float[0];
    public static final String[] c = new String[0];
    public static final byte[] d = new byte[0];

    public static final int a(a aVar, int i) {
        int iB = aVar.b();
        aVar.f(i);
        int i2 = 1;
        while (aVar.j() == i) {
            aVar.f(i);
            i2++;
        }
        aVar.e(iB);
        return i2;
    }
}
