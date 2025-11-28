package com.thinkup.network.adx;

import android.app.Activity;
import android.content.Context;
import com.thinkup.basead.o0;
import com.thinkup.basead.o0.om;
import com.thinkup.basead.om.n;
import com.thinkup.basead.om.o0;
import com.thinkup.basead.om.oo;
import com.thinkup.basead.on.mm;
import com.thinkup.basead.on.n;
import com.thinkup.basead.on.on;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.TUBaseAdInternalAdapter;
import com.thinkup.core.api.TUBidRequestInfoListener;
import com.thinkup.core.common.mn;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.on.n0;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.no;
import com.thinkup.core.common.ooo.o00;
import com.thinkup.interstitial.unitgroup.api.CustomInterstitialAdapter;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class AdxTUInterstitialAdapter extends CustomInterstitialAdapter {
    protected oo m;
    protected int n = 0;
    protected oom o;
    Map<String, Object> o0;

    /* renamed from: com.thinkup.network.adx.AdxTUInterstitialAdapter$1 */
    public class AnonymousClass1 extends on {
        public AnonymousClass1(ooo oooVar, n0 n0Var) {
            super(oooVar, n0Var);
        }

        @Override // com.thinkup.basead.on.oo, com.thinkup.basead.on.o
        public final void onAdClick(mm mmVar) {
            super.onAdClick(mmVar);
            if (((CustomInterstitialAdapter) AdxTUInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) AdxTUInterstitialAdapter.this).mImpressListener.onInterstitialAdClicked();
            }
        }

        @Override // com.thinkup.basead.on.o
        public final void onAdClosed() {
            if (((CustomInterstitialAdapter) AdxTUInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) AdxTUInterstitialAdapter.this).mImpressListener.onInterstitialAdClose();
            }
        }

        @Override // com.thinkup.basead.on.on, com.thinkup.basead.on.oo, com.thinkup.basead.on.o
        public final void onAdShow(mm mmVar) {
            super.onAdShow(mmVar);
            if (((CustomInterstitialAdapter) AdxTUInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) AdxTUInterstitialAdapter.this).mImpressListener.onInterstitialAdShow();
            }
        }

        @Override // com.thinkup.basead.on.o
        public final void onDeeplinkCallback(boolean z) {
            oo ooVar = AdxTUInterstitialAdapter.this.m;
            if ((ooVar == null || ooVar.on()) && ((CustomInterstitialAdapter) AdxTUInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) AdxTUInterstitialAdapter.this).mImpressListener.onDeeplinkCallback(z);
            }
        }

        @Override // com.thinkup.basead.on.mn
        public final void onRewarded() {
        }

        @Override // com.thinkup.basead.on.o
        public final void onShowFailed(om omVar) {
            if (((CustomInterstitialAdapter) AdxTUInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) AdxTUInterstitialAdapter.this).mImpressListener.onInterstitialAdVideoError(omVar.o(), omVar.m());
            }
        }

        @Override // com.thinkup.basead.on.mn
        public final void onVideoAdPlayEnd() {
            if (((CustomInterstitialAdapter) AdxTUInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) AdxTUInterstitialAdapter.this).mImpressListener.onInterstitialAdVideoEnd();
            }
        }

        @Override // com.thinkup.basead.on.mn
        public final void onVideoAdPlayStart() {
            if (((CustomInterstitialAdapter) AdxTUInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) AdxTUInterstitialAdapter.this).mImpressListener.onInterstitialAdVideoStart();
            }
        }
    }

    /* renamed from: com.thinkup.network.adx.AdxTUInterstitialAdapter$2 */
    public class AnonymousClass2 implements n {
        public AnonymousClass2() {
        }

        @Override // com.thinkup.basead.on.n
        public final void onAdCacheLoaded() {
            AdxTUInterstitialAdapter adxTUInterstitialAdapter = AdxTUInterstitialAdapter.this;
            adxTUInterstitialAdapter.o0 = o0.o(adxTUInterstitialAdapter.m);
            if (AdxTUInterstitialAdapter.this.getTrackingInfo() != null) {
                AdxTUInterstitialAdapter.this.getTrackingInfo().mon(AdxTUInterstitialAdapter.this.m.om());
            }
            if (((TUBaseAdInternalAdapter) AdxTUInterstitialAdapter.this).mLoadListener != null) {
                ((TUBaseAdInternalAdapter) AdxTUInterstitialAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
            }
        }

        @Override // com.thinkup.basead.on.n
        public final void onAdDataLoaded() {
            if (((TUBaseAdInternalAdapter) AdxTUInterstitialAdapter.this).mLoadListener != null) {
                ((TUBaseAdInternalAdapter) AdxTUInterstitialAdapter.this).mLoadListener.onAdDataLoaded();
            }
        }

        @Override // com.thinkup.basead.on.n
        public final void onAdLoadFailed(om omVar) {
            if (((TUBaseAdInternalAdapter) AdxTUInterstitialAdapter.this).mLoadListener != null) {
                ((TUBaseAdInternalAdapter) AdxTUInterstitialAdapter.this).mLoadListener.onAdLoadError(omVar.o(), omVar.m());
            }
        }
    }

    /* renamed from: com.thinkup.network.adx.AdxTUInterstitialAdapter$3 */
    public class AnonymousClass3 implements n.o {
        public AnonymousClass3() {
        }

        @Override // com.thinkup.basead.om.n.o
        public final void onAdCacheLoaded() {
            if (AdxTUInterstitialAdapter.this.getTrackingInfo() != null) {
                AdxTUInterstitialAdapter.this.getTrackingInfo().mon(AdxTUInterstitialAdapter.this.m.om());
            }
        }
    }

    @Override // com.thinkup.interstitial.unitgroup.api.CustomInterstitialAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public void destory() {
        oo ooVar = this.m;
        if (ooVar != null) {
            ooVar.m();
            this.m = null;
        }
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter
    public Map<String, Object> getAdExtraInfoMap() {
        oo ooVar = this.m;
        if (ooVar != null) {
            return ooVar.oo();
        }
        return null;
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public void getBidRequestInfo(Context context, Map<String, Object> map, Map<String, Object> map2, TUBidRequestInfoListener tUBidRequestInfoListener) {
        AdxTUInitManager.getInstance().o(context, map, map2, tUBidRequestInfoListener, 3);
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        return this.o0;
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
        oo ooVar = this.m;
        if (ooVar == null) {
            return true;
        }
        ooVar.o(new n.o() { // from class: com.thinkup.network.adx.AdxTUInterstitialAdapter.3
            public AnonymousClass3() {
            }

            @Override // com.thinkup.basead.om.n.o
            public final void onAdCacheLoaded() {
                if (AdxTUInterstitialAdapter.this.getTrackingInfo() != null) {
                    AdxTUInterstitialAdapter.this.getTrackingInfo().mon(AdxTUInterstitialAdapter.this.m.om());
                }
            }
        });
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
        this.m.o(new com.thinkup.basead.on.n() { // from class: com.thinkup.network.adx.AdxTUInterstitialAdapter.2
            public AnonymousClass2() {
            }

            @Override // com.thinkup.basead.on.n
            public final void onAdCacheLoaded() {
                AdxTUInterstitialAdapter adxTUInterstitialAdapter = AdxTUInterstitialAdapter.this;
                adxTUInterstitialAdapter.o0 = o0.o(adxTUInterstitialAdapter.m);
                if (AdxTUInterstitialAdapter.this.getTrackingInfo() != null) {
                    AdxTUInterstitialAdapter.this.getTrackingInfo().mon(AdxTUInterstitialAdapter.this.m.om());
                }
                if (((TUBaseAdInternalAdapter) AdxTUInterstitialAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) AdxTUInterstitialAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                }
            }

            @Override // com.thinkup.basead.on.n
            public final void onAdDataLoaded() {
                if (((TUBaseAdInternalAdapter) AdxTUInterstitialAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) AdxTUInterstitialAdapter.this).mLoadListener.onAdDataLoaded();
                }
            }

            @Override // com.thinkup.basead.on.n
            public final void onAdLoadFailed(om omVar) {
                if (((TUBaseAdInternalAdapter) AdxTUInterstitialAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) AdxTUInterstitialAdapter.this).mLoadListener.onAdLoadError(omVar.o(), omVar.m());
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
        AdxTUInitManager.getInstance();
        AdxTUInitManager.o(getTrackingInfo(), this.o);
        oo ooVar = this.m;
        ooVar.o(new on(ooVar.o0(), getTrackingInfo()) { // from class: com.thinkup.network.adx.AdxTUInterstitialAdapter.1
            public AnonymousClass1(ooo oooVar, n0 n0Var) {
                super(oooVar, n0Var);
            }

            @Override // com.thinkup.basead.on.oo, com.thinkup.basead.on.o
            public final void onAdClick(mm mmVar) {
                super.onAdClick(mmVar);
                if (((CustomInterstitialAdapter) AdxTUInterstitialAdapter.this).mImpressListener != null) {
                    ((CustomInterstitialAdapter) AdxTUInterstitialAdapter.this).mImpressListener.onInterstitialAdClicked();
                }
            }

            @Override // com.thinkup.basead.on.o
            public final void onAdClosed() {
                if (((CustomInterstitialAdapter) AdxTUInterstitialAdapter.this).mImpressListener != null) {
                    ((CustomInterstitialAdapter) AdxTUInterstitialAdapter.this).mImpressListener.onInterstitialAdClose();
                }
            }

            @Override // com.thinkup.basead.on.on, com.thinkup.basead.on.oo, com.thinkup.basead.on.o
            public final void onAdShow(mm mmVar) {
                super.onAdShow(mmVar);
                if (((CustomInterstitialAdapter) AdxTUInterstitialAdapter.this).mImpressListener != null) {
                    ((CustomInterstitialAdapter) AdxTUInterstitialAdapter.this).mImpressListener.onInterstitialAdShow();
                }
            }

            @Override // com.thinkup.basead.on.o
            public final void onDeeplinkCallback(boolean z) {
                oo ooVar2 = AdxTUInterstitialAdapter.this.m;
                if ((ooVar2 == null || ooVar2.on()) && ((CustomInterstitialAdapter) AdxTUInterstitialAdapter.this).mImpressListener != null) {
                    ((CustomInterstitialAdapter) AdxTUInterstitialAdapter.this).mImpressListener.onDeeplinkCallback(z);
                }
            }

            @Override // com.thinkup.basead.on.mn
            public final void onRewarded() {
            }

            @Override // com.thinkup.basead.on.o
            public final void onShowFailed(om omVar) {
                if (((CustomInterstitialAdapter) AdxTUInterstitialAdapter.this).mImpressListener != null) {
                    ((CustomInterstitialAdapter) AdxTUInterstitialAdapter.this).mImpressListener.onInterstitialAdVideoError(omVar.o(), omVar.m());
                }
            }

            @Override // com.thinkup.basead.on.mn
            public final void onVideoAdPlayEnd() {
                if (((CustomInterstitialAdapter) AdxTUInterstitialAdapter.this).mImpressListener != null) {
                    ((CustomInterstitialAdapter) AdxTUInterstitialAdapter.this).mImpressListener.onInterstitialAdVideoEnd();
                }
            }

            @Override // com.thinkup.basead.on.mn
            public final void onVideoAdPlayStart() {
                if (((CustomInterstitialAdapter) AdxTUInterstitialAdapter.this).mImpressListener != null) {
                    ((CustomInterstitialAdapter) AdxTUInterstitialAdapter.this).mImpressListener.onInterstitialAdVideoStart();
                }
            }
        });
        oo ooVar2 = this.m;
        if (ooVar2 != null) {
            ooVar2.o(activity, map);
        }
    }

    private void o(Context context, Map<String, Object> map) {
        Object obj;
        Object obj2;
        Object obj3;
        AdxTUInitManager.getInstance().initSDK(context, map, null);
        int i = (!map.containsKey("v_m") || (obj3 = map.get("v_m")) == null) ? 0 : Integer.parseInt(obj3.toString());
        int i2 = (!map.containsKey("s_c_t") || (obj2 = map.get("s_c_t")) == null) ? -1 : Integer.parseInt(obj2.toString());
        this.o = (oom) map.get(mo.oon.o);
        this.m = new oo(context, n.m.ADX_OFFER_REQUEST_TYPE, this.o);
        o0.o oVarM = new o0.o().o((!map.containsKey(mn.ooo0) || (obj = map.get(mn.ooo0)) == null) ? "1" : obj.toString()).o(i).m(i2);
        int i3 = this.n;
        if (i3 > 0) {
            oVarM.o(i3 == 1);
        }
        this.m.o(oVarM.o());
        AdxTUInitManager.getInstance();
        AdxTUInitManager.o(getTrackingInfo(), this.o);
    }
}
