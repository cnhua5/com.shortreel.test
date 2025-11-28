package com.bytedance.sdk.openadsdk.dgx.fxn;

import androidx.annotation.NonNull;
import com.bytedance.sdk.component.fxn.gff;
import com.bytedance.sdk.openadsdk.core.ils;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class kg extends com.bytedance.sdk.component.fxn.gff<JSONObject, JSONObject> {
    private final WeakReference<ils> fxn;

    public kg(ils ilsVar) {
        this.fxn = new WeakReference<>(ilsVar);
    }

    public static void fxn(com.bytedance.sdk.component.fxn.ckl cklVar, final ils ilsVar) {
        cklVar.fxn("interstitial_webview_close", new gff.kg() { // from class: com.bytedance.sdk.openadsdk.dgx.fxn.kg.1
            @Override // com.bytedance.sdk.component.fxn.gff.kg
            public com.bytedance.sdk.component.fxn.gff fxn() {
                return new kg(ilsVar);
            }
        });
    }

    @Override // com.bytedance.sdk.component.fxn.gff
    public void fxn(@NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.fxn.rb rbVar) throws Exception {
        com.bytedance.sdk.openadsdk.core.jq.kg().rmu();
        ils ilsVar = this.fxn.get();
        if (ilsVar == null) {
            gff();
        } else {
            ilsVar.tw();
        }
    }
}
