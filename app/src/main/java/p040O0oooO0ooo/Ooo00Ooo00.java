package p040O0oooO0ooo;

import android.graphics.Path;
import com.airbnb.lottie.C2427O0OooO0Ooo;
import java.util.Collections;
import p032O0oOOO0oOO.C0949oOooOoOooO;
import p032O0oOOO0oOO.oOOoooOOoo;
import p033O0oOoO0oOo.C0956O0oOoO0oOo;
import p074OOOoOOOo.oOoOoOoO;
import p085OOoOOOoO.C1117oOooOoOooO;

/* renamed from: O0oooŷO0oooـŷ.Ooo00ƕOoo00ชƕ, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class Ooo00Ooo00 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final oOoOoOoO.oOooOoOooO f1081oOooOoOooO = oOoOoOoO.oOooOoOooO.m1569oOooOoOooO("nm", "c", "o", "fillEnabled", "r", "hd");

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static C0956O0oOoO0oOo m883oOooOoOooO(oOoOoOoO oooooooo, C2427O0OooO0Ooo c2427O0OooO0Ooo) {
        oOOoooOOoo oooooooooo = null;
        String strMo1543Oo0OoOo0Oo = null;
        C0949oOooOoOooO c0949oOooOoOooOM896oOoOoOoO = null;
        boolean zMo1539O0ooO0oo = false;
        boolean zMo1539O0ooO0oo2 = false;
        int iMo1541Oo00oOo00o = 1;
        while (oooooooo.mo1538O0oO0O0oO0()) {
            int iMo1545OoOooOoOoo = oooooooo.mo1545OoOooOoOoo(f1081oOooOoOooO);
            if (iMo1545OoOooOoOoo == 0) {
                strMo1543Oo0OoOo0Oo = oooooooo.mo1543Oo0OoOo0Oo();
            } else if (iMo1545OoOooOoOoo == 1) {
                c0949oOooOoOooOM896oOoOoOoO = AbstractC0993oOOoooOOoo.m896oOoOoOoO(oooooooo, c2427O0OooO0Ooo);
            } else if (iMo1545OoOooOoOoo == 2) {
                oooooooooo = AbstractC0993oOOoooOOoo.m891O0OOoO0OOo(oooooooo, c2427O0OooO0Ooo);
            } else if (iMo1545OoOooOoOoo == 3) {
                zMo1539O0ooO0oo = oooooooo.mo1539O0ooO0oo();
            } else if (iMo1545OoOooOoOoo == 4) {
                iMo1541Oo00oOo00o = oooooooo.mo1541Oo00oOo00o();
            } else if (iMo1545OoOooOoOoo != 5) {
                oooooooo.mo1546Ooo00Ooo00();
                oooooooo.mo1547Ooo0OOoo0O();
            } else {
                zMo1539O0ooO0oo2 = oooooooo.mo1539O0ooO0oo();
            }
        }
        if (oooooooooo == null) {
            oooooooooo = new oOOoooOOoo(Collections.singletonList(new C1117oOooOoOooO(100)));
        }
        return new C0956O0oOoO0oOo(strMo1543Oo0OoOo0Oo, zMo1539O0ooO0oo, iMo1541Oo00oOo00o == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, c0949oOooOoOooOM896oOoOoOoO, oooooooooo, zMo1539O0ooO0oo2);
    }
}
