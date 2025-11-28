package p040O0oooO0ooo;

import android.graphics.Color;
import p074OOOoOOOo.oOoOoOoO;

/* renamed from: O0oooŷO0oooـŷ.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes3.dex */
public class O0O0oO0O0o implements InterfaceC0992OoooOooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final O0O0oO0O0o f1029oOooOoOooO = new O0O0oO0O0o();

    @Override // p040O0oooO0ooo.InterfaceC0992OoooOooo
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Integer mo825oOooOoOooO(oOoOoOoO oooooooo, float f) {
        boolean z = oooooooo.mo1544OoO0OOoO0O() == oOoOoOoO.EnumC1091oOooooOooo.BEGIN_ARRAY;
        if (z) {
            oooooooo.mo1562oOOoooOOoo();
        }
        double dMo1540OOOoOOOo = oooooooo.mo1540OOOoOOOo();
        double dMo1540OOOoOOOo2 = oooooooo.mo1540OOOoOOOo();
        double dMo1540OOOoOOOo3 = oooooooo.mo1540OOOoOOOo();
        double dMo1540OOOoOOOo4 = oooooooo.mo1544OoO0OOoO0O() == oOoOoOoO.EnumC1091oOooooOooo.NUMBER ? oooooooo.mo1540OOOoOOOo() : 1.0d;
        if (z) {
            oooooooo.mo1536O0OooO0Ooo();
        }
        if (dMo1540OOOoOOOo <= 1.0d && dMo1540OOOoOOOo2 <= 1.0d && dMo1540OOOoOOOo3 <= 1.0d) {
            dMo1540OOOoOOOo *= 255.0d;
            dMo1540OOOoOOOo2 *= 255.0d;
            dMo1540OOOoOOOo3 *= 255.0d;
            if (dMo1540OOOoOOOo4 <= 1.0d) {
                dMo1540OOOoOOOo4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dMo1540OOOoOOOo4, (int) dMo1540OOOoOOOo, (int) dMo1540OOOoOOOo2, (int) dMo1540OOOoOOOo3));
    }
}
