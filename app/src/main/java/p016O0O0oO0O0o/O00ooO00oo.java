package p016O0O0oO0O0o;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.unity3d.scar.adapter.common.O0OOoO0OOo;
import p006O00o0O00o0.InterfaceC0849oOooooOooo;

/* renamed from: O0O0o͠O0O0oੰ͠.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes7.dex */
public class O00ooO00oo extends AbstractC0861oOooooOooo {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final O0OOoO0OOo f97oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final O000oO000o f98oOooooOooo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final InterstitialAdLoadCallback f96oOOoooOOoo = new oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final FullScreenContentCallback f95O000oO000o = new C0858oOooooOooo();

    /* renamed from: O0O0o͠O0O0oੰ͠.O00ooťO00ooӂť$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO extends InterstitialAdLoadCallback {
        public oOooOoOooO() {
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public void onAdFailedToLoad(LoadAdError loadAdError) {
            super.onAdFailedToLoad(loadAdError);
            O00ooO00oo.this.f97oOoOoOoO.onAdFailedToLoad(loadAdError.getCode(), loadAdError.toString());
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public void onAdLoaded(InterstitialAd interstitialAd) {
            super.onAdLoaded((oOooOoOooO) interstitialAd);
            O00ooO00oo.this.f97oOoOoOoO.onAdLoaded();
            interstitialAd.setFullScreenContentCallback(O00ooO00oo.this.f95O000oO000o);
            O00ooO00oo.this.f98oOooooOooo.m128oOoOoOoO(interstitialAd);
            InterfaceC0849oOooooOooo interfaceC0849oOooooOooo = O00ooO00oo.this.f123oOooOoOooO;
            if (interfaceC0849oOooooOooo != null) {
                interfaceC0849oOooooOooo.onAdLoaded();
            }
        }
    }

    /* renamed from: O0O0o͠O0O0oੰ͠.O00ooťO00ooӂť$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C0858oOooooOooo extends FullScreenContentCallback {
        public C0858oOooooOooo() {
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdClicked() {
            super.onAdClicked();
            O00ooO00oo.this.f97oOoOoOoO.onAdClicked();
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdDismissedFullScreenContent() {
            super.onAdDismissedFullScreenContent();
            O00ooO00oo.this.f97oOoOoOoO.onAdClosed();
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdFailedToShowFullScreenContent(AdError adError) {
            super.onAdFailedToShowFullScreenContent(adError);
            O00ooO00oo.this.f97oOoOoOoO.onAdFailedToShow(adError.getCode(), adError.toString());
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdImpression() {
            super.onAdImpression();
            O00ooO00oo.this.f97oOoOoOoO.onAdImpression();
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdShowedFullScreenContent() {
            super.onAdShowedFullScreenContent();
            O00ooO00oo.this.f97oOoOoOoO.onAdOpened();
        }
    }

    public O00ooO00oo(O0OOoO0OOo o0OOoO0OOo, O000oO000o o000oO000o) {
        this.f97oOoOoOoO = o0OOoO0OOo;
        this.f98oOooooOooo = o000oO000o;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public InterstitialAdLoadCallback m118O000oO000o() {
        return this.f96oOOoooOOoo;
    }
}
