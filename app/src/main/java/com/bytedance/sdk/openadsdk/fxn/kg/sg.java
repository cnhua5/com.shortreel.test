package com.bytedance.sdk.openadsdk.fxn.kg;

import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.yws;

/* loaded from: classes4.dex */
public class sg implements bh {
    private final PAGNativeAdInteractionListener fxn;

    public sg(PAGNativeAdInteractionListener pAGNativeAdInteractionListener) {
        this.fxn = pAGNativeAdInteractionListener;
    }

    @Override // com.bytedance.sdk.openadsdk.fxn.kg.bh
    public boolean kg() {
        return this.fxn != null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
    public void onAdClicked() {
        yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fxn.kg.sg.1
            @Override // java.lang.Runnable
            public void run() {
                if (sg.this.fxn != null) {
                    sg.this.fxn.onAdClicked();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.fxn.kg.bh
    public void fxn(PAGNativeAd pAGNativeAd) {
        yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fxn.kg.sg.2
            @Override // java.lang.Runnable
            public void run() {
                if (sg.this.fxn != null) {
                    sg.this.fxn.onAdShowed();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.fxn.kg.bh
    public void fxn() {
        yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fxn.kg.sg.3
            @Override // java.lang.Runnable
            public void run() {
                if (sg.this.fxn != null) {
                    sg.this.fxn.onAdDismissed();
                }
            }
        });
    }
}
