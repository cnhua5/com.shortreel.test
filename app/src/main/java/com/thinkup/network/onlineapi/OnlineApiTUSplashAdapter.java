package com.thinkup.network.onlineapi;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.thinkup.basead.o0;
import com.thinkup.basead.o0.om;
import com.thinkup.basead.om.m0;
import com.thinkup.basead.om.n;
import com.thinkup.basead.om.o0;
import com.thinkup.basead.on.mm;
import com.thinkup.basead.on.o;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.ErrorCode;
import com.thinkup.core.api.TUBaseAdInternalAdapter;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.on.n0;
import com.thinkup.core.common.on.oom;
import com.thinkup.expressad.om.o.m;
import com.thinkup.splashad.unitgroup.api.CustomSplashAdapter;
import java.util.Map;

/* loaded from: classes7.dex */
public class OnlineApiTUSplashAdapter extends CustomSplashAdapter {
    oom m;
    String n;
    m0 o;
    Map<String, Object> o0;

    /* renamed from: com.thinkup.network.onlineapi.OnlineApiTUSplashAdapter$2, reason: invalid class name */
    public class AnonymousClass2 implements o {
        public AnonymousClass2() {
        }

        @Override // com.thinkup.basead.on.o
        public final void onAdClick(mm mmVar) {
            n0 trackingInfo = OnlineApiTUSplashAdapter.this.getTrackingInfo();
            if (trackingInfo != null) {
                trackingInfo.m0n(mmVar.o);
                trackingInfo.mo0(mmVar.m);
            }
            if (((CustomSplashAdapter) OnlineApiTUSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) OnlineApiTUSplashAdapter.this).mImpressionListener.onSplashAdClicked();
            }
        }

        @Override // com.thinkup.basead.on.o
        public final void onAdClosed() {
            if (((CustomSplashAdapter) OnlineApiTUSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) OnlineApiTUSplashAdapter.this).mImpressionListener.onSplashAdDismiss();
            }
        }

        @Override // com.thinkup.basead.on.o
        public final void onAdShow(mm mmVar) {
            if (((CustomSplashAdapter) OnlineApiTUSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) OnlineApiTUSplashAdapter.this).mImpressionListener.onSplashAdShow();
            }
        }

        @Override // com.thinkup.basead.on.o
        public final void onDeeplinkCallback(boolean z) {
            if (((CustomSplashAdapter) OnlineApiTUSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) OnlineApiTUSplashAdapter.this).mImpressionListener.onDeeplinkCallback(z);
            }
        }

        @Override // com.thinkup.basead.on.o
        public final void onShowFailed(om omVar) {
            if (((CustomSplashAdapter) OnlineApiTUSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) OnlineApiTUSplashAdapter.this).mImpressionListener.onSplashAdShowFail(ErrorCode.getErrorCode(ErrorCode.adShowError, omVar.o(), omVar.m()));
            }
        }
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void destory() {
        m0 m0Var = this.o;
        if (m0Var != null) {
            m0Var.m();
            this.o = null;
        }
        this.m = null;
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

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public boolean isAdReady() {
        m0 m0Var = this.o;
        boolean z = m0Var != null && m0Var.n();
        if (z && this.o0 == null) {
            this.o0 = o0.o(this.o);
        }
        return z;
    }

    @Override // com.thinkup.splashad.unitgroup.api.CustomSplashAdapter
    public boolean isSupportCustomSkipView() {
        return true;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        Object obj;
        int i;
        Object obj2;
        Object obj3;
        this.n = map.get("unit_id") != null ? map.get("unit_id").toString() : "";
        int i2 = 1;
        int i3 = (!map.containsKey("orientation") || (obj3 = map.get("orientation")) == null) ? 1 : Integer.parseInt(obj3.toString());
        int i4 = (!map.containsKey(m.non0) || (obj2 = map.get(m.non0)) == null) ? 5 : Integer.parseInt(obj2.toString()) * 1000;
        if (map.containsKey("allows_skip") && (obj = map.get("allows_skip")) != null && (i = Integer.parseInt(obj.toString())) != 0) {
            i2 = i == 1 ? 0 : i;
        }
        this.m = (oom) map.get(mo.oon.o);
        m0 m0Var = new m0(context, n.m.ONLINE_API_OFFER_REQUEST_TYPE, this.m);
        this.o = m0Var;
        m0Var.o(new o0.o().o0(i3).oo(i4).om(i2).o());
        this.o.o(new AnonymousClass2());
        this.o.o(new com.thinkup.basead.on.n() { // from class: com.thinkup.network.onlineapi.OnlineApiTUSplashAdapter.1
            @Override // com.thinkup.basead.on.n
            public final void onAdCacheLoaded() {
                OnlineApiTUSplashAdapter onlineApiTUSplashAdapter = OnlineApiTUSplashAdapter.this;
                onlineApiTUSplashAdapter.o0 = com.thinkup.basead.o0.o(onlineApiTUSplashAdapter.o);
                if (((TUBaseAdInternalAdapter) OnlineApiTUSplashAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) OnlineApiTUSplashAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                }
            }

            @Override // com.thinkup.basead.on.n
            public final void onAdDataLoaded() {
                if (((TUBaseAdInternalAdapter) OnlineApiTUSplashAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) OnlineApiTUSplashAdapter.this).mLoadListener.onAdDataLoaded();
                }
            }

            @Override // com.thinkup.basead.on.n
            public final void onAdLoadFailed(om omVar) {
                if (((TUBaseAdInternalAdapter) OnlineApiTUSplashAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) OnlineApiTUSplashAdapter.this).mLoadListener.onAdLoadError(omVar.o(), omVar.m());
                }
            }
        });
    }

    @Override // com.thinkup.splashad.unitgroup.api.CustomSplashAdapter
    public void show(Activity activity, ViewGroup viewGroup) {
        if (this.o != null) {
            if (isCustomSkipView()) {
                this.o.o();
            }
            this.o.o(viewGroup);
        }
    }

    private void o(Context context, Map<String, Object> map) {
        Object obj;
        int i;
        Object obj2;
        Object obj3;
        this.n = map.get("unit_id") != null ? map.get("unit_id").toString() : "";
        int i2 = 1;
        int i3 = (!map.containsKey("orientation") || (obj3 = map.get("orientation")) == null) ? 1 : Integer.parseInt(obj3.toString());
        int i4 = (!map.containsKey(m.non0) || (obj2 = map.get(m.non0)) == null) ? 5 : Integer.parseInt(obj2.toString()) * 1000;
        if (map.containsKey("allows_skip") && (obj = map.get("allows_skip")) != null && (i = Integer.parseInt(obj.toString())) != 0) {
            i2 = i == 1 ? 0 : i;
        }
        this.m = (oom) map.get(mo.oon.o);
        m0 m0Var = new m0(context, n.m.ONLINE_API_OFFER_REQUEST_TYPE, this.m);
        this.o = m0Var;
        m0Var.o(new o0.o().o0(i3).oo(i4).om(i2).o());
        this.o.o(new AnonymousClass2());
    }
}
