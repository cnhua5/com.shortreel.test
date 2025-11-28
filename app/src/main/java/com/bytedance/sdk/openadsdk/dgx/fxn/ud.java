package com.bytedance.sdk.openadsdk.dgx.fxn;

import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.ij;
import com.bytedance.sdk.openadsdk.core.ils;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.utils.yws;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ud extends com.bytedance.sdk.component.fxn.hm<JSONObject, JSONObject> {
    private com.bytedance.sdk.component.jq.bh fxn;
    private jz gff;
    private String hm;
    private ils kg;

    public ud(com.bytedance.sdk.component.jq.bh bhVar, String str, ils ilsVar, jz jzVar) {
        this.fxn = bhVar;
        this.hm = str;
        this.kg = ilsVar;
        this.gff = jzVar;
    }

    public static void fxn(com.bytedance.sdk.component.fxn.ckl cklVar, com.bytedance.sdk.component.jq.bh bhVar, ils ilsVar, jz jzVar) {
        cklVar.fxn("closeWebview", new ud(bhVar, "closeWebview", ilsVar, jzVar));
        cklVar.fxn("makeVisible", new ud(bhVar, "makeVisible", ilsVar, jzVar));
        cklVar.fxn("getCurrentVisibleState", new ud(bhVar, "getCurrentVisibleState", ilsVar, jzVar));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.bytedance.sdk.component.fxn.hm
    public JSONObject fxn(String str, JSONObject jSONObject, com.bytedance.sdk.component.fxn.rb rbVar) throws Exception {
        JSONObject jSONObject2;
        jSONObject2 = new JSONObject();
        String str2 = this.hm;
        str2.getClass();
        switch (str2) {
            case "getCurrentVisibleState":
                jz jzVar = this.gff;
                if (jzVar != null) {
                    jSONObject2.put("visibleState", !ij.fxn(this.fxn, 20, jzVar.va(), false) ? 1 : 0);
                }
                return jSONObject2;
            case "closeWebview":
                yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dgx.fxn.ud.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (ud.this.fxn != null) {
                            ud.this.fxn.setVisibility(8);
                            ViewGroup viewGroup = (ViewGroup) ud.this.fxn.getParent();
                            if (viewGroup != null) {
                                viewGroup.removeView(ud.this.fxn);
                            }
                        }
                    }
                });
                jSONObject2.put("success", true);
                return jSONObject2;
            case "makeVisible":
                if (this.fxn != null) {
                    jSONObject2.put("success", true);
                    yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.dgx.fxn.ud.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (ud.this.fxn != null) {
                                ud.this.fxn.setVisibility(0);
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
