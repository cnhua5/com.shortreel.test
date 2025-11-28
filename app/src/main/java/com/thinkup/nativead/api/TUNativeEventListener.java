package com.thinkup.nativead.api;

import com.thinkup.core.api.TUAdInfo;

/* loaded from: classes7.dex */
public interface TUNativeEventListener {
    void onAdClicked(TUNativeAdView tUNativeAdView, TUAdInfo tUAdInfo);

    void onAdImpressed(TUNativeAdView tUNativeAdView, TUAdInfo tUAdInfo);

    void onAdVideoEnd(TUNativeAdView tUNativeAdView);

    void onAdVideoProgress(TUNativeAdView tUNativeAdView, int i);

    void onAdVideoStart(TUNativeAdView tUNativeAdView);
}
