package p127OoO0oOoO0o;

import java.security.MessageDigest;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p118Oo0oOOo0oO.O000oO000o;

/* renamed from: OoO0oƋOoO0oǯƋ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes3.dex */
public final class oOOoooOOoo implements O000oO000o {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final O000oO000o f3662oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final O000oO000o f3663oOooooOooo;

    public oOOoooOOoo(O000oO000o o000oO000o, O000oO000o o000oO000o2) {
        this.f3663oOooooOooo = o000oO000o;
        this.f3662oOoOoOoO = o000oO000o2;
    }

    @Override // p118Oo0oOOo0oO.O000oO000o
    public boolean equals(Object obj) {
        if (obj instanceof oOOoooOOoo) {
            oOOoooOOoo oooooooooo = (oOOoooOOoo) obj;
            if (this.f3663oOooooOooo.equals(oooooooooo.f3663oOooooOooo) && this.f3662oOoOoOoO.equals(oooooooooo.f3662oOoOoOoO)) {
                return true;
            }
        }
        return false;
    }

    @Override // p118Oo0oOOo0oO.O000oO000o
    public int hashCode() {
        return (this.f3663oOooooOooo.hashCode() * 31) + this.f3662oOoOoOoO.hashCode();
    }

    @Override // p118Oo0oOOo0oO.O000oO000o
    /* renamed from: oOooOęoOooOၑę */
    public void mo2618oOooOoOooO(MessageDigest messageDigest) {
        this.f3663oOooooOooo.mo2618oOooOoOooO(messageDigest);
        this.f3662oOoOoOoO.mo2618oOooOoOooO(messageDigest);
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f3663oOooooOooo + ", signature=" + this.f3662oOoOoOoO + AbstractJsonLexerKt.END_OBJ;
    }
}
