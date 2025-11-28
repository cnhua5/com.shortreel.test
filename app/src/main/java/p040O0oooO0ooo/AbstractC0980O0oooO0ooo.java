package p040O0oooO0ooo;

import android.graphics.Color;
import android.graphics.PointF;
import com.ss.texturerender.TextureRenderKeys;
import java.util.ArrayList;
import java.util.List;
import p074OOOoOOOo.oOoOoOoO;

/* renamed from: O0oooŷO0oooـŷ.O0oooŷO0oooـŷ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0980O0oooO0ooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final oOoOoOoO.oOooOoOooO f1055oOooOoOooO = oOoOoOoO.oOooOoOooO.m1569oOooOoOooO(TextureRenderKeys.KEY_IS_X, TextureRenderKeys.KEY_IS_Y);

    /* renamed from: O0oooŷO0oooـŷ.O0oooŷO0oooـŷ$oOooOęoOooOၑę, reason: invalid class name */
    public static /* synthetic */ class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final /* synthetic */ int[] f1056oOooOoOooO;

        static {
            int[] iArr = new int[oOoOoOoO.EnumC1091oOooooOooo.values().length];
            f1056oOooOoOooO = iArr;
            try {
                iArr[oOoOoOoO.EnumC1091oOooooOooo.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1056oOooOoOooO[oOoOoOoO.EnumC1091oOooooOooo.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1056oOooOoOooO[oOoOoOoO.EnumC1091oOooooOooo.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static PointF m846O000oO000o(oOoOoOoO oooooooo, float f) {
        int i = oOooOoOooO.f1056oOooOoOooO[oooooooo.mo1544OoO0OOoO0O().ordinal()];
        if (i == 1) {
            return m852oOooooOooo(oooooooo, f);
        }
        if (i == 2) {
            return m851oOooOoOooO(oooooooo, f);
        }
        if (i == 3) {
            return m850oOoOoOoO(oooooooo, f);
        }
        throw new IllegalArgumentException("Unknown point starts with " + oooooooo.mo1544OoO0OOoO0O());
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static List m847O00ooO00oo(oOoOoOoO oooooooo, float f) {
        ArrayList arrayList = new ArrayList();
        oooooooo.mo1562oOOoooOOoo();
        while (oooooooo.mo1544OoO0OOoO0O() == oOoOoOoO.EnumC1091oOooooOooo.BEGIN_ARRAY) {
            oooooooo.mo1562oOOoooOOoo();
            arrayList.add(m846O000oO000o(oooooooo, f));
            oooooooo.mo1536O0OooO0Ooo();
        }
        oooooooo.mo1536O0OooO0Ooo();
        return arrayList;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static float m848O0O0oO0O0o(oOoOoOoO oooooooo) {
        oOoOoOoO.EnumC1091oOooooOooo enumC1091oOooooOoooMo1544OoO0OOoO0O = oooooooo.mo1544OoO0OOoO0O();
        int i = oOooOoOooO.f1056oOooOoOooO[enumC1091oOooooOoooMo1544OoO0OOoO0O.ordinal()];
        if (i == 1) {
            return (float) oooooooo.mo1540OOOoOOOo();
        }
        if (i != 2) {
            throw new IllegalArgumentException("Unknown value for token of type " + enumC1091oOooooOoooMo1544OoO0OOoO0O);
        }
        oooooooo.mo1562oOOoooOOoo();
        float fMo1540OOOoOOOo = (float) oooooooo.mo1540OOOoOOOo();
        while (oooooooo.mo1538O0oO0O0oO0()) {
            oooooooo.mo1547Ooo0OOoo0O();
        }
        oooooooo.mo1536O0OooO0Ooo();
        return fMo1540OOOoOOOo;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static int m849oOOoooOOoo(oOoOoOoO oooooooo) {
        oooooooo.mo1562oOOoooOOoo();
        int iMo1540OOOoOOOo = (int) (oooooooo.mo1540OOOoOOOo() * 255.0d);
        int iMo1540OOOoOOOo2 = (int) (oooooooo.mo1540OOOoOOOo() * 255.0d);
        int iMo1540OOOoOOOo3 = (int) (oooooooo.mo1540OOOoOOOo() * 255.0d);
        while (oooooooo.mo1538O0oO0O0oO0()) {
            oooooooo.mo1547Ooo0OOoo0O();
        }
        oooooooo.mo1536O0OooO0Ooo();
        return Color.argb(255, iMo1540OOOoOOOo, iMo1540OOOoOOOo2, iMo1540OOOoOOOo3);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static PointF m850oOoOoOoO(oOoOoOoO oooooooo, float f) {
        oooooooo.mo1535O0Oo0O0Oo0();
        float fM848O0O0oO0O0o = 0.0f;
        float fM848O0O0oO0O0o2 = 0.0f;
        while (oooooooo.mo1538O0oO0O0oO0()) {
            int iMo1545OoOooOoOoo = oooooooo.mo1545OoOooOoOoo(f1055oOooOoOooO);
            if (iMo1545OoOooOoOoo == 0) {
                fM848O0O0oO0O0o = m848O0O0oO0O0o(oooooooo);
            } else if (iMo1545OoOooOoOoo != 1) {
                oooooooo.mo1546Ooo00Ooo00();
                oooooooo.mo1547Ooo0OOoo0O();
            } else {
                fM848O0O0oO0O0o2 = m848O0O0oO0O0o(oooooooo);
            }
        }
        oooooooo.mo1537O0o00O0o00();
        return new PointF(fM848O0O0oO0O0o * f, fM848O0O0oO0O0o2 * f);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static PointF m851oOooOoOooO(oOoOoOoO oooooooo, float f) {
        oooooooo.mo1562oOOoooOOoo();
        float fMo1540OOOoOOOo = (float) oooooooo.mo1540OOOoOOOo();
        float fMo1540OOOoOOOo2 = (float) oooooooo.mo1540OOOoOOOo();
        while (oooooooo.mo1544OoO0OOoO0O() != oOoOoOoO.EnumC1091oOooooOooo.END_ARRAY) {
            oooooooo.mo1547Ooo0OOoo0O();
        }
        oooooooo.mo1536O0OooO0Ooo();
        return new PointF(fMo1540OOOoOOOo * f, fMo1540OOOoOOOo2 * f);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static PointF m852oOooooOooo(oOoOoOoO oooooooo, float f) {
        float fMo1540OOOoOOOo = (float) oooooooo.mo1540OOOoOOOo();
        float fMo1540OOOoOOOo2 = (float) oooooooo.mo1540OOOoOOOo();
        while (oooooooo.mo1538O0oO0O0oO0()) {
            oooooooo.mo1547Ooo0OOoo0O();
        }
        return new PointF(fMo1540OOOoOOOo * f, fMo1540OOOoOOOo2 * f);
    }
}
