package com.google.ads.mediation;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.admanager.AppEventListener;
import com.google.android.gms.ads.internal.client.zza;
import com.google.android.gms.ads.mediation.MediationBannerListener;

/* renamed from: com.google.ads.mediation.oOoooĚoOoooюĚ */
/* loaded from: classes4.dex */
public final class C4774oOooooOooo extends AdListener implements AppEventListener, zza {

    /* renamed from: O000oŠO000o͗Š */
    public final MediationBannerListener f9915O000oO000o;

    /* renamed from: oOOooşoOOooವş */
    public final AbstractAdViewAdapter f9916oOOoooOOoo;

    public C4774oOooooOooo(AbstractAdViewAdapter abstractAdViewAdapter, MediationBannerListener mediationBannerListener) {
        this.f9916oOOoooOOoo = abstractAdViewAdapter;
        this.f9915O000oO000o = mediationBannerListener;
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdClicked() {
        this.f9915O000oO000o.onAdClicked(this.f9916oOOoooOOoo);
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdClosed() {
        this.f9915O000oO000o.onAdClosed(this.f9916oOOoooOOoo);
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        this.f9915O000oO000o.onAdFailedToLoad(this.f9916oOOoooOOoo, loadAdError);
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdLoaded() {
        this.f9915O000oO000o.onAdLoaded(this.f9916oOOoooOOoo);
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdOpened() {
        this.f9915O000oO000o.onAdOpened(this.f9916oOOoooOOoo);
    }

    @Override // com.google.android.gms.ads.admanager.AppEventListener
    public final void onAppEvent(String str, String str2) {
        this.f9915O000oO000o.zza(this.f9916oOOoooOOoo, str, str2);
    }
}
