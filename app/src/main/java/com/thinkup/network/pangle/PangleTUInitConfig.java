package com.thinkup.network.pangle;

import com.thinkup.core.api.TUInitConfig;

/* loaded from: classes7.dex */
public class PangleTUInitConfig extends TUInitConfig {
    public PangleTUInitConfig(String str) {
        this.paramMap.put("app_id", str);
        this.initMediation = PangleTUInitManager.getInstance();
    }
}
