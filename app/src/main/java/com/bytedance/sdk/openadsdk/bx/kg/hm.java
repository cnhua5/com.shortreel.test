package com.bytedance.sdk.openadsdk.bx.kg;

import com.bytedance.sdk.openadsdk.bx.kg.rb;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.mvp.kg.gff;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.yws;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class hm {
    public static void fxn(final jz jzVar, final fxn fxnVar, final rb.fxn fxnVar2) {
        jzVar.hwa();
        yws.gff(new com.bytedance.sdk.component.tw.tw("mrc_report") { // from class: com.bytedance.sdk.openadsdk.bx.kg.hm.1
            @Override // java.lang.Runnable
            public void run() {
                if (jzVar.cut()) {
                    if (jzVar.obr()) {
                        com.bytedance.sdk.openadsdk.core.mvp.kg.gff.fxn(jzVar.ul(), new gff.kg("show_urls", jzVar));
                    } else {
                        com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar);
                    }
                }
                String strFxn = qhf.fxn(jzVar);
                final JSONObject jSONObject = new JSONObject();
                fxn fxnVar3 = fxnVar;
                JSONObject jSONObjectFxn = null;
                if (fxnVar3 != null) {
                    try {
                        jSONObject.put("root_view", fxn.fxn(fxnVar3));
                        rb.fxn fxnVar4 = fxnVar2;
                        if (fxnVar4 != null) {
                            int i = fxnVar4.fxn;
                            if (i != -1) {
                                jSONObject.put("dynamic_show_type", i);
                            }
                            int i2 = fxnVar2.kg;
                            if (i2 != -1) {
                                jSONObjectFxn = com.bytedance.sdk.openadsdk.hm.gff.fxn(i2 + 1);
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                final JSONObject jSONObject2 = jSONObjectFxn;
                com.bytedance.sdk.openadsdk.hm.gff.fxn(System.currentTimeMillis(), jzVar, strFxn, "mrc_show", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.bx.kg.hm.1.1
                    @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                    public JSONObject fxn() {
                        return jSONObject2;
                    }

                    @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                    public JSONObject gff() {
                        return jSONObject;
                    }
                });
            }
        });
    }
}
