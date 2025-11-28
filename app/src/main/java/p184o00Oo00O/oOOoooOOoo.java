package p184o00Oo00O;

import com.thinkup.core.common.n.mo;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: o00Oɝo00Oඉɝ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOOoooOOoo {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final String f16362oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int f16363oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int f16364oOooooOooo;

    public oOOoooOOoo(int i, int i2, String str) {
        this.f16363oOooOoOooO = i;
        this.f16364oOooooOooo = i2;
        this.f16362oOoOoOoO = str;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static oOOoooOOoo m16282oOooOoOooO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        String str;
        c6454Oo0oOOo0oO.m17530o00Oo00O(2);
        int iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
        int i = iM17514OoOooOoOoo >> 1;
        int iM17514OoOooOoOoo2 = ((c6454Oo0oOOo0oO.m17514OoOooOoOoo() >> 3) & 31) | ((iM17514OoOooOoOoo & 1) << 5);
        if (i == 4 || i == 5 || i == 7) {
            str = "dvhe";
        } else if (i == 8) {
            str = "hev1";
        } else {
            if (i != 9) {
                return null;
            }
            str = "avc3";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(".0");
        sb.append(i);
        sb.append(iM17514OoOooOoOoo2 >= 10 ? mo.on0 : ".0");
        sb.append(iM17514OoOooOoOoo2);
        return new oOOoooOOoo(i, iM17514OoOooOoOoo2, sb.toString());
    }
}
