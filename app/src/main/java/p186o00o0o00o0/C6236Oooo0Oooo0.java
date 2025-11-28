package p186o00o0o00o0;

import com.bytedance.bdtracker.C2763oOooooOooo;

/* renamed from: o00o0Ʃo00o0శƩ.Oooo0ƜOooo0भƜ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C6236Oooo0Oooo0 extends AbstractC6194O0oOOO0oOO {

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final long[] f16649O0Oo0O0Oo0 = {1000};

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final String f16650O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int f16651O0OOoO0OOo;

    public C6236Oooo0Oooo0(C2763oOooooOooo c2763oOooooOooo, String str) {
        super(c2763oOooooOooo);
        this.f16651O0OOoO0OOo = 0;
        this.f16650O0O0oO0O0o = str;
    }

    @Override // p186o00o0o00o0.AbstractC6194O0oOOO0oOO
    /* renamed from: O000oŠO000o͗Š */
    public long[] mo16360O000oO000o() {
        return f16649O0Oo0O0Oo0;
    }

    @Override // p186o00o0o00o0.AbstractC6194O0oOOO0oOO
    /* renamed from: O00ooťO00ooӂť */
    public boolean mo16361O00ooO00oo() {
        return true;
    }

    @Override // p186o00o0o00o0.AbstractC6194O0oOOO0oOO
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public long mo16362O0O0oO0O0o() {
        return 1000L;
    }

    @Override // p186o00o0o00o0.AbstractC6194O0oOOO0oOO
    /* renamed from: oOOooşoOOooವş */
    public String mo16363oOOoooOOoo() {
        return "RangersEventVerify";
    }

    @Override // p186o00o0o00o0.AbstractC6194O0oOOO0oOO
    /* renamed from: oOoOŞoOoO๓Ş */
    public boolean mo16364oOoOoOoO() {
        int i = this.f16428O00ooO00oo.f16545O0o00O0o00.m16633O0o0OO0o0O(null, this.f16650O0O0oO0O0o) ? 0 : this.f16651O0OOoO0OOo + 1;
        this.f16651O0OOoO0OOo = i;
        if (i > 3) {
            this.f16428O00ooO00oo.setRangersEventVerifyEnable(false, this.f16650O0O0oO0O0o);
        }
        return true;
    }
}
