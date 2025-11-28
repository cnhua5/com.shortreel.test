package com.thinkup.network.myoffer;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.thinkup.basead.m0.on;
import com.thinkup.basead.o0;
import com.thinkup.basead.o0.om;
import com.thinkup.basead.on.mm;
import com.thinkup.basead.on.n;
import com.thinkup.basead.on.o;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.ErrorCode;
import com.thinkup.core.api.TUBaseAdInternalAdapter;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.on.n0;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.ooo.o00;
import com.thinkup.splashad.unitgroup.api.CustomSplashAdapter;
import java.util.Map;

/* loaded from: classes7.dex */
public class MyOfferTUSplashAdapter extends CustomSplashAdapter {
    on m;
    oom n;
    String o;
    Map<String, Object> o0;

    /* renamed from: com.thinkup.network.myoffer.MyOfferTUSplashAdapter$2, reason: invalid class name */
    public class AnonymousClass2 implements o {
        public AnonymousClass2() {
        }

        @Override // com.thinkup.basead.on.o
        public final void onAdClick(mm mmVar) {
            n0 trackingInfo = MyOfferTUSplashAdapter.this.getTrackingInfo();
            if (trackingInfo != null) {
                trackingInfo.m0n(mmVar.o);
                trackingInfo.mo0(mmVar.m);
            }
            if (((CustomSplashAdapter) MyOfferTUSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) MyOfferTUSplashAdapter.this).mImpressionListener.onSplashAdClicked();
            }
        }

        @Override // com.thinkup.basead.on.o
        public final void onAdClosed() {
            if (((CustomSplashAdapter) MyOfferTUSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) MyOfferTUSplashAdapter.this).mImpressionListener.onSplashAdDismiss();
            }
        }

        @Override // com.thinkup.basead.on.o
        public final void onAdShow(mm mmVar) {
            if (((CustomSplashAdapter) MyOfferTUSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) MyOfferTUSplashAdapter.this).mImpressionListener.onSplashAdShow();
            }
        }

        @Override // com.thinkup.basead.on.o
        public final void onDeeplinkCallback(boolean z) {
        }

        @Override // com.thinkup.basead.on.o
        public final void onShowFailed(om omVar) {
            if (((CustomSplashAdapter) MyOfferTUSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) MyOfferTUSplashAdapter.this).mImpressionListener.onSplashAdShowFail(ErrorCode.getErrorCode(ErrorCode.adShowError, omVar.o(), omVar.m()));
            }
        }
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void destory() {
        on onVar = this.m;
        if (onVar != null) {
            onVar.on();
            this.m = null;
        }
        this.n = null;
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        return this.o0;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkName() {
        return "MyOffer";
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.o;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkSDKVersion() {
        return o00.o();
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public boolean isAdReady() {
        on onVar = this.m;
        boolean z = onVar != null && onVar.o();
        if (z && this.o0 == null) {
            this.o0 = o0.o(this.m);
        }
        return z;
    }

    @Override // com.thinkup.splashad.unitgroup.api.CustomSplashAdapter
    public boolean isSupportCustomSkipView() {
        return true;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        if (map.containsKey("my_oid")) {
            this.o = map.get("my_oid").toString();
        }
        if (map.containsKey(mo.oon.o)) {
            this.n = (oom) map.get(mo.oon.o);
        }
        on onVar = new on(context, this.n, this.o);
        this.m = onVar;
        onVar.o(new AnonymousClass2());
        this.m.o(new n() { // from class: com.thinkup.network.myoffer.MyOfferTUSplashAdapter.1
            @Override // com.thinkup.basead.on.n
            public final void onAdCacheLoaded() {
                if (MyOfferTUSplashAdapter.this.getTrackingInfo() != null) {
                    MyOfferTUSplashAdapter.this.getTrackingInfo().mon(MyOfferTUSplashAdapter.this.m.om());
                }
                if (((TUBaseAdInternalAdapter) MyOfferTUSplashAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) MyOfferTUSplashAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                }
            }

            @Override // com.thinkup.basead.on.n
            public final void onAdDataLoaded() {
            }

            @Override // com.thinkup.basead.on.n
            public final void onAdLoadFailed(om omVar) {
                if (((TUBaseAdInternalAdapter) MyOfferTUSplashAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) MyOfferTUSplashAdapter.this).mLoadListener.onAdLoadError(omVar.o(), omVar.m());
                }
            }
        });
    }

    @Override // com.thinkup.splashad.unitgroup.api.CustomSplashAdapter
    public void show(Activity activity, ViewGroup viewGroup) {
        if (this.m != null) {
            if (isCustomSkipView()) {
                this.m.m();
            }
            this.m.o(viewGroup);
        }
    }

    private void o(Context context) {
        on onVar = new on(context, this.n, this.o);
        this.m = onVar;
        onVar.o(new AnonymousClass2());
    }
}
