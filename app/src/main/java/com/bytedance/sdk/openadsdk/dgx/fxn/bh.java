package com.bytedance.sdk.openadsdk.dgx.fxn;

import com.bytedance.sdk.openadsdk.core.ils;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.ss.ttvideoengine.log.VideoEventOneOutSync;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class bh extends com.bytedance.sdk.component.fxn.hm<JSONObject, JSONObject> {
    private final WeakReference<ils> fxn;

    public bh(ils ilsVar) {
        this.fxn = new WeakReference<>(ilsVar);
    }

    public static void fxn(com.bytedance.sdk.component.fxn.ckl cklVar, ils ilsVar) {
        cklVar.fxn("interactiveFinish", new bh(ilsVar));
    }

    @Override // com.bytedance.sdk.component.fxn.hm
    public JSONObject fxn(String str, JSONObject jSONObject, com.bytedance.sdk.component.fxn.rb rbVar) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        WeakReference<ils> weakReference = this.fxn;
        if (weakReference != null && weakReference.get() != null) {
            ils ilsVar = this.fxn.get();
            jz jzVarHm = ilsVar.hm();
            try {
                boolean z = true;
                int i = 0;
                if (jSONObject.optInt(VideoEventOneOutSync.END_TYPE_FINISH, 1) != 1) {
                    z = false;
                }
                int iOptInt = jSONObject.optInt("reduce_duration", -1);
                int iLmy = jzVarHm != null ? jzVarHm.lmy() : 0;
                if (iOptInt >= 0 && iLmy >= 0) {
                    iOptInt = Math.min(iOptInt, iLmy);
                } else if (iOptInt < 0) {
                    iOptInt = iLmy >= 0 ? iLmy : 0;
                }
                if (z) {
                    ilsVar.gff(iOptInt);
                } else {
                    i = -1;
                }
                jSONObject2.put("code", i);
                jSONObject2.put("reduce_duration", iOptInt);
                return jSONObject2;
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.dx.gff("InteractiveFinishMethod", e.getMessage());
            }
        }
        return jSONObject2;
    }
}
