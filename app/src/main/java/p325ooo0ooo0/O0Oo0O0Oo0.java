package p325ooo0ooo0;

import org.json.JSONObject;
import p209o0Oooo0Ooo.InterfaceC6359oOooOoOooO;
import p216o0o0Oo0o0O.oOOoooOOoo;
import p333oooooooo.AbstractC6781OoOoOoOo;

/* renamed from: ooo0ɴooo0นɴ.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class O0Oo0O0Oo0 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final InterfaceC6359oOooOoOooO f19182oOooOoOooO = new oOOoooOOoo().m17067O0OooO0Ooo(C6693oOooOoOooO.f19204oOooOoOooO).m17066O0Oo0O0Oo0();

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static String m19134O0Oo0O0Oo0(String str) {
        return str.length() > 256 ? str.substring(0, 256) : str;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static O0Oo0O0Oo0 m19135oOooOoOooO(String str) {
        JSONObject jSONObject = new JSONObject(str);
        return m19136oOooooOooo(jSONObject.getString("rolloutId"), jSONObject.getString("parameterKey"), jSONObject.getString("parameterValue"), jSONObject.getString("variantId"), jSONObject.getLong("templateVersion"));
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static O0Oo0O0Oo0 m19136oOooooOooo(String str, String str2, String str3, String str4, long j) {
        return new C6694oOooooOooo(str, str2, m19134O0Oo0O0Oo0(str3), str4, j);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public abstract String mo19137O000oO000o();

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public abstract long mo19138O00ooO00oo();

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public abstract String mo19139O0O0oO0O0o();

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o m19140O0OOoO0OOo() {
        return AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.m19620oOooOoOooO().mo19541oOOoooOOoo(AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0724O000oO000o.AbstractC6782oOooooOooo.m19621oOooOoOooO().mo19547oOoOoOoO(mo19139O0O0oO0O0o()).mo19549oOooooOooo(mo19137O000oO000o()).mo19548oOooOoOooO()).mo19544oOooooOooo(mo19142oOoOoOoO()).mo19542oOoOoOoO(mo19141oOOoooOOoo()).mo19540O000oO000o(mo19138O00ooO00oo()).mo19543oOooOoOooO();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public abstract String mo19141oOOoooOOoo();

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public abstract String mo19142oOoOoOoO();
}
