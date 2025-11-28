package com.thinkup.rewardvideo.api;

import com.thinkup.core.api.AdError;
import com.thinkup.core.api.TUAdInfo;

/* loaded from: classes7.dex */
public interface TURewardVideoListener {
    void onReward(TUAdInfo tUAdInfo);

    void onRewardedVideoAdClosed(TUAdInfo tUAdInfo);

    void onRewardedVideoAdFailed(AdError adError);

    void onRewardedVideoAdLoaded();

    void onRewardedVideoAdPlayClicked(TUAdInfo tUAdInfo);

    void onRewardedVideoAdPlayEnd(TUAdInfo tUAdInfo);

    void onRewardedVideoAdPlayFailed(AdError adError, TUAdInfo tUAdInfo);

    void onRewardedVideoAdPlayStart(TUAdInfo tUAdInfo);
}
