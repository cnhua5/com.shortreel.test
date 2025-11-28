package p333oooooooo;

import p333oooooooo.AbstractC6781OoOoOoOo;

/* renamed from: ooooɶooooΧɶ.OOoOŽOOoOࣗŽ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C6769OOoOOOoO extends AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0725oOOoooOOoo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f19575oOooOoOooO;

    /* renamed from: ooooɶooooΧɶ.OOoOŽOOoOࣗŽ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C6770oOooooOooo extends AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0725oOOoooOOoo.oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public String f19576oOooOoOooO;

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0725oOOoooOOoo.oOooOoOooO
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0725oOOoooOOoo mo19534oOooOoOooO() {
            String str = this.f19576oOooOoOooO;
            if (str != null) {
                return new C6769OOoOOOoO(str);
            }
            throw new IllegalStateException("Missing required properties: content");
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0725oOOoooOOoo.oOooOoOooO
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0725oOOoooOOoo.oOooOoOooO mo19535oOooooOooo(String str) {
            if (str == null) {
                throw new NullPointerException("Null content");
            }
            this.f19576oOooOoOooO = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0725oOOoooOOoo) {
            return this.f19575oOooOoOooO.equals(((AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0725oOOoooOOoo) obj).mo19533oOooooOooo());
        }
        return false;
    }

    public int hashCode() {
        return this.f19575oOooOoOooO.hashCode() ^ 1000003;
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0725oOOoooOOoo
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public String mo19533oOooooOooo() {
        return this.f19575oOooOoOooO;
    }

    public String toString() {
        return "Log{content=" + this.f19575oOooOoOooO + "}";
    }

    public C6769OOoOOOoO(String str) {
        this.f19575oOooOoOooO = str;
    }
}
