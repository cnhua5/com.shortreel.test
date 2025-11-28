package com.bytedance.sdk.openadsdk.api;

import android.os.Bundle;
import java.util.Map;

/* loaded from: classes4.dex */
public class PAGRequest {
    private String fxn;
    private Bundle gff = null;
    private Map<String, Object> kg;

    public final void addNetworkExtrasBundle(Class<?> cls, Bundle bundle) {
        if (this.gff == null) {
            this.gff = new Bundle();
        }
        this.gff.putBundle(cls.getName(), bundle);
    }

    public String getAdString() {
        return this.fxn;
    }

    public Map<String, Object> getExtraInfo() {
        return this.kg;
    }

    public Bundle getNetworkExtrasBundle() {
        return this.gff;
    }

    public void setAdString(String str) {
        this.fxn = str;
    }

    public void setExtraInfo(Map<String, Object> map) {
        this.kg = map;
    }
}
