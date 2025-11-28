package com.thinkup.network.myoffer;

import android.app.Activity;
import android.content.Context;
import com.thinkup.basead.m0.o0;
import com.thinkup.basead.o0.om;
import com.thinkup.basead.on.mm;
import com.thinkup.basead.on.mn;
import com.thinkup.basead.on.n;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.TUBaseAdInternalAdapter;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.o0m;
import com.thinkup.core.common.on.n0;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.ooo.no;
import com.thinkup.core.common.ooo.o00;
import com.thinkup.interstitial.unitgroup.api.CustomInterstitialAdapter;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class MyOfferTUInterstitialAdapter extends CustomInterstitialAdapter {
    Map<String, Object> m;
    oom o;
    private o0 o0;
    private String n = "";
    private boolean oo = false;

    @Override // com.thinkup.interstitial.unitgroup.api.CustomInterstitialAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public void destory() {
        o0 o0Var = this.o0;
        if (o0Var != null) {
            o0Var.o((mn) null);
            this.o0 = null;
        }
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        return this.m;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkName() {
        return "MyOffer";
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.n;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkSDKVersion() {
        return o00.o();
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public boolean initNetworkObjectByPlacementId(Context context, Map<String, Object> map, Map<String, Object> map2) {
        if (map.containsKey("my_oid")) {
            this.n = map.get("my_oid").toString();
        }
        if (map.containsKey(mo.oon.o)) {
            this.o = (oom) map.get(mo.oon.o);
        }
        if (map.containsKey(o0m.m)) {
            this.oo = ((Boolean) map.get(o0m.m)).booleanValue();
        }
        o(context);
        return true;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public boolean isAdReady() {
        o0 o0Var = this.o0;
        boolean z = o0Var != null && o0Var.o();
        if (z && this.m == null) {
            this.m = com.thinkup.basead.o0.o(this.o0);
        }
        return z;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        if (map.containsKey("my_oid")) {
            this.n = map.get("my_oid").toString();
        }
        if (map.containsKey(mo.oon.o)) {
            this.o = (oom) map.get(mo.oon.o);
        }
        o(context);
        this.o0.o(new n() { // from class: com.thinkup.network.myoffer.MyOfferTUInterstitialAdapter.1
            @Override // com.thinkup.basead.on.n
            public final void onAdCacheLoaded() {
                MyOfferTUInterstitialAdapter myOfferTUInterstitialAdapter = MyOfferTUInterstitialAdapter.this;
                myOfferTUInterstitialAdapter.m = com.thinkup.basead.o0.o(myOfferTUInterstitialAdapter.o0);
                if (MyOfferTUInterstitialAdapter.this.getTrackingInfo() != null) {
                    MyOfferTUInterstitialAdapter.this.getTrackingInfo().mon(MyOfferTUInterstitialAdapter.this.o0.om());
                }
                if (((TUBaseAdInternalAdapter) MyOfferTUInterstitialAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) MyOfferTUInterstitialAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                }
            }

            @Override // com.thinkup.basead.on.n
            public final void onAdDataLoaded() {
            }

            @Override // com.thinkup.basead.on.n
            public final void onAdLoadFailed(om omVar) {
                if (((TUBaseAdInternalAdapter) MyOfferTUInterstitialAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) MyOfferTUInterstitialAdapter.this).mLoadListener.onAdLoadError(omVar.o(), omVar.m());
                }
            }
        });
    }

    @Override // com.thinkup.interstitial.unitgroup.api.CustomInterstitialAdapter
    public void show(Activity activity) {
        if (isAdReady()) {
            HashMap map = new HashMap(1);
            int iOm = no.om(activity);
            map.put(com.thinkup.basead.m0.n.m0, this.o.o0);
            map.put("extra_scenario", this.mScenario);
            map.put(com.thinkup.basead.m0.n.mm, Integer.valueOf(iOm));
            this.o0.o(new mn() { // from class: com.thinkup.network.myoffer.MyOfferTUInterstitialAdapter.2
                @Override // com.thinkup.basead.on.o
                public final void onAdClick(mm mmVar) {
                    n0 trackingInfo = MyOfferTUInterstitialAdapter.this.getTrackingInfo();
                    if (trackingInfo != null) {
                        trackingInfo.m0n(mmVar.o);
                        trackingInfo.mo0(mmVar.m);
                    }
                    if (((CustomInterstitialAdapter) MyOfferTUInterstitialAdapter.this).mImpressListener != null) {
                        ((CustomInterstitialAdapter) MyOfferTUInterstitialAdapter.this).mImpressListener.onInterstitialAdClicked();
                    }
                }

                @Override // com.thinkup.basead.on.o
                public final void onAdClosed() {
                    if (((CustomInterstitialAdapter) MyOfferTUInterstitialAdapter.this).mImpressListener != null) {
                        ((CustomInterstitialAdapter) MyOfferTUInterstitialAdapter.this).mImpressListener.onInterstitialAdClose();
                    }
                }

                @Override // com.thinkup.basead.on.o
                public final void onAdShow(mm mmVar) {
                    if (((CustomInterstitialAdapter) MyOfferTUInterstitialAdapter.this).mImpressListener != null) {
                        ((CustomInterstitialAdapter) MyOfferTUInterstitialAdapter.this).mImpressListener.onInterstitialAdShow();
                    }
                }

                @Override // com.thinkup.basead.on.o
                public final void onDeeplinkCallback(boolean z) {
                }

                @Override // com.thinkup.basead.on.mn
                public final void onRewarded() {
                }

                @Override // com.thinkup.basead.on.o
                public final void onShowFailed(om omVar) {
                    if (((CustomInterstitialAdapter) MyOfferTUInterstitialAdapter.this).mImpressListener != null) {
                        ((CustomInterstitialAdapter) MyOfferTUInterstitialAdapter.this).mImpressListener.onInterstitialAdVideoError(omVar.o(), omVar.m());
                    }
                }

                @Override // com.thinkup.basead.on.mn
                public final void onVideoAdPlayEnd() {
                    if (((CustomInterstitialAdapter) MyOfferTUInterstitialAdapter.this).mImpressListener != null) {
                        ((CustomInterstitialAdapter) MyOfferTUInterstitialAdapter.this).mImpressListener.onInterstitialAdVideoEnd();
                    }
                }

                @Override // com.thinkup.basead.on.mn
                public final void onVideoAdPlayStart() {
                    if (((CustomInterstitialAdapter) MyOfferTUInterstitialAdapter.this).mImpressListener != null) {
                        ((CustomInterstitialAdapter) MyOfferTUInterstitialAdapter.this).mImpressListener.onInterstitialAdVideoStart();
                    }
                }
            });
            this.o0.o(activity, map);
        }
    }

    private void o(Context context) {
        this.o0 = new o0(context, this.o, this.n, this.oo);
    }
}
