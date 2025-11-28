package p330oooooooooo;

import p313ooOOoooOOo.AbstractC6650O0oOoO0oOo;
import p313ooOOoooOOo.O0Oo0O0Oo0;

/* renamed from: oooooȐoooooງȐ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C6730oOooooOooo extends O0o00O0o00 {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final O0Oo0O0Oo0 f19327oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final long f19328oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final AbstractC6650O0oOoO0oOo f19329oOooooOooo;

    public C6730oOooooOooo(long j, AbstractC6650O0oOoO0oOo abstractC6650O0oOoO0oOo, O0Oo0O0Oo0 o0Oo0O0Oo0) {
        this.f19328oOooOoOooO = j;
        if (abstractC6650O0oOoO0oOo == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.f19329oOooooOooo = abstractC6650O0oOoO0oOo;
        if (o0Oo0O0Oo0 == null) {
            throw new NullPointerException("Null event");
        }
        this.f19327oOoOoOoO = o0Oo0O0Oo0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof O0o00O0o00) {
            O0o00O0o00 o0o00O0o00 = (O0o00O0o00) obj;
            if (this.f19328oOooOoOooO == o0o00O0o00.mo19225oOoOoOoO() && this.f19329oOooooOooo.equals(o0o00O0o00.mo19224oOOoooOOoo()) && this.f19327oOoOoOoO.equals(o0o00O0o00.mo19226oOooooOooo())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j = this.f19328oOooOoOooO;
        return ((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f19329oOooooOooo.hashCode()) * 1000003) ^ this.f19327oOoOoOoO.hashCode();
    }

    @Override // p330oooooooooo.O0o00O0o00
    /* renamed from: oOOooşoOOooವş */
    public AbstractC6650O0oOoO0oOo mo19224oOOoooOOoo() {
        return this.f19329oOooooOooo;
    }

    @Override // p330oooooooooo.O0o00O0o00
    /* renamed from: oOoOŞoOoO๓Ş */
    public long mo19225oOoOoOoO() {
        return this.f19328oOooOoOooO;
    }

    @Override // p330oooooooooo.O0o00O0o00
    /* renamed from: oOoooĚoOoooюĚ */
    public O0Oo0O0Oo0 mo19226oOooooOooo() {
        return this.f19327oOoOoOoO;
    }

    public String toString() {
        return "PersistedEvent{id=" + this.f19328oOooOoOooO + ", transportContext=" + this.f19329oOooooOooo + ", event=" + this.f19327oOoOoOoO + "}";
    }
}
