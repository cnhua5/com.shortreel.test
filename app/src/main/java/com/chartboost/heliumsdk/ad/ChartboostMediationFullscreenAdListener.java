package com.chartboost.heliumsdk.ad;

import com.chartboost.heliumsdk.domain.ChartboostMediationAdException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001a\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAdListener;", "", "onAdClicked", "", "ad", "Lcom/chartboost/heliumsdk/ad/ChartboostMediationFullscreenAd;", "onAdClosed", "error", "Lcom/chartboost/heliumsdk/domain/ChartboostMediationAdException;", "onAdExpired", "onAdImpressionRecorded", "onAdRewarded", "Helium_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface ChartboostMediationFullscreenAdListener {
    void onAdClicked(@NotNull ChartboostMediationFullscreenAd ad);

    void onAdClosed(@NotNull ChartboostMediationFullscreenAd ad, @Nullable ChartboostMediationAdException error);

    void onAdExpired(@NotNull ChartboostMediationFullscreenAd ad);

    void onAdImpressionRecorded(@NotNull ChartboostMediationFullscreenAd ad);

    void onAdRewarded(@NotNull ChartboostMediationFullscreenAd ad);
}
