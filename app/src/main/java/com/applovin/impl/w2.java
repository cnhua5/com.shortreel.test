package com.applovin.impl;

import com.alex.AlexMaxConst;
import com.applovin.impl.c2;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.thinkup.core.api.TUAdConst;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class w2 extends d2 {
    public w2(com.applovin.impl.sdk.k kVar) {
        super(kVar, c2.b.MEDIATED_AD);
    }

    public void a(c2 c2Var, v2 v2Var) {
        a(c2Var, v2Var, new HashMap());
    }

    public void a(c2 c2Var, v2 v2Var, Map map) {
        a(c2Var, v2Var.getFormat(), v2Var.getAdUnitId(), v2Var, null, map);
    }

    public void a(c2 c2Var, v2 v2Var, MaxError maxError) {
        a(c2Var, v2Var.getFormat(), v2Var.getAdUnitId(), v2Var, maxError, new HashMap());
    }

    public void a(c2 c2Var, MaxAdFormat maxAdFormat, String str, MaxError maxError) {
        a(c2Var, maxAdFormat, str, null, maxError, new HashMap());
    }

    private void a(c2 c2Var, MaxAdFormat maxAdFormat, String str, v2 v2Var, MaxError maxError, Map map) {
        if (v2Var != null) {
            map.putAll(e2.a(v2Var));
        } else {
            CollectionUtils.putStringIfValid(AlexMaxConst.KEY_AD_UNIT_ID, str, map);
            CollectionUtils.putStringIfValid(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.FORMAT, maxAdFormat.getLabel(), map);
        }
        if (maxError != null) {
            map.putAll(e2.a(maxError));
        }
        d(c2Var, map);
    }
}
