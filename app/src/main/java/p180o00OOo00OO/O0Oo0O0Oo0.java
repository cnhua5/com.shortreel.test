package p180o00OOo00OO;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: o00OOƧo00OOਹƧ.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes3.dex */
public class O0Oo0O0Oo0 {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public Class f16196oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Class f16197oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public Class f16198oOooooOooo;

    public O0Oo0O0Oo0() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        O0Oo0O0Oo0 o0Oo0O0Oo0 = (O0Oo0O0Oo0) obj;
        return this.f16197oOooOoOooO.equals(o0Oo0O0Oo0.f16197oOooOoOooO) && this.f16198oOooooOooo.equals(o0Oo0O0Oo0.f16198oOooooOooo) && O0o00O0o00.m16127oOOoooOOoo(this.f16196oOoOoOoO, o0Oo0O0Oo0.f16196oOoOoOoO);
    }

    public int hashCode() {
        int iHashCode = ((this.f16197oOooOoOooO.hashCode() * 31) + this.f16198oOooooOooo.hashCode()) * 31;
        Class cls = this.f16196oOoOoOoO;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m16099oOooOoOooO(Class cls, Class cls2, Class cls3) {
        this.f16197oOooOoOooO = cls;
        this.f16198oOooooOooo = cls2;
        this.f16196oOoOoOoO = cls3;
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f16197oOooOoOooO + ", second=" + this.f16198oOooooOooo + AbstractJsonLexerKt.END_OBJ;
    }

    public O0Oo0O0Oo0(Class cls, Class cls2, Class cls3) {
        m16099oOooOoOooO(cls, cls2, cls3);
    }
}
