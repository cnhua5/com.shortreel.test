package com.bytedance.sdk.openadsdk.core.rlu.gff;

import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class kg {
    public static void fxn(jz jzVar) {
        if (ggo.kg(jzVar)) {
            com.bytedance.sdk.openadsdk.hm.gff.kg(jzVar, "playable_preload", "preload_start", (JSONObject) null);
        }
    }

    public static void fxn(jz jzVar, long j, long j2) throws JSONException {
        if (jzVar != null) {
            if (ggo.gff(jzVar) || ggo.kg(jzVar)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("loadzip_success_time", j);
                    jSONObject.put("unzip_success_time", j2);
                } catch (JSONException e) {
                    dx.fxn("PlayableEvent", "onSuccess json error", e);
                }
                com.bytedance.sdk.openadsdk.hm.gff.kg(jzVar, "playable_preload", "preload_success", jSONObject);
            }
        }
    }

    public static void fxn(jz jzVar, int i, String str) throws JSONException {
        if (jzVar != null) {
            if (ggo.gff(jzVar) || ggo.kg(jzVar)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i);
                    jSONObject.put("error_reason", str);
                } catch (JSONException e) {
                    dx.fxn("PlayableEvent", "onFail json error", e);
                }
                com.bytedance.sdk.openadsdk.hm.gff.kg(jzVar, "playable_preload", "preload_fail", jSONObject);
            }
        }
    }
}
