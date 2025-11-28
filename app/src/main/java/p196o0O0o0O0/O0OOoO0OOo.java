package p196o0O0o0O0;

import org.json.JSONObject;
import p153OooOOOooOO.OoO0OOoO0O;
import p303oo0ooo0o.O00ooO00oo;

/* renamed from: o0O0ʆo0O0ೃʆ.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes5.dex */
public class O0OOoO0OOo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final OoO0OOoO0O f17054oOooOoOooO;

    public O0OOoO0OOo(OoO0OOoO0O ooO0OOoO0O) {
        this.f17054oOooOoOooO = ooO0OOoO0O;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static O0Oo0O0Oo0 m16845oOooOoOooO(int i) {
        if (i == 3) {
            return new C6337O0o0oO0o0o();
        }
        O00ooO00oo.m18593O00ooO00oo().m18601oOOoooOOoo("Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.");
        return new C6340oOooooOooo();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public oOOoooOOoo m16846oOooooOooo(JSONObject jSONObject) {
        return m16845oOooOoOooO(jSONObject.getInt("settings_version")).mo16847oOooOoOooO(this.f17054oOooOoOooO, jSONObject);
    }
}
