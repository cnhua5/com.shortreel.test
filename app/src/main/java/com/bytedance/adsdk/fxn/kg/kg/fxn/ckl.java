package com.bytedance.adsdk.fxn.kg.kg.fxn;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ckl implements com.bytedance.adsdk.fxn.kg.kg.fxn {
    private Number fxn;

    public ckl(String str) throws NumberFormatException {
        if (str.indexOf(46) < 0) {
            try {
                this.fxn = Integer.valueOf(str);
            } catch (NumberFormatException unused) {
                this.fxn = Long.valueOf(str);
            }
        } else {
            Float fValueOf = Float.valueOf(str);
            this.fxn = fValueOf;
            if (Float.isInfinite(fValueOf.floatValue())) {
                this.fxn = Double.valueOf(str);
            }
        }
    }

    @Override // com.bytedance.adsdk.fxn.kg.kg.fxn
    public Object fxn(Map<String, JSONObject> map) {
        return this.fxn;
    }

    @Override // com.bytedance.adsdk.fxn.kg.kg.fxn
    public String kg() {
        return this.fxn.toString();
    }

    public String toString() {
        return kg();
    }

    @Override // com.bytedance.adsdk.fxn.kg.kg.fxn
    public com.bytedance.adsdk.fxn.kg.hm.rb fxn() {
        return com.bytedance.adsdk.fxn.kg.hm.bh.NUMBER;
    }
}
