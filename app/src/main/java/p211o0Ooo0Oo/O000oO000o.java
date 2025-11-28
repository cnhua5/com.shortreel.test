package p211o0Ooo0Oo;

import com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO;
import java.util.ArrayList;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: o0Ooəo0Ooٷə.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class O000oO000o implements InterfaceC4963oOooOoOooO {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public O0o00O0o00 f17142oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int f17143oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final boolean f17144oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final ArrayList f17145oOooooOooo = new ArrayList(1);

    public O000oO000o(boolean z) {
        this.f17144oOooOoOooO = z;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void m16896O000oO000o(O0o00O0o00 o0o00O0o00) {
        for (int i = 0; i < this.f17143oOoOoOoO; i++) {
            ((InterfaceC6373Oo0OoOo0Oo) this.f17145oOooooOooo.get(i)).mo16933oOOoooOOoo(this, o0o00O0o00, this.f17144oOooOoOooO);
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final void m16897O00ooO00oo(O0o00O0o00 o0o00O0o00) {
        this.f17142oOOoooOOoo = o0o00O0o00;
        for (int i = 0; i < this.f17143oOoOoOoO; i++) {
            ((InterfaceC6373Oo0OoOo0Oo) this.f17145oOooooOooo.get(i)).mo16934oOoOoOoO(this, o0o00O0o00, this.f17144oOooOoOooO);
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void m16898oOOoooOOoo() {
        O0o00O0o00 o0o00O0o00 = (O0o00O0o00) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f17142oOOoooOOoo);
        for (int i = 0; i < this.f17143oOoOoOoO; i++) {
            ((InterfaceC6373Oo0OoOo0Oo) this.f17145oOooooOooo.get(i)).mo16935oOooOoOooO(this, o0o00O0o00, this.f17144oOooOoOooO);
        }
        this.f17142oOOoooOOoo = null;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m16899oOoOoOoO(int i) {
        O0o00O0o00 o0o00O0o00 = (O0o00O0o00) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f17142oOOoooOOoo);
        for (int i2 = 0; i2 < this.f17143oOoOoOoO; i2++) {
            ((InterfaceC6373Oo0OoOo0Oo) this.f17145oOooooOooo.get(i2)).mo16929O00ooO00oo(this, o0o00O0o00, this.f17144oOooOoOooO, i);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ */
    public final void mo9787oOooooOooo(InterfaceC6373Oo0OoOo0Oo interfaceC6373Oo0OoOo0Oo) {
        AbstractC6466oOooOoOooO.m17693O000oO000o(interfaceC6373Oo0OoOo0Oo);
        if (this.f17145oOooooOooo.contains(interfaceC6373Oo0OoOo0Oo)) {
            return;
        }
        this.f17145oOooooOooo.add(interfaceC6373Oo0OoOo0Oo);
        this.f17143oOoOoOoO++;
    }
}
