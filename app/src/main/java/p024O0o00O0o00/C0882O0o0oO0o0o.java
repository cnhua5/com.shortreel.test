package p024O0o00O0o00;

import android.graphics.Path;
import java.util.List;
import p020O0OooO0Ooo.InterfaceC0870O0oooO0ooo;
import p033O0oOoO0oOo.C0955O0oOOO0oOO;
import p081OOo0OOo0.AbstractC1100O0OooO0Ooo;
import p085OOoOOOoO.C1117oOooOoOooO;
import p085OOoOOOoO.oOoOoOoO;

/* renamed from: O0o00ŬO0o00̹Ŭ.O0o0oůO0o0oͻů */
/* loaded from: classes3.dex */
public class C0882O0o0oO0o0o extends AbstractC0887oOooOoOooO {

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final C0955O0oOOO0oOO f333O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public final Path f334O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public Path f335O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public Path f336O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů */
    public List f337O0o0oO0o0o;

    public C0882O0o0oO0o0o(List list) {
        super(list);
        this.f333O0Oo0O0Oo0 = new C0955O0oOOO0oOO();
        this.f334O0OooO0Ooo = new Path();
    }

    @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO
    /* renamed from: O0oOoųO0oOoৈų */
    public boolean mo224O0oOoO0oOo() {
        List list = this.f337O0o0oO0o0o;
        return (list == null || list.isEmpty()) ? false : true;
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public void m225O0oooO0ooo(List list) {
        this.f337O0o0oO0o0o = list;
    }

    @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO
    /* renamed from: O0ooŵO0ooॷŵ */
    public Path mo210O0Oo0O0Oo0(C1117oOooOoOooO c1117oOooOoOooO, float f) {
        C0955O0oOOO0oOO c0955O0oOOO0oOO = (C0955O0oOOO0oOO) c1117oOooOoOooO.f2363oOooooOooo;
        C0955O0oOOO0oOO c0955O0oOOO0oOO2 = (C0955O0oOOO0oOO) c1117oOooOoOooO.f2361oOoOoOoO;
        this.f333O0Oo0O0Oo0.m639oOoOoOoO(c0955O0oOOO0oOO, c0955O0oOOO0oOO2 == null ? c0955O0oOOO0oOO : c0955O0oOOO0oOO2, f);
        C0955O0oOOO0oOO c0955O0oOOO0oOOMo160oOOoooOOoo = this.f333O0Oo0O0Oo0;
        List list = this.f337O0o0oO0o0o;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                c0955O0oOOO0oOOMo160oOOoooOOoo = ((InterfaceC0870O0oooO0ooo) this.f337O0o0oO0o0o.get(size)).mo160oOOoooOOoo(c0955O0oOOO0oOOMo160oOOoooOOoo);
            }
        }
        AbstractC1100O0OooO0Ooo.m1661O0OOoO0OOo(c0955O0oOOO0oOOMo160oOOoooOOoo, this.f334O0OooO0Ooo);
        if (this.f374O000oO000o == null) {
            return this.f334O0OooO0Ooo;
        }
        if (this.f335O0o00O0o00 == null) {
            this.f335O0o00O0o00 = new Path();
            this.f336O0o0OO0o0O = new Path();
        }
        AbstractC1100O0OooO0Ooo.m1661O0OOoO0OOo(c0955O0oOOO0oOO, this.f335O0o00O0o00);
        if (c0955O0oOOO0oOO2 != null) {
            AbstractC1100O0OooO0Ooo.m1661O0OOoO0OOo(c0955O0oOOO0oOO2, this.f336O0o0OO0o0O);
        }
        oOoOoOoO oooooooo = this.f374O000oO000o;
        float f2 = c1117oOooOoOooO.f2350O0O0oO0O0o;
        float fFloatValue = c1117oOooOoOooO.f2351O0OOoO0OOo.floatValue();
        Path path = this.f335O0o00O0o00;
        return (Path) oooooooo.m1811oOooooOooo(f2, fFloatValue, path, c0955O0oOOO0oOO2 == null ? path : this.f336O0o0OO0o0O, f, m260O000oO000o(), m261O00ooO00oo());
    }
}
