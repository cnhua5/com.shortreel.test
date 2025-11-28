package p040O0oooO0ooo;

import com.airbnb.lottie.C2427O0OooO0Ooo;
import java.util.ArrayList;
import p033O0oOoO0oOo.C0957O0oo0O0oo0;
import p033O0oOoO0oOo.InterfaceC0960oOoOoOoO;
import p074OOOoOOOo.oOoOoOoO;

/* renamed from: O0oooŷO0oooـŷ.Ooo0OƗOoo0OઘƗ */
/* loaded from: classes3.dex */
public abstract class AbstractC0988Ooo0OOoo0O {

    /* renamed from: oOooOęoOooOၑę */
    public static final oOoOoOoO.oOooOoOooO f1082oOooOoOooO = oOoOoOoO.oOooOoOooO.m1569oOooOoOooO("nm", "hd", "it");

    /* renamed from: oOooOęoOooOၑę */
    public static C0957O0oo0O0oo0 m884oOooOoOooO(oOoOoOoO oooooooo, C2427O0OooO0Ooo c2427O0OooO0Ooo) {
        ArrayList arrayList = new ArrayList();
        String strMo1543Oo0OoOo0Oo = null;
        boolean zMo1539O0ooO0oo = false;
        while (oooooooo.mo1538O0oO0O0oO0()) {
            int iMo1545OoOooOoOoo = oooooooo.mo1545OoOooOoOoo(f1082oOooOoOooO);
            if (iMo1545OoOooOoOoo == 0) {
                strMo1543Oo0OoOo0Oo = oooooooo.mo1543Oo0OoOo0Oo();
            } else if (iMo1545OoOooOoOoo == 1) {
                zMo1539O0ooO0oo = oooooooo.mo1539O0ooO0oo();
            } else if (iMo1545OoOooOoOoo != 2) {
                oooooooo.mo1547Ooo0OOoo0O();
            } else {
                oooooooo.mo1562oOOoooOOoo();
                while (oooooooo.mo1538O0oO0O0oO0()) {
                    InterfaceC0960oOoOoOoO interfaceC0960oOoOoOoOM827oOooOoOooO = O0OOoO0OOo.m827oOooOoOooO(oooooooo, c2427O0OooO0Ooo);
                    if (interfaceC0960oOoOoOoOM827oOooOoOooO != null) {
                        arrayList.add(interfaceC0960oOoOoOoOM827oOooOoOooO);
                    }
                }
                oooooooo.mo1536O0OooO0Ooo();
            }
        }
        return new C0957O0oo0O0oo0(strMo1543Oo0OoOo0Oo, arrayList, zMo1539O0ooO0oo);
    }
}
