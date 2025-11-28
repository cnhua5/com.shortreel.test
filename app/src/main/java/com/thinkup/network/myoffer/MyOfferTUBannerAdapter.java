package com.thinkup.network.myoffer;

import android.content.Context;
import android.view.View;
import com.thinkup.banner.unitgroup.api.CustomBannerAdapter;
import com.thinkup.banner.unitgroup.api.CustomBannerEventListener;
import com.thinkup.basead.m0.m;
import com.thinkup.basead.o0;
import com.thinkup.basead.o0.om;
import com.thinkup.basead.on.mm;
import com.thinkup.basead.on.n;
import com.thinkup.basead.on.o;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.TUBaseAdInternalAdapter;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.o0m;
import com.thinkup.core.common.on.n0;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.ooo.o00;
import java.util.Map;

/* loaded from: classes7.dex */
public class MyOfferTUBannerAdapter extends CustomBannerAdapter {
    oom m;
    Map<String, Object> n;
    String o;
    private m o0;
    private boolean om = false;
    private View oo;

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void destory() {
        this.oo = null;
        m mVar = this.o0;
        if (mVar != null) {
            mVar.o((o) null);
            this.o0.n();
            this.o0 = null;
        }
    }

    @Override // com.thinkup.banner.unitgroup.api.CustomBannerAdapter
    public View getBannerView() {
        m mVar;
        if (this.oo == null && (mVar = this.o0) != null && mVar.o()) {
            this.oo = this.o0.m();
            if (this.n == null) {
                this.n = o0.o(this.o0);
            }
        }
        return this.oo;
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        return this.n;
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

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public boolean initNetworkObjectByPlacementId(Context context, Map<String, Object> map, Map<String, Object> map2) {
        if (map.containsKey("my_oid")) {
            this.o = map.get("my_oid").toString();
        }
        if (map.containsKey(mo.oon.o)) {
            this.m = (oom) map.get(mo.oon.o);
        }
        if (map.containsKey(o0m.m)) {
            this.om = ((Boolean) map.get(o0m.m)).booleanValue();
        }
        o(context);
        return true;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        if (map.containsKey("my_oid")) {
            this.o = map.get("my_oid").toString();
        }
        if (map.containsKey(mo.oon.o)) {
            this.m = (oom) map.get(mo.oon.o);
        }
        o(context);
        this.o0.o(new n() { // from class: com.thinkup.network.myoffer.MyOfferTUBannerAdapter.1
            @Override // com.thinkup.basead.on.n
            public final void onAdCacheLoaded() {
                MyOfferTUBannerAdapter myOfferTUBannerAdapter = MyOfferTUBannerAdapter.this;
                myOfferTUBannerAdapter.oo = myOfferTUBannerAdapter.o0.m();
                MyOfferTUBannerAdapter myOfferTUBannerAdapter2 = MyOfferTUBannerAdapter.this;
                myOfferTUBannerAdapter2.n = o0.o(myOfferTUBannerAdapter2.o0);
                if (MyOfferTUBannerAdapter.this.getTrackingInfo() != null) {
                    MyOfferTUBannerAdapter.this.getTrackingInfo().mon(MyOfferTUBannerAdapter.this.o0.om());
                }
                if (((TUBaseAdInternalAdapter) MyOfferTUBannerAdapter.this).mLoadListener != null) {
                    if (MyOfferTUBannerAdapter.this.oo != null) {
                        ((TUBaseAdInternalAdapter) MyOfferTUBannerAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                    } else {
                        ((TUBaseAdInternalAdapter) MyOfferTUBannerAdapter.this).mLoadListener.onAdLoadError("", "MyOffer bannerView = null");
                    }
                }
            }

            @Override // com.thinkup.basead.on.n
            public final void onAdDataLoaded() {
            }

            @Override // com.thinkup.basead.on.n
            public final void onAdLoadFailed(om omVar) {
                if (((TUBaseAdInternalAdapter) MyOfferTUBannerAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) MyOfferTUBannerAdapter.this).mLoadListener.onAdLoadError(omVar.o(), omVar.m());
                }
            }
        });
    }

    private void o(Context context) {
        m mVar = new m(context, this.m, this.o, this.om);
        this.o0 = mVar;
        mVar.o(new o() { // from class: com.thinkup.network.myoffer.MyOfferTUBannerAdapter.2
            @Override // com.thinkup.basead.on.o
            public final void onAdClick(mm mmVar) {
                n0 trackingInfo = MyOfferTUBannerAdapter.this.getTrackingInfo();
                if (trackingInfo != null) {
                    trackingInfo.m0n(mmVar.o);
                    trackingInfo.mo0(mmVar.m);
                }
                CustomBannerEventListener customBannerEventListener = MyOfferTUBannerAdapter.this.mImpressionEventListener;
                if (customBannerEventListener != null) {
                    customBannerEventListener.onBannerAdClicked();
                }
            }

            @Override // com.thinkup.basead.on.o
            public final void onAdClosed() {
                CustomBannerEventListener customBannerEventListener = MyOfferTUBannerAdapter.this.mImpressionEventListener;
                if (customBannerEventListener != null) {
                    customBannerEventListener.onBannerAdClose();
                }
            }

            @Override // com.thinkup.basead.on.o
            public final void onAdShow(mm mmVar) {
                CustomBannerEventListener customBannerEventListener = MyOfferTUBannerAdapter.this.mImpressionEventListener;
                if (customBannerEventListener != null) {
                    customBannerEventListener.onBannerAdShow();
                }
            }

            @Override // com.thinkup.basead.on.o
            public final void onDeeplinkCallback(boolean z) {
            }

            @Override // com.thinkup.basead.on.o
            public final void onShowFailed(om omVar) {
            }
        });
    }
}
