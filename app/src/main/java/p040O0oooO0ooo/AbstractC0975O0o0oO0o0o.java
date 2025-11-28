package p040O0oooO0ooo;

import com.airbnb.lottie.C2427O0OooO0Ooo;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import java.util.ArrayList;
import p031O0oO0O0oO0.oOOoooOOoo;
import p033O0oOoO0oOo.C0957O0oo0O0oo0;
import p074OOOoOOOo.oOoOoOoO;

/* renamed from: O0oooŷO0oooـŷ.O0o0oůO0o0oͻů, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0975O0o0oO0o0o {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final oOoOoOoO.oOooOoOooO f1046oOooOoOooO = oOoOoOoO.oOooOoOooO.m1569oOooOoOooO("ch", "size", SRStrategy.MEDIAINFO_KEY_WIDTH, "style", "fFamily", "data");

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final oOoOoOoO.oOooOoOooO f1047oOooooOooo = oOoOoOoO.oOooOoOooO.m1569oOooOoOooO("shapes");

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static oOOoooOOoo m837oOooOoOooO(oOoOoOoO oooooooo, C2427O0OooO0Ooo c2427O0OooO0Ooo) {
        ArrayList arrayList = new ArrayList();
        oooooooo.mo1535O0Oo0O0Oo0();
        double dMo1540OOOoOOOo = 0.0d;
        String strMo1543Oo0OoOo0Oo = null;
        String strMo1543Oo0OoOo0Oo2 = null;
        char cCharAt = 0;
        double dMo1540OOOoOOOo2 = 0.0d;
        while (oooooooo.mo1538O0oO0O0oO0()) {
            int iMo1545OoOooOoOoo = oooooooo.mo1545OoOooOoOoo(f1046oOooOoOooO);
            if (iMo1545OoOooOoOoo == 0) {
                cCharAt = oooooooo.mo1543Oo0OoOo0Oo().charAt(0);
            } else if (iMo1545OoOooOoOoo == 1) {
                dMo1540OOOoOOOo2 = oooooooo.mo1540OOOoOOOo();
            } else if (iMo1545OoOooOoOoo == 2) {
                dMo1540OOOoOOOo = oooooooo.mo1540OOOoOOOo();
            } else if (iMo1545OoOooOoOoo == 3) {
                strMo1543Oo0OoOo0Oo = oooooooo.mo1543Oo0OoOo0Oo();
            } else if (iMo1545OoOooOoOoo == 4) {
                strMo1543Oo0OoOo0Oo2 = oooooooo.mo1543Oo0OoOo0Oo();
            } else if (iMo1545OoOooOoOoo != 5) {
                oooooooo.mo1546Ooo00Ooo00();
                oooooooo.mo1547Ooo0OOoo0O();
            } else {
                oooooooo.mo1535O0Oo0O0Oo0();
                while (oooooooo.mo1538O0oO0O0oO0()) {
                    if (oooooooo.mo1545OoOooOoOoo(f1047oOooooOooo) != 0) {
                        oooooooo.mo1546Ooo00Ooo00();
                        oooooooo.mo1547Ooo0OOoo0O();
                    } else {
                        oooooooo.mo1562oOOoooOOoo();
                        while (oooooooo.mo1538O0oO0O0oO0()) {
                            arrayList.add((C0957O0oo0O0oo0) O0OOoO0OOo.m827oOooOoOooO(oooooooo, c2427O0OooO0Ooo));
                        }
                        oooooooo.mo1536O0OooO0Ooo();
                    }
                }
                oooooooo.mo1537O0o00O0o00();
            }
        }
        oooooooo.mo1537O0o00O0o00();
        return new oOOoooOOoo(arrayList, cCharAt, dMo1540OOOoOOOo2, dMo1540OOOoOOOo, strMo1543Oo0OoOo0Oo, strMo1543Oo0OoOo0Oo2);
    }
}
