package p009O00ooO00oo;

import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdRequest;

/* renamed from: O00oo͞O00ooɠ͞.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes7.dex */
public class oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public p004O00OoO00Oo.oOooOoOooO f73oOooOoOooO;

    public oOooOoOooO(p004O00OoO00Oo.oOooOoOooO oooooooooo) {
        this.f73oOooOoOooO = oooooooooo;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public AdRequest.Builder m68oOoOoOoO() {
        return new AdRequest.Builder().setRequestAgent(this.f73oOooOoOooO.m52oOooooOooo()).addNetworkExtrasBundle(AdMobAdapter.class, this.f73oOooOoOooO.m51oOooOoOooO());
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public AdRequest m69oOooOoOooO() {
        return m68oOoOoOoO().build();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public AdRequest m70oOooooOooo(String str) {
        return str.isEmpty() ? m69oOooOoOooO() : m68oOoOoOoO().setAdString(str).build();
    }
}
