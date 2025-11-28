package p132OoOO0OoOO0;

import androidx.core.util.Pools;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p118Oo0oOOo0oO.O000oO000o;
import p180o00OOo00OO.AbstractC6160O0OooO0Ooo;
import p180o00OOo00OO.O0O0oO0O0o;
import p180o00OOo00OO.O0o00O0o00;
import p181o00Ooo00Oo.oOoOoOoO;
import p181o00Ooo00Oo.oOooOoOooO;

/* renamed from: OoOO0ƏOoOO0ҞƏ.O0OooūO0Oooېū, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C1259O0OooO0Ooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final O0O0oO0O0o f3726oOooOoOooO = new O0O0oO0O0o(1000);

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Pools.Pool f3727oOooooOooo = p181o00Ooo00Oo.oOooOoOooO.m16150oOOoooOOoo(10, new oOooOoOooO());

    /* renamed from: OoOO0ƏOoOO0ҞƏ.O0OooūO0Oooېū$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements oOooOoOooO.oOOoooOOoo {
        public oOooOoOooO() {
        }

        @Override // p181o00Ooo00Oo.oOooOoOooO.oOOoooOOoo
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C1260oOooooOooo mo2997oOooOoOooO() {
            try {
                return new C1260oOooooOooo(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ.O0OooūO0Oooېū$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C1260oOooooOooo implements oOooOoOooO.O00ooO00oo {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final oOoOoOoO f3729O000oO000o = oOoOoOoO.m16145oOooOoOooO();

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final MessageDigest f3730oOOoooOOoo;

        public C1260oOooooOooo(MessageDigest messageDigest) {
            this.f3730oOOoooOOoo = messageDigest;
        }

        @Override // p181o00Ooo00Oo.oOooOoOooO.O00ooO00oo
        /* renamed from: O000oŠO000o͗Š */
        public oOoOoOoO mo2932O000oO000o() {
            return this.f3729O000oO000o;
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String m3107oOooOoOooO(O000oO000o o000oO000o) {
        C1260oOooooOooo c1260oOooooOooo = (C1260oOooooOooo) AbstractC6160O0OooO0Ooo.m16100O000oO000o((C1260oOooooOooo) this.f3727oOooooOooo.acquire());
        try {
            o000oO000o.mo2618oOooOoOooO(c1260oOooooOooo.f3730oOOoooOOoo);
            return O0o00O0o00.m16126Oo0OoOo0Oo(c1260oOooooOooo.f3730oOOoooOOoo.digest());
        } finally {
            this.f3727oOooooOooo.release(c1260oOooooOooo);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public String m3108oOooooOooo(O000oO000o o000oO000o) {
        String strM3107oOooOoOooO;
        synchronized (this.f3726oOooOoOooO) {
            strM3107oOooOoOooO = (String) this.f3726oOooOoOooO.m16091O0O0oO0O0o(o000oO000o);
        }
        if (strM3107oOooOoOooO == null) {
            strM3107oOooOoOooO = m3107oOooOoOooO(o000oO000o);
        }
        synchronized (this.f3726oOooOoOooO) {
            this.f3726oOooOoOooO.m16093O0o00O0o00(o000oO000o, strM3107oOooOoOooO);
        }
        return strM3107oOooOoOooO;
    }
}
