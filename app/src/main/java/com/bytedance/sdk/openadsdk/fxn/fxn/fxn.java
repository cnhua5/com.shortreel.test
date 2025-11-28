package com.bytedance.sdk.openadsdk.fxn.fxn;

import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.yws;

/* loaded from: classes4.dex */
public class fxn implements PAGBannerAdLoadListener {
    private final PAGBannerAdLoadListener fxn;

    public fxn(PAGBannerAdLoadListener pAGBannerAdLoadListener) {
        this.fxn = pAGBannerAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.bh
    public void onError(final int i, final String str) {
        if (this.fxn == null) {
            return;
        }
        if (str == null) {
            str = "Unknown exception.";
        }
        yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fxn.fxn.fxn.1
            @Override // java.lang.Runnable
            public void run() {
                fxn.this.fxn.onError(i, str);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
    public void onAdLoaded(final PAGBannerAd pAGBannerAd) {
        if (this.fxn == null) {
            return;
        }
        yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fxn.fxn.fxn.2
            @Override // java.lang.Runnable
            public void run() {
                fxn.this.fxn.onAdLoaded(pAGBannerAd);
            }
        });
    }
}
