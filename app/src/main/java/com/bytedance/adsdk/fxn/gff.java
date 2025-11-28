package com.bytedance.adsdk.fxn;

import com.bytedance.adsdk.ugeno.gff.fxn;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class gff implements com.bytedance.adsdk.ugeno.gff.fxn {

    public static class fxn implements fxn.InterfaceC0136fxn {
        private com.bytedance.adsdk.fxn.kg.fxn fxn;
        private String kg;

        private fxn(String str) {
            this.kg = str;
            this.fxn = com.bytedance.adsdk.fxn.kg.fxn.fxn(str);
        }

        public static fxn fxn(String str) {
            return new fxn(str);
        }

        @Override // com.bytedance.adsdk.ugeno.gff.fxn.InterfaceC0136fxn
        public Object fxn(JSONObject jSONObject) {
            com.bytedance.adsdk.fxn.kg.fxn fxnVar = this.fxn;
            if (fxnVar == null) {
                return this.kg;
            }
            Object objFxn = fxnVar.fxn(jSONObject);
            return objFxn instanceof String ? objFxn : objFxn instanceof com.bytedance.adsdk.fxn.kg.fxn.fxn ? String.valueOf(dgx.fxn((com.bytedance.adsdk.fxn.kg.fxn.fxn) objFxn)) : String.valueOf(objFxn);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.gff.fxn
    public fxn.InterfaceC0136fxn fxn(String str) {
        return fxn.fxn(str);
    }
}
