package p239oO00oO00;

import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: oO00ɟoO00ගɟ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOOoooOOoo {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final boolean f17827oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final int f17828oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOooOoOooO f17829oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final oOooOoOooO f17830oOooooOooo;

    /* renamed from: oO00ɟoO00ගɟ.oOOooşoOOooವş$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final C6477oOooooOooo[] f17831oOooOoOooO;

        public oOooOoOooO(C6477oOooooOooo... c6477oOooooOoooArr) {
            this.f17831oOooOoOooO = c6477oOooooOoooArr;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public C6477oOooooOooo m17813oOooOoOooO(int i) {
            return this.f17831oOooOoOooO[i];
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public int m17814oOooooOooo() {
            return this.f17831oOooOoOooO.length;
        }
    }

    /* renamed from: oO00ɟoO00ගɟ.oOOooşoOOooವş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C6477oOooooOooo {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final float[] f17832oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final float[] f17833oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final int f17834oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final int f17835oOooooOooo;

        public C6477oOooooOooo(int i, float[] fArr, float[] fArr2, int i2) {
            this.f17834oOooOoOooO = i;
            AbstractC6466oOooOoOooO.m17701oOooOoOooO(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
            this.f17833oOoOoOoO = fArr;
            this.f17832oOOoooOOoo = fArr2;
            this.f17835oOooooOooo = i2;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public int m17815oOooOoOooO() {
            return this.f17833oOoOoOoO.length / 3;
        }
    }

    public oOOoooOOoo(oOooOoOooO oooooooooo, int i) {
        this(oooooooooo, oooooooooo, i);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static oOOoooOOoo m17811oOooOoOooO(float f, int i, int i2, float f2, float f3, int i3) {
        int i4;
        int i5 = i;
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(f > 0.0f);
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(i5 >= 1);
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(i2 >= 1);
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(f2 > 0.0f && f2 <= 180.0f);
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(f3 > 0.0f && f3 <= 360.0f);
        float radians = (float) Math.toRadians(f2);
        float radians2 = (float) Math.toRadians(f3);
        float f4 = radians / i5;
        float f5 = radians2 / i2;
        int i6 = i2 + 1;
        int i7 = ((i6 * 2) + 2) * i5;
        float[] fArr = new float[i7 * 3];
        float[] fArr2 = new float[i7 * 2];
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i8 < i5) {
            float f6 = radians / 2.0f;
            float f7 = (i8 * f4) - f6;
            int i11 = i8 + 1;
            float f8 = (i11 * f4) - f6;
            int i12 = 0;
            while (i12 < i6) {
                float f9 = radians;
                float f10 = radians2;
                int i13 = 0;
                int i14 = 2;
                while (i13 < i14) {
                    float f11 = f4;
                    float f12 = i12 * f5;
                    float f13 = f5;
                    float f14 = f7;
                    double d = f;
                    double d2 = (f12 + 3.1415927f) - (f10 / 2.0f);
                    double d3 = i13 == 0 ? f7 : f8;
                    fArr[i9] = -((float) (Math.cos(d3) * Math.sin(d2) * d));
                    fArr[i9 + 1] = (float) (d * Math.sin(d3));
                    int i15 = i9 + 3;
                    fArr[i9 + 2] = (float) (d * Math.cos(d2) * Math.cos(d3));
                    fArr2[i10] = f12 / f10;
                    int i16 = i10 + 2;
                    fArr2[i10 + 1] = ((i8 + i13) * f11) / f9;
                    if ((i12 == 0 && i13 == 0) || (i12 == i2 && i13 == 1)) {
                        System.arraycopy(fArr, i9, fArr, i15, 3);
                        i9 += 6;
                        i4 = 2;
                        System.arraycopy(fArr2, i10, fArr2, i16, 2);
                        i10 += 4;
                    } else {
                        i4 = 2;
                        i9 = i15;
                        i10 = i16;
                    }
                    i13++;
                    i14 = i4;
                    f4 = f11;
                    f5 = f13;
                    f7 = f14;
                }
                i12++;
                radians2 = f10;
                radians = f9;
                f4 = f4;
            }
            i5 = i;
            i8 = i11;
        }
        return new oOOoooOOoo(new oOooOoOooO(new C6477oOooooOooo(0, fArr, fArr2, 1)), i3);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static oOOoooOOoo m17812oOooooOooo(int i) {
        return m17811oOooOoOooO(50.0f, 36, 72, 180.0f, 360.0f, i);
    }

    public oOOoooOOoo(oOooOoOooO oooooooooo, oOooOoOooO oooooooooo2, int i) {
        this.f17829oOooOoOooO = oooooooooo;
        this.f17830oOooooOooo = oooooooooo2;
        this.f17828oOoOoOoO = i;
        this.f17827oOOoooOOoo = oooooooooo == oooooooooo2;
    }
}
