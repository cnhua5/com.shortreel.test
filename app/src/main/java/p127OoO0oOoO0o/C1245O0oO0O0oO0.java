package p127OoO0oOoO0o;

import java.security.MessageDigest;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p118Oo0oOOo0oO.O000oO000o;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p180o00OOo00OO.AbstractC6160O0OooO0Ooo;

/* renamed from: OoO0oƋOoO0oǯƋ.O0oO0űO0oO0ƙű, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C1245O0oO0O0oO0 implements O000oO000o {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final Class f3605O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final Class f3606O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final O000oO000o f3607O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final Map f3608O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final O0OOoO0OOo f3609O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public int f3610O0OooO0Ooo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final int f3611oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final int f3612oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Object f3613oOooooOooo;

    public C1245O0oO0O0oO0(Object obj, O000oO000o o000oO000o, int i, int i2, Map map, Class cls, Class cls2, O0OOoO0OOo o0OOoO0OOo) {
        this.f3613oOooooOooo = AbstractC6160O0OooO0Ooo.m16100O000oO000o(obj);
        this.f3607O0O0oO0O0o = (O000oO000o) AbstractC6160O0OooO0Ooo.m16101O00ooO00oo(o000oO000o, "Signature must not be null");
        this.f3612oOoOoOoO = i;
        this.f3611oOOoooOOoo = i2;
        this.f3608O0OOoO0OOo = (Map) AbstractC6160O0OooO0Ooo.m16100O000oO000o(map);
        this.f3605O000oO000o = (Class) AbstractC6160O0OooO0Ooo.m16101O00ooO00oo(cls, "Resource class must not be null");
        this.f3606O00ooO00oo = (Class) AbstractC6160O0OooO0Ooo.m16101O00ooO00oo(cls2, "Transcode class must not be null");
        this.f3609O0Oo0O0Oo0 = (O0OOoO0OOo) AbstractC6160O0OooO0Ooo.m16100O000oO000o(o0OOoO0OOo);
    }

    @Override // p118Oo0oOOo0oO.O000oO000o
    public boolean equals(Object obj) {
        if (obj instanceof C1245O0oO0O0oO0) {
            C1245O0oO0O0oO0 c1245O0oO0O0oO0 = (C1245O0oO0O0oO0) obj;
            if (this.f3613oOooooOooo.equals(c1245O0oO0O0oO0.f3613oOooooOooo) && this.f3607O0O0oO0O0o.equals(c1245O0oO0O0oO0.f3607O0O0oO0O0o) && this.f3611oOOoooOOoo == c1245O0oO0O0oO0.f3611oOOoooOOoo && this.f3612oOoOoOoO == c1245O0oO0O0oO0.f3612oOoOoOoO && this.f3608O0OOoO0OOo.equals(c1245O0oO0O0oO0.f3608O0OOoO0OOo) && this.f3605O000oO000o.equals(c1245O0oO0O0oO0.f3605O000oO000o) && this.f3606O00ooO00oo.equals(c1245O0oO0O0oO0.f3606O00ooO00oo) && this.f3609O0Oo0O0Oo0.equals(c1245O0oO0O0oO0.f3609O0Oo0O0Oo0)) {
                return true;
            }
        }
        return false;
    }

    @Override // p118Oo0oOOo0oO.O000oO000o
    public int hashCode() {
        if (this.f3610O0OooO0Ooo == 0) {
            int iHashCode = this.f3613oOooooOooo.hashCode();
            this.f3610O0OooO0Ooo = iHashCode;
            int iHashCode2 = (((((iHashCode * 31) + this.f3607O0O0oO0O0o.hashCode()) * 31) + this.f3612oOoOoOoO) * 31) + this.f3611oOOoooOOoo;
            this.f3610O0OooO0Ooo = iHashCode2;
            int iHashCode3 = (iHashCode2 * 31) + this.f3608O0OOoO0OOo.hashCode();
            this.f3610O0OooO0Ooo = iHashCode3;
            int iHashCode4 = (iHashCode3 * 31) + this.f3605O000oO000o.hashCode();
            this.f3610O0OooO0Ooo = iHashCode4;
            int iHashCode5 = (iHashCode4 * 31) + this.f3606O00ooO00oo.hashCode();
            this.f3610O0OooO0Ooo = iHashCode5;
            this.f3610O0OooO0Ooo = (iHashCode5 * 31) + this.f3609O0Oo0O0Oo0.hashCode();
        }
        return this.f3610O0OooO0Ooo;
    }

    @Override // p118Oo0oOOo0oO.O000oO000o
    /* renamed from: oOooOęoOooOၑę */
    public void mo2618oOooOoOooO(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return "EngineKey{model=" + this.f3613oOooooOooo + ", width=" + this.f3612oOoOoOoO + ", height=" + this.f3611oOOoooOOoo + ", resourceClass=" + this.f3605O000oO000o + ", transcodeClass=" + this.f3606O00ooO00oo + ", signature=" + this.f3607O0O0oO0O0o + ", hashCode=" + this.f3610O0OooO0Ooo + ", transformations=" + this.f3608O0OOoO0OOo + ", options=" + this.f3609O0Oo0O0Oo0 + AbstractJsonLexerKt.END_OBJ;
    }
}
