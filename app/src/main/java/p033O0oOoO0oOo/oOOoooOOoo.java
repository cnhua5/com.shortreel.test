package p033O0oOoO0oOo;

import java.util.Arrays;
import p081OOo0OOo0.AbstractC1100O0OooO0Ooo;
import p081OOo0OOo0.oOoOoOoO;

/* renamed from: O0oOoųO0oOoৈų.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes3.dex */
public class oOOoooOOoo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final float[] f827oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int[] f828oOooooOooo;

    public oOOoooOOoo(float[] fArr, int[] iArr) {
        this.f827oOooOoOooO = fArr;
        this.f828oOooooOooo = iArr;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public float[] m676O000oO000o() {
        return this.f827oOooOoOooO;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int m677O00ooO00oo() {
        return this.f828oOooooOooo.length;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void m678O0O0oO0O0o(oOOoooOOoo oooooooooo, oOOoooOOoo oooooooooo2, float f) {
        int[] iArr;
        if (oooooooooo.equals(oooooooooo2)) {
            m681oOooOoOooO(oooooooooo);
            return;
        }
        if (f <= 0.0f) {
            m681oOooOoOooO(oooooooooo);
            return;
        }
        if (f >= 1.0f) {
            m681oOooOoOooO(oooooooooo2);
            return;
        }
        if (oooooooooo.f828oOooooOooo.length != oooooooooo2.f828oOooooOooo.length) {
            throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + oooooooooo.f828oOooooOooo.length + " vs " + oooooooooo2.f828oOooooOooo.length + ")");
        }
        int i = 0;
        while (true) {
            iArr = oooooooooo.f828oOooooOooo;
            if (i >= iArr.length) {
                break;
            }
            this.f827oOooOoOooO[i] = AbstractC1100O0OooO0Ooo.m1662O0Oo0O0Oo0(oooooooooo.f827oOooOoOooO[i], oooooooooo2.f827oOooOoOooO[i], f);
            this.f828oOooooOooo[i] = oOoOoOoO.m1711oOoOoOoO(f, oooooooooo.f828oOooooOooo[i], oooooooooo2.f828oOooooOooo[i]);
            i++;
        }
        int length = iArr.length;
        while (true) {
            float[] fArr = this.f827oOooOoOooO;
            if (length >= fArr.length) {
                return;
            }
            int[] iArr2 = oooooooooo.f828oOooooOooo;
            fArr[length] = fArr[iArr2.length - 1];
            int[] iArr3 = this.f828oOooooOooo;
            iArr3[length] = iArr3[iArr2.length - 1];
            length++;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            oOOoooOOoo oooooooooo = (oOOoooOOoo) obj;
            if (Arrays.equals(this.f827oOooOoOooO, oooooooooo.f827oOooOoOooO) && Arrays.equals(this.f828oOooooOooo, oooooooooo.f828oOooooOooo)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.f827oOooOoOooO) * 31) + Arrays.hashCode(this.f828oOooooOooo);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int[] m679oOOoooOOoo() {
        return this.f828oOooooOooo;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final int m680oOoOoOoO(float f) {
        int iBinarySearch = Arrays.binarySearch(this.f827oOooOoOooO, f);
        if (iBinarySearch >= 0) {
            return this.f828oOooooOooo[iBinarySearch];
        }
        int i = -(iBinarySearch + 1);
        if (i == 0) {
            return this.f828oOooooOooo[0];
        }
        int[] iArr = this.f828oOooooOooo;
        if (i == iArr.length - 1) {
            return iArr[iArr.length - 1];
        }
        float[] fArr = this.f827oOooOoOooO;
        int i2 = i - 1;
        float f2 = fArr[i2];
        return oOoOoOoO.m1711oOoOoOoO((f - f2) / (fArr[i] - f2), iArr[i2], iArr[i]);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final void m681oOooOoOooO(oOOoooOOoo oooooooooo) {
        int i = 0;
        while (true) {
            int[] iArr = oooooooooo.f828oOooooOooo;
            if (i >= iArr.length) {
                return;
            }
            this.f827oOooOoOooO[i] = oooooooooo.f827oOooOoOooO[i];
            this.f828oOooooOooo[i] = iArr[i];
            i++;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public oOOoooOOoo m682oOooooOooo(float[] fArr) {
        int[] iArr = new int[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            iArr[i] = m680oOoOoOoO(fArr[i]);
        }
        return new oOOoooOOoo(fArr, iArr);
    }
}
