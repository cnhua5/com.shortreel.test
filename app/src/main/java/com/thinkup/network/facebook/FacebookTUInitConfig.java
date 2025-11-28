package com.thinkup.network.facebook;

import com.thinkup.core.api.TUInitConfig;

/* loaded from: classes7.dex */
public class FacebookTUInitConfig extends TUInitConfig {
    public FacebookTUInitConfig() {
        this.initMediation = FacebookTUInitManager.getInstance();
    }
}
