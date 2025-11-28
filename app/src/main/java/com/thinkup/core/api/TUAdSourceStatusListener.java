package com.thinkup.core.api;

/* loaded from: classes7.dex */
public interface TUAdSourceStatusListener {
    void onAdSourceAttempt(TUAdInfo tUAdInfo);

    void onAdSourceBiddingAttempt(TUAdInfo tUAdInfo);

    void onAdSourceBiddingFail(TUAdInfo tUAdInfo, AdError adError);

    void onAdSourceBiddingFilled(TUAdInfo tUAdInfo);

    void onAdSourceLoadFail(TUAdInfo tUAdInfo, AdError adError);

    void onAdSourceLoadFilled(TUAdInfo tUAdInfo);
}
