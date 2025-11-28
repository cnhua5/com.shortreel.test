package com.kwai.network.a;

import com.kwai.network.framework.adCommon.model.config.AllianceColdConfig;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class ut implements b9<AllianceColdConfig.CdnConfigItem> {
    @Override // com.kwai.network.a.b9
    public void a(a9 a9Var, JSONObject jSONObject) {
        AllianceColdConfig.CdnConfigItem cdnConfigItem = (AllianceColdConfig.CdnConfigItem) a9Var;
        if (jSONObject == null) {
            return;
        }
        cdnConfigItem.a = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("country");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                cdnConfigItem.a.add((String) jSONArrayOptJSONArray.opt(i));
            }
        }
        cdnConfigItem.b = new ArrayList();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("hosts");
        if (jSONArrayOptJSONArray2 != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                cdnConfigItem.b.add((String) jSONArrayOptJSONArray2.opt(i2));
            }
        }
        cdnConfigItem.c = new ArrayList();
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("cdn");
        if (jSONArrayOptJSONArray3 != null) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                cdnConfigItem.c.add((String) jSONArrayOptJSONArray3.opt(i3));
            }
        }
    }

    @Override // com.kwai.network.a.b9
    public JSONObject b(a9 a9Var, JSONObject jSONObject) throws JSONException {
        AllianceColdConfig.CdnConfigItem cdnConfigItem = (AllianceColdConfig.CdnConfigItem) a9Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        f.a(jSONObject, "country", (List<?>) cdnConfigItem.a);
        f.a(jSONObject, "hosts", (List<?>) cdnConfigItem.b);
        f.a(jSONObject, "cdn", (List<?>) cdnConfigItem.c);
        return jSONObject;
    }
}
