package com.bytedance.adsdk.fxn.kg.kg.fxn;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class je extends rmu {
    private static final ThreadLocal<StringBuilder> hm = new ThreadLocal<StringBuilder>() { // from class: com.bytedance.adsdk.fxn.kg.kg.fxn.je.1
        @Override // java.lang.ThreadLocal
        /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
        public StringBuilder initialValue() {
            return new StringBuilder();
        }
    };

    public je() {
        super(com.bytedance.adsdk.fxn.kg.hm.gff.PLUS);
    }

    @Override // com.bytedance.adsdk.fxn.kg.kg.fxn
    public Object fxn(Map<String, JSONObject> map) {
        Object objFxn;
        Object objFxn2 = this.fxn.fxn(map);
        if (objFxn2 == null || (objFxn = this.kg.fxn(map)) == null) {
            return null;
        }
        if (!(objFxn2 instanceof String) && !(objFxn instanceof String)) {
            return com.bytedance.adsdk.fxn.kg.rb.fxn.tw.fxn((Number) objFxn2, (Number) objFxn);
        }
        StringBuilder sb = hm.get();
        sb.append(objFxn2);
        sb.append(objFxn);
        String string = sb.toString();
        sb.setLength(0);
        return string;
    }
}
