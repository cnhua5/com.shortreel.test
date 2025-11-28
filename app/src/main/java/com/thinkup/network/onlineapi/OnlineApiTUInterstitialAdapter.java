package com.thinkup.network.onlineapi;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.thinkup.basead.o0;
import com.thinkup.basead.o0.om;
import com.thinkup.basead.om.n;
import com.thinkup.basead.om.o0;
import com.thinkup.basead.om.oo;
import com.thinkup.basead.on.mm;
import com.thinkup.basead.on.mn;
import com.thinkup.basead.on.n;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.TUBaseAdInternalAdapter;
import com.thinkup.core.api.TUInitMediation;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.on.n0;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.ooo.no;
import com.thinkup.interstitial.unitgroup.api.CustomInterstitialAdapter;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class OnlineApiTUInterstitialAdapter extends CustomInterstitialAdapter {
    oo m;
    String n;
    oom o;
    Map<String, Object> o0;

    @Override // com.thinkup.interstitial.unitgroup.api.CustomInterstitialAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public void destory() {
        oo ooVar = this.m;
        if (ooVar != null) {
            ooVar.m();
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
        oo ooVar = this.m;
        boolean z = ooVar != null && ooVar.n();
        if (z && this.o0 == null) {
            this.o0 = o0.o(this.m);
        }
        return z;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        o(context, map);
        this.m.o(new n() { // from class: com.thinkup.network.onlineapi.OnlineApiTUInterstitialAdapter.2
            @Override // com.thinkup.basead.on.n
            public final void onAdCacheLoaded() {
                OnlineApiTUInterstitialAdapter onlineApiTUInterstitialAdapter = OnlineApiTUInterstitialAdapter.this;
                onlineApiTUInterstitialAdapter.o0 = o0.o(onlineApiTUInterstitialAdapter.m);
                if (((TUBaseAdInternalAdapter) OnlineApiTUInterstitialAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) OnlineApiTUInterstitialAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                }
            }

            @Override // com.thinkup.basead.on.n
            public final void onAdDataLoaded() {
                if (((TUBaseAdInternalAdapter) OnlineApiTUInterstitialAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) OnlineApiTUInterstitialAdapter.this).mLoadListener.onAdDataLoaded();
                }
            }

            @Override // com.thinkup.basead.on.n
            public final void onAdLoadFailed(om omVar) {
                if (((TUBaseAdInternalAdapter) OnlineApiTUInterstitialAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) OnlineApiTUInterstitialAdapter.this).mLoadListener.onAdLoadError(omVar.o(), omVar.m());
                }
            }
        });
    }

    @Override // com.thinkup.interstitial.unitgroup.api.CustomInterstitialAdapter
    public void show(Activity activity) {
        int iOm = no.om(activity);
        HashMap map = new HashMap(1);
        map.put("extra_scenario", this.mScenario);
        map.put(com.thinkup.basead.m0.n.mm, Integer.valueOf(iOm));
        this.m.o(new mn() { // from class: com.thinkup.network.onlineapi.OnlineApiTUInterstitialAdapter.1
            @Override // com.thinkup.basead.on.o
            public final void onAdClick(mm mmVar) {
                n0 trackingInfo = OnlineApiTUInterstitialAdapter.this.getTrackingInfo();
                if (trackingInfo != null) {
                    trackingInfo.m0n(mmVar.o);
                    trackingInfo.mo0(mmVar.m);
                }
                if (((CustomInterstitialAdapter) OnlineApiTUInterstitialAdapter.this).mImpressListener != null) {
                    ((CustomInterstitialAdapter) OnlineApiTUInterstitialAdapter.this).mImpressListener.onInterstitialAdClicked();
                }
            }

            @Override // com.thinkup.basead.on.o
            public final void onAdClosed() {
                if (((CustomInterstitialAdapter) OnlineApiTUInterstitialAdapter.this).mImpressListener != null) {
                    ((CustomInterstitialAdapter) OnlineApiTUInterstitialAdapter.this).mImpressListener.onInterstitialAdClose();
                }
            }

            @Override // com.thinkup.basead.on.o
            public final void onAdShow(mm mmVar) {
                if (((CustomInterstitialAdapter) OnlineApiTUInterstitialAdapter.this).mImpressListener != null) {
                    ((CustomInterstitialAdapter) OnlineApiTUInterstitialAdapter.this).mImpressListener.onInterstitialAdShow();
                }
            }

            @Override // com.thinkup.basead.on.o
            public final void onDeeplinkCallback(boolean z) {
                if (((CustomInterstitialAdapter) OnlineApiTUInterstitialAdapter.this).mImpressListener != null) {
                    ((CustomInterstitialAdapter) OnlineApiTUInterstitialAdapter.this).mImpressListener.onDeeplinkCallback(z);
                }
            }

            @Override // com.thinkup.basead.on.mn
            public final void onRewarded() {
            }

            @Override // com.thinkup.basead.on.o
            public final void onShowFailed(om omVar) {
                if (((CustomInterstitialAdapter) OnlineApiTUInterstitialAdapter.this).mImpressListener != null) {
                    ((CustomInterstitialAdapter) OnlineApiTUInterstitialAdapter.this).mImpressListener.onInterstitialAdVideoError(omVar.o(), omVar.m());
                }
            }

            @Override // com.thinkup.basead.on.mn
            public final void onVideoAdPlayEnd() {
                if (((CustomInterstitialAdapter) OnlineApiTUInterstitialAdapter.this).mImpressListener != null) {
                    ((CustomInterstitialAdapter) OnlineApiTUInterstitialAdapter.this).mImpressListener.onInterstitialAdVideoEnd();
                }
            }

            @Override // com.thinkup.basead.on.mn
            public final void onVideoAdPlayStart() {
                if (((CustomInterstitialAdapter) OnlineApiTUInterstitialAdapter.this).mImpressListener != null) {
                    ((CustomInterstitialAdapter) OnlineApiTUInterstitialAdapter.this).mImpressListener.onInterstitialAdVideoStart();
                }
            }
        });
        oo ooVar = this.m;
        if (ooVar != null) {
            ooVar.o(activity, map);
        }
    }

    private void o(Context context, Map<String, Object> map) {
        Object obj;
        Object obj2;
        this.n = map.get("unit_id") != null ? map.get("unit_id").toString() : "";
        int i = (!map.containsKey("v_m") || (obj2 = map.get("v_m")) == null) ? 0 : Integer.parseInt(obj2.toString());
        int i2 = (!map.containsKey("s_c_t") || (obj = map.get("s_c_t")) == null) ? -1 : Integer.parseInt(obj.toString());
        this.o = (oom) map.get(mo.oon.o);
        oo ooVar = new oo(context, n.m.ONLINE_API_OFFER_REQUEST_TYPE, this.o);
        this.m = ooVar;
        ooVar.o(new o0.o().o(i).m(i2).o());
        String stringFromMap = TUInitMediation.getStringFromMap(map, "unit_type");
        if (TextUtils.isEmpty(stringFromMap)) {
            return;
        }
        this.m.o(stringFromMap);
    }
}
