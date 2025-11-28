package com.bytedance.adsdk.fxn.kg.kg.fxn;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class rb extends rmu {
    public rb() {
        super(com.bytedance.adsdk.fxn.kg.hm.gff.GT_EQ);
    }

    @Override // com.bytedance.adsdk.fxn.kg.kg.fxn
    public Object fxn(Map<String, JSONObject> map) {
        Object objFxn;
        if (this.fxn.fxn(map) == null || (objFxn = this.kg.fxn(map)) == null) {
            return null;
        }
        return Boolean.valueOf(!((Boolean) com.bytedance.adsdk.fxn.kg.rb.fxn.hm.fxn(r0, (Number) objFxn)).booleanValue());
    }
}
