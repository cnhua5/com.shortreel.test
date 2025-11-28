package com.thinkup.interstitial.api;

import android.content.Context;
import com.thinkup.core.api.TUAdInfo;
import com.thinkup.core.api.TUNetworkConfirmInfo;

/* loaded from: classes7.dex */
public interface TUInterstitialExListener extends TUInterstitialListener {
    void onDeeplinkCallback(TUAdInfo tUAdInfo, boolean z);

    void onDownloadConfirm(Context context, TUAdInfo tUAdInfo, TUNetworkConfirmInfo tUNetworkConfirmInfo);
}
