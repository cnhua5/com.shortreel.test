package com.kwai.network.a;

import com.kwai.network.framework.adCommon.model.config.AllianceColdConfig;
import com.kwai.network.library.base.constants.CleanablePaths;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class z6 implements Runnable {
    public final /* synthetic */ AllianceColdConfig.CdnDomainsConfig a;

    public z6(AllianceColdConfig.CdnDomainsConfig cdnDomainsConfig) {
        this.a = cdnDomainsConfig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JSONObject json;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("saveHostConfigByCdn to sp ");
            AllianceColdConfig.CdnDomainsConfig cdnDomainsConfig = this.a;
            sb.append((cdnDomainsConfig == null || (json = cdnDomainsConfig.toJson()) == null) ? null : json.toString());
            nd.a("NetIdcStore", sb.toString());
            AllianceColdConfig.CdnDomainsConfig cdnDomainsConfig2 = this.a;
            if (cdnDomainsConfig2 != null) {
                JSONObject json2 = cdnDomainsConfig2.toJson();
                o8.b(CleanablePaths.SharedPreferencePath.SP_CONFIG, AllianceColdConfig.KEY_SP_CONFIG_CDN_DOMAINS, json2 != null ? json2.toString() : null);
                nd.a("NetIdcStore", "saveHostConfigByCdn success");
            }
        } catch (Exception e) {
            nd.b("NetIdcStore", "saveHostConfigByCdn error", e);
        }
    }
}
