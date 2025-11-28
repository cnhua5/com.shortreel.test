package p318ooOoOooOoO;

import android.content.Context;
import p010O00oO00o.InterfaceC0851oOooOoOooO;

/* renamed from: ooOoOȄooOoOͿȄ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOoOoOoO extends O0OOoO0OOo {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final String f19086oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final InterfaceC0851oOooOoOooO f19087oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Context f19088oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final InterfaceC0851oOooOoOooO f19089oOooooOooo;

    public oOoOoOoO(Context context, InterfaceC0851oOooOoOooO interfaceC0851oOooOoOooO, InterfaceC0851oOooOoOooO interfaceC0851oOooOoOooO2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f19088oOooOoOooO = context;
        if (interfaceC0851oOooOoOooO == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f19089oOooooOooo = interfaceC0851oOooOoOooO;
        if (interfaceC0851oOooOoOooO2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f19087oOoOoOoO = interfaceC0851oOooOoOooO2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f19086oOOoooOOoo = str;
    }

    @Override // p318ooOoOooOoO.O0OOoO0OOo
    /* renamed from: O000oŠO000o͗Š */
    public InterfaceC0851oOooOoOooO mo18995O000oO000o() {
        return this.f19089oOooooOooo;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof O0OOoO0OOo) {
            O0OOoO0OOo o0OOoO0OOo = (O0OOoO0OOo) obj;
            if (this.f19088oOooOoOooO.equals(o0OOoO0OOo.mo18998oOooooOooo()) && this.f19089oOooooOooo.equals(o0OOoO0OOo.mo18995O000oO000o()) && this.f19087oOoOoOoO.equals(o0OOoO0OOo.mo18996oOOoooOOoo()) && this.f19086oOOoooOOoo.equals(o0OOoO0OOo.mo18997oOoOoOoO())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f19088oOooOoOooO.hashCode() ^ 1000003) * 1000003) ^ this.f19089oOooooOooo.hashCode()) * 1000003) ^ this.f19087oOoOoOoO.hashCode()) * 1000003) ^ this.f19086oOOoooOOoo.hashCode();
    }

    @Override // p318ooOoOooOoO.O0OOoO0OOo
    /* renamed from: oOOooşoOOooವş */
    public InterfaceC0851oOooOoOooO mo18996oOOoooOOoo() {
        return this.f19087oOoOoOoO;
    }

    @Override // p318ooOoOooOoO.O0OOoO0OOo
    /* renamed from: oOoOŞoOoO๓Ş */
    public String mo18997oOoOoOoO() {
        return this.f19086oOOoooOOoo;
    }

    @Override // p318ooOoOooOoO.O0OOoO0OOo
    /* renamed from: oOoooĚoOoooюĚ */
    public Context mo18998oOooooOooo() {
        return this.f19088oOooOoOooO;
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.f19088oOooOoOooO + ", wallClock=" + this.f19089oOooooOooo + ", monotonicClock=" + this.f19087oOoOoOoO + ", backendName=" + this.f19086oOOoooOOoo + "}";
    }
}
