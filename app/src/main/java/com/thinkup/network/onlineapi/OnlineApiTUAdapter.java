package com.thinkup.network.onlineapi;

import android.content.Context;
import com.thinkup.basead.om.n;
import com.thinkup.basead.om.o;
import com.thinkup.basead.om.om;
import com.thinkup.basead.on.o0;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.api.TUBaseAdInternalAdapter;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.on.oom;
import com.thinkup.nativead.unitgroup.api.CustomNativeAdapter;
import java.util.Map;

/* loaded from: classes7.dex */
public class OnlineApiTUAdapter extends CustomNativeAdapter {
    oom m;
    String n;
    om o;

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void destory() {
        if (this.o != null) {
            this.o = null;
        }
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
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        int i;
        int i2;
        this.n = map.get("unit_id") != null ? map.get("unit_id").toString() : "";
        oom oomVar = (oom) map.get(mo.oon.o);
        this.m = oomVar;
        this.o = new om(context, n.m.ONLINE_API_OFFER_REQUEST_TYPE, oomVar, false);
        int iMin = -1;
        if (map2 != null) {
            try {
                i = Integer.parseInt(map2.get(TUAdConst.KEY.AD_WIDTH).toString());
            } catch (Throwable unused) {
                i = -1;
            }
            try {
                iMin = Integer.parseInt(map2.get(TUAdConst.KEY.AD_HEIGHT).toString());
            } catch (Throwable unused2) {
            }
            i2 = iMin;
            iMin = i;
        } else {
            i2 = -1;
        }
        final int i3 = context.getResources().getDisplayMetrics().widthPixels;
        final int i4 = context.getResources().getDisplayMetrics().heightPixels;
        if (iMin <= 0) {
            iMin = Math.min(i3, i4);
        }
        if (i2 <= 0) {
            i2 = (iMin * 3) / 4;
        }
        if (iMin <= i3) {
            i3 = iMin;
        }
        if (i2 <= i4) {
            i4 = i2;
        }
        final Context applicationContext = context.getApplicationContext();
        this.o.o(new o0() { // from class: com.thinkup.network.onlineapi.OnlineApiTUAdapter.1
            @Override // com.thinkup.basead.on.o0
            public final void onNativeAdLoadError(com.thinkup.basead.o0.om omVar) {
                if (((TUBaseAdInternalAdapter) OnlineApiTUAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) OnlineApiTUAdapter.this).mLoadListener.onAdLoadError(omVar.o(), omVar.m());
                }
            }

            @Override // com.thinkup.basead.on.o0
            public final void onNativeAdLoaded(o... oVarArr) {
                OnlineApiTUNativeAd[] onlineApiTUNativeAdArr = new OnlineApiTUNativeAd[oVarArr.length];
                for (int i5 = 0; i5 < oVarArr.length; i5++) {
                    oVarArr[i5].o(i3, i4);
                    onlineApiTUNativeAdArr[i5] = new OnlineApiTUNativeAd(applicationContext, oVarArr[i5]);
                }
                if (((TUBaseAdInternalAdapter) OnlineApiTUAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) OnlineApiTUAdapter.this).mLoadListener.onAdCacheLoaded(onlineApiTUNativeAdArr);
                }
            }
        });
    }

    private void o(Context context, Map<String, Object> map) {
        this.n = map.get("unit_id") != null ? map.get("unit_id").toString() : "";
        oom oomVar = (oom) map.get(mo.oon.o);
        this.m = oomVar;
        this.o = new om(context, n.m.ONLINE_API_OFFER_REQUEST_TYPE, oomVar, false);
    }
}
