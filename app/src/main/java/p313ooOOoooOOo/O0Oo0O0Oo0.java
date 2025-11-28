package p313ooOOoooOOo;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p313ooOOoooOOo.C6659oOooooOooo;

/* renamed from: ooOOoȂooOOoྔȂ.O0Oo0ũO0Oo0ಒũ */
/* loaded from: classes4.dex */
public abstract class O0Oo0O0Oo0 {

    /* renamed from: ooOOoȂooOOoྔȂ.O0Oo0ũO0Oo0ಒũ$oOooOęoOooOၑę */
    public static abstract class oOooOoOooO {
        /* renamed from: O000oŠO000o͗Š */
        public abstract Map mo18803O000oO000o();

        /* renamed from: O00ooťO00ooӂť */
        public abstract oOooOoOooO mo18804O00ooO00oo(Map map);

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public abstract oOooOoOooO mo18805O0O0oO0O0o(Integer num);

        /* renamed from: O0OOoŨO0OOoચŨ */
        public abstract oOooOoOooO mo18806O0OOoO0OOo(O0OOoO0OOo o0OOoO0OOo);

        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public abstract oOooOoOooO mo18807O0Oo0O0Oo0(long j);

        /* renamed from: O0OooūO0Oooېū */
        public abstract oOooOoOooO mo18808O0OooO0Ooo(byte[] bArr);

        /* renamed from: O0o00ŬO0o00̹Ŭ */
        public abstract oOooOoOooO mo18809O0o00O0o00(byte[] bArr);

        /* renamed from: O0o0OŮO0o0OࢎŮ */
        public abstract oOooOoOooO mo18810O0o0OO0o0O(Integer num);

        /* renamed from: O0o0oůO0o0oͻů */
        public abstract oOooOoOooO mo18811O0o0oO0o0o(String str);

        /* renamed from: O0oO0űO0oO0ƙű */
        public abstract oOooOoOooO mo18812O0oO0O0oO0(String str);

        /* renamed from: O0oOOŲO0oOOࢲŲ */
        public abstract oOooOoOooO mo18813O0oOOO0oOO(long j);

        /* renamed from: oOOooşoOOooವş */
        public abstract O0Oo0O0Oo0 mo18814oOOoooOOoo();

        /* renamed from: oOoOŞoOoO๓Ş */
        public final oOooOoOooO m18815oOoOoOoO(String str, String str2) {
            mo18803O000oO000o().put(str, str2);
            return this;
        }

        /* renamed from: oOooOęoOooOၑę */
        public final oOooOoOooO m18816oOooOoOooO(String str, int i) {
            mo18803O000oO000o().put(str, String.valueOf(i));
            return this;
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public final oOooOoOooO m18817oOooooOooo(String str, long j) {
            mo18803O000oO000o().put(str, String.valueOf(j));
            return this;
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public static oOooOoOooO m18787oOooOoOooO() {
        return new C6659oOooooOooo.C0717oOooooOooo().mo18804O00ooO00oo(new HashMap());
    }

    /* renamed from: O000oŠO000o͗Š */
    public abstract O0OOoO0OOo mo18788O000oO000o();

    /* renamed from: O00ooťO00ooӂť */
    public abstract long mo18789O00ooO00oo();

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public abstract byte[] mo18790O0O0oO0O0o();

    /* renamed from: O0OOoŨO0OOoચŨ */
    public abstract byte[] mo18791O0OOoO0OOo();

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final int m18792O0Oo0O0Oo0(String str) {
        String str2 = (String) mo18801oOoOoOoO().get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    /* renamed from: O0OooūO0Oooېū */
    public final long m18793O0OooO0Ooo(String str) {
        String str2 = (String) mo18801oOoOoOoO().get(str);
        if (str2 == null) {
            return 0L;
        }
        return Long.valueOf(str2).longValue();
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public final Map m18794O0o00O0o00() {
        return Collections.unmodifiableMap(mo18801oOoOoOoO());
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public abstract Integer mo18795O0o0OO0o0O();

    /* renamed from: O0o0oůO0o0oͻů */
    public abstract String mo18796O0o0oO0o0o();

    /* renamed from: O0oO0űO0oO0ƙű */
    public abstract String mo18797O0oO0O0oO0();

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public abstract long mo18798O0oOOO0oOO();

    /* renamed from: O0oOoųO0oOoৈų */
    public oOooOoOooO m18799O0oOoO0oOo() {
        return new C6659oOooooOooo.C0717oOooooOooo().mo18812O0oO0O0oO0(mo18797O0oO0O0oO0()).mo18805O0O0oO0O0o(mo18800oOOoooOOoo()).mo18810O0o0OO0o0O(mo18795O0o0OO0o0O()).mo18811O0o0oO0o0o(mo18796O0o0oO0o0o()).mo18808O0OooO0Ooo(mo18790O0O0oO0O0o()).mo18809O0o00O0o00(mo18791O0OOoO0OOo()).mo18806O0OOoO0OOo(mo18788O000oO000o()).mo18807O0Oo0O0Oo0(mo18789O00ooO00oo()).mo18813O0oOOO0oOO(mo18798O0oOOO0oOO()).mo18804O00ooO00oo(new HashMap(mo18801oOoOoOoO()));
    }

    /* renamed from: oOOooşoOOooವş */
    public abstract Integer mo18800oOOoooOOoo();

    /* renamed from: oOoOŞoOoO๓Ş */
    public abstract Map mo18801oOoOoOoO();

    /* renamed from: oOoooĚoOoooюĚ */
    public final String m18802oOooooOooo(String str) {
        String str2 = (String) mo18801oOoOoOoO().get(str);
        return str2 == null ? "" : str2;
    }
}
