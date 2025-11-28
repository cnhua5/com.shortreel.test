package com.bytedance.sdk.openadsdk.dgx.fxn;

import com.bytedance.sdk.openadsdk.core.ils;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class mvp extends com.bytedance.sdk.component.fxn.je<JSONObject, JSONObject> {
    private static final HashSet<String> fxn = new HashSet<>(Arrays.asList("popupShow", "popupDismiss", "changeCountdownStatus", "getCurrentCountdownStatus", "popupRenderDidFinish"));
    private final ils kg;

    public mvp(ils ilsVar) {
        this.kg = ilsVar;
    }

    public static void fxn(com.bytedance.sdk.component.fxn.ckl cklVar, ils ilsVar) {
        cklVar.fxn(fxn, new mvp(ilsVar));
    }

    @Override // com.bytedance.sdk.component.fxn.hm
    public JSONObject fxn(String str, JSONObject jSONObject, com.bytedance.sdk.component.fxn.rb rbVar) throws Exception {
        str.getClass();
        switch (str) {
            case "popupDismiss":
                this.kg.xdg();
                break;
            case "popupShow":
                this.kg.ckl();
                break;
            case "popupRenderDidFinish":
                this.kg.je();
                break;
            case "changeCountdownStatus":
                this.kg.dgx(jSONObject);
                break;
        }
        return null;
    }
}
