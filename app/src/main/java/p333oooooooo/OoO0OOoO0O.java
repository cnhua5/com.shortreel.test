package p333oooooooo;

import p333oooooooo.OoOoOOoOoO;

/* renamed from: ooooɶooooΧɶ.OoO0OƌOoO0Oҏƌ */
/* loaded from: classes5.dex */
public final class OoO0OOoO0O extends OoOoOOoOoO.AbstractC6780oOooooOooo {

    /* renamed from: O000oŠO000o͗Š */
    public final long f19603O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final boolean f19604O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final int f19605O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final String f19606O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final String f19607O0Oo0O0Oo0;

    /* renamed from: oOOooşoOOooವş */
    public final long f19608oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final int f19609oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final int f19610oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final String f19611oOooooOooo;

    public OoO0OOoO0O(int i, String str, int i2, long j, long j2, boolean z, int i3, String str2, String str3) {
        this.f19610oOooOoOooO = i;
        if (str == null) {
            throw new NullPointerException("Null model");
        }
        this.f19611oOooooOooo = str;
        this.f19609oOoOoOoO = i2;
        this.f19608oOOoooOOoo = j;
        this.f19603O000oO000o = j2;
        this.f19604O00ooO00oo = z;
        this.f19605O0O0oO0O0o = i3;
        if (str2 == null) {
            throw new NullPointerException("Null manufacturer");
        }
        this.f19606O0OOoO0OOo = str2;
        if (str3 == null) {
            throw new NullPointerException("Null modelClass");
        }
        this.f19607O0Oo0O0Oo0 = str3;
    }

    @Override // p333oooooooo.OoOoOOoOoO.AbstractC6780oOooooOooo
    /* renamed from: O000oŠO000o͗Š */
    public boolean mo19565O000oO000o() {
        return this.f19604O00ooO00oo;
    }

    @Override // p333oooooooo.OoOoOOoOoO.AbstractC6780oOooooOooo
    /* renamed from: O00ooťO00ooӂť */
    public String mo19566O00ooO00oo() {
        return this.f19606O0OOoO0OOo;
    }

    @Override // p333oooooooo.OoOoOOoOoO.AbstractC6780oOooooOooo
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public String mo19567O0O0oO0O0o() {
        return this.f19611oOooooOooo;
    }

    @Override // p333oooooooo.OoOoOOoOoO.AbstractC6780oOooooOooo
    /* renamed from: O0OOoŨO0OOoચŨ */
    public String mo19568O0OOoO0OOo() {
        return this.f19607O0Oo0O0Oo0;
    }

    @Override // p333oooooooo.OoOoOOoOoO.AbstractC6780oOooooOooo
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public int mo19569O0Oo0O0Oo0() {
        return this.f19605O0O0oO0O0o;
    }

    @Override // p333oooooooo.OoOoOOoOoO.AbstractC6780oOooooOooo
    /* renamed from: O0OooūO0Oooېū */
    public long mo19570O0OooO0Ooo() {
        return this.f19608oOOoooOOoo;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof OoOoOOoOoO.AbstractC6780oOooooOooo) {
            OoOoOOoOoO.AbstractC6780oOooooOooo abstractC6780oOooooOooo = (OoOoOOoOoO.AbstractC6780oOooooOooo) obj;
            if (this.f19610oOooOoOooO == abstractC6780oOooooOooo.mo19572oOooOoOooO() && this.f19611oOooooOooo.equals(abstractC6780oOooooOooo.mo19567O0O0oO0O0o()) && this.f19609oOoOoOoO == abstractC6780oOooooOooo.mo19573oOooooOooo() && this.f19608oOOoooOOoo == abstractC6780oOooooOooo.mo19570O0OooO0Ooo() && this.f19603O000oO000o == abstractC6780oOooooOooo.mo19571oOOoooOOoo() && this.f19604O00ooO00oo == abstractC6780oOooooOooo.mo19565O000oO000o() && this.f19605O0O0oO0O0o == abstractC6780oOooooOooo.mo19569O0Oo0O0Oo0() && this.f19606O0OOoO0OOo.equals(abstractC6780oOooooOooo.mo19566O00ooO00oo()) && this.f19607O0Oo0O0Oo0.equals(abstractC6780oOooooOooo.mo19568O0OOoO0OOo())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((((this.f19610oOooOoOooO ^ 1000003) * 1000003) ^ this.f19611oOooooOooo.hashCode()) * 1000003) ^ this.f19609oOoOoOoO) * 1000003;
        long j = this.f19608oOOoooOOoo;
        int i = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.f19603O000oO000o;
        return ((((((((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ (this.f19604O00ooO00oo ? 1231 : 1237)) * 1000003) ^ this.f19605O0O0oO0O0o) * 1000003) ^ this.f19606O0OOoO0OOo.hashCode()) * 1000003) ^ this.f19607O0Oo0O0Oo0.hashCode();
    }

    @Override // p333oooooooo.OoOoOOoOoO.AbstractC6780oOooooOooo
    /* renamed from: oOOooşoOOooವş */
    public long mo19571oOOoooOOoo() {
        return this.f19603O000oO000o;
    }

    @Override // p333oooooooo.OoOoOOoOoO.AbstractC6780oOooooOooo
    /* renamed from: oOooOęoOooOၑę */
    public int mo19572oOooOoOooO() {
        return this.f19610oOooOoOooO;
    }

    @Override // p333oooooooo.OoOoOOoOoO.AbstractC6780oOooooOooo
    /* renamed from: oOoooĚoOoooюĚ */
    public int mo19573oOooooOooo() {
        return this.f19609oOoOoOoO;
    }

    public String toString() {
        return "DeviceData{arch=" + this.f19610oOooOoOooO + ", model=" + this.f19611oOooooOooo + ", availableProcessors=" + this.f19609oOoOoOoO + ", totalRam=" + this.f19608oOOoooOOoo + ", diskSpace=" + this.f19603O000oO000o + ", isEmulator=" + this.f19604O00ooO00oo + ", state=" + this.f19605O0O0oO0O0o + ", manufacturer=" + this.f19606O0OOoO0OOo + ", modelClass=" + this.f19607O0Oo0O0Oo0 + "}";
    }
}
