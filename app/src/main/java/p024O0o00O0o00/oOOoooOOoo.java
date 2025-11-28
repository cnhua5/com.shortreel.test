package p024O0o00O0o00;

import java.util.List;
import p081OOo0OOo0.AbstractC1100O0OooO0Ooo;
import p085OOoOOOoO.C1117oOooOoOooO;
import p085OOoOOOoO.oOoOoOoO;

/* renamed from: O0o00ŬO0o00̹Ŭ.oOOooşoOOooವş */
/* loaded from: classes3.dex */
public class oOOoooOOoo extends O0O0oO0O0o {
    public oOOoooOOoo(List list) {
        super(list);
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public float m249O0oooO0ooo(C1117oOooOoOooO c1117oOooOoOooO, float f) {
        float f2;
        if (c1117oOooOoOooO.f2363oOooooOooo == null || c1117oOooOoOooO.f2361oOoOoOoO == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        oOoOoOoO oooooooo = this.f374O000oO000o;
        if (oooooooo != null) {
            f2 = f;
            Float f3 = (Float) oooooooo.m1811oOooooOooo(c1117oOooOoOooO.f2350O0O0oO0O0o, c1117oOooOoOooO.f2351O0OOoO0OOo.floatValue(), (Float) c1117oOooOoOooO.f2363oOooooOooo, (Float) c1117oOooOoOooO.f2361oOoOoOoO, f2, m260O000oO000o(), m261O00ooO00oo());
            if (f3 != null) {
                return f3.floatValue();
            }
        } else {
            f2 = f;
        }
        return AbstractC1100O0OooO0Ooo.m1662O0Oo0O0Oo0(c1117oOooOoOooO.m1814O0O0oO0O0o(), c1117oOooOoOooO.m1817oOOoooOOoo(), f2);
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public float m250O0ooO0oo() {
        return m249O0oooO0ooo(m268oOooooOooo(), m266oOOoooOOoo());
    }

    @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO
    /* renamed from: OOOoźOOOoօź */
    public Float mo210O0Oo0O0Oo0(C1117oOooOoOooO c1117oOooOoOooO, float f) {
        return Float.valueOf(m249O0oooO0ooo(c1117oOooOoOooO, f));
    }
}
