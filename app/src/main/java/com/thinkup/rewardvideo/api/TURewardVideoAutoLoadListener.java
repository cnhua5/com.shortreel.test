package com.thinkup.rewardvideo.api;

import com.thinkup.core.api.AdError;

/* loaded from: classes7.dex */
public interface TURewardVideoAutoLoadListener {
    void onRewardVideoAutoLoadFail(String str, AdError adError);

    void onRewardVideoAutoLoaded(String str);
}
