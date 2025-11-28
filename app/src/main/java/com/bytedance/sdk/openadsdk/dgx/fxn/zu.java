package com.bytedance.sdk.openadsdk.dgx.fxn;

import com.bytedance.sdk.component.fxn.gff;
import com.bytedance.sdk.openadsdk.core.ils;
import com.bytedance.sdk.openadsdk.core.model.jz;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class zu extends com.bytedance.sdk.component.fxn.gff<JSONObject, JSONObject> {
    private WeakReference<ils> fxn;
    private long gff;
    private HashSet<Integer> hm = new HashSet<>();
    private jz kg;

    public zu(ils ilsVar, jz jzVar) {
        this.fxn = new WeakReference<>(ilsVar);
        this.kg = jzVar;
    }

    public static void fxn(com.bytedance.sdk.component.fxn.ckl cklVar, final ils ilsVar, final jz jzVar) {
        cklVar.fxn("requestDelayCallback", new gff.kg() { // from class: com.bytedance.sdk.openadsdk.dgx.fxn.zu.1
            @Override // com.bytedance.sdk.component.fxn.gff.kg
            public com.bytedance.sdk.component.fxn.gff fxn() {
                return new zu(ilsVar, jzVar);
            }
        });
    }

    @Override // com.bytedance.sdk.component.fxn.gff
    public void fxn(JSONObject jSONObject, com.bytedance.sdk.component.fxn.rb rbVar) throws Exception {
        ils ilsVar = this.fxn.get();
        if (ilsVar != null && jSONObject != null) {
            ilsVar.fxn(new com.bytedance.sdk.openadsdk.mvp.kg() { // from class: com.bytedance.sdk.openadsdk.dgx.fxn.zu.2
                @Override // com.bytedance.sdk.openadsdk.mvp.kg
                public void fxn(int i) {
                    zu.this.hm.add(Integer.valueOf(i));
                    if (zu.this.hm.size() >= zu.this.gff) {
                        try {
                            zu.this.fxn((zu) new JSONObject());
                            zu.this.hm.clear();
                        } catch (Exception e) {
                            e.getMessage();
                        }
                    }
                }
            });
            if (jSONObject.optInt("delay", -1) < 0) {
                return;
            }
            this.gff = r2 / 1000;
            return;
        }
        gff();
    }
}
