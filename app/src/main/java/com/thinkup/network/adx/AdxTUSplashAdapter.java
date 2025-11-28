package com.thinkup.network.adx;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.thinkup.basead.o0;
import com.thinkup.basead.o0.om;
import com.thinkup.basead.om.m0;
import com.thinkup.basead.om.n;
import com.thinkup.basead.om.o0;
import com.thinkup.basead.on.mm;
import com.thinkup.basead.on.oo;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.ErrorCode;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.api.TUBaseAdInternalAdapter;
import com.thinkup.core.api.TUBidRequestInfoListener;
import com.thinkup.core.api.TUInitMediation;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.ooo.o00;
import com.thinkup.expressad.om.o.m;
import com.thinkup.splashad.unitgroup.api.CustomSplashAdapter;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class AdxTUSplashAdapter extends CustomSplashAdapter {
    oom m;
    Map<String, Object> n;
    m0 o;

    public static /* synthetic */ int mm(AdxTUSplashAdapter adxTUSplashAdapter) {
        adxTUSplashAdapter.mDismissType = 4;
        return 4;
    }

    public static /* synthetic */ int mn(AdxTUSplashAdapter adxTUSplashAdapter) {
        adxTUSplashAdapter.mDismissType = 99;
        return 99;
    }

    public static /* synthetic */ int mo(AdxTUSplashAdapter adxTUSplashAdapter) {
        adxTUSplashAdapter.mDismissType = 3;
        return 3;
    }

    public static /* synthetic */ int n0(AdxTUSplashAdapter adxTUSplashAdapter) {
        adxTUSplashAdapter.mDismissType = 2;
        return 2;
    }

    public static /* synthetic */ int o0n(AdxTUSplashAdapter adxTUSplashAdapter) {
        adxTUSplashAdapter.mDismissType = 99;
        return 99;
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

    @Override // com.thinkup.core.api.TUBaseAdAdapter
    public Map<String, Object> getAdExtraInfoMap() {
        m0 m0Var = this.o;
        if (m0Var != null) {
            return m0Var.oo();
        }
        return null;
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public void getBidRequestInfo(Context context, Map<String, Object> map, Map<String, Object> map2, TUBidRequestInfoListener tUBidRequestInfoListener) {
        AdxTUInitManager.getInstance().o(context, map, map2, tUBidRequestInfoListener, 4);
    }

    @Override // com.thinkup.core.api.TUBaseAdInternalAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public Map<Integer, Class<? extends TUBaseAdAdapter>> getFormatAdapterMap() {
        HashMap map = new HashMap();
        map.put(3, AdxTUInterstitialAdapter.class);
        return map;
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
        oom oomVar = this.m;
        return oomVar != null ? oomVar.m : "";
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkSDKVersion() {
        return o00.o();
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public boolean initNetworkObjectByPlacementId(Context context, Map<String, Object> map, Map<String, Object> map2) {
        o(context, map, map2);
        m0 m0Var = this.o;
        if (m0Var == null) {
            return true;
        }
        m0Var.o(new n.o() { // from class: com.thinkup.network.adx.AdxTUSplashAdapter.3
            @Override // com.thinkup.basead.om.n.o
            public final void onAdCacheLoaded() {
                if (AdxTUSplashAdapter.this.getTrackingInfo() != null) {
                    AdxTUSplashAdapter.this.getTrackingInfo().mon(AdxTUSplashAdapter.this.o.om());
                }
            }
        });
        return true;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public boolean isAdReady() {
        m0 m0Var = this.o;
        boolean z = m0Var != null && m0Var.n();
        if (z && this.n == null) {
            this.n = o0.o(this.o);
        }
        return z;
    }

    @Override // com.thinkup.splashad.unitgroup.api.CustomSplashAdapter
    public boolean isSupportCustomSkipView() {
        m0 m0Var = this.o;
        return m0Var != null && m0Var.m0();
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        o(context, map, map2);
        this.o.o(new com.thinkup.basead.on.n() { // from class: com.thinkup.network.adx.AdxTUSplashAdapter.1
            @Override // com.thinkup.basead.on.n
            public final void onAdCacheLoaded() {
                AdxTUSplashAdapter adxTUSplashAdapter = AdxTUSplashAdapter.this;
                adxTUSplashAdapter.n = o0.o(adxTUSplashAdapter.o);
                if (AdxTUSplashAdapter.this.getTrackingInfo() != null) {
                    AdxTUSplashAdapter.this.getTrackingInfo().mon(AdxTUSplashAdapter.this.o.om());
                }
                if (((TUBaseAdInternalAdapter) AdxTUSplashAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) AdxTUSplashAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                }
            }

            @Override // com.thinkup.basead.on.n
            public final void onAdDataLoaded() {
                if (((TUBaseAdInternalAdapter) AdxTUSplashAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) AdxTUSplashAdapter.this).mLoadListener.onAdDataLoaded();
                }
            }

            @Override // com.thinkup.basead.on.n
            public final void onAdLoadFailed(om omVar) {
                if (((TUBaseAdInternalAdapter) AdxTUSplashAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) AdxTUSplashAdapter.this).mLoadListener.onAdLoadError(omVar.o(), omVar.m());
                }
            }
        });
    }

    @Override // com.thinkup.splashad.unitgroup.api.CustomSplashAdapter
    public void show(Activity activity, ViewGroup viewGroup) {
        if (this.o != null) {
            AdxTUInitManager.getInstance();
            AdxTUInitManager.o(getTrackingInfo(), this.m);
            m0 m0Var = this.o;
            m0Var.o(new oo(m0Var.o0(), getTrackingInfo()) { // from class: com.thinkup.network.adx.AdxTUSplashAdapter.2
                @Override // com.thinkup.basead.on.oo, com.thinkup.basead.on.o
                public final void onAdClick(mm mmVar) {
                    super.onAdClick(mmVar);
                    if (((CustomSplashAdapter) AdxTUSplashAdapter.this).mImpressionListener != null) {
                        ((CustomSplashAdapter) AdxTUSplashAdapter.this).mImpressionListener.onSplashAdClicked();
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x002b A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:4:0x0008, B:14:0x001f, B:15:0x0025, B:16:0x002b, B:17:0x0031), top: B:24:0x0008 }] */
                @Override // com.thinkup.basead.on.o
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final void onAdClosed() {
                    /*
                        r3 = this;
                        com.thinkup.network.adx.AdxTUSplashAdapter r0 = com.thinkup.network.adx.AdxTUSplashAdapter.this
                        java.util.Map r0 = r0.getAdExtraInfoMap()
                        if (r0 == 0) goto L36
                        java.lang.String r1 = "close_scene"
                        r2 = 1
                        int r0 = com.thinkup.core.api.TUInitMediation.getIntFromMap(r0, r1, r2)     // Catch: java.lang.Throwable -> L36
                        r1 = 2
                        if (r0 == r1) goto L31
                        r1 = 3
                        if (r0 == r1) goto L2b
                        r1 = 5
                        if (r0 == r1) goto L2b
                        r1 = 6
                        if (r0 == r1) goto L25
                        r1 = 10
                        if (r0 == r1) goto L2b
                        com.thinkup.network.adx.AdxTUSplashAdapter r0 = com.thinkup.network.adx.AdxTUSplashAdapter.this     // Catch: java.lang.Throwable -> L36
                        com.thinkup.network.adx.AdxTUSplashAdapter.n0(r0)     // Catch: java.lang.Throwable -> L36
                        goto L36
                    L25:
                        com.thinkup.network.adx.AdxTUSplashAdapter r0 = com.thinkup.network.adx.AdxTUSplashAdapter.this     // Catch: java.lang.Throwable -> L36
                        com.thinkup.network.adx.AdxTUSplashAdapter.mm(r0)     // Catch: java.lang.Throwable -> L36
                        goto L36
                    L2b:
                        com.thinkup.network.adx.AdxTUSplashAdapter r0 = com.thinkup.network.adx.AdxTUSplashAdapter.this     // Catch: java.lang.Throwable -> L36
                        com.thinkup.network.adx.AdxTUSplashAdapter.mn(r0)     // Catch: java.lang.Throwable -> L36
                        goto L36
                    L31:
                        com.thinkup.network.adx.AdxTUSplashAdapter r0 = com.thinkup.network.adx.AdxTUSplashAdapter.this     // Catch: java.lang.Throwable -> L36
                        com.thinkup.network.adx.AdxTUSplashAdapter.mo(r0)     // Catch: java.lang.Throwable -> L36
                    L36:
                        com.thinkup.network.adx.AdxTUSplashAdapter r0 = com.thinkup.network.adx.AdxTUSplashAdapter.this
                        com.thinkup.splashad.unitgroup.api.CustomSplashEventListener r0 = com.thinkup.network.adx.AdxTUSplashAdapter.no(r0)
                        if (r0 == 0) goto L47
                        com.thinkup.network.adx.AdxTUSplashAdapter r0 = com.thinkup.network.adx.AdxTUSplashAdapter.this
                        com.thinkup.splashad.unitgroup.api.CustomSplashEventListener r0 = com.thinkup.network.adx.AdxTUSplashAdapter.nm(r0)
                        r0.onSplashAdDismiss()
                    L47:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.thinkup.network.adx.AdxTUSplashAdapter.AnonymousClass2.onAdClosed():void");
                }

                @Override // com.thinkup.basead.on.oo, com.thinkup.basead.on.o
                public final void onAdShow(mm mmVar) {
                    super.onAdShow(mmVar);
                    if (((CustomSplashAdapter) AdxTUSplashAdapter.this).mImpressionListener != null) {
                        ((CustomSplashAdapter) AdxTUSplashAdapter.this).mImpressionListener.onSplashAdShow();
                    }
                }

                @Override // com.thinkup.basead.on.o
                public final void onDeeplinkCallback(boolean z) {
                    m0 m0Var2 = AdxTUSplashAdapter.this.o;
                    if ((m0Var2 == null || m0Var2.on()) && ((CustomSplashAdapter) AdxTUSplashAdapter.this).mImpressionListener != null) {
                        ((CustomSplashAdapter) AdxTUSplashAdapter.this).mImpressionListener.onDeeplinkCallback(z);
                    }
                }

                @Override // com.thinkup.basead.on.o
                public final void onShowFailed(om omVar) {
                    AdxTUSplashAdapter.o0n(AdxTUSplashAdapter.this);
                    if (((CustomSplashAdapter) AdxTUSplashAdapter.this).mImpressionListener != null) {
                        ((CustomSplashAdapter) AdxTUSplashAdapter.this).mImpressionListener.onSplashAdShowFail(ErrorCode.getErrorCode(ErrorCode.adShowError, omVar.o(), omVar.m()));
                        ((CustomSplashAdapter) AdxTUSplashAdapter.this).mImpressionListener.onSplashAdDismiss();
                    }
                }
            });
            if (isCustomSkipView()) {
                this.o.o();
            }
            this.o.o(viewGroup);
        }
    }

    private void o(Context context, Map<String, Object> map, Map<String, Object> map2) {
        int i;
        Object obj;
        Object obj2;
        Object obj3;
        AdxTUInitManager.getInstance().initSDK(context, map, null);
        int i2 = (!map.containsKey("orientation") || (obj3 = map.get("orientation")) == null) ? 1 : Integer.parseInt(obj3.toString());
        int i3 = (!map.containsKey(m.non0) || (obj2 = map.get(m.non0)) == null) ? 5000 : Integer.parseInt(obj2.toString()) * 1000;
        if (!map.containsKey("allows_skip") || (obj = map.get("allows_skip")) == null || (i = Integer.parseInt(obj.toString())) == 0) {
            i = 1;
        } else if (i == 1) {
            i = 0;
        }
        int intFromMap = TUInitMediation.getIntFromMap(map, "end_cls", 1);
        oom oomVar = (oom) map.get(mo.oon.o);
        this.m = oomVar;
        if (oomVar != null) {
            oomVar.oon = new HashMap<>();
            this.m.oon.put("orientation", Integer.valueOf(i2));
            this.m.oon.put(TUAdConst.KEY.AD_WIDTH, map2.get(TUAdConst.KEY.AD_WIDTH));
            this.m.oon.put(TUAdConst.KEY.AD_HEIGHT, map2.get(TUAdConst.KEY.AD_HEIGHT));
        }
        m0 m0Var = new m0(context, n.m.ADX_OFFER_REQUEST_TYPE, this.m);
        this.o = m0Var;
        m0Var.o(new o0.o().o0(i2).oo(i3).om(i).mo(intFromMap).o());
        AdxTUInitManager.getInstance();
        AdxTUInitManager.o(getTrackingInfo(), this.m);
    }
}
