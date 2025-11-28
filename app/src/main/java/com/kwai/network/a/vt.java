package com.kwai.network.a;

import com.kwai.network.framework.adCommon.model.config.AllianceColdConfig;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class vt implements b9<AllianceColdConfig.CdnDomainsConfig> {
    @Override // com.kwai.network.a.b9
    public JSONObject b(a9 a9Var, JSONObject jSONObject) throws JSONException {
        AllianceColdConfig.CdnDomainsConfig cdnDomainsConfig = (AllianceColdConfig.CdnDomainsConfig) a9Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = cdnDomainsConfig.a;
        if (i != 0) {
            f.a(jSONObject, "version", i);
        }
        f.a(jSONObject, "configs", (List<?>) cdnDomainsConfig.b);
        return jSONObject;
    }

    @Override // com.kwai.network.a.b9
    public void a(AllianceColdConfig.CdnDomainsConfig cdnDomainsConfig, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        cdnDomainsConfig.a = jSONObject.optInt("version");
        cdnDomainsConfig.b = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("configs");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                AllianceColdConfig.CdnConfigItem cdnConfigItem = new AllianceColdConfig.CdnConfigItem();
                cdnConfigItem.parseJson(jSONArrayOptJSONArray.optJSONObject(i));
                cdnDomainsConfig.b.add(cdnConfigItem);
            }
        }
    }
}
