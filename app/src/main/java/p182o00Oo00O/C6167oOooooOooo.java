package p182o00Oo00O;

import java.security.MessageDigest;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p118Oo0oOOo0oO.O000oO000o;
import p180o00OOo00OO.AbstractC6160O0OooO0Ooo;

/* renamed from: o00OƦo00O॔Ʀ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C6167oOooooOooo implements O000oO000o {

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Object f16223oOooooOooo;

    public C6167oOooooOooo(Object obj) {
        this.f16223oOooooOooo = AbstractC6160O0OooO0Ooo.m16100O000oO000o(obj);
    }

    @Override // p118Oo0oOOo0oO.O000oO000o
    public boolean equals(Object obj) {
        if (obj instanceof C6167oOooooOooo) {
            return this.f16223oOooooOooo.equals(((C6167oOooooOooo) obj).f16223oOooooOooo);
        }
        return false;
    }

    @Override // p118Oo0oOOo0oO.O000oO000o
    public int hashCode() {
        return this.f16223oOooooOooo.hashCode();
    }

    @Override // p118Oo0oOOo0oO.O000oO000o
    /* renamed from: oOooOęoOooOၑę */
    public void mo2618oOooOoOooO(MessageDigest messageDigest) {
        messageDigest.update(this.f16223oOooooOooo.toString().getBytes(O000oO000o.f3205oOooOoOooO));
    }

    public String toString() {
        return "ObjectKey{object=" + this.f16223oOooooOooo + AbstractJsonLexerKt.END_OBJ;
    }
}
