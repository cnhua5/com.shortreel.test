package com.kwai.network.framework.adCommon.model.config;

import androidx.annotation.Keep;
import com.kwai.network.a.z8;
import java.io.Serializable;
import java.util.List;

@Keep
/* loaded from: classes6.dex */
public class AllianceColdConfig extends z8 implements Serializable {
    public static final String KEY_SP_CONFIG = "key_alliance_sp_config";
    public static final String KEY_SP_CONFIG_CDN_DOMAINS = "key_alliance_sp_cdn_domains_config";
    public static final long serialVersionUID = -1505311950966650689L;
    public CdnDomainsConfig cdn_domains_config;
    public String latest_sdk_version;
    public List<NeoDslConfig> neo_dsl_configs;

    public static class CdnConfigItem extends z8 implements Serializable {
        public List<String> a;
        public List<String> b;
        public List<String> c;

        @Keep
        public CdnConfigItem() {
        }
    }

    public static class CdnDomainsConfig extends z8 implements Serializable {
        public int a;
        public List<CdnConfigItem> b;

        @Keep
        public CdnDomainsConfig() {
        }
    }

    @Keep
    public AllianceColdConfig() {
    }
}
