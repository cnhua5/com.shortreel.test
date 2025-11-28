package com.bytedance.sdk.openadsdk.hm.fxn;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class rlu implements com.bytedance.sdk.openadsdk.ckl.kg {
    private final com.bytedance.sdk.component.bh.fxn.bh.hm fxn;
    private final boolean kg;

    public rlu(boolean z, com.bytedance.sdk.component.bh.fxn.bh.hm hmVar) {
        this.fxn = hmVar;
        this.kg = z;
    }

    @Override // com.bytedance.sdk.openadsdk.ckl.kg
    @Nullable
    public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
        if (this.fxn == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", this.kg);
        jSONObject.put("url", this.fxn.kg());
        int iHm = this.fxn.hm();
        if (iHm <= 0) {
            iHm = 0;
        }
        jSONObject.put("retry_times", iHm);
        jSONObject.put("ad_id", this.fxn.bh());
        jSONObject.put("track_type", this.fxn.rb());
        jSONObject.put("upload_scene", this.kg ? this.fxn.hie() ? 3 : this.fxn.hm() <= 0 ? 1 : 2 : 4);
        String strSg = this.fxn.sg();
        if (!TextUtils.isEmpty(strSg)) {
            JSONArray jSONArray = new JSONArray();
            for (String str : strSg.split(",")) {
                jSONArray.put(str);
            }
            jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, jSONArray);
        }
        String strJq = this.fxn.jq();
        if (!TextUtils.isEmpty(strJq)) {
            JSONArray jSONArray2 = new JSONArray();
            for (String str2 : strJq.split(",")) {
                jSONArray2.put(str2);
            }
            jSONObject.put("error_msg", jSONArray2);
        }
        return com.bytedance.sdk.openadsdk.ckl.fxn.hm.kg().fxn("track_link_result").kg(jSONObject.toString());
    }
}
