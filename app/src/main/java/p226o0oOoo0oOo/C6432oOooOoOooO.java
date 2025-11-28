package p226o0oOoo0oOo;

import java.util.List;

/* renamed from: o0oOoʚo0oOoຯʚ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C6432oOooOoOooO extends AbstractC6431O0oOoO0oOo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f17540oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final List f17541oOooooOooo;

    public C6432oOooOoOooO(String str, List list) {
        if (str == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.f17540oOooOoOooO = str;
        if (list == null) {
            throw new NullPointerException("Null usedDates");
        }
        this.f17541oOooooOooo = list;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6431O0oOoO0oOo) {
            AbstractC6431O0oOoO0oOo abstractC6431O0oOoO0oOo = (AbstractC6431O0oOoO0oOo) obj;
            if (this.f17540oOooOoOooO.equals(abstractC6431O0oOoO0oOo.mo17314oOoOoOoO()) && this.f17541oOooooOooo.equals(abstractC6431O0oOoO0oOo.mo17315oOooooOooo())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f17540oOooOoOooO.hashCode() ^ 1000003) * 1000003) ^ this.f17541oOooooOooo.hashCode();
    }

    @Override // p226o0oOoo0oOo.AbstractC6431O0oOoO0oOo
    /* renamed from: oOoOŞoOoO๓Ş */
    public String mo17314oOoOoOoO() {
        return this.f17540oOooOoOooO;
    }

    @Override // p226o0oOoo0oOo.AbstractC6431O0oOoO0oOo
    /* renamed from: oOoooĚoOoooюĚ */
    public List mo17315oOooooOooo() {
        return this.f17541oOooooOooo;
    }

    public String toString() {
        return "HeartBeatResult{userAgent=" + this.f17540oOooOoOooO + ", usedDates=" + this.f17541oOooooOooo + "}";
    }
}
