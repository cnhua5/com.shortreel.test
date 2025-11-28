package com.google.ads.mediation;

import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;

/* renamed from: com.google.ads.mediation.oOoOŞoOoO๓Ş */
/* loaded from: classes4.dex */
public final class oOoOoOoO extends InterstitialAdLoadCallback {

    /* renamed from: oOooOęoOooOၑę */
    public final AbstractAdViewAdapter f9913oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final MediationInterstitialListener f9914oOooooOooo;

    public oOoOoOoO(AbstractAdViewAdapter abstractAdViewAdapter, MediationInterstitialListener mediationInterstitialListener) {
        this.f9913oOooOoOooO = abstractAdViewAdapter;
        this.f9914oOooooOooo = mediationInterstitialListener;
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        this.f9914oOooooOooo.onAdFailedToLoad(this.f9913oOooOoOooO, loadAdError);
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final /* bridge */ /* synthetic */ void onAdLoaded(InterstitialAd interstitialAd) {
        AbstractAdViewAdapter abstractAdViewAdapter = this.f9913oOooOoOooO;
        InterstitialAd interstitialAd2 = interstitialAd;
        abstractAdViewAdapter.mInterstitialAd = interstitialAd2;
        MediationInterstitialListener mediationInterstitialListener = this.f9914oOooooOooo;
        interstitialAd2.setFullScreenContentCallback(new oOOoooOOoo(abstractAdViewAdapter, mediationInterstitialListener));
        mediationInterstitialListener.onAdLoaded(abstractAdViewAdapter);
    }
}
