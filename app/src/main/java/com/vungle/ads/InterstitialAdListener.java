package com.vungle.ads;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/vungle/ads/InterstitialAdListener;", "Lcom/vungle/ads/FullscreenAdListener;", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes3.dex */
public interface InterstitialAdListener extends FullscreenAdListener {
    @Override // com.vungle.ads.FullscreenAdListener, com.vungle.ads.BaseAdListener
    /* synthetic */ void onAdClicked(@NotNull BaseAd baseAd);

    @Override // com.vungle.ads.FullscreenAdListener, com.vungle.ads.BaseAdListener
    /* synthetic */ void onAdEnd(@NotNull BaseAd baseAd);

    @Override // com.vungle.ads.FullscreenAdListener, com.vungle.ads.BaseAdListener
    /* synthetic */ void onAdFailedToLoad(@NotNull BaseAd baseAd, @NotNull VungleError vungleError);

    @Override // com.vungle.ads.FullscreenAdListener, com.vungle.ads.BaseAdListener
    /* synthetic */ void onAdFailedToPlay(@NotNull BaseAd baseAd, @NotNull VungleError vungleError);

    @Override // com.vungle.ads.FullscreenAdListener, com.vungle.ads.BaseAdListener
    /* synthetic */ void onAdImpression(@NotNull BaseAd baseAd);

    @Override // com.vungle.ads.FullscreenAdListener, com.vungle.ads.BaseAdListener
    /* synthetic */ void onAdLeftApplication(@NotNull BaseAd baseAd);

    @Override // com.vungle.ads.FullscreenAdListener, com.vungle.ads.BaseAdListener
    /* synthetic */ void onAdLoaded(@NotNull BaseAd baseAd);

    @Override // com.vungle.ads.FullscreenAdListener, com.vungle.ads.BaseAdListener
    /* synthetic */ void onAdStart(@NotNull BaseAd baseAd);
}
