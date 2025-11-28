package com.thinkup.basead.mixad.n;

import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.TUNativeAdInfo;

/* loaded from: classes7.dex */
public final class o implements TUNativeAdInfo.AdController {
    private BaseAd o;

    public o(BaseAd baseAd) {
        this.o = baseAd;
    }

    @Override // com.thinkup.core.api.TUNativeAdInfo.AdController
    public final void pauseVideo() {
        BaseAd baseAd = this.o;
        if (baseAd != null) {
            baseAd.pauseVideo();
        }
    }

    @Override // com.thinkup.core.api.TUNativeAdInfo.AdController
    public final void resumeVideo() {
        BaseAd baseAd = this.o;
        if (baseAd != null) {
            baseAd.resumeVideo();
        }
    }

    @Override // com.thinkup.core.api.TUNativeAdInfo.AdController
    public final void setVideoMute(boolean z) {
        BaseAd baseAd = this.o;
        if (baseAd != null) {
            baseAd.setVideoMute(z);
        }
    }
}
