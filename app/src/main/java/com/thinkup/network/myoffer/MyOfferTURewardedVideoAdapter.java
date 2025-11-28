package com.thinkup.network.myoffer;

import android.app.Activity;
import android.content.Context;
import com.thinkup.basead.m0.om;
import com.thinkup.basead.o0;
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
import com.thinkup.rewardvideo.unitgroup.api.CustomRewardVideoAdapter;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class MyOfferTURewardedVideoAdapter extends CustomRewardVideoAdapter {
    Map<String, Object> m;
    oom o;
    private om o0;
    private String n = "";
    private boolean oo = false;

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void destory() {
        om omVar = this.o0;
        if (omVar != null) {
            omVar.o((mn) null);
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
        om omVar = this.o0;
        boolean z = omVar != null && omVar.o();
        if (z && this.m == null) {
            this.m = o0.o(this.o0);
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
        this.o0.o(new n() { // from class: com.thinkup.network.myoffer.MyOfferTURewardedVideoAdapter.1
            @Override // com.thinkup.basead.on.n
            public final void onAdCacheLoaded() {
                MyOfferTURewardedVideoAdapter myOfferTURewardedVideoAdapter = MyOfferTURewardedVideoAdapter.this;
                myOfferTURewardedVideoAdapter.m = o0.o(myOfferTURewardedVideoAdapter.o0);
                if (MyOfferTURewardedVideoAdapter.this.getTrackingInfo() != null) {
                    MyOfferTURewardedVideoAdapter.this.getTrackingInfo().mon(MyOfferTURewardedVideoAdapter.this.o0.om());
                }
                if (((TUBaseAdInternalAdapter) MyOfferTURewardedVideoAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) MyOfferTURewardedVideoAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                }
            }

            @Override // com.thinkup.basead.on.n
            public final void onAdDataLoaded() {
            }

            @Override // com.thinkup.basead.on.n
            public final void onAdLoadFailed(com.thinkup.basead.o0.om omVar) {
                if (((TUBaseAdInternalAdapter) MyOfferTURewardedVideoAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) MyOfferTURewardedVideoAdapter.this).mLoadListener.onAdLoadError(omVar.o(), omVar.m());
                }
            }
        });
    }

    @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardVideoAdapter
    public void show(Activity activity) {
        int iOm = no.om(activity);
        if (isAdReady()) {
            HashMap map = new HashMap(1);
            map.put(com.thinkup.basead.m0.n.m0, this.o.o0);
            map.put("extra_scenario", this.mScenario);
            map.put(com.thinkup.basead.m0.n.mm, Integer.valueOf(iOm));
            this.o0.o(new mn() { // from class: com.thinkup.network.myoffer.MyOfferTURewardedVideoAdapter.2
                @Override // com.thinkup.basead.on.o
                public final void onAdClick(mm mmVar) {
                    n0 trackingInfo = MyOfferTURewardedVideoAdapter.this.getTrackingInfo();
                    if (trackingInfo != null) {
                        trackingInfo.m0n(mmVar.o);
                        trackingInfo.mo0(mmVar.m);
                    }
                    if (((CustomRewardVideoAdapter) MyOfferTURewardedVideoAdapter.this).mImpressionListener != null) {
                        ((CustomRewardVideoAdapter) MyOfferTURewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayClicked();
                    }
                }

                @Override // com.thinkup.basead.on.o
                public final void onAdClosed() {
                    if (((CustomRewardVideoAdapter) MyOfferTURewardedVideoAdapter.this).mImpressionListener != null) {
                        ((CustomRewardVideoAdapter) MyOfferTURewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdClosed();
                    }
                }

                @Override // com.thinkup.basead.on.o
                public final void onAdShow(mm mmVar) {
                    if (((CustomRewardVideoAdapter) MyOfferTURewardedVideoAdapter.this).mImpressionListener != null) {
                        ((CustomRewardVideoAdapter) MyOfferTURewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayStart();
                    }
                }

                @Override // com.thinkup.basead.on.o
                public final void onDeeplinkCallback(boolean z) {
                }

                @Override // com.thinkup.basead.on.mn
                public final void onRewarded() {
                    if (((CustomRewardVideoAdapter) MyOfferTURewardedVideoAdapter.this).mImpressionListener != null) {
                        ((CustomRewardVideoAdapter) MyOfferTURewardedVideoAdapter.this).mImpressionListener.onReward();
                    }
                }

                @Override // com.thinkup.basead.on.o
                public final void onShowFailed(com.thinkup.basead.o0.om omVar) {
                    if (((CustomRewardVideoAdapter) MyOfferTURewardedVideoAdapter.this).mImpressionListener != null) {
                        ((CustomRewardVideoAdapter) MyOfferTURewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayFailed(omVar.o(), omVar.m());
                    }
                }

                @Override // com.thinkup.basead.on.mn
                public final void onVideoAdPlayEnd() {
                    if (((CustomRewardVideoAdapter) MyOfferTURewardedVideoAdapter.this).mImpressionListener != null) {
                        ((CustomRewardVideoAdapter) MyOfferTURewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayEnd();
                    }
                }

                @Override // com.thinkup.basead.on.mn
                public final void onVideoAdPlayStart() {
                }
            });
            this.o0.o(activity, map);
        }
    }

    private void o(Context context) {
        this.o0 = new om(context, this.o, this.n, this.oo);
    }
}
