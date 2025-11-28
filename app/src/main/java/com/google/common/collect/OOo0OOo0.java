package com.google.common.collect;

/* renamed from: com.google.common.collect.OOo0ŻOOo0૭Ż, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class OOo0OOo0 {
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static int m10855oOoOoOoO(Object obj) {
        return m10857oOooooOooo(obj == null ? 0 : obj.hashCode());
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static int m10856oOooOoOooO(int i, double d) {
        int iMax = Math.max(i, 2);
        int iHighestOneBit = Integer.highestOneBit(iMax);
        if (iMax <= ((int) (d * iHighestOneBit))) {
            return iHighestOneBit;
        }
        int i2 = iHighestOneBit << 1;
        if (i2 > 0) {
            return i2;
        }
        return 1073741824;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static int m10857oOooooOooo(int i) {
        return (int) (Integer.rotateLeft((int) (i * (-862048943)), 15) * 461845907);
    }
}
