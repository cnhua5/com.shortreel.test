package com.thinkup.network.onlineapi;

import android.content.Context;
import android.view.View;
import com.thinkup.banner.unitgroup.api.CustomBannerAdapter;
import com.thinkup.banner.unitgroup.api.CustomBannerEventListener;
import com.thinkup.basead.o0;
import com.thinkup.basead.o0.om;
import com.thinkup.basead.om.m;
import com.thinkup.basead.om.n;
import com.thinkup.basead.om.o0;
import com.thinkup.basead.on.mm;
import com.thinkup.basead.on.o;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.TUBaseAdInternalAdapter;
import com.thinkup.core.common.mn;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.on.n0;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import java.util.Map;

/* loaded from: classes7.dex */
public class OnlineApiTUBannerAdapter extends CustomBannerAdapter {
    String m;
    Map<String, Object> n;
    oom o;
    private m o0;
    private View oo;

    /* renamed from: com.thinkup.network.onlineapi.OnlineApiTUBannerAdapter$2, reason: invalid class name */
    public class AnonymousClass2 implements o {
        public AnonymousClass2() {
        }

        @Override // com.thinkup.basead.on.o
        public final void onAdClick(mm mmVar) {
            n0 trackingInfo = OnlineApiTUBannerAdapter.this.getTrackingInfo();
            if (trackingInfo != null) {
                trackingInfo.m0n(mmVar.o);
                trackingInfo.mo0(mmVar.m);
            }
            CustomBannerEventListener customBannerEventListener = OnlineApiTUBannerAdapter.this.mImpressionEventListener;
            if (customBannerEventListener != null) {
                customBannerEventListener.onBannerAdClicked();
            }
        }

        @Override // com.thinkup.basead.on.o
        public final void onAdClosed() {
            CustomBannerEventListener customBannerEventListener = OnlineApiTUBannerAdapter.this.mImpressionEventListener;
            if (customBannerEventListener != null) {
                customBannerEventListener.onBannerAdClose();
            }
        }

        @Override // com.thinkup.basead.on.o
        public final void onAdShow(mm mmVar) {
            CustomBannerEventListener customBannerEventListener = OnlineApiTUBannerAdapter.this.mImpressionEventListener;
            if (customBannerEventListener != null) {
                customBannerEventListener.onBannerAdShow();
            }
        }

        @Override // com.thinkup.basead.on.o
        public final void onDeeplinkCallback(boolean z) {
            CustomBannerEventListener customBannerEventListener = OnlineApiTUBannerAdapter.this.mImpressionEventListener;
            if (customBannerEventListener != null) {
                customBannerEventListener.onDeeplinkCallback(z);
            }
        }

        @Override // com.thinkup.basead.on.o
        public final void onShowFailed(om omVar) {
        }
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void destory() {
        this.oo = null;
        m mVar = this.o0;
        if (mVar != null) {
            mVar.o((o) null);
            this.o0.m();
            this.o0 = null;
        }
    }

    @Override // com.thinkup.banner.unitgroup.api.CustomBannerAdapter
    public View getBannerView() {
        m mVar;
        if (this.oo == null && (mVar = this.o0) != null && mVar.n()) {
            this.oo = this.o0.o();
        }
        if (this.n == null) {
            this.n = o0.o(this.o0);
        }
        return this.oo;
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        return this.n;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkName() {
        return "";
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.m;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkSDKVersion() {
        return "";
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        Object obj;
        Object obj2;
        this.m = map.get("unit_id") != null ? map.get("unit_id").toString() : "";
        int i = (!map.containsKey(mn.oomn) || (obj2 = map.get(mn.oomn)) == null) ? 0 : Integer.parseInt(obj2.toString());
        String string = (!map.containsKey("size") || (obj = map.get("size")) == null) ? oon.o : obj.toString();
        oom oomVar = (oom) map.get(mo.oon.o);
        this.o = oomVar;
        m mVar = new m(context, n.m.ONLINE_API_OFFER_REQUEST_TYPE, oomVar);
        this.o0 = mVar;
        mVar.o(new o0.o().n(i).m(string).o());
        this.o0.o(new AnonymousClass2());
        this.o0.o(new com.thinkup.basead.on.n() { // from class: com.thinkup.network.onlineapi.OnlineApiTUBannerAdapter.1
            @Override // com.thinkup.basead.on.n
            public final void onAdCacheLoaded() {
                OnlineApiTUBannerAdapter onlineApiTUBannerAdapter = OnlineApiTUBannerAdapter.this;
                onlineApiTUBannerAdapter.oo = onlineApiTUBannerAdapter.o0.o();
                if (((TUBaseAdInternalAdapter) OnlineApiTUBannerAdapter.this).mLoadListener != null) {
                    if (OnlineApiTUBannerAdapter.this.oo != null) {
                        ((TUBaseAdInternalAdapter) OnlineApiTUBannerAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                    } else {
                        ((TUBaseAdInternalAdapter) OnlineApiTUBannerAdapter.this).mLoadListener.onAdLoadError("", "Online bannerView = null");
                    }
                }
            }

            @Override // com.thinkup.basead.on.n
            public final void onAdDataLoaded() {
                if (((TUBaseAdInternalAdapter) OnlineApiTUBannerAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) OnlineApiTUBannerAdapter.this).mLoadListener.onAdDataLoaded();
                }
            }

            @Override // com.thinkup.basead.on.n
            public final void onAdLoadFailed(om omVar) {
                if (((TUBaseAdInternalAdapter) OnlineApiTUBannerAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) OnlineApiTUBannerAdapter.this).mLoadListener.onAdLoadError(omVar.o(), omVar.m());
                }
            }
        });
    }

    private void o(Context context, Map<String, Object> map) {
        String string;
        Object obj;
        Object obj2;
        this.m = map.get("unit_id") != null ? map.get("unit_id").toString() : "";
        int i = (!map.containsKey(mn.oomn) || (obj2 = map.get(mn.oomn)) == null) ? 0 : Integer.parseInt(obj2.toString());
        if (map.containsKey("size") && (obj = map.get("size")) != null) {
            string = obj.toString();
        } else {
            string = oon.o;
        }
        oom oomVar = (oom) map.get(mo.oon.o);
        this.o = oomVar;
        m mVar = new m(context, n.m.ONLINE_API_OFFER_REQUEST_TYPE, oomVar);
        this.o0 = mVar;
        mVar.o(new o0.o().n(i).m(string).o());
        this.o0.o(new AnonymousClass2());
    }
}
