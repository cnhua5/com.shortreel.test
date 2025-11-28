package p286oOoooOoo;

import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;

/* renamed from: oOooɪoOooӒɪ.O0oo0ŴO0oo0ဉŴ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C6553O0oo0O0oo0 {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final int f18339oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final C6557Oo0oOOo0oO f18340oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int f18341oOooooOooo;

    public C6553O0oo0O0oo0(Class cls, int i, int i2) {
        this(C6557Oo0oOOo0oO.m18290oOooooOooo(cls), i, i2);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static C6553O0oo0O0oo0 m18258O0OOoO0OOo(Class cls) {
        return new C6553O0oo0O0oo0(cls, 0, 1);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static C6553O0oo0O0oo0 m18259O0Oo0O0Oo0(Class cls) {
        return new C6553O0oo0O0oo0(cls, 1, 0);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static C6553O0oo0O0oo0 m18260O0OooO0Ooo(C6557Oo0oOOo0oO c6557Oo0oOOo0oO) {
        return new C6553O0oo0O0oo0(c6557Oo0oOOo0oO, 1, 0);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static C6553O0oo0O0oo0 m18261O0o00O0o00(Class cls) {
        return new C6553O0oo0O0oo0(cls, 1, 1);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static C6553O0oo0O0oo0 m18262O0o0OO0o0O(C6557Oo0oOOo0oO c6557Oo0oOOo0oO) {
        return new C6553O0oo0O0oo0(c6557Oo0oOOo0oO, 1, 1);
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static C6553O0oo0O0oo0 m18263O0o0oO0o0o(Class cls) {
        return new C6553O0oo0O0oo0(cls, 2, 0);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static C6553O0oo0O0oo0 m18264oOooOoOooO(Class cls) {
        return new C6553O0oo0O0oo0(cls, 0, 2);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static String m18265oOooooOooo(int i) {
        if (i == 0) {
            return DevicePublicKeyStringDef.DIRECT;
        }
        if (i == 1) {
            return "provider";
        }
        if (i == 2) {
            return "deferred";
        }
        throw new AssertionError("Unsupported injection: " + i);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public boolean m18266O000oO000o() {
        return this.f18339oOoOoOoO == 0;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public boolean m18267O00ooO00oo() {
        return this.f18341oOooooOooo == 1;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public boolean m18268O0O0oO0O0o() {
        return this.f18341oOooooOooo == 2;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C6553O0oo0O0oo0) {
            C6553O0oo0O0oo0 c6553O0oo0O0oo0 = (C6553O0oo0O0oo0) obj;
            if (this.f18340oOooOoOooO.equals(c6553O0oo0O0oo0.f18340oOooOoOooO) && this.f18341oOooooOooo == c6553O0oo0O0oo0.f18341oOooooOooo && this.f18339oOoOoOoO == c6553O0oo0O0oo0.f18339oOoOoOoO) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f18340oOooOoOooO.hashCode() ^ 1000003) * 1000003) ^ this.f18341oOooooOooo) * 1000003) ^ this.f18339oOoOoOoO;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public boolean m18269oOOoooOOoo() {
        return this.f18339oOoOoOoO == 2;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public C6557Oo0oOOo0oO m18270oOoOoOoO() {
        return this.f18340oOooOoOooO;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.f18340oOooOoOooO);
        sb.append(", type=");
        int i = this.f18341oOooooOooo;
        sb.append(i == 1 ? "required" : i == 0 ? "optional" : "set");
        sb.append(", injection=");
        sb.append(m18265oOooooOooo(this.f18339oOoOoOoO));
        sb.append("}");
        return sb.toString();
    }

    public C6553O0oo0O0oo0(C6557Oo0oOOo0oO c6557Oo0oOOo0oO, int i, int i2) {
        this.f18340oOooOoOooO = (C6557Oo0oOOo0oO) Oo0o0Oo0o0.m18286oOoOoOoO(c6557Oo0oOOo0oO, "Null dependency anInterface.");
        this.f18341oOooooOooo = i;
        this.f18339oOoOoOoO = i2;
    }
}
