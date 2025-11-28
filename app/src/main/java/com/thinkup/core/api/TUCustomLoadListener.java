package com.thinkup.core.api;

/* loaded from: classes7.dex */
public interface TUCustomLoadListener {
    void onAdCacheLoaded(BaseAd... baseAdArr);

    void onAdDataLoaded();

    void onAdLoadError(String str, String str2);
}
