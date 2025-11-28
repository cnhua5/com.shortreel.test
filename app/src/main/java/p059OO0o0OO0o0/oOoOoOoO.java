package p059OO0o0OO0o0;

import p140OoOoOoOo.InterfaceC1313O0o0OO0o0O;
import p140OoOoOoOo.OOo0OOo0;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: OO0o0ȵOO0o0ڰȵ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOoOoOoO extends OOo0OOo0 {

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final long f1466oOooooOooo;

    public oOoOoOoO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, long j) {
        super(interfaceC1313O0o0OO0o0O);
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(interfaceC1313O0o0OO0o0O.getPosition() >= j);
        this.f1466oOooooOooo = j;
    }

    @Override // p140OoOoOoOo.OOo0OOo0, p140OoOoOoOo.InterfaceC1313O0o0OO0o0O
    public long getLength() {
        return super.getLength() - this.f1466oOooooOooo;
    }

    @Override // p140OoOoOoOo.OOo0OOo0, p140OoOoOoOo.InterfaceC1313O0o0OO0o0O
    public long getPeekPosition() {
        return super.getPeekPosition() - this.f1466oOooooOooo;
    }

    @Override // p140OoOoOoOo.OOo0OOo0, p140OoOoOoOo.InterfaceC1313O0o0OO0o0O
    public long getPosition() {
        return super.getPosition() - this.f1466oOooooOooo;
    }
}
