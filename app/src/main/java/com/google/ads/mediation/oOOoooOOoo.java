package com.google.ads.mediation;

import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;

/* renamed from: com.google.ads.mediation.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOOoooOOoo extends FullScreenContentCallback {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final AbstractAdViewAdapter f9911oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final MediationInterstitialListener f9912oOooooOooo;

    public oOOoooOOoo(AbstractAdViewAdapter abstractAdViewAdapter, MediationInterstitialListener mediationInterstitialListener) {
        this.f9911oOooOoOooO = abstractAdViewAdapter;
        this.f9912oOooooOooo = mediationInterstitialListener;
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdDismissedFullScreenContent() {
        this.f9912oOooooOooo.onAdClosed(this.f9911oOooOoOooO);
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdShowedFullScreenContent() {
        this.f9912oOooooOooo.onAdOpened(this.f9911oOooOoOooO);
    }
}
