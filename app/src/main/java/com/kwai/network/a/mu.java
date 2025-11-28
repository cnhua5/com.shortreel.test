package com.kwai.network.a;

import androidx.camera.video.AudioStats;
import com.kwai.network.framework.adCommon.model.config.NeoDslConfig;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class mu implements b9<NeoDslConfig> {
    @Override // com.kwai.network.a.b9
    public void a(a9 a9Var, JSONObject jSONObject) {
        NeoDslConfig neoDslConfig = (NeoDslConfig) a9Var;
        if (jSONObject == null) {
            return;
        }
        neoDslConfig.min_sdk_version = jSONObject.optString("min_sdk_version");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(neoDslConfig.min_sdk_version)) {
            neoDslConfig.min_sdk_version = "";
        }
        neoDslConfig.sampling_rate = jSONObject.optDouble("sampling_rate");
        neoDslConfig.key = jSONObject.optString("key");
        if (obj.toString().equals(neoDslConfig.key)) {
            neoDslConfig.key = "";
        }
        neoDslConfig.value = jSONObject.optString("value");
        if (obj.toString().equals(neoDslConfig.value)) {
            neoDslConfig.value = "";
        }
    }

    @Override // com.kwai.network.a.b9
    public JSONObject b(a9 a9Var, JSONObject jSONObject) {
        NeoDslConfig neoDslConfig = (NeoDslConfig) a9Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = neoDslConfig.min_sdk_version;
        if (str != null && !str.equals("")) {
            f.b(jSONObject, "min_sdk_version", neoDslConfig.min_sdk_version);
        }
        double d = neoDslConfig.sampling_rate;
        if (d != AudioStats.AUDIO_AMPLITUDE_NONE) {
            f.a(jSONObject, "sampling_rate", d);
        }
        String str2 = neoDslConfig.key;
        if (str2 != null && !str2.equals("")) {
            f.b(jSONObject, "key", neoDslConfig.key);
        }
        String str3 = neoDslConfig.value;
        if (str3 != null && !str3.equals("")) {
            f.b(jSONObject, "value", neoDslConfig.value);
        }
        return jSONObject;
    }
}
