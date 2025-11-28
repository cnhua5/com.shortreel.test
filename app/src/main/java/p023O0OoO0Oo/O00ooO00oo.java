package p023O0OoO0Oo;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.unity3d.scar.adapter.common.O0OOoO0OOo;
import p006O00o0O00o0.InterfaceC0849oOooooOooo;

/* renamed from: O0OoͨO0Oo࣐ͨ.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes7.dex */
public class O00ooO00oo extends AbstractC0879oOooooOooo {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final O0OOoO0OOo f293oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final O000oO000o f294oOooooOooo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final InterstitialAdLoadCallback f292oOOoooOOoo = new oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final FullScreenContentCallback f291O000oO000o = new C0876oOooooOooo();

    /* renamed from: O0OoͨO0Oo࣐ͨ.O00ooťO00ooӂť$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO extends InterstitialAdLoadCallback {
        public oOooOoOooO() {
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public void onAdFailedToLoad(LoadAdError loadAdError) {
            super.onAdFailedToLoad(loadAdError);
            O00ooO00oo.this.f293oOoOoOoO.onAdFailedToLoad(loadAdError.getCode(), loadAdError.toString());
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public void onAdLoaded(InterstitialAd interstitialAd) {
            super.onAdLoaded((oOooOoOooO) interstitialAd);
            O00ooO00oo.this.f293oOoOoOoO.onAdLoaded();
            interstitialAd.setFullScreenContentCallback(O00ooO00oo.this.f291O000oO000o);
            O00ooO00oo.this.f294oOooooOooo.m207oOoOoOoO(interstitialAd);
            InterfaceC0849oOooooOooo interfaceC0849oOooooOooo = O00ooO00oo.this.f319oOooOoOooO;
            if (interfaceC0849oOooooOooo != null) {
                interfaceC0849oOooooOooo.onAdLoaded();
            }
        }
    }

    /* renamed from: O0OoͨO0Oo࣐ͨ.O00ooťO00ooӂť$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C0876oOooooOooo extends FullScreenContentCallback {
        public C0876oOooooOooo() {
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdClicked() {
            super.onAdClicked();
            O00ooO00oo.this.f293oOoOoOoO.onAdClicked();
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdDismissedFullScreenContent() {
            super.onAdDismissedFullScreenContent();
            O00ooO00oo.this.f293oOoOoOoO.onAdClosed();
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdFailedToShowFullScreenContent(AdError adError) {
            super.onAdFailedToShowFullScreenContent(adError);
            O00ooO00oo.this.f293oOoOoOoO.onAdFailedToShow(adError.getCode(), adError.toString());
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdImpression() {
            super.onAdImpression();
            O00ooO00oo.this.f293oOoOoOoO.onAdImpression();
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdShowedFullScreenContent() {
            super.onAdShowedFullScreenContent();
            O00ooO00oo.this.f293oOoOoOoO.onAdOpened();
        }
    }

    public O00ooO00oo(O0OOoO0OOo o0OOoO0OOo, O000oO000o o000oO000o) {
        this.f293oOoOoOoO = o0OOoO0OOo;
        this.f294oOooooOooo = o000oO000o;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public InterstitialAdLoadCallback m197O000oO000o() {
        return this.f292oOOoooOOoo;
    }
}
