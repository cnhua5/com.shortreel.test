package com.bytedance.sdk.component.adexpress.dynamic.rb;

import com.bytedance.sdk.component.adexpress.kg.rlu;
import com.thinkup.expressad.foundation.o0.oo0;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class sg implements tw {
    private com.bytedance.sdk.component.adexpress.dynamic.bh.kg fxn;

    /* JADX INFO: Access modifiers changed from: private */
    public void kg(rlu rluVar) {
        try {
            JSONObject jSONObjectGff = rluVar.gff();
            JSONObject jSONObject = new JSONObject(jSONObjectGff.optString("template_Plugin"));
            JSONObject jSONObjectOptJSONObject = jSONObjectGff.optJSONObject(oo0.oo0m);
            com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVarFxn = new bh(jSONObject, jSONObjectOptJSONObject, jSONObjectGff.optJSONObject("AdSize"), new JSONObject(jSONObjectGff.optString("diff_template_Plugin"))).fxn(rluVar.kg(), rluVar.hie(), jSONObjectOptJSONObject.optDouble("score_exact_i18n"), jSONObjectOptJSONObject.optString("comment_num_i18n"), rluVar);
            try {
                JSONObject jSONObject2 = new JSONObject(jSONObjectOptJSONObject.optString("dynamic_creative"));
                twVarFxn.fxn(jSONObject2.optString("color"));
                twVarFxn.fxn(jSONObject2.optJSONArray("material_center"));
            } catch (Throwable unused) {
            }
            this.fxn.fxn(twVarFxn);
        } catch (Exception unused2) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.rb.tw
    public void fxn(com.bytedance.sdk.component.adexpress.dynamic.bh.kg kgVar) {
        this.fxn = kgVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.rb.tw
    public void fxn(final rlu rluVar) {
        if (rluVar.mvp() == 1) {
            kg(rluVar);
        } else {
            com.bytedance.sdk.component.adexpress.hm.hm.fxn(new com.bytedance.sdk.component.tw.tw("dynamicparse") { // from class: com.bytedance.sdk.component.adexpress.dynamic.rb.sg.1
                @Override // java.lang.Runnable
                public void run() {
                    sg.this.kg(rluVar);
                }
            }, 5);
        }
    }
}
