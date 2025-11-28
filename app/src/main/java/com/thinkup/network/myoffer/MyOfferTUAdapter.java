package com.thinkup.network.myoffer;

import android.content.Context;
import com.thinkup.basead.m0.oo;
import com.thinkup.basead.o0.om;
import com.thinkup.basead.on.n;
import com.thinkup.basead.on.o;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.TUBaseAdInternalAdapter;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.o0m;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.ooo.o00;
import com.thinkup.nativead.unitgroup.api.CustomNativeAdapter;
import java.util.Map;

/* loaded from: classes7.dex */
public class MyOfferTUAdapter extends CustomNativeAdapter {
    oom m;
    oo o;
    private String n = "";
    private boolean o0 = false;

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void destory() {
        oo ooVar = this.o;
        if (ooVar != null) {
            ooVar.o((o) null);
            this.o = null;
        }
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter
    public BaseAd getBaseAdObject(Context context) {
        oo ooVar = this.o;
        if (ooVar == null || !ooVar.o()) {
            return null;
        }
        return new MyOfferTUNativeAd(context, this.o);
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
            this.m = (oom) map.get(mo.oon.o);
        }
        if (map.containsKey(o0m.m)) {
            this.o0 = ((Boolean) map.get(o0m.m)).booleanValue();
        }
        this.o = new oo(context, this.m, this.n, this.o0);
        return true;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        if (map.containsKey("my_oid")) {
            this.n = map.get("my_oid").toString();
        }
        if (map.containsKey(mo.oon.o)) {
            this.m = (oom) map.get(mo.oon.o);
        }
        this.o = new oo(context, this.m, this.n, this.o0);
        final Context applicationContext = context.getApplicationContext();
        this.o.o(new n() { // from class: com.thinkup.network.myoffer.MyOfferTUAdapter.1
            @Override // com.thinkup.basead.on.n
            public final void onAdCacheLoaded() {
                if (MyOfferTUAdapter.this.getTrackingInfo() != null) {
                    MyOfferTUAdapter.this.getTrackingInfo().mon(MyOfferTUAdapter.this.o.om());
                }
                if (((TUBaseAdInternalAdapter) MyOfferTUAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) MyOfferTUAdapter.this).mLoadListener.onAdCacheLoaded(new MyOfferTUNativeAd(applicationContext, MyOfferTUAdapter.this.o));
                }
            }

            @Override // com.thinkup.basead.on.n
            public final void onAdDataLoaded() {
            }

            @Override // com.thinkup.basead.on.n
            public final void onAdLoadFailed(om omVar) {
                if (((TUBaseAdInternalAdapter) MyOfferTUAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) MyOfferTUAdapter.this).mLoadListener.onAdLoadError(omVar.o(), omVar.m());
                }
            }
        });
    }

    private void o(Context context) {
        this.o = new oo(context, this.m, this.n, this.o0);
    }
}
