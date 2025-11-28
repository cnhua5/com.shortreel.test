package com.thinkup.banner.api;

import android.content.Context;
import com.thinkup.core.api.TUAdInfo;
import com.thinkup.core.api.TUNetworkConfirmInfo;

/* loaded from: classes7.dex */
public interface TUBannerExListener extends TUBannerListener {
    void onDeeplinkCallback(boolean z, TUAdInfo tUAdInfo, boolean z2);

    void onDownloadConfirm(Context context, TUAdInfo tUAdInfo, TUNetworkConfirmInfo tUNetworkConfirmInfo);
}
