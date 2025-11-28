package com.chartboost.sdk.impl;

import com.chartboost.sdk.impl.da;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/chartboost/sdk/impl/w;", "Lcom/chartboost/sdk/impl/da$a;", "a", "(Lcom/chartboost/sdk/impl/w;)Lcom/chartboost/sdk/impl/da$a;", "ChartboostMonetization-9.8.3_productionRelease"}, k = 2, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class x {
    @Nullable
    public static final da.AdSize a(@Nullable AdUnitBannerData adUnitBannerData) {
        if (adUnitBannerData != null) {
            return new da.AdSize(adUnitBannerData.getBannerHeight(), adUnitBannerData.getBannerWidth());
        }
        return null;
    }
}
