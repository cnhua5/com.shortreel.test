package com.google.ads.mediation;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.formats.UnifiedNativeAd;
import com.google.android.gms.ads.formats.zzd;
import com.google.android.gms.ads.formats.zze;
import com.google.android.gms.ads.formats.zzg;
import com.google.android.gms.ads.mediation.MediationNativeListener;
import com.google.android.gms.internal.ads.zzbgr;

/* renamed from: com.google.ads.mediation.O000oŠO000o͗Š */
/* loaded from: classes4.dex */
public final class O000oO000o extends AdListener implements zzg, zze, zzd {

    /* renamed from: O000oŠO000o͗Š */
    public final MediationNativeListener f9909O000oO000o;

    /* renamed from: oOOooşoOOooವş */
    public final AbstractAdViewAdapter f9910oOOoooOOoo;

    public O000oO000o(AbstractAdViewAdapter abstractAdViewAdapter, MediationNativeListener mediationNativeListener) {
        this.f9910oOOoooOOoo = abstractAdViewAdapter;
        this.f9909O000oO000o = mediationNativeListener;
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdClicked() {
        this.f9909O000oO000o.onAdClicked(this.f9910oOOoooOOoo);
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdClosed() {
        this.f9909O000oO000o.onAdClosed(this.f9910oOOoooOOoo);
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        this.f9909O000oO000o.onAdFailedToLoad(this.f9910oOOoooOOoo, loadAdError);
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdImpression() {
        this.f9909O000oO000o.onAdImpression(this.f9910oOOoooOOoo);
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdLoaded() {
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdOpened() {
        this.f9909O000oO000o.onAdOpened(this.f9910oOOoooOOoo);
    }

    @Override // com.google.android.gms.ads.formats.zzg
    public final void zza(UnifiedNativeAd unifiedNativeAd) {
        this.f9909O000oO000o.onAdLoaded(this.f9910oOOoooOOoo, new C4773oOooOoOooO(unifiedNativeAd));
    }

    @Override // com.google.android.gms.ads.formats.zze
    public final void zzb(zzbgr zzbgrVar) {
        this.f9909O000oO000o.zzc(this.f9910oOOoooOOoo, zzbgrVar);
    }

    @Override // com.google.android.gms.ads.formats.zzd
    public final void zzc(zzbgr zzbgrVar, String str) {
        this.f9909O000oO000o.zzd(this.f9910oOOoooOOoo, zzbgrVar, str);
    }
}
