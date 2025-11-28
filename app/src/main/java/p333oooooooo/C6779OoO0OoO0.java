package p333oooooooo;

import p333oooooooo.OoOoOOoOoO;

/* renamed from: ooooɶooooΧɶ.OoO0ƊOoO0јƊ */
/* loaded from: classes5.dex */
public final class C6779OoO0OoO0 extends OoOoOOoOoO {

    /* renamed from: oOoOŞoOoO๓Ş */
    public final OoOoOOoOoO.AbstractC6780oOooooOooo f19618oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final OoOoOOoOoO.oOooOoOooO f19619oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final OoOoOOoOoO.oOoOoOoO f19620oOooooOooo;

    public C6779OoO0OoO0(OoOoOOoOoO.oOooOoOooO oooooooooo, OoOoOOoOoO.oOoOoOoO oooooooo, OoOoOOoOoO.AbstractC6780oOooooOooo abstractC6780oOooooOooo) {
        if (oooooooooo == null) {
            throw new NullPointerException("Null appData");
        }
        this.f19619oOooOoOooO = oooooooooo;
        if (oooooooo == null) {
            throw new NullPointerException("Null osData");
        }
        this.f19620oOooooOooo = oooooooo;
        if (abstractC6780oOooooOooo == null) {
            throw new NullPointerException("Null deviceData");
        }
        this.f19618oOoOoOoO = abstractC6780oOooooOooo;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof OoOoOOoOoO) {
            OoOoOOoOoO ooOoOOoOoO = (OoOoOOoOoO) obj;
            if (this.f19619oOooOoOooO.equals(ooOoOOoOoO.mo19582oOooOoOooO()) && this.f19620oOooooOooo.equals(ooOoOOoOoO.mo19580oOOoooOOoo()) && this.f19618oOoOoOoO.equals(ooOoOOoOoO.mo19581oOoOoOoO())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f19619oOooOoOooO.hashCode() ^ 1000003) * 1000003) ^ this.f19620oOooooOooo.hashCode()) * 1000003) ^ this.f19618oOoOoOoO.hashCode();
    }

    @Override // p333oooooooo.OoOoOOoOoO
    /* renamed from: oOOooşoOOooವş */
    public OoOoOOoOoO.oOoOoOoO mo19580oOOoooOOoo() {
        return this.f19620oOooooOooo;
    }

    @Override // p333oooooooo.OoOoOOoOoO
    /* renamed from: oOoOŞoOoO๓Ş */
    public OoOoOOoOoO.AbstractC6780oOooooOooo mo19581oOoOoOoO() {
        return this.f19618oOoOoOoO;
    }

    @Override // p333oooooooo.OoOoOOoOoO
    /* renamed from: oOooOęoOooOၑę */
    public OoOoOOoOoO.oOooOoOooO mo19582oOooOoOooO() {
        return this.f19619oOooOoOooO;
    }

    public String toString() {
        return "StaticSessionData{appData=" + this.f19619oOooOoOooO + ", osData=" + this.f19620oOooooOooo + ", deviceData=" + this.f19618oOoOoOoO + "}";
    }
}
