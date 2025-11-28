package com.bytedance.sdk.openadsdk.api;

import androidx.annotation.MainThread;
import com.bytedance.sdk.openadsdk.common.bh;

/* loaded from: classes4.dex */
public interface PAGLoadListener<Ad> extends bh {
    @MainThread
    void onAdLoaded(Ad ad);

    @Override // com.bytedance.sdk.openadsdk.common.bh
    @MainThread
    void onError(int i, String str);
}
