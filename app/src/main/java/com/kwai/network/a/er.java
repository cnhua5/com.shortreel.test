package com.kwai.network.a;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.kwai.network.framework.adCommon.model.config.AllianceColdConfig;
import com.kwai.network.framework.adCommon.model.config.NeoDslConfig;
import com.kwai.network.library.base.constants.CleanablePaths;
import java.util.ArrayList;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class er implements x {
    public final String a = "AllianceConfigService";
    public AllianceColdConfig b = new AllianceColdConfig();
    public boolean c;

    public er() {
        j();
    }

    @Override // com.kwai.network.a.x
    @Nullable
    public <T> T h() {
        if (!this.c) {
            j();
        }
        return (T) this.b.neo_dsl_configs;
    }

    @Override // com.kwai.network.a.x
    @Nullable
    public String i() {
        if (!this.c) {
            j();
        }
        return this.b.latest_sdk_version;
    }

    public final void j() {
        try {
            String strA = o8.a(CleanablePaths.SharedPreferencePath.SP_CONFIG, AllianceColdConfig.KEY_SP_CONFIG, JsonUtils.EMPTY_JSON);
            AllianceColdConfig allianceColdConfig = this.b;
            JSONObject jSONObject = new JSONObject(strA);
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
            nd.a(this.a, "init config success: " + strA);
            this.c = true;
        } catch (Exception e) {
            nd.b(this.a, "init config error", e);
        }
    }
}
