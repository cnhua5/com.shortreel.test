package com.applovin.impl;

import com.alex.AlexMaxConst;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.thinkup.core.api.TUAdConst;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class r6 extends s6 {
    private final z2 g;

    public r6(z2 z2Var, com.applovin.impl.sdk.k kVar) {
        super("TaskValidateMaxReward", kVar);
        this.g = z2Var;
    }

    @Override // com.applovin.impl.o6
    public void a(JSONObject jSONObject) throws JSONException {
        JsonUtils.putString(jSONObject, AlexMaxConst.KEY_AD_UNIT_ID, this.g.getAdUnitId());
        JsonUtils.putString(jSONObject, AlexMaxConst.KEY_PLACEMENT, this.g.getPlacement());
        JsonUtils.putString(jSONObject, "custom_data", this.g.e());
        JsonUtils.putString(jSONObject, TUAdConst.NETWORK_REQUEST_PARAMS_KEY.FORMAT, this.g.getFormat().getLabel());
        String strM0 = this.g.m0();
        if (!StringUtils.isValidString(strM0)) {
            strM0 = "NO_MCODE";
        }
        JsonUtils.putString(jSONObject, "mcode", strM0);
        String strC = this.g.C();
        if (!StringUtils.isValidString(strC)) {
            strC = "NO_BCODE";
        }
        JsonUtils.putString(jSONObject, "bcode", strC);
    }

    @Override // com.applovin.impl.o6
    public String f() {
        return "2.0/mvr";
    }

    @Override // com.applovin.impl.s6
    public boolean h() {
        return this.g.q0();
    }

    @Override // com.applovin.impl.s6
    public void a(l4 l4Var) {
        this.g.a(l4Var);
    }

    @Override // com.applovin.impl.o6
    public void a(int i) {
        String str;
        super.a(i);
        if (i >= 400 && i < 500) {
            str = "rejected";
        } else {
            str = IVideoEventLogger.FEATURE_KEY_NETWORK_TIMEOUT;
        }
        this.g.a(l4.a(str));
        this.a.P().a(c2.h0, this.g, CollectionUtils.hashMap("error_message", str));
    }
}
