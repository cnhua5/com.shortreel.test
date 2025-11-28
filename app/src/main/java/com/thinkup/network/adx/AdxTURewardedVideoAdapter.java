package com.thinkup.network.adx;

import android.app.Activity;
import android.content.Context;
import com.thinkup.basead.o0;
import com.thinkup.basead.o0.om;
import com.thinkup.basead.om.n;
import com.thinkup.basead.om.o0;
import com.thinkup.basead.om.on;
import com.thinkup.basead.on.mm;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.TUBaseAdInternalAdapter;
import com.thinkup.core.api.TUBidRequestInfoListener;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.ooo.no;
import com.thinkup.core.common.ooo.o00;
import com.thinkup.rewardvideo.unitgroup.api.CustomRewardVideoAdapter;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class AdxTURewardedVideoAdapter extends CustomRewardVideoAdapter {
    on m;
    Map<String, Object> n;
    oom o;

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void destory() {
        on onVar = this.m;
        if (onVar != null) {
            onVar.m();
            this.m = null;
        }
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter
    public Map<String, Object> getAdExtraInfoMap() {
        on onVar = this.m;
        if (onVar != null) {
            return onVar.oo();
        }
        return null;
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public void getBidRequestInfo(Context context, Map<String, Object> map, Map<String, Object> map2, TUBidRequestInfoListener tUBidRequestInfoListener) {
        AdxTUInitManager.getInstance().o(context, map, map2, tUBidRequestInfoListener, 1);
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        return this.n;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkName() {
        return AdxTUInitManager.getInstance().getNetworkName();
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkPlacementId() {
        oom oomVar = this.o;
        return oomVar != null ? oomVar.m : "";
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkSDKVersion() {
        return o00.o();
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public boolean initNetworkObjectByPlacementId(Context context, Map<String, Object> map, Map<String, Object> map2) {
        o(context, map);
        on onVar = this.m;
        if (onVar == null) {
            return true;
        }
        onVar.o(new n.o() { // from class: com.thinkup.network.adx.AdxTURewardedVideoAdapter.3
            @Override // com.thinkup.basead.om.n.o
            public final void onAdCacheLoaded() {
                if (AdxTURewardedVideoAdapter.this.getTrackingInfo() != null) {
                    AdxTURewardedVideoAdapter.this.getTrackingInfo().mon(AdxTURewardedVideoAdapter.this.m.om());
                }
            }
        });
        return true;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public boolean isAdReady() {
        on onVar = this.m;
        boolean z = onVar != null && onVar.n();
        if (z && this.n == null) {
            this.n = o0.o(this.m);
        }
        return z;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        o(context, map);
        this.m.o(new com.thinkup.basead.on.n() { // from class: com.thinkup.network.adx.AdxTURewardedVideoAdapter.2
            @Override // com.thinkup.basead.on.n
            public final void onAdCacheLoaded() {
                AdxTURewardedVideoAdapter adxTURewardedVideoAdapter = AdxTURewardedVideoAdapter.this;
                adxTURewardedVideoAdapter.n = o0.o(adxTURewardedVideoAdapter.m);
                if (AdxTURewardedVideoAdapter.this.getTrackingInfo() != null) {
                    AdxTURewardedVideoAdapter.this.getTrackingInfo().mon(AdxTURewardedVideoAdapter.this.m.om());
                }
                if (((TUBaseAdInternalAdapter) AdxTURewardedVideoAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) AdxTURewardedVideoAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                }
            }

            @Override // com.thinkup.basead.on.n
            public final void onAdDataLoaded() {
                if (((TUBaseAdInternalAdapter) AdxTURewardedVideoAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) AdxTURewardedVideoAdapter.this).mLoadListener.onAdDataLoaded();
                }
            }

            @Override // com.thinkup.basead.on.n
            public final void onAdLoadFailed(om omVar) {
                if (((TUBaseAdInternalAdapter) AdxTURewardedVideoAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) AdxTURewardedVideoAdapter.this).mLoadListener.onAdLoadError(omVar.o(), omVar.m());
                }
            }
        });
    }

    @Override // com.thinkup.rewardvideo.unitgroup.api.CustomRewardVideoAdapter
    public void show(Activity activity) {
        int iOm = no.om(activity);
        HashMap map = new HashMap(1);
        map.put("extra_scenario", this.mScenario);
        map.put(com.thinkup.basead.m0.n.mm, Integer.valueOf(iOm));
        AdxTUInitManager.getInstance();
        AdxTUInitManager.o(getTrackingInfo(), this.o);
        on onVar = this.m;
        onVar.o(new com.thinkup.basead.on.on(onVar.o0(), getTrackingInfo()) { // from class: com.thinkup.network.adx.AdxTURewardedVideoAdapter.1
            @Override // com.thinkup.basead.on.oo, com.thinkup.basead.on.o
            public final void onAdClick(mm mmVar) {
                super.onAdClick(mmVar);
                if (((CustomRewardVideoAdapter) AdxTURewardedVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) AdxTURewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayClicked();
                }
            }

            @Override // com.thinkup.basead.on.o
            public final void onAdClosed() {
                if (((CustomRewardVideoAdapter) AdxTURewardedVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) AdxTURewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdClosed();
                }
            }

            @Override // com.thinkup.basead.on.on, com.thinkup.basead.on.oo, com.thinkup.basead.on.o
            public final void onAdShow(mm mmVar) {
                super.onAdShow(mmVar);
                if (((CustomRewardVideoAdapter) AdxTURewardedVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) AdxTURewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayStart();
                }
            }

            @Override // com.thinkup.basead.on.o
            public final void onDeeplinkCallback(boolean z) {
                on onVar2 = AdxTURewardedVideoAdapter.this.m;
                if ((onVar2 == null || onVar2.on()) && ((CustomRewardVideoAdapter) AdxTURewardedVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) AdxTURewardedVideoAdapter.this).mImpressionListener.onDeeplinkCallback(z);
                }
            }

            @Override // com.thinkup.basead.on.mn
            public final void onRewarded() {
                if (((CustomRewardVideoAdapter) AdxTURewardedVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) AdxTURewardedVideoAdapter.this).mImpressionListener.onReward();
                }
            }

            @Override // com.thinkup.basead.on.o
            public final void onShowFailed(om omVar) {
                if (((CustomRewardVideoAdapter) AdxTURewardedVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) AdxTURewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayFailed(omVar.o(), omVar.m());
                }
            }

            @Override // com.thinkup.basead.on.mn
            public final void onVideoAdPlayEnd() {
                if (((CustomRewardVideoAdapter) AdxTURewardedVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) AdxTURewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayEnd();
                }
            }

            @Override // com.thinkup.basead.on.mn
            public final void onVideoAdPlayStart() {
            }
        });
        on onVar2 = this.m;
        if (onVar2 != null) {
            onVar2.o(activity, map);
        }
    }

    private void o(Context context, Map<String, Object> map) {
        Object obj;
        Object obj2;
        AdxTUInitManager.getInstance().initSDK(context, map, null);
        int i = (!map.containsKey("v_m") || (obj2 = map.get("v_m")) == null) ? 0 : Integer.parseInt(obj2.toString());
        int i2 = (!map.containsKey("s_c_t") || (obj = map.get("s_c_t")) == null) ? -1 : Integer.parseInt(obj.toString());
        this.o = (oom) map.get(mo.oon.o);
        on onVar = new on(context, n.m.ADX_OFFER_REQUEST_TYPE, this.o);
        this.m = onVar;
        onVar.o(new o0.o().o(i).m(i2).o());
        AdxTUInitManager.getInstance();
        AdxTUInitManager.o(getTrackingInfo(), this.o);
    }
}
