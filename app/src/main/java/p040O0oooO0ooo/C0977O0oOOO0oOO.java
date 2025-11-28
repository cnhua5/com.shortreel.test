package p040O0oooO0ooo;

import android.graphics.Color;
import java.util.Arrays;
import java.util.List;
import p033O0oOoO0oOo.oOOoooOOoo;
import p081OOo0OOo0.AbstractC1100O0OooO0Ooo;
import p081OOo0OOo0.oOoOoOoO;

/* renamed from: O0oooŷO0oooـŷ.O0oOOŲO0oOOࢲŲ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C0977O0oOOO0oOO implements InterfaceC0992OoooOooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int f1049oOooOoOooO;

    public C0977O0oOOO0oOO(int i) {
        this.f1049oOooOoOooO = i;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static float[] m839O000oO000o(float[] fArr, float[] fArr2) {
        if (fArr.length == 0) {
            return fArr2;
        }
        if (fArr2.length == 0) {
            return fArr;
        }
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            float f = i2 < fArr.length ? fArr[i2] : Float.NaN;
            float f2 = i3 < fArr2.length ? fArr2[i3] : Float.NaN;
            if (Float.isNaN(f2) || f < f2) {
                fArr3[i4] = f;
                i2++;
            } else if (Float.isNaN(f) || f2 < f) {
                fArr3[i4] = f2;
                i3++;
            } else {
                fArr3[i4] = f;
                i2++;
                i3++;
                i++;
            }
        }
        return i == 0 ? fArr3 : Arrays.copyOf(fArr3, length - i);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00cf  */
    @Override // p040O0oooO0ooo.InterfaceC0992OoooOooo
    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public p033O0oOoO0oOo.oOOoooOOoo mo825oOooOoOooO(p074OOOoOOOo.oOoOoOoO r18, float r19) {
        /*
            Method dump skipped, instructions count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p040O0oooO0ooo.C0977O0oOOO0oOO.mo825oOooOoOooO(OOOoźOOOoօź.oOoOŞoOoO๓Ş, float):O0oOoųO0oOoৈų.oOOooşoOOooವş");
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final int m841oOOoooOOoo(float f, int i, float[] fArr, float[] fArr2) {
        float fM1662O0Oo0O0Oo0;
        if (fArr2.length < 2 || f <= fArr[0]) {
            return Color.argb((int) (fArr2[0] * 255.0f), Color.red(i), Color.green(i), Color.blue(i));
        }
        for (int i2 = 1; i2 < fArr.length; i2++) {
            float f2 = fArr[i2];
            if (f2 >= f || i2 == fArr.length - 1) {
                if (f2 <= f) {
                    fM1662O0Oo0O0Oo0 = fArr2[i2];
                } else {
                    int i3 = i2 - 1;
                    float f3 = fArr[i3];
                    fM1662O0Oo0O0Oo0 = AbstractC1100O0OooO0Ooo.m1662O0Oo0O0Oo0(fArr2[i3], fArr2[i2], (f - f3) / (f2 - f3));
                }
                return Color.argb((int) (fM1662O0Oo0O0Oo0 * 255.0f), Color.red(i), Color.green(i), Color.blue(i));
            }
        }
        throw new IllegalArgumentException("Unreachable code.");
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int m842oOoOoOoO(float f, float f2, float[] fArr, int[] iArr) {
        if (iArr.length < 2 || f == fArr[0]) {
            return iArr[0];
        }
        for (int i = 1; i < fArr.length; i++) {
            float f3 = fArr[i];
            if (f3 >= f || i == fArr.length - 1) {
                if (i == fArr.length - 1 && f >= f3) {
                    return Color.argb((int) (f2 * 255.0f), Color.red(iArr[i]), Color.green(iArr[i]), Color.blue(iArr[i]));
                }
                int i2 = i - 1;
                float f4 = fArr[i2];
                int iM1711oOoOoOoO = oOoOoOoO.m1711oOoOoOoO((f - f4) / (f3 - f4), iArr[i2], iArr[i]);
                return Color.argb((int) (f2 * 255.0f), Color.red(iM1711oOoOoOoO), Color.green(iM1711oOoOoOoO), Color.blue(iM1711oOoOoOoO));
            }
        }
        throw new IllegalArgumentException("Unreachable code.");
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final oOOoooOOoo m843oOooooOooo(oOOoooOOoo oooooooooo, List list) {
        int i = this.f1049oOooOoOooO * 4;
        if (list.size() <= i) {
            return oooooooooo;
        }
        float[] fArrM676O000oO000o = oooooooooo.m676O000oO000o();
        int[] iArrM679oOOoooOOoo = oooooooooo.m679oOOoooOOoo();
        int size = (list.size() - i) / 2;
        float[] fArr = new float[size];
        float[] fArr2 = new float[size];
        int i2 = 0;
        while (i < list.size()) {
            if (i % 2 == 0) {
                fArr[i2] = ((Float) list.get(i)).floatValue();
            } else {
                fArr2[i2] = ((Float) list.get(i)).floatValue();
                i2++;
            }
            i++;
        }
        float[] fArrM839O000oO000o = m839O000oO000o(oooooooooo.m676O000oO000o(), fArr);
        int length = fArrM839O000oO000o.length;
        int[] iArr = new int[length];
        for (int i3 = 0; i3 < length; i3++) {
            float f = fArrM839O000oO000o[i3];
            int iBinarySearch = Arrays.binarySearch(fArrM676O000oO000o, f);
            int iBinarySearch2 = Arrays.binarySearch(fArr, f);
            if (iBinarySearch < 0 || iBinarySearch2 > 0) {
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = -(iBinarySearch2 + 1);
                }
                iArr[i3] = m842oOoOoOoO(f, fArr2[iBinarySearch2], fArrM676O000oO000o, iArrM679oOOoooOOoo);
            } else {
                iArr[i3] = m841oOOoooOOoo(f, iArrM679oOOoooOOoo[iBinarySearch], fArr, fArr2);
            }
        }
        return new oOOoooOOoo(fArrM839O000oO000o, iArr);
    }
}
