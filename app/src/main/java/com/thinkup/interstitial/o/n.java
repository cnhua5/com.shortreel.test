package com.thinkup.interstitial.o;

import android.content.Context;
import com.thinkup.core.api.TUCommonImpressionListener;
import com.thinkup.core.api.TUNetworkConfirmInfo;

/* loaded from: classes7.dex */
public class n implements TUCommonImpressionListener {
    om n;

    public n(om omVar) {
        this.n = omVar;
    }

    @Override // com.thinkup.core.api.TUCommonImpressionListener
    public void onAdClick() {
        om omVar = this.n;
        if (omVar != null) {
            omVar.onInterstitialAdClicked();
        }
    }

    @Override // com.thinkup.core.api.TUCommonImpressionListener
    public void onAdDismiss() {
        om omVar = this.n;
        if (omVar != null) {
            omVar.onInterstitialAdClose();
        }
    }

    @Override // com.thinkup.core.api.TUCommonImpressionListener
    public void onAdImpression() {
        om omVar = this.n;
        if (omVar != null) {
            omVar.onInterstitialAdShow();
        }
    }

    @Override // com.thinkup.core.api.TUCommonImpressionListener
    public void onAdReward() {
    }

    @Override // com.thinkup.core.api.TUCommonImpressionListener
    public void onAdRewardFailed() {
    }

    @Override // com.thinkup.core.api.TUCommonImpressionListener
    public void onAdShowFail(String str, String str2) {
        om omVar = this.n;
        if (omVar != null) {
            omVar.onInterstitialAdVideoError(str, str2);
        }
    }

    @Override // com.thinkup.core.api.TUCommonImpressionListener
    public void onAdVideoPlayEnd() {
        om omVar = this.n;
        if (omVar != null) {
            omVar.onInterstitialAdVideoEnd();
        }
    }

    @Override // com.thinkup.core.api.TUCommonImpressionListener
    public void onAdVideoPlayStart() {
        om omVar = this.n;
        if (omVar != null) {
            omVar.onInterstitialAdVideoStart();
        }
    }

    @Override // com.thinkup.core.api.TUCommonImpressionListener
    public void onDeeplinkCallback(boolean z) {
        om omVar = this.n;
        if (omVar != null) {
            omVar.onDeeplinkCallback(z);
        }
    }

    @Override // com.thinkup.core.api.TUCommonImpressionListener
    public void onDownloadConfirm(Context context, TUNetworkConfirmInfo tUNetworkConfirmInfo) {
        om omVar = this.n;
        if (omVar != null) {
            omVar.onDownloadConfirm(context, tUNetworkConfirmInfo);
        }
    }
}
