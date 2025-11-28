package com.bytedance.sdk.openadsdk.dgx.fxn;

import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.ij;
import com.bytedance.sdk.openadsdk.core.ils;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.utils.yws;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class dx extends com.bytedance.sdk.component.fxn.je<JSONObject, JSONObject> {
    public static final HashSet<String> fxn = new HashSet<>(Arrays.asList("closeWebview", "makeVisible", "getCurrentVisibleState"));
    private ils gff;
    private jz hm;
    private com.bytedance.sdk.component.jq.bh kg;

    public dx(com.bytedance.sdk.component.jq.bh bhVar, ils ilsVar, jz jzVar) {
        this.kg = bhVar;
        this.gff = ilsVar;
        this.hm = jzVar;
    }

    public static void fxn(com.bytedance.sdk.component.fxn.ckl cklVar, com.bytedance.sdk.component.jq.bh bhVar, ils ilsVar, jz jzVar) {
        cklVar.fxn(fxn, new dx(bhVar, ilsVar, jzVar));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.bytedance.sdk.component.fxn.hm
    public JSONObject fxn(String str, JSONObject jSONObject, com.bytedance.sdk.component.fxn.rb rbVar) throws Exception {
        JSONObject jSONObject2;
        jSONObject2 = new JSONObject();
        str.getClass();
        switch (str) {
            case "getCurrentVisibleState":
                jz jzVar = this.hm;
                if (jzVar != null) {
                    jSONObject2.put("visibleState", !ij.fxn(this.kg, 20, jzVar.va(), false) ? 1 : 0);
                }
                return jSONObject2;
            case "closeWebview":
                yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dgx.fxn.dx.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (dx.this.kg != null) {
                            dx.this.kg.setVisibility(8);
                            ViewGroup viewGroup = (ViewGroup) dx.this.kg.getParent();
                            if (viewGroup != null) {
                                viewGroup.removeView(dx.this.kg);
                            }
                        }
                    }
                });
                jSONObject2.put("success", true);
                return jSONObject2;
            case "makeVisible":
                if (this.kg != null) {
                    jSONObject2.put("success", true);
                    yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dgx.fxn.dx.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (dx.this.kg != null) {
                                dx.this.kg.setVisibility(0);
                            }
                        }
                    });
                    return jSONObject2;
                }
                jSONObject2.put("success", false);
                return jSONObject2;
            default:
                return jSONObject2;
        }
    }
}
