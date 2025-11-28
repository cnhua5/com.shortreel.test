package p024O0o00O0o00;

import java.util.List;
import p033O0oOoO0oOo.oOOoooOOoo;
import p085OOoOOOoO.C1117oOooOoOooO;

/* renamed from: O0o00ŬO0o00̹Ŭ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes3.dex */
public class O000oO000o extends O0O0oO0O0o {

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final oOOoooOOoo f320O0Oo0O0Oo0;

    public O000oO000o(List list) {
        super(list);
        int iMax = 0;
        for (int i = 0; i < list.size(); i++) {
            oOOoooOOoo oooooooooo = (oOOoooOOoo) ((C1117oOooOoOooO) list.get(i)).f2363oOooooOooo;
            if (oooooooooo != null) {
                iMax = Math.max(iMax, oooooooooo.m677O00ooO00oo());
            }
        }
        this.f320O0Oo0O0Oo0 = new oOOoooOOoo(new float[iMax], new int[iMax]);
    }

    @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO
    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public oOOoooOOoo mo210O0Oo0O0Oo0(C1117oOooOoOooO c1117oOooOoOooO, float f) {
        this.f320O0Oo0O0Oo0.m678O0O0oO0O0o((oOOoooOOoo) c1117oOooOoOooO.f2363oOooooOooo, (oOOoooOOoo) c1117oOooOoOooO.f2361oOoOoOoO, f);
        return this.f320O0Oo0O0Oo0;
    }
}
