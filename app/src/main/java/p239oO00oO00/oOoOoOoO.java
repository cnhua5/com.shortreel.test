package p239oO00oO00;

import android.opengl.Matrix;
import com.google.android.exoplayer2.util.GlUtil;
import p232o0ooo0oo.C6458OoOooOoOoo;

/* renamed from: oO00ɟoO00ගɟ.oOoOŞoOoO๓Ş */
/* loaded from: classes4.dex */
public final class oOoOoOoO {

    /* renamed from: oOOooşoOOooವş */
    public boolean f17836oOOoooOOoo;

    /* renamed from: oOooOęoOooOၑę */
    public final float[] f17838oOooOoOooO = new float[16];

    /* renamed from: oOoooĚoOoooюĚ */
    public final float[] f17839oOooooOooo = new float[16];

    /* renamed from: oOoOŞoOoO๓Ş */
    public final C6458OoOooOoOoo f17837oOoOoOoO = new C6458OoOooOoOoo();

    /* renamed from: oOooOęoOooOၑę */
    public static void m17816oOooOoOooO(float[] fArr, float[] fArr2) {
        GlUtil.m10132O0OooO0Ooo(fArr);
        float f = fArr2[10];
        float f2 = fArr2[8];
        float fSqrt = (float) Math.sqrt((f * f) + (f2 * f2));
        float f3 = fArr2[10];
        fArr[0] = f3 / fSqrt;
        float f4 = fArr2[8];
        fArr[2] = f4 / fSqrt;
        fArr[8] = (-f4) / fSqrt;
        fArr[10] = f3 / fSqrt;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static void m17817oOooooOooo(float[] fArr, float[] fArr2) {
        float f = fArr2[0];
        float f2 = -fArr2[1];
        float f3 = -fArr2[2];
        float length = Matrix.length(f, f2, f3);
        if (length != 0.0f) {
            Matrix.setRotateM(fArr, 0, (float) Math.toDegrees(length), f / length, f2 / length, f3 / length);
        } else {
            GlUtil.m10132O0OooO0Ooo(fArr);
        }
    }

    /* renamed from: O000oŠO000o͗Š */
    public void m17818O000oO000o(long j, float[] fArr) {
        this.f17837oOoOoOoO.m17570oOooOoOooO(j, fArr);
    }

    /* renamed from: oOOooşoOOooವş */
    public void m17819oOOoooOOoo() {
        this.f17837oOoOoOoO.m17569oOoOoOoO();
        this.f17836oOOoooOOoo = false;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public boolean m17820oOoOoOoO(float[] fArr, long j) {
        float[] fArr2 = (float[]) this.f17837oOoOoOoO.m17565O0OooO0Ooo(j);
        if (fArr2 == null) {
            return false;
        }
        m17817oOooooOooo(this.f17839oOooooOooo, fArr2);
        if (!this.f17836oOOoooOOoo) {
            m17816oOooOoOooO(this.f17838oOooOoOooO, this.f17839oOooooOooo);
            this.f17836oOOoooOOoo = true;
        }
        Matrix.multiplyMM(fArr, 0, this.f17838oOooOoOooO, 0, this.f17839oOooooOooo, 0);
        return true;
    }
}
