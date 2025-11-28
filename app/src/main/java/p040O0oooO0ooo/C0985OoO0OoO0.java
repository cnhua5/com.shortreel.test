package p040O0oooO0ooo;

import android.graphics.PointF;
import p074OOOoOOOo.oOoOoOoO;

/* renamed from: O0oooŷO0oooـŷ.OoO0ƊOoO0јƊ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C0985OoO0OoO0 implements InterfaceC0992OoooOooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final C0985OoO0OoO0 f1075oOooOoOooO = new C0985OoO0OoO0();

    @Override // p040O0oooO0ooo.InterfaceC0992OoooOooo
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public PointF mo825oOooOoOooO(oOoOoOoO oooooooo, float f) {
        oOoOoOoO.EnumC1091oOooooOooo enumC1091oOooooOoooMo1544OoO0OOoO0O = oooooooo.mo1544OoO0OOoO0O();
        if (enumC1091oOooooOoooMo1544OoO0OOoO0O == oOoOoOoO.EnumC1091oOooooOooo.BEGIN_ARRAY) {
            return AbstractC0980O0oooO0ooo.m846O000oO000o(oooooooo, f);
        }
        if (enumC1091oOooooOoooMo1544OoO0OOoO0O == oOoOoOoO.EnumC1091oOooooOooo.BEGIN_OBJECT) {
            return AbstractC0980O0oooO0ooo.m846O000oO000o(oooooooo, f);
        }
        if (enumC1091oOooooOoooMo1544OoO0OOoO0O == oOoOoOoO.EnumC1091oOooooOooo.NUMBER) {
            PointF pointF = new PointF(((float) oooooooo.mo1540OOOoOOOo()) * f, ((float) oooooooo.mo1540OOOoOOOo()) * f);
            while (oooooooo.mo1538O0oO0O0oO0()) {
                oooooooo.mo1547Ooo0OOoo0O();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + enumC1091oOooooOoooMo1544OoO0OOoO0O);
    }
}
