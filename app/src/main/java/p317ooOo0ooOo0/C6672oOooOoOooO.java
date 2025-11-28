package p317ooOo0ooOo0;

/* renamed from: ooOo0ǾooOo0পǾ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C6672oOooOoOooO extends oOoOoOoO {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final O000oO000o f19064oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Integer f19065oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Object f19066oOooooOooo;

    public C6672oOooOoOooO(Integer num, Object obj, O000oO000o o000oO000o, O00ooO00oo o00ooO00oo, oOOoooOOoo oooooooooo) {
        this.f19065oOooOoOooO = num;
        if (obj == null) {
            throw new NullPointerException("Null payload");
        }
        this.f19066oOooooOooo = obj;
        if (o000oO000o == null) {
            throw new NullPointerException("Null priority");
        }
        this.f19064oOoOoOoO = o000oO000o;
    }

    @Override // p317ooOo0ooOo0.oOoOoOoO
    /* renamed from: O000oŠO000o͗Š */
    public O00ooO00oo mo18975O000oO000o() {
        return null;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof oOoOoOoO) {
            oOoOoOoO oooooooo = (oOoOoOoO) obj;
            Integer num = this.f19065oOooOoOooO;
            if (num != null ? num.equals(oooooooo.mo18978oOooOoOooO()) : oooooooo.mo18978oOooOoOooO() == null) {
                if (this.f19066oOooooOooo.equals(oooooooo.mo18977oOoOoOoO()) && this.f19064oOoOoOoO.equals(oooooooo.mo18976oOOoooOOoo())) {
                    oooooooo.mo18975O000oO000o();
                    oooooooo.mo18979oOooooOooo();
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.f19065oOooOoOooO;
        return ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f19066oOooooOooo.hashCode()) * 1000003) ^ this.f19064oOoOoOoO.hashCode()) * (-721379959);
    }

    @Override // p317ooOo0ooOo0.oOoOoOoO
    /* renamed from: oOOooşoOOooವş */
    public O000oO000o mo18976oOOoooOOoo() {
        return this.f19064oOoOoOoO;
    }

    @Override // p317ooOo0ooOo0.oOoOoOoO
    /* renamed from: oOoOŞoOoO๓Ş */
    public Object mo18977oOoOoOoO() {
        return this.f19066oOooooOooo;
    }

    @Override // p317ooOo0ooOo0.oOoOoOoO
    /* renamed from: oOooOęoOooOၑę */
    public Integer mo18978oOooOoOooO() {
        return this.f19065oOooOoOooO;
    }

    @Override // p317ooOo0ooOo0.oOoOoOoO
    /* renamed from: oOoooĚoOoooюĚ */
    public oOOoooOOoo mo18979oOooooOooo() {
        return null;
    }

    public String toString() {
        return "Event{code=" + this.f19065oOooOoOooO + ", payload=" + this.f19066oOooooOooo + ", priority=" + this.f19064oOoOoOoO + ", productData=" + ((Object) null) + ", eventContext=" + ((Object) null) + "}";
    }
}
