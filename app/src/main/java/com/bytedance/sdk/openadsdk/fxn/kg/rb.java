package com.bytedance.sdk.openadsdk.fxn.kg;

import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.yws;

/* loaded from: classes4.dex */
public class rb implements PAGNativeAdLoadListener {
    private final PAGNativeAdLoadListener fxn;

    public rb(PAGNativeAdLoadListener pAGNativeAdLoadListener) {
        this.fxn = pAGNativeAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.bh
    public void onError(final int i, final String str) {
        if (this.fxn == null) {
            return;
        }
        if (str == null) {
            str = "Unknown exception.";
        }
        yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fxn.kg.rb.1
            @Override // java.lang.Runnable
            public void run() {
                if (rb.this.fxn != null) {
                    rb.this.fxn.onError(i, str);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
    public void onAdLoaded(final PAGNativeAd pAGNativeAd) {
        if (this.fxn == null) {
            return;
        }
        yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fxn.kg.rb.2
            @Override // java.lang.Runnable
            public void run() {
                if (rb.this.fxn != null) {
                    rb.this.fxn.onAdLoaded(pAGNativeAd);
                }
            }
        });
    }
}
