package p313ooOOoooOOo;

import java.util.Set;
import p317ooOo0ooOo0.C6673oOooooOooo;
import p317ooOo0ooOo0.O0O0oO0O0o;
import p317ooOo0ooOo0.O0OOoO0OOo;
import p317ooOo0ooOo0.O0Oo0O0Oo0;

/* renamed from: ooOOoȂooOOoྔȂ.O0oo0ŴO0oo0ဉŴ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C6651O0oo0O0oo0 implements O0Oo0O0Oo0 {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final OOOoOOOo f18893oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Set f18894oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final AbstractC6650O0oOoO0oOo f18895oOooooOooo;

    public C6651O0oo0O0oo0(Set set, AbstractC6650O0oOoO0oOo abstractC6650O0oOoO0oOo, OOOoOOOo oOOoOOOo) {
        this.f18894oOooOoOooO = set;
        this.f18895oOooooOooo = abstractC6650O0oOoO0oOo;
        this.f18893oOoOoOoO = oOOoOOOo;
    }

    @Override // p317ooOo0ooOo0.O0Oo0O0Oo0
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public O0OOoO0OOo mo18848oOooOoOooO(String str, Class cls, C6673oOooooOooo c6673oOooooOooo, O0O0oO0O0o o0O0oO0O0o) {
        if (this.f18894oOooOoOooO.contains(c6673oOooooOooo)) {
            return new C6652O0oooO0ooo(this.f18895oOooooOooo, str, c6673oOooooOooo, o0O0oO0O0o, this.f18893oOoOoOoO);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", c6673oOooooOooo, this.f18894oOooOoOooO));
    }
}
