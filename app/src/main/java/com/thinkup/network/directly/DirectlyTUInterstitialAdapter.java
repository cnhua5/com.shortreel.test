package com.thinkup.network.directly;

import android.app.Activity;
import android.content.Context;
import com.thinkup.basead.om.oo;
import com.thinkup.core.common.on.nn0;
import com.thinkup.core.common.on.ooo;
import com.thinkup.network.adx.AdxTUInterstitialAdapter;
import java.util.Map;

/* loaded from: classes7.dex */
public class DirectlyTUInterstitialAdapter extends AdxTUInterstitialAdapter {
    public void fixDirectlyInterstitial() {
        ooo oooVarO0;
        oo ooVar = this.m;
        if (ooVar == null || (oooVarO0 = ooVar.o0()) == null) {
            return;
        }
        oooVarO0.on(this.n);
        nn0 nn0Var = (nn0) oooVarO0;
        if (nn0Var.oom0() == 5 && this.n == 2) {
            nn0Var.oo0(3);
        }
    }

    @Override // com.thinkup.network.adx.AdxTUInterstitialAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkName() {
        return "Directly";
    }

    @Override // com.thinkup.network.adx.AdxTUInterstitialAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) throws NumberFormatException {
        Object obj;
        this.n = 2;
        if (map.containsKey("unit_type") && (obj = map.get("unit_type")) != null) {
            int i = Integer.parseInt(obj.toString());
            this.n = i;
            this.n = i != 0 ? 1 : 2;
        }
        super.loadCustomNetworkAd(context, map, map2);
    }

    @Override // com.thinkup.network.adx.AdxTUInterstitialAdapter, com.thinkup.interstitial.unitgroup.api.CustomInterstitialAdapter
    public void show(Activity activity) {
        fixDirectlyInterstitial();
        super.show(activity);
    }
}
