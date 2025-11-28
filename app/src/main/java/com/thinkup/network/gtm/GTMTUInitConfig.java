package com.thinkup.network.gtm;

import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import com.thinkup.core.api.TUInitConfig;

/* loaded from: classes7.dex */
public class GTMTUInitConfig extends TUInitConfig {
    public GTMTUInitConfig(String str, String str2) {
        this.paramMap.put("appid", str);
        this.paramMap.put(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_APPKEY, str2);
        this.initMediation = GTMTUInitManager.getInstance();
    }
}
