package com.thinkup.network.onlineapi;

import android.app.Activity;
import android.content.Context;
import com.thinkup.basead.o0;
import com.thinkup.basead.o0.om;
import com.thinkup.basead.om.n;
import com.thinkup.basead.om.o0;
import com.thinkup.basead.om.on;
import com.thinkup.basead.on.mm;
import com.thinkup.basead.on.mn;
import com.thinkup.basead.on.n;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.TUBaseAdInternalAdapter;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.on.n0;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.ooo.no;
import com.thinkup.rewardvideo.unitgroup.api.CustomRewardVideoAdapter;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class OnlineApiTURewardedVideoAdapter extends CustomRewardVideoAdapter {
    on m;
    String n;
    oom o;
    Map<String, Object> o0;

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void destory() {
        on onVar = this.m;
        if (onVar != null) {
            onVar.m();
            this.m = null;
        }
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        return this.o0;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkName() {
        return "";
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.n;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkSDKVersion() {
        return "";
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public boolean initNetworkObjectByPlacementId(Context context, Map<String, Object> map, Map<String, Object> map2) {
        o(context, map);
        return true;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public boolean isAdReady() {
        on onVar = this.m;
        boolean z = onVar != null && onVar.n();
        if (z && this.o0 == null) {
            this.o0 = o0.o(this.m);
        }
        return z;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        o(context, map);
        this.m.o(new n() { // from class: com.thinkup.network.onlineapi.OnlineApiTURewardedVideoAdapter.2
            @Override // com.thinkup.basead.on.n
            public final void onAdCacheLoaded() {
                OnlineApiTURewardedVideoAdapter onlineApiTURewardedVideoAdapter = OnlineApiTURewardedVideoAdapter.this;
                onlineApiTURewardedVideoAdapter.o0 = o0.o(onlineApiTURewardedVideoAdapter.m);
                if (((TUBaseAdInternalAdapter) OnlineApiTURewardedVideoAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) OnlineApiTURewardedVideoAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                }
            }

            @Override // com.thinkup.basead.on.n
            public final void onAdDataLoaded() {
                if (((TUBaseAdInternalAdapter) OnlineApiTURewardedVideoAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) OnlineApiTURewardedVideoAdapter.this).mLoadListener.onAdDataLoaded();
                }
            }

            @Override // com.thinkup.basead.on.n
            public final void onAdLoadFailed(om omVar) {
                if (((TUBaseAdInternalAdapter) OnlineApiTURewardedVideoAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) OnlineApiTURewardedVideoAdapter.this).mLoadListener.onAdLoadError(omVar.o(), omVar.m());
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
        this.m.o(new mn() { // from class: com.thinkup.network.onlineapi.OnlineApiTURewardedVideoAdapter.1
            @Override // com.thinkup.basead.on.o
            public final void onAdClick(mm mmVar) {
                n0 trackingInfo = OnlineApiTURewardedVideoAdapter.this.getTrackingInfo();
                if (trackingInfo != null) {
                    trackingInfo.m0n(mmVar.o);
                    trackingInfo.mo0(mmVar.m);
                }
                if (((CustomRewardVideoAdapter) OnlineApiTURewardedVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) OnlineApiTURewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayClicked();
                }
            }

            @Override // com.thinkup.basead.on.o
            public final void onAdClosed() {
                if (((CustomRewardVideoAdapter) OnlineApiTURewardedVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) OnlineApiTURewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdClosed();
                }
            }

            @Override // com.thinkup.basead.on.o
            public final void onAdShow(mm mmVar) {
                if (((CustomRewardVideoAdapter) OnlineApiTURewardedVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) OnlineApiTURewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayStart();
                }
            }

            @Override // com.thinkup.basead.on.o
            public final void onDeeplinkCallback(boolean z) {
                if (((CustomRewardVideoAdapter) OnlineApiTURewardedVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) OnlineApiTURewardedVideoAdapter.this).mImpressionListener.onDeeplinkCallback(z);
                }
            }

            @Override // com.thinkup.basead.on.mn
            public final void onRewarded() {
                if (((CustomRewardVideoAdapter) OnlineApiTURewardedVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) OnlineApiTURewardedVideoAdapter.this).mImpressionListener.onReward();
                }
            }

            @Override // com.thinkup.basead.on.o
            public final void onShowFailed(om omVar) {
                if (((CustomRewardVideoAdapter) OnlineApiTURewardedVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) OnlineApiTURewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayFailed(omVar.o(), omVar.m());
                }
            }

            @Override // com.thinkup.basead.on.mn
            public final void onVideoAdPlayEnd() {
                if (((CustomRewardVideoAdapter) OnlineApiTURewardedVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) OnlineApiTURewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayEnd();
                }
            }

            @Override // com.thinkup.basead.on.mn
            public final void onVideoAdPlayStart() {
            }
        });
        on onVar = this.m;
        if (onVar != null) {
            onVar.o(activity, map);
        }
    }

    private void o(Context context, Map<String, Object> map) {
        Object obj;
        Object obj2;
        this.n = map.get("unit_id") != null ? map.get("unit_id").toString() : "";
        int i = (!map.containsKey("v_m") || (obj2 = map.get("v_m")) == null) ? 0 : Integer.parseInt(obj2.toString());
        int i2 = (!map.containsKey("s_c_t") || (obj = map.get("s_c_t")) == null) ? -1 : Integer.parseInt(obj.toString());
        this.o = (oom) map.get(mo.oon.o);
        on onVar = new on(context, n.m.ONLINE_API_OFFER_REQUEST_TYPE, this.o);
        this.m = onVar;
        onVar.o(new o0.o().o(i).m(i2).o());
    }
}
