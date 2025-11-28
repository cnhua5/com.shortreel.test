package com.bytedance.adsdk.fxn.kg.kg.fxn;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class hm extends rmu {
    public hm() {
        super(com.bytedance.adsdk.fxn.kg.hm.gff.EQ);
    }

    @Override // com.bytedance.adsdk.fxn.kg.kg.fxn
    public Object fxn(Map<String, JSONObject> map) {
        Object objFxn = this.fxn.fxn(map);
        Object objFxn2 = this.kg.fxn(map);
        return (objFxn == null && objFxn2 == null) ? Boolean.TRUE : (objFxn != null || objFxn2 == null) ? (objFxn == null || objFxn2 != null) ? ((objFxn instanceof Number) && (objFxn2 instanceof Number)) ? Boolean.valueOf(com.bytedance.adsdk.fxn.kg.rb.fxn.kg.fxn((Number) objFxn, (Number) objFxn2)) : Boolean.valueOf(objFxn.equals(objFxn2)) : Boolean.FALSE : Boolean.FALSE;
    }
}
