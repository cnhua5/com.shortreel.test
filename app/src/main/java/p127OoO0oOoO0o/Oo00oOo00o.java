package p127OoO0oOoO0o;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p118Oo0oOOo0oO.InterfaceC1194O0o0OO0o0O;
import p118Oo0oOOo0oO.O000oO000o;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p126OoO0OOoO0O.InterfaceC1233oOooooOooo;
import p180o00OOo00OO.O0O0oO0O0o;
import p180o00OOo00OO.O0o00O0o00;

/* renamed from: OoO0oƋOoO0oǯƋ.Oo00oƀOo00oરƀ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class Oo00oOo00o implements O000oO000o {

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static final O0O0oO0O0o f3642O0OooO0Ooo = new O0O0oO0O0o(50);

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final int f3643O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final int f3644O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final Class f3645O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final O0OOoO0OOo f3646O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final InterfaceC1194O0o0OO0o0O f3647O0Oo0O0Oo0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final O000oO000o f3648oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final O000oO000o f3649oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final InterfaceC1233oOooooOooo f3650oOooooOooo;

    public Oo00oOo00o(InterfaceC1233oOooooOooo interfaceC1233oOooooOooo, O000oO000o o000oO000o, O000oO000o o000oO000o2, int i, int i2, InterfaceC1194O0o0OO0o0O interfaceC1194O0o0OO0o0O, Class cls, O0OOoO0OOo o0OOoO0OOo) {
        this.f3650oOooooOooo = interfaceC1233oOooooOooo;
        this.f3649oOoOoOoO = o000oO000o;
        this.f3648oOOoooOOoo = o000oO000o2;
        this.f3643O000oO000o = i;
        this.f3644O00ooO00oo = i2;
        this.f3647O0Oo0O0Oo0 = interfaceC1194O0o0OO0o0O;
        this.f3645O0O0oO0O0o = cls;
        this.f3646O0OOoO0OOo = o0OOoO0OOo;
    }

    @Override // p118Oo0oOOo0oO.O000oO000o
    public boolean equals(Object obj) {
        if (obj instanceof Oo00oOo00o) {
            Oo00oOo00o oo00oOo00o = (Oo00oOo00o) obj;
            if (this.f3644O00ooO00oo == oo00oOo00o.f3644O00ooO00oo && this.f3643O000oO000o == oo00oOo00o.f3643O000oO000o && O0o00O0o00.m16127oOOoooOOoo(this.f3647O0Oo0O0Oo0, oo00oOo00o.f3647O0Oo0O0Oo0) && this.f3645O0O0oO0O0o.equals(oo00oOo00o.f3645O0O0oO0O0o) && this.f3649oOoOoOoO.equals(oo00oOo00o.f3649oOoOoOoO) && this.f3648oOOoooOOoo.equals(oo00oOo00o.f3648oOOoooOOoo) && this.f3646O0OOoO0OOo.equals(oo00oOo00o.f3646O0OOoO0OOo)) {
                return true;
            }
        }
        return false;
    }

    @Override // p118Oo0oOOo0oO.O000oO000o
    public int hashCode() {
        int iHashCode = (((((this.f3649oOoOoOoO.hashCode() * 31) + this.f3648oOOoooOOoo.hashCode()) * 31) + this.f3643O000oO000o) * 31) + this.f3644O00ooO00oo;
        InterfaceC1194O0o0OO0o0O interfaceC1194O0o0OO0o0O = this.f3647O0Oo0O0Oo0;
        if (interfaceC1194O0o0OO0o0O != null) {
            iHashCode = (iHashCode * 31) + interfaceC1194O0o0OO0o0O.hashCode();
        }
        return (((iHashCode * 31) + this.f3645O0O0oO0O0o.hashCode()) * 31) + this.f3646O0OOoO0OOo.hashCode();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final byte[] m3042oOoOoOoO() {
        O0O0oO0O0o o0O0oO0O0o = f3642O0OooO0Ooo;
        byte[] bArr = (byte[]) o0O0oO0O0o.m16091O0O0oO0O0o(this.f3645O0O0oO0O0o);
        if (bArr != null) {
            return bArr;
        }
        byte[] bytes = this.f3645O0O0oO0O0o.getName().getBytes(O000oO000o.f3205oOooOoOooO);
        o0O0oO0O0o.m16093O0o00O0o00(this.f3645O0O0oO0O0o, bytes);
        return bytes;
    }

    @Override // p118Oo0oOOo0oO.O000oO000o
    /* renamed from: oOooOęoOooOၑę */
    public void mo2618oOooOoOooO(MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f3650oOooooOooo.mo2863oOOoooOOoo(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f3643O000oO000o).putInt(this.f3644O00ooO00oo).array();
        this.f3648oOOoooOOoo.mo2618oOooOoOooO(messageDigest);
        this.f3649oOoOoOoO.mo2618oOooOoOooO(messageDigest);
        messageDigest.update(bArr);
        InterfaceC1194O0o0OO0o0O interfaceC1194O0o0OO0o0O = this.f3647O0Oo0O0Oo0;
        if (interfaceC1194O0o0OO0o0O != null) {
            interfaceC1194O0o0OO0o0O.mo2618oOooOoOooO(messageDigest);
        }
        this.f3646O0OOoO0OOo.mo2618oOooOoOooO(messageDigest);
        messageDigest.update(m3042oOoOoOoO());
        this.f3650oOooooOooo.put(bArr);
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f3649oOoOoOoO + ", signature=" + this.f3648oOOoooOOoo + ", width=" + this.f3643O000oO000o + ", height=" + this.f3644O00ooO00oo + ", decodedResourceClass=" + this.f3645O0O0oO0O0o + ", transformation='" + this.f3647O0Oo0O0Oo0 + "', options=" + this.f3646O0OOoO0OOo + AbstractJsonLexerKt.END_OBJ;
    }
}
