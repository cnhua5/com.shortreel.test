package p024O0o00O0o00;

import java.util.List;
import p081OOo0OOo0.AbstractC1100O0OooO0Ooo;
import p085OOoOOOoO.C1117oOooOoOooO;
import p085OOoOOOoO.oOoOoOoO;

/* renamed from: O0o00ŬO0o00̹Ŭ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C0889oOooooOooo extends O0O0oO0O0o {
    public C0889oOooooOooo(List list) {
        super(list);
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public int m275O0oooO0ooo(C1117oOooOoOooO c1117oOooOoOooO, float f) {
        float f2;
        Float f3;
        if (c1117oOooOoOooO.f2363oOooooOooo == null || c1117oOooOoOooO.f2361oOoOoOoO == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        oOoOoOoO oooooooo = this.f374O000oO000o;
        if (oooooooo == null || (f3 = c1117oOooOoOooO.f2351O0OOoO0OOo) == null) {
            f2 = f;
        } else {
            f2 = f;
            Integer num = (Integer) oooooooo.m1811oOooooOooo(c1117oOooOoOooO.f2350O0O0oO0O0o, f3.floatValue(), (Integer) c1117oOooOoOooO.f2363oOooooOooo, (Integer) c1117oOooOoOooO.f2361oOoOoOoO, f2, m260O000oO000o(), m261O00ooO00oo());
            if (num != null) {
                return num.intValue();
            }
        }
        return p081OOo0OOo0.oOoOoOoO.m1711oOoOoOoO(AbstractC1100O0OooO0Ooo.m1668oOooooOooo(f2, 0.0f, 1.0f), ((Integer) c1117oOooOoOooO.f2363oOooooOooo).intValue(), ((Integer) c1117oOooOoOooO.f2361oOoOoOoO).intValue());
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public int m276O0ooO0oo() {
        return m275O0oooO0ooo(m268oOooooOooo(), m266oOOoooOOoo());
    }

    @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO
    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Integer mo210O0Oo0O0Oo0(C1117oOooOoOooO c1117oOooOoOooO, float f) {
        return Integer.valueOf(m275O0oooO0ooo(c1117oOooOoOooO, f));
    }
}
