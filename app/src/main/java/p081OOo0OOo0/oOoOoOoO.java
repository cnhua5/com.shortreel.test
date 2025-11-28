package p081OOo0OOo0;

/* renamed from: OOo0ŻOOo0૭Ż.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class oOoOoOoO {
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static int m1711oOoOoOoO(float f, int i, int i2) {
        if (i == i2 || f <= 0.0f) {
            return i;
        }
        if (f >= 1.0f) {
            return i2;
        }
        float f2 = ((i >> 24) & 255) / 255.0f;
        float fM1712oOooOoOooO = m1712oOooOoOooO(((i >> 16) & 255) / 255.0f);
        float fM1712oOooOoOooO2 = m1712oOooOoOooO(((i >> 8) & 255) / 255.0f);
        float fM1712oOooOoOooO3 = m1712oOooOoOooO((i & 255) / 255.0f);
        float fM1712oOooOoOooO4 = m1712oOooOoOooO(((i2 >> 16) & 255) / 255.0f);
        float f3 = f2 + (((((i2 >> 24) & 255) / 255.0f) - f2) * f);
        float fM1712oOooOoOooO5 = fM1712oOooOoOooO2 + ((m1712oOooOoOooO(((i2 >> 8) & 255) / 255.0f) - fM1712oOooOoOooO2) * f);
        float fM1712oOooOoOooO6 = fM1712oOooOoOooO3 + (f * (m1712oOooOoOooO((i2 & 255) / 255.0f) - fM1712oOooOoOooO3));
        return (Math.round(m1713oOooooOooo(fM1712oOooOoOooO + ((fM1712oOooOoOooO4 - fM1712oOooOoOooO) * f)) * 255.0f) << 16) | (Math.round(f3 * 255.0f) << 24) | (Math.round(m1713oOooooOooo(fM1712oOooOoOooO5) * 255.0f) << 8) | Math.round(m1713oOooooOooo(fM1712oOooOoOooO6) * 255.0f);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static float m1712oOooOoOooO(float f) {
        return f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static float m1713oOooooOooo(float f) {
        return f <= 0.0031308f ? f * 12.92f : (float) ((Math.pow(f, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }
}
