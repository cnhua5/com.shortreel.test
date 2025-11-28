package com.thinkup.basead.mixad.shake;

import android.content.Context;
import android.view.View;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.TUSDKGlobalSetting;
import com.thinkup.core.api.TUShakeViewListener;
import com.thinkup.core.common.mn.m;
import com.thinkup.core.common.on.n0;
import com.thinkup.core.common.on.oon;

/* loaded from: classes7.dex */
public final class o implements m {
    private Context m;
    private oon n;
    private BaseAd o;

    public o(Context context, BaseAd baseAd, oon oonVar) {
        this.m = context;
        this.o = baseAd;
        this.n = oonVar;
    }

    @Override // com.thinkup.core.common.mn.m
    public final com.thinkup.core.common.mn.o o(int i, int i2, TUShakeViewListener tUShakeViewListener) {
        Boolean boolIsShakeEnabled;
        BaseAd baseAd = this.o;
        if (baseAd == null || this.m == null) {
            return null;
        }
        n0 detail = baseAd.getDetail();
        int iN0n = detail != null ? detail.n0n() : 0;
        if (iN0n != 0 && (boolIsShakeEnabled = TUSDKGlobalSetting.isShakeEnabled(iN0n)) != null && !boolIsShakeEnabled.booleanValue()) {
            return null;
        }
        View shakeView = this.o.getShakeView(i, i2, tUShakeViewListener);
        if (shakeView != null) {
            return new MixNativeAdNetworkShakeView(this.m, shakeView, i, i2);
        }
        MixNativeAdShakeView mixNativeAdShakeView = new MixNativeAdShakeView(this.m, this.n, this.o.getNativeAdInteractionType());
        mixNativeAdShakeView.initView(i, i2, tUShakeViewListener);
        return mixNativeAdShakeView;
    }
}
