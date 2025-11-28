package p040O0oooO0ooo;

import com.airbnb.lottie.C2427O0OooO0Ooo;
import com.ss.texturerender.TextureRenderKeys;
import java.util.ArrayList;
import p032O0oOOO0oOO.C0950oOooooOooo;
import p032O0oOOO0oOO.InterfaceC0947O0oOOO0oOO;
import p032O0oOOO0oOO.O000oO000o;
import p032O0oOOO0oOO.O0Oo0O0Oo0;
import p074OOOoOOOo.oOoOoOoO;
import p081OOo0OOo0.AbstractC1103O0o0oO0o0o;
import p085OOoOOOoO.C1117oOooOoOooO;

/* renamed from: O0oooŷO0oooـŷ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0995oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final oOoOoOoO.oOooOoOooO f1089oOooOoOooO = oOoOoOoO.oOooOoOooO.m1569oOooOoOooO("k", TextureRenderKeys.KEY_IS_X, TextureRenderKeys.KEY_IS_Y);

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static O000oO000o m906oOooOoOooO(oOoOoOoO oooooooo, C2427O0OooO0Ooo c2427O0OooO0Ooo) {
        ArrayList arrayList = new ArrayList();
        if (oooooooo.mo1544OoO0OOoO0O() == oOoOoOoO.EnumC1091oOooooOooo.BEGIN_ARRAY) {
            oooooooo.mo1562oOOoooOOoo();
            while (oooooooo.mo1538O0oO0O0oO0()) {
                arrayList.add(Oo0o0Oo0o0.m874oOooOoOooO(oooooooo, c2427O0OooO0Ooo));
            }
            oooooooo.mo1536O0OooO0Ooo();
            OOo0OOo0.m863oOooooOooo(arrayList);
        } else {
            arrayList.add(new C1117oOooOoOooO(AbstractC0980O0oooO0ooo.m846O000oO000o(oooooooo, AbstractC1103O0o0oO0o0o.m1687O000oO000o())));
        }
        return new O000oO000o(arrayList);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static InterfaceC0947O0oOOO0oOO m907oOooooOooo(oOoOoOoO oooooooo, C2427O0OooO0Ooo c2427O0OooO0Ooo) {
        oooooooo.mo1535O0Oo0O0Oo0();
        O000oO000o o000oO000oM906oOooOoOooO = null;
        C0950oOooooOooo c0950oOooooOoooM888O000oO000o = null;
        boolean z = false;
        C0950oOooooOooo c0950oOooooOoooM888O000oO000o2 = null;
        while (oooooooo.mo1544OoO0OOoO0O() != oOoOoOoO.EnumC1091oOooooOooo.END_OBJECT) {
            int iMo1545OoOooOoOoo = oooooooo.mo1545OoOooOoOoo(f1089oOooOoOooO);
            if (iMo1545OoOooOoOoo == 0) {
                o000oO000oM906oOooOoOooO = m906oOooOoOooO(oooooooo, c2427O0OooO0Ooo);
            } else if (iMo1545OoOooOoOoo != 1) {
                if (iMo1545OoOooOoOoo != 2) {
                    oooooooo.mo1546Ooo00Ooo00();
                    oooooooo.mo1547Ooo0OOoo0O();
                } else if (oooooooo.mo1544OoO0OOoO0O() == oOoOoOoO.EnumC1091oOooooOooo.STRING) {
                    oooooooo.mo1547Ooo0OOoo0O();
                    z = true;
                } else {
                    c0950oOooooOoooM888O000oO000o = AbstractC0993oOOoooOOoo.m888O000oO000o(oooooooo, c2427O0OooO0Ooo);
                }
            } else if (oooooooo.mo1544OoO0OOoO0O() == oOoOoOoO.EnumC1091oOooooOooo.STRING) {
                oooooooo.mo1547Ooo0OOoo0O();
                z = true;
            } else {
                c0950oOooooOoooM888O000oO000o2 = AbstractC0993oOOoooOOoo.m888O000oO000o(oooooooo, c2427O0OooO0Ooo);
            }
        }
        oooooooo.mo1537O0o00O0o00();
        if (z) {
            c2427O0OooO0Ooo.m5965oOooOoOooO("Lottie doesn't support expressions.");
        }
        return o000oO000oM906oOooOoOooO != null ? o000oO000oM906oOooOoOooO : new O0Oo0O0Oo0(c0950oOooooOoooM888O000oO000o2, c0950oOooooOoooM888O000oO000o);
    }
}
