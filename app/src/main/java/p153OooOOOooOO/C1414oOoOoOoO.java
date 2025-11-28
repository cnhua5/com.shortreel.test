package p153OooOOOooOO;

import p153OooOOOooOO.InterfaceC1404Ooo0OOoo0O;

/* renamed from: OooOOɲOooOOҍɲ.oOoOŞoOoO๓Ş, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1414oOoOoOoO extends InterfaceC1404Ooo0OOoo0O.oOooOoOooO {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final String f4591oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f4592oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String f4593oOooooOooo;

    public C1414oOoOoOoO(String str, String str2, String str3) {
        if (str == null) {
            throw new NullPointerException("Null crashlyticsInstallId");
        }
        this.f4592oOooOoOooO = str;
        this.f4593oOooooOooo = str2;
        this.f4591oOoOoOoO = str3;
    }

    @Override // p153OooOOOooOO.InterfaceC1404Ooo0OOoo0O.oOooOoOooO
    /* renamed from: O000oŠO000o͗Š */
    public String mo3925O000oO000o() {
        return this.f4593oOooooOooo;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof InterfaceC1404Ooo0OOoo0O.oOooOoOooO) {
            InterfaceC1404Ooo0OOoo0O.oOooOoOooO oooooooooo = (InterfaceC1404Ooo0OOoo0O.oOooOoOooO) obj;
            if (this.f4592oOooOoOooO.equals(oooooooooo.mo3927oOoOoOoO()) && ((str = this.f4593oOooooOooo) != null ? str.equals(oooooooooo.mo3925O000oO000o()) : oooooooooo.mo3925O000oO000o() == null) && ((str2 = this.f4591oOoOoOoO) != null ? str2.equals(oooooooooo.mo3926oOOoooOOoo()) : oooooooooo.mo3926oOOoooOOoo() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f4592oOooOoOooO.hashCode() ^ 1000003) * 1000003;
        String str = this.f4593oOooooOooo;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f4591oOoOoOoO;
        return iHashCode2 ^ (str2 != null ? str2.hashCode() : 0);
    }

    @Override // p153OooOOOooOO.InterfaceC1404Ooo0OOoo0O.oOooOoOooO
    /* renamed from: oOOooşoOOooವş */
    public String mo3926oOOoooOOoo() {
        return this.f4591oOoOoOoO;
    }

    @Override // p153OooOOOooOO.InterfaceC1404Ooo0OOoo0O.oOooOoOooO
    /* renamed from: oOoOŞoOoO๓Ş */
    public String mo3927oOoOoOoO() {
        return this.f4592oOooOoOooO;
    }

    public String toString() {
        return "InstallIds{crashlyticsInstallId=" + this.f4592oOooOoOooO + ", firebaseInstallationId=" + this.f4593oOooooOooo + ", firebaseAuthenticationToken=" + this.f4591oOoOoOoO + "}";
    }
}
