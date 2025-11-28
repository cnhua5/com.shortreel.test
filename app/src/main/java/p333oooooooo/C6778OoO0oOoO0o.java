package p333oooooooo;

import p303oo0ooo0o.O000oO000o;
import p333oooooooo.OoOoOOoOoO;

/* renamed from: ooooɶooooΧɶ.OoO0oƋOoO0oǯƋ */
/* loaded from: classes5.dex */
public final class C6778OoO0oOoO0o extends OoOoOOoOoO.oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š */
    public final int f19612O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final O000oO000o f19613O00ooO00oo;

    /* renamed from: oOOooşoOOooವş */
    public final String f19614oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final String f19615oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final String f19616oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final String f19617oOooooOooo;

    public C6778OoO0oOoO0o(String str, String str2, String str3, String str4, int i, O000oO000o o000oO000o) {
        if (str == null) {
            throw new NullPointerException("Null appIdentifier");
        }
        this.f19616oOooOoOooO = str;
        if (str2 == null) {
            throw new NullPointerException("Null versionCode");
        }
        this.f19617oOooooOooo = str2;
        if (str3 == null) {
            throw new NullPointerException("Null versionName");
        }
        this.f19615oOoOoOoO = str3;
        if (str4 == null) {
            throw new NullPointerException("Null installUuid");
        }
        this.f19614oOOoooOOoo = str4;
        this.f19612O000oO000o = i;
        if (o000oO000o == null) {
            throw new NullPointerException("Null developmentPlatformProvider");
        }
        this.f19613O00ooO00oo = o000oO000o;
    }

    @Override // p333oooooooo.OoOoOOoOoO.oOooOoOooO
    /* renamed from: O000oŠO000o͗Š */
    public String mo19574O000oO000o() {
        return this.f19614oOOoooOOoo;
    }

    @Override // p333oooooooo.OoOoOOoOoO.oOooOoOooO
    /* renamed from: O00ooťO00ooӂť */
    public String mo19575O00ooO00oo() {
        return this.f19617oOooooOooo;
    }

    @Override // p333oooooooo.OoOoOOoOoO.oOooOoOooO
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public String mo19576O0O0oO0O0o() {
        return this.f19615oOoOoOoO;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof OoOoOOoOoO.oOooOoOooO) {
            OoOoOOoOoO.oOooOoOooO oooooooooo = (OoOoOOoOoO.oOooOoOooO) obj;
            if (this.f19616oOooOoOooO.equals(oooooooooo.mo19579oOooOoOooO()) && this.f19617oOooooOooo.equals(oooooooooo.mo19575O00ooO00oo()) && this.f19615oOoOoOoO.equals(oooooooooo.mo19576O0O0oO0O0o()) && this.f19614oOOoooOOoo.equals(oooooooooo.mo19574O000oO000o()) && this.f19612O000oO000o == oooooooooo.mo19578oOoOoOoO() && this.f19613O00ooO00oo.equals(oooooooooo.mo19577oOOoooOOoo())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((this.f19616oOooOoOooO.hashCode() ^ 1000003) * 1000003) ^ this.f19617oOooooOooo.hashCode()) * 1000003) ^ this.f19615oOoOoOoO.hashCode()) * 1000003) ^ this.f19614oOOoooOOoo.hashCode()) * 1000003) ^ this.f19612O000oO000o) * 1000003) ^ this.f19613O00ooO00oo.hashCode();
    }

    @Override // p333oooooooo.OoOoOOoOoO.oOooOoOooO
    /* renamed from: oOOooşoOOooವş */
    public O000oO000o mo19577oOOoooOOoo() {
        return this.f19613O00ooO00oo;
    }

    @Override // p333oooooooo.OoOoOOoOoO.oOooOoOooO
    /* renamed from: oOoOŞoOoO๓Ş */
    public int mo19578oOoOoOoO() {
        return this.f19612O000oO000o;
    }

    @Override // p333oooooooo.OoOoOOoOoO.oOooOoOooO
    /* renamed from: oOooOęoOooOၑę */
    public String mo19579oOooOoOooO() {
        return this.f19616oOooOoOooO;
    }

    public String toString() {
        return "AppData{appIdentifier=" + this.f19616oOooOoOooO + ", versionCode=" + this.f19617oOooooOooo + ", versionName=" + this.f19615oOoOoOoO + ", installUuid=" + this.f19614oOOoooOOoo + ", deliveryMechanism=" + this.f19612O000oO000o + ", developmentPlatformProvider=" + this.f19613O00ooO00oo + "}";
    }
}
