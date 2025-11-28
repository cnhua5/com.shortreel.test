package p037O0oOO0oO;

import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdRequest;

/* renamed from: O0oOͧO0oOउͧ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes7.dex */
public class oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public p004O00OoO00Oo.oOooOoOooO f840oOooOoOooO;

    public oOooOoOooO(p004O00OoO00Oo.oOooOoOooO oooooooooo) {
        this.f840oOooOoOooO = oooooooooo;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public AdRequest.Builder m694oOoOoOoO() {
        return new AdRequest.Builder().setRequestAgent(this.f840oOooOoOooO.m52oOooooOooo()).addNetworkExtrasBundle(AdMobAdapter.class, this.f840oOooOoOooO.m51oOooOoOooO());
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public AdRequest m695oOooOoOooO() {
        return m694oOoOoOoO().build();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public AdRequest m696oOooooOooo(String str) {
        return str.isEmpty() ? m695oOooOoOooO() : m694oOoOoOoO().setAdString(str).build();
    }
}
