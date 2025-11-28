package p024O0o00O0o00;

import java.util.List;
import p081OOo0OOo0.AbstractC1100O0OooO0Ooo;
import p085OOoOOOoO.C1117oOooOoOooO;
import p085OOoOOOoO.oOoOoOoO;

/* renamed from: O0o00ŬO0o00̹Ŭ.O00ooťO00ooӂť */
/* loaded from: classes3.dex */
public class O00ooO00oo extends O0O0oO0O0o {
    public O00ooO00oo(List list) {
        super(list);
    }

    @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO
    /* renamed from: O0oooŷO0oooـŷ */
    public Integer mo210O0Oo0O0Oo0(C1117oOooOoOooO c1117oOooOoOooO, float f) {
        return Integer.valueOf(m213O0ooO0oo(c1117oOooOoOooO, f));
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public int m213O0ooO0oo(C1117oOooOoOooO c1117oOooOoOooO, float f) {
        float f2;
        if (c1117oOooOoOooO.f2363oOooooOooo == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        int iM1815O0OOoO0OOo = c1117oOooOoOooO.f2361oOoOoOoO == null ? c1117oOooOoOooO.m1815O0OOoO0OOo() : c1117oOooOoOooO.m1812O000oO000o();
        oOoOoOoO oooooooo = this.f374O000oO000o;
        if (oooooooo != null) {
            f2 = f;
            Integer num = (Integer) oooooooo.m1811oOooooOooo(c1117oOooOoOooO.f2350O0O0oO0O0o, c1117oOooOoOooO.f2351O0OOoO0OOo.floatValue(), (Integer) c1117oOooOoOooO.f2363oOooooOooo, Integer.valueOf(iM1815O0OOoO0OOo), f2, m260O000oO000o(), m261O00ooO00oo());
            if (num != null) {
                return num.intValue();
            }
        } else {
            f2 = f;
        }
        return AbstractC1100O0OooO0Ooo.m1663O0OooO0Ooo(c1117oOooOoOooO.m1815O0OOoO0OOo(), iM1815O0OOoO0OOo, f2);
    }
}
