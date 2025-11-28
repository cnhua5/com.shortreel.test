package p333oooooooo;

import p333oooooooo.OoOoOOoOoO;

/* renamed from: ooooɶooooΧɶ.OoOO0ƏOoOO0ҞƏ */
/* loaded from: classes5.dex */
public final class OoOO0OoOO0 extends OoOoOOoOoO.oOoOoOoO {

    /* renamed from: oOoOŞoOoO๓Ş */
    public final boolean f19621oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final String f19622oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final String f19623oOooooOooo;

    public OoOO0OoOO0(String str, String str2, boolean z) {
        if (str == null) {
            throw new NullPointerException("Null osRelease");
        }
        this.f19622oOooOoOooO = str;
        if (str2 == null) {
            throw new NullPointerException("Null osCodeName");
        }
        this.f19623oOooooOooo = str2;
        this.f19621oOoOoOoO = z;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof OoOoOOoOoO.oOoOoOoO) {
            OoOoOOoOoO.oOoOoOoO oooooooo = (OoOoOOoOoO.oOoOoOoO) obj;
            if (this.f19622oOooOoOooO.equals(oooooooo.mo19583oOOoooOOoo()) && this.f19623oOooooOooo.equals(oooooooo.mo19584oOoOoOoO()) && this.f19621oOoOoOoO == oooooooo.mo19585oOooooOooo()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f19622oOooOoOooO.hashCode() ^ 1000003) * 1000003) ^ this.f19623oOooooOooo.hashCode()) * 1000003) ^ (this.f19621oOoOoOoO ? 1231 : 1237);
    }

    @Override // p333oooooooo.OoOoOOoOoO.oOoOoOoO
    /* renamed from: oOOooşoOOooವş */
    public String mo19583oOOoooOOoo() {
        return this.f19622oOooOoOooO;
    }

    @Override // p333oooooooo.OoOoOOoOoO.oOoOoOoO
    /* renamed from: oOoOŞoOoO๓Ş */
    public String mo19584oOoOoOoO() {
        return this.f19623oOooooOooo;
    }

    @Override // p333oooooooo.OoOoOOoOoO.oOoOoOoO
    /* renamed from: oOoooĚoOoooюĚ */
    public boolean mo19585oOooooOooo() {
        return this.f19621oOoOoOoO;
    }

    public String toString() {
        return "OsData{osRelease=" + this.f19622oOooOoOooO + ", osCodeName=" + this.f19623oOooooOooo + ", isRooted=" + this.f19621oOoOoOoO + "}";
    }
}
