package p040O0oooO0ooo;

import com.airbnb.lottie.C2427O0OooO0Ooo;
import java.util.ArrayList;
import java.util.List;
import p024O0o00O0o00.O0Oo0O0Oo0;
import p074OOOoOOOo.oOoOoOoO;
import p085OOoOOOoO.C1117oOooOoOooO;

/* renamed from: O0oooŷO0oooـŷ.OOo0ŻOOo0૭Ż, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class OOo0OOo0 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static oOoOoOoO.oOooOoOooO f1062oOooOoOooO = oOoOoOoO.oOooOoOooO.m1569oOooOoOooO("k");

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static List m862oOooOoOooO(oOoOoOoO oooooooo, C2427O0OooO0Ooo c2427O0OooO0Ooo, float f, InterfaceC0992OoooOooo interfaceC0992OoooOooo, boolean z) {
        oOoOoOoO oooooooo2;
        C2427O0OooO0Ooo c2427O0OooO0Ooo2;
        float f2;
        InterfaceC0992OoooOooo interfaceC0992OoooOooo2;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        if (oooooooo.mo1544OoO0OOoO0O() == oOoOoOoO.EnumC1091oOooooOooo.STRING) {
            c2427O0OooO0Ooo.m5965oOooOoOooO("Lottie doesn't support expressions.");
            return arrayList;
        }
        oooooooo.mo1535O0Oo0O0Oo0();
        while (oooooooo.mo1538O0oO0O0oO0()) {
            if (oooooooo.mo1545OoOooOoOoo(f1062oOooOoOooO) != 0) {
                oooooooo.mo1547Ooo0OOoo0O();
            } else if (oooooooo.mo1544OoO0OOoO0O() == oOoOoOoO.EnumC1091oOooooOooo.BEGIN_ARRAY) {
                oooooooo.mo1562oOOoooOOoo();
                if (oooooooo.mo1544OoO0OOoO0O() == oOoOoOoO.EnumC1091oOooooOooo.NUMBER) {
                    oOoOoOoO oooooooo3 = oooooooo;
                    C2427O0OooO0Ooo c2427O0OooO0Ooo3 = c2427O0OooO0Ooo;
                    float f3 = f;
                    InterfaceC0992OoooOooo interfaceC0992OoooOooo3 = interfaceC0992OoooOooo;
                    boolean z3 = z;
                    C1117oOooOoOooO c1117oOooOoOooOM859oOoOoOoO = OOOoOOOo.m859oOoOoOoO(oooooooo3, c2427O0OooO0Ooo3, f3, interfaceC0992OoooOooo3, false, z3);
                    oooooooo2 = oooooooo3;
                    c2427O0OooO0Ooo2 = c2427O0OooO0Ooo3;
                    f2 = f3;
                    interfaceC0992OoooOooo2 = interfaceC0992OoooOooo3;
                    z2 = z3;
                    arrayList.add(c1117oOooOoOooOM859oOoOoOoO);
                } else {
                    oooooooo2 = oooooooo;
                    c2427O0OooO0Ooo2 = c2427O0OooO0Ooo;
                    f2 = f;
                    interfaceC0992OoooOooo2 = interfaceC0992OoooOooo;
                    z2 = z;
                    while (oooooooo2.mo1538O0oO0O0oO0()) {
                        arrayList.add(OOOoOOOo.m859oOoOoOoO(oooooooo2, c2427O0OooO0Ooo2, f2, interfaceC0992OoooOooo2, true, z2));
                    }
                }
                oooooooo2.mo1536O0OooO0Ooo();
                oooooooo = oooooooo2;
                c2427O0OooO0Ooo = c2427O0OooO0Ooo2;
                f = f2;
                interfaceC0992OoooOooo = interfaceC0992OoooOooo2;
                z = z2;
            } else {
                oOoOoOoO oooooooo4 = oooooooo;
                arrayList.add(OOOoOOOo.m859oOoOoOoO(oooooooo4, c2427O0OooO0Ooo, f, interfaceC0992OoooOooo, false, z));
                oooooooo = oooooooo4;
            }
        }
        oooooooo.mo1537O0o00O0o00();
        m863oOooooOooo(arrayList);
        return arrayList;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m863oOooooOooo(List list) {
        int i;
        Object obj;
        int size = list.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            C1117oOooOoOooO c1117oOooOoOooO = (C1117oOooOoOooO) list.get(i2);
            i2++;
            C1117oOooOoOooO c1117oOooOoOooO2 = (C1117oOooOoOooO) list.get(i2);
            c1117oOooOoOooO.f2351O0OOoO0OOo = Float.valueOf(c1117oOooOoOooO2.f2350O0O0oO0O0o);
            if (c1117oOooOoOooO.f2361oOoOoOoO == null && (obj = c1117oOooOoOooO2.f2363oOooooOooo) != null) {
                c1117oOooOoOooO.f2361oOoOoOoO = obj;
                if (c1117oOooOoOooO instanceof O0Oo0O0Oo0) {
                    ((O0Oo0O0Oo0) c1117oOooOoOooO).m217O0OooO0Ooo();
                }
            }
        }
        C1117oOooOoOooO c1117oOooOoOooO3 = (C1117oOooOoOooO) list.get(i);
        if ((c1117oOooOoOooO3.f2363oOooooOooo == null || c1117oOooOoOooO3.f2361oOoOoOoO == null) && list.size() > 1) {
            list.remove(c1117oOooOoOooO3);
        }
    }
}
