package com.bytedance.sdk.openadsdk.dgx.fxn;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.ils;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class dgx extends com.bytedance.sdk.component.fxn.hm<JSONObject, JSONObject> {
    private final ils fxn;

    public dgx(ils ilsVar) {
        this.fxn = ilsVar;
    }

    public static void fxn(com.bytedance.sdk.component.fxn.ckl cklVar, ils ilsVar) {
        cklVar.fxn("overlayRenderFinish", new dgx(ilsVar));
    }

    @Override // com.bytedance.sdk.component.fxn.hm
    @Nullable
    public JSONObject fxn(String str, @NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.fxn.rb rbVar) throws Exception {
        this.fxn.rlu();
        return null;
    }
}
