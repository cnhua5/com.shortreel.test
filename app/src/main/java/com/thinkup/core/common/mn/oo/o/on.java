package com.thinkup.core.common.mn.oo.o;

import android.view.View;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.api.TUNativeAdCustomRender;
import com.thinkup.core.api.TUNativeAdInfo;
import com.thinkup.core.api.TUShakeViewListener;

/* loaded from: classes7.dex */
public interface on extends TUNativeAdInfo {
    TUBaseAdAdapter m();

    TUNativeAdInfo.AdPrepareInfo n();

    View o(int i, int i2, TUShakeViewListener tUShakeViewListener);

    BaseAd o();

    void o(TUNativeAdCustomRender tUNativeAdCustomRender);

    void o(TUNativeAdInfo.AdController adController);

    void o(com.thinkup.core.common.mn.m mVar);

    TUNativeAdCustomRender o0();
}
