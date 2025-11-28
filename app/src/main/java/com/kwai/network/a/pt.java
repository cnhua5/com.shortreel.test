package com.kwai.network.a;

import com.kwai.network.framework.adCommon.model.config.AllianceColdConfig;
import com.kwai.network.framework.adCommon.model.config.NeoDslConfig;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class pt implements b9<AllianceColdConfig> {
    @Override // com.kwai.network.a.b9
    public JSONObject b(a9 a9Var, JSONObject jSONObject) throws JSONException {
        AllianceColdConfig allianceColdConfig = (AllianceColdConfig) a9Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = allianceColdConfig.latest_sdk_version;
        if (str != null && !str.equals("")) {
            f.b(jSONObject, "latest_sdk_version", allianceColdConfig.latest_sdk_version);
        }
        f.a(jSONObject, "cdn_domains_config", (a9) allianceColdConfig.cdn_domains_config);
        f.a(jSONObject, "neo_dsl_configs", (List<?>) allianceColdConfig.neo_dsl_configs);
        return jSONObject;
    }

    @Override // com.kwai.network.a.b9
    public void a(AllianceColdConfig allianceColdConfig, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        allianceColdConfig.latest_sdk_version = jSONObject.optString("latest_sdk_version");
        if (JSONObject.NULL.toString().equals(allianceColdConfig.latest_sdk_version)) {
            allianceColdConfig.latest_sdk_version = "";
        }
        AllianceColdConfig.CdnDomainsConfig cdnDomainsConfig = new AllianceColdConfig.CdnDomainsConfig();
        allianceColdConfig.cdn_domains_config = cdnDomainsConfig;
        cdnDomainsConfig.parseJson(jSONObject.optJSONObject("cdn_domains_config"));
        allianceColdConfig.neo_dsl_configs = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("neo_dsl_configs");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                NeoDslConfig neoDslConfig = new NeoDslConfig();
                neoDslConfig.parseJson(jSONArrayOptJSONArray.optJSONObject(i));
                allianceColdConfig.neo_dsl_configs.add(neoDslConfig);
            }
        }
    }
}
