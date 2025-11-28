package p053OO00oOO00o;

import androidx.media3.extractor.avi.AviExtractor;
import com.google.common.collect.AbstractC5226o0O0oo0O0o;
import com.google.common.collect.Oo00oOo00o;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OO00oȱOO00oԀȱ.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O00ooO00oo implements InterfaceC1032oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Oo00oOo00o f1349oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int f1350oOooooOooo;

    public O00ooO00oo(int i, Oo00oOo00o oo00oOo00o) {
        this.f1350oOooooOooo = i;
        this.f1349oOooOoOooO = oo00oOo00o;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static O00ooO00oo m1123oOoOoOoO(int i, C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        Oo00oOo00o.C5186oOooOoOooO c5186oOooOoOooO = new Oo00oOo00o.C5186oOooOoOooO();
        int iM17488O0O0oO0O0o = c6454Oo0oOOo0oO.m17488O0O0oO0O0o();
        int iM1134oOooooOooo = -2;
        while (c6454Oo0oOOo0oO.m17533oOooOoOooO() > 8) {
            int iM17502OOo0OOo0 = c6454Oo0oOOo0oO.m17502OOo0OOo0();
            int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo() + c6454Oo0oOOo0oO.m17502OOo0OOo0();
            c6454Oo0oOOo0oO.m17526o000oo000o(iM17487O00ooO00oo);
            InterfaceC1032oOooOoOooO interfaceC1032oOooOoOooOM1123oOoOoOoO = iM17502OOo0OOo0 == 1414744396 ? m1123oOoOoOoO(c6454Oo0oOOo0oO.m17502OOo0OOo0(), c6454Oo0oOOo0oO) : m1124oOooOoOooO(iM17502OOo0OOo0, iM1134oOooooOooo, c6454Oo0oOOo0oO);
            if (interfaceC1032oOooOoOooOM1123oOoOoOoO != null) {
                if (interfaceC1032oOooOoOooOM1123oOoOoOoO.getType() == 1752331379) {
                    iM1134oOooooOooo = ((oOOoooOOoo) interfaceC1032oOooOoOooOM1123oOoOoOoO).m1134oOooooOooo();
                }
                c5186oOooOoOooO.mo10872oOooOoOooO(interfaceC1032oOooOoOooOM1123oOoOoOoO);
            }
            c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17487O00ooO00oo);
            c6454Oo0oOOo0oO.m17526o000oo000o(iM17488O0O0oO0O0o);
        }
        return new O00ooO00oo(i, c5186oOooOoOooO.m10898O0o0oO0o0o());
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static InterfaceC1032oOooOoOooO m1124oOooOoOooO(int i, int i2, C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        switch (i) {
            case AviExtractor.FOURCC_strf /* 1718776947 */:
                return O0O0oO0O0o.m1127oOOoooOOoo(i2, c6454Oo0oOOo0oO);
            case AviExtractor.FOURCC_avih /* 1751742049 */:
                return oOoOoOoO.m1135oOooooOooo(c6454Oo0oOOo0oO);
            case AviExtractor.FOURCC_strh /* 1752331379 */:
                return oOOoooOOoo.m1132oOoOoOoO(c6454Oo0oOOo0oO);
            case AviExtractor.FOURCC_strn /* 1852994675 */:
                return O0OOoO0OOo.m1131oOooOoOooO(c6454Oo0oOOo0oO);
            default:
                return null;
        }
    }

    @Override // p053OO00oOO00o.InterfaceC1032oOooOoOooO
    public int getType() {
        return this.f1350oOooooOooo;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public InterfaceC1032oOooOoOooO m1125oOooooOooo(Class cls) {
        AbstractC5226o0O0oo0O0o it = this.f1349oOooOoOooO.iterator();
        while (it.hasNext()) {
            InterfaceC1032oOooOoOooO interfaceC1032oOooOoOooO = (InterfaceC1032oOooOoOooO) it.next();
            if (interfaceC1032oOooOoOooO.getClass() == cls) {
                return interfaceC1032oOooOoOooO;
            }
        }
        return null;
    }
}
