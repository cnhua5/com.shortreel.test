package com.thinkup.network.adx;

import android.content.Context;
import android.view.View;
import com.thinkup.banner.unitgroup.api.CustomBannerAdapter;
import com.thinkup.banner.unitgroup.api.CustomBannerEventListener;
import com.thinkup.basead.o0;
import com.thinkup.basead.o0.om;
import com.thinkup.basead.om.m;
import com.thinkup.basead.om.n;
import com.thinkup.basead.on.mm;
import com.thinkup.basead.on.o;
import com.thinkup.basead.on.oo;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.TUBaseAdInternalAdapter;
import com.thinkup.core.api.TUBidRequestInfoListener;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.ooo.o00;
import java.util.Map;

/* loaded from: classes7.dex */
public class AdxTUBannerAdapter extends CustomBannerAdapter {
    Map<String, Object> m;
    private m n;
    oom o;
    private View o0;

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void destory() {
        this.o0 = null;
        m mVar = this.n;
        if (mVar != null) {
            mVar.o((o) null);
            this.n.m();
            this.n = null;
        }
    }

    @Override // com.thinkup.banner.unitgroup.api.CustomBannerAdapter
    public View getBannerView() {
        m mVar = this.n;
        if (mVar != null && this.m == null) {
            this.m = o0.o(mVar);
        }
        return this.o0;
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public void getBidRequestInfo(Context context, Map<String, Object> map, Map<String, Object> map2, TUBidRequestInfoListener tUBidRequestInfoListener) {
        AdxTUInitManager.getInstance().o(context, map, map2, tUBidRequestInfoListener, 2);
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        return this.m;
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
        o(context, map, map2);
        m mVar = this.n;
        if (mVar == null) {
            return true;
        }
        mVar.o(new n.o() { // from class: com.thinkup.network.adx.AdxTUBannerAdapter.2
            @Override // com.thinkup.basead.om.n.o
            public final void onAdCacheLoaded() {
                if (AdxTUBannerAdapter.this.getTrackingInfo() != null) {
                    AdxTUBannerAdapter.this.getTrackingInfo().mon(AdxTUBannerAdapter.this.n.om());
                }
                AdxTUInitManager.getInstance();
                AdxTUInitManager.o(AdxTUBannerAdapter.this.getTrackingInfo(), AdxTUBannerAdapter.this.o);
                AdxTUBannerAdapter.this.n.o(new oo(AdxTUBannerAdapter.this.n.o0(), AdxTUBannerAdapter.this.getTrackingInfo()) { // from class: com.thinkup.network.adx.AdxTUBannerAdapter.2.1
                    @Override // com.thinkup.basead.on.oo, com.thinkup.basead.on.o
                    public final void onAdClick(mm mmVar) {
                        super.onAdClick(mmVar);
                        CustomBannerEventListener customBannerEventListener = AdxTUBannerAdapter.this.mImpressionEventListener;
                        if (customBannerEventListener != null) {
                            customBannerEventListener.onBannerAdClicked();
                        }
                    }

                    @Override // com.thinkup.basead.on.o
                    public final void onAdClosed() {
                        CustomBannerEventListener customBannerEventListener = AdxTUBannerAdapter.this.mImpressionEventListener;
                        if (customBannerEventListener != null) {
                            customBannerEventListener.onBannerAdClose();
                        }
                    }

                    @Override // com.thinkup.basead.on.oo, com.thinkup.basead.on.o
                    public final void onAdShow(mm mmVar) {
                        super.onAdShow(mmVar);
                        CustomBannerEventListener customBannerEventListener = AdxTUBannerAdapter.this.mImpressionEventListener;
                        if (customBannerEventListener != null) {
                            customBannerEventListener.onBannerAdShow();
                        }
                    }

                    @Override // com.thinkup.basead.on.o
                    public final void onDeeplinkCallback(boolean z) {
                        CustomBannerEventListener customBannerEventListener;
                        if ((AdxTUBannerAdapter.this.n == null || AdxTUBannerAdapter.this.n.on()) && (customBannerEventListener = AdxTUBannerAdapter.this.mImpressionEventListener) != null) {
                            customBannerEventListener.onDeeplinkCallback(z);
                        }
                    }

                    @Override // com.thinkup.basead.on.o
                    public final void onShowFailed(om omVar) {
                    }
                });
                AdxTUBannerAdapter.this.postOnMainThread(new Runnable() { // from class: com.thinkup.network.adx.AdxTUBannerAdapter.2.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        AdxTUBannerAdapter adxTUBannerAdapter = AdxTUBannerAdapter.this;
                        adxTUBannerAdapter.o0 = adxTUBannerAdapter.n.o();
                    }
                });
            }
        });
        return true;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        o(context, map, map2);
        this.n.o(new com.thinkup.basead.on.n() { // from class: com.thinkup.network.adx.AdxTUBannerAdapter.1
            @Override // com.thinkup.basead.on.n
            public final void onAdCacheLoaded() {
                if (AdxTUBannerAdapter.this.n == null || ((TUBaseAdInternalAdapter) AdxTUBannerAdapter.this).mLoadListener == null) {
                    return;
                }
                AdxTUBannerAdapter adxTUBannerAdapter = AdxTUBannerAdapter.this;
                adxTUBannerAdapter.m = o0.o(adxTUBannerAdapter.n);
                AdxTUInitManager.getInstance();
                AdxTUInitManager.o(AdxTUBannerAdapter.this.getTrackingInfo(), AdxTUBannerAdapter.this.o);
                AdxTUBannerAdapter.this.n.o(new oo(AdxTUBannerAdapter.this.n.o0(), AdxTUBannerAdapter.this.getTrackingInfo()) { // from class: com.thinkup.network.adx.AdxTUBannerAdapter.1.1
                    @Override // com.thinkup.basead.on.oo, com.thinkup.basead.on.o
                    public final void onAdClick(mm mmVar) {
                        super.onAdClick(mmVar);
                        CustomBannerEventListener customBannerEventListener = AdxTUBannerAdapter.this.mImpressionEventListener;
                        if (customBannerEventListener != null) {
                            customBannerEventListener.onBannerAdClicked();
                        }
                    }

                    @Override // com.thinkup.basead.on.o
                    public final void onAdClosed() {
                        CustomBannerEventListener customBannerEventListener = AdxTUBannerAdapter.this.mImpressionEventListener;
                        if (customBannerEventListener != null) {
                            customBannerEventListener.onBannerAdClose();
                        }
                    }

                    @Override // com.thinkup.basead.on.oo, com.thinkup.basead.on.o
                    public final void onAdShow(mm mmVar) {
                        super.onAdShow(mmVar);
                        CustomBannerEventListener customBannerEventListener = AdxTUBannerAdapter.this.mImpressionEventListener;
                        if (customBannerEventListener != null) {
                            customBannerEventListener.onBannerAdShow();
                        }
                    }

                    @Override // com.thinkup.basead.on.o
                    public final void onDeeplinkCallback(boolean z) {
                        CustomBannerEventListener customBannerEventListener;
                        if ((AdxTUBannerAdapter.this.n == null || AdxTUBannerAdapter.this.n.on()) && (customBannerEventListener = AdxTUBannerAdapter.this.mImpressionEventListener) != null) {
                            customBannerEventListener.onDeeplinkCallback(z);
                        }
                    }

                    @Override // com.thinkup.basead.on.o
                    public final void onShowFailed(om omVar) {
                    }
                });
                if (AdxTUBannerAdapter.this.getTrackingInfo() != null) {
                    AdxTUBannerAdapter.this.getTrackingInfo().mon(AdxTUBannerAdapter.this.n.om());
                }
                AdxTUBannerAdapter adxTUBannerAdapter2 = AdxTUBannerAdapter.this;
                adxTUBannerAdapter2.o0 = adxTUBannerAdapter2.n.o();
                if (AdxTUBannerAdapter.this.o0 != null) {
                    ((TUBaseAdInternalAdapter) AdxTUBannerAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                } else {
                    ((TUBaseAdInternalAdapter) AdxTUBannerAdapter.this).mLoadListener.onAdLoadError("", "Adx bannerView = null");
                }
            }

            @Override // com.thinkup.basead.on.n
            public final void onAdDataLoaded() {
                if (((TUBaseAdInternalAdapter) AdxTUBannerAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) AdxTUBannerAdapter.this).mLoadListener.onAdDataLoaded();
                }
            }

            @Override // com.thinkup.basead.on.n
            public final void onAdLoadFailed(om omVar) {
                if (((TUBaseAdInternalAdapter) AdxTUBannerAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) AdxTUBannerAdapter.this).mLoadListener.onAdLoadError(omVar.o(), omVar.m());
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void o(android.content.Context r7, java.util.Map<java.lang.String, java.lang.Object> r8, java.util.Map<java.lang.String, java.lang.Object> r9) {
        /*
            r6 = this;
            com.thinkup.network.adx.AdxTUInitManager r0 = com.thinkup.network.adx.AdxTUInitManager.getInstance()
            r1 = 0
            r0.initSDK(r7, r8, r1)
            java.lang.String r0 = "close_button"
            boolean r1 = r8.containsKey(r0)
            r2 = 0
            if (r1 == 0) goto L20
            java.lang.Object r0 = r8.get(r0)
            if (r0 == 0) goto L20
            java.lang.String r0 = r0.toString()
            int r0 = java.lang.Integer.parseInt(r0)
            goto L21
        L20:
            r0 = r2
        L21:
            java.lang.String r1 = "size"
            boolean r3 = r8.containsKey(r1)
            if (r3 == 0) goto L34
            java.lang.Object r1 = r8.get(r1)
            if (r1 == 0) goto L34
            java.lang.String r1 = r1.toString()
            goto L36
        L34:
            java.lang.String r1 = "320x50"
        L36:
            if (r9 == 0) goto L70
            java.lang.String r3 = "key_width"
            boolean r4 = r9.containsKey(r3)
            if (r4 == 0) goto L52
            java.lang.Object r3 = r9.get(r3)
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L4e
            double r3 = java.lang.Double.parseDouble(r3)     // Catch: java.lang.Throwable -> L4e
            int r3 = (int) r3
            goto L53
        L4e:
            r3 = move-exception
            r3.printStackTrace()
        L52:
            r3 = r2
        L53:
            java.lang.String r4 = "key_height"
            boolean r5 = r9.containsKey(r4)
            if (r5 == 0) goto L68
            java.lang.Object r9 = r9.get(r4)
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Throwable -> L6b
            double r4 = java.lang.Double.parseDouble(r9)     // Catch: java.lang.Throwable -> L6b
            int r2 = (int) r4
        L68:
            r9 = r2
            r2 = r3
            goto L71
        L6b:
            r9 = move-exception
            r9.printStackTrace()
            goto L68
        L70:
            r9 = r2
        L71:
            java.lang.String r3 = "basead_params"
            java.lang.Object r8 = r8.get(r3)
            com.thinkup.core.common.on.oom r8 = (com.thinkup.core.common.on.oom) r8
            r6.o = r8
            com.thinkup.basead.om.m r3 = new com.thinkup.basead.om.m
            com.thinkup.basead.om.n$m r4 = com.thinkup.basead.om.n.m.ADX_OFFER_REQUEST_TYPE
            r3.<init>(r7, r4, r8)
            r6.n = r3
            com.thinkup.basead.om.o0$o r7 = new com.thinkup.basead.om.o0$o
            r7.<init>()
            com.thinkup.basead.om.o0$o r7 = r7.n(r0)
            com.thinkup.basead.om.o0$o r7 = r7.m(r1)
            com.thinkup.basead.om.o0$o r7 = r7.on(r2)
            com.thinkup.basead.om.o0$o r7 = r7.m0(r9)
            com.thinkup.basead.om.o0 r7 = r7.o()
            r3.o(r7)
            com.thinkup.network.adx.AdxTUInitManager.getInstance()
            com.thinkup.core.common.on.n0 r7 = r6.getTrackingInfo()
            com.thinkup.core.common.on.oom r8 = r6.o
            com.thinkup.network.adx.AdxTUInitManager.o(r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.network.adx.AdxTUBannerAdapter.o(android.content.Context, java.util.Map, java.util.Map):void");
    }
}
