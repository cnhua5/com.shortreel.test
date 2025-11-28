package p118Oo0oOOo0oO;

import java.security.MessageDigest;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p180o00OOo00OO.AbstractC6160O0OooO0Ooo;

/* renamed from: Oo0oOƆOo0oOࡂƆ.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class O0O0oO0O0o {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final InterfaceC1192oOooooOooo f3207O000oO000o = new oOooOoOooO();

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public volatile byte[] f3208oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final String f3209oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Object f3210oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final InterfaceC1192oOooooOooo f3211oOooooOooo;

    /* renamed from: Oo0oOƆOo0oOࡂƆ.O0O0oŦO0O0oࢼŦ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public interface InterfaceC1192oOooooOooo {
        /* renamed from: oOooOęoOooOၑę */
        void mo2627oOooOoOooO(byte[] bArr, Object obj, MessageDigest messageDigest);
    }

    public O0O0oO0O0o(String str, Object obj, InterfaceC1192oOooooOooo interfaceC1192oOooooOooo) {
        this.f3209oOoOoOoO = AbstractC6160O0OooO0Ooo.m16103oOoOoOoO(str);
        this.f3210oOooOoOooO = obj;
        this.f3211oOooooOooo = (InterfaceC1192oOooooOooo) AbstractC6160O0OooO0Ooo.m16100O000oO000o(interfaceC1192oOooooOooo);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static O0O0oO0O0o m2620O000oO000o(String str) {
        return new O0O0oO0O0o(str, null, m2623oOooooOooo());
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static O0O0oO0O0o m2621O00ooO00oo(String str, Object obj) {
        return new O0O0oO0O0o(str, obj, m2623oOooooOooo());
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static O0O0oO0O0o m2622oOooOoOooO(String str, Object obj, InterfaceC1192oOooooOooo interfaceC1192oOooooOooo) {
        return new O0O0oO0O0o(str, obj, interfaceC1192oOooooOooo);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static InterfaceC1192oOooooOooo m2623oOooooOooo() {
        return f3207O000oO000o;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void m2624O0O0oO0O0o(Object obj, MessageDigest messageDigest) {
        this.f3211oOooooOooo.mo2627oOooOoOooO(m2625oOOoooOOoo(), obj, messageDigest);
    }

    public boolean equals(Object obj) {
        if (obj instanceof O0O0oO0O0o) {
            return this.f3209oOoOoOoO.equals(((O0O0oO0O0o) obj).f3209oOoOoOoO);
        }
        return false;
    }

    public int hashCode() {
        return this.f3209oOoOoOoO.hashCode();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final byte[] m2625oOOoooOOoo() {
        if (this.f3208oOOoooOOoo == null) {
            this.f3208oOOoooOOoo = this.f3209oOoOoOoO.getBytes(O000oO000o.f3205oOooOoOooO);
        }
        return this.f3208oOOoooOOoo;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public Object m2626oOoOoOoO() {
        return this.f3210oOooOoOooO;
    }

    public String toString() {
        return "Option{key='" + this.f3209oOoOoOoO + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ.O0O0oŦO0O0oࢼŦ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements InterfaceC1192oOooooOooo {
        @Override // p118Oo0oOOo0oO.O0O0oO0O0o.InterfaceC1192oOooooOooo
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void mo2627oOooOoOooO(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    }
}
