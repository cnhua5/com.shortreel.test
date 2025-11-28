package com.bytedance.sdk.openadsdk.dgx.fxn;

import androidx.annotation.NonNull;
import com.bytedance.sdk.component.fxn.gff;
import com.bytedance.sdk.openadsdk.core.ils;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class fxn extends com.bytedance.sdk.component.fxn.gff<JSONObject, JSONObject> {
    private final WeakReference<ils> fxn;

    public fxn(ils ilsVar) {
        this.fxn = new WeakReference<>(ilsVar);
    }

    public static void fxn(com.bytedance.sdk.component.fxn.ckl cklVar, final ils ilsVar) {
        cklVar.fxn("getNetworkData", new gff.kg() { // from class: com.bytedance.sdk.openadsdk.dgx.fxn.fxn.1
            @Override // com.bytedance.sdk.component.fxn.gff.kg
            public com.bytedance.sdk.component.fxn.gff fxn() {
                return new fxn(ilsVar);
            }
        });
    }

    @Override // com.bytedance.sdk.component.fxn.gff
    public void fxn(@NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.fxn.rb rbVar) throws Exception {
        ils ilsVar = this.fxn.get();
        if (ilsVar == null) {
            gff();
        } else {
            ilsVar.fxn(jSONObject, new com.bytedance.sdk.openadsdk.mvp.hm() { // from class: com.bytedance.sdk.openadsdk.dgx.fxn.fxn.2
                @Override // com.bytedance.sdk.openadsdk.mvp.hm
                public void fxn(boolean z, com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        if (!z) {
                            fxn.this.fxn((fxn) jSONObject2);
                        } else {
                            jSONObject2.put("creatives", ils.fxn(fxnVar));
                            fxn.this.fxn((fxn) jSONObject2);
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }
}
