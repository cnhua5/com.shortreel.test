package com.kwai.network.a;

import com.kwai.network.library.base.constants.CleanablePaths;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class y6 implements Runnable {
    public final /* synthetic */ Map a;

    public y6(Map map) {
        this.a = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.a.isEmpty()) {
                return;
            }
            o8.b(CleanablePaths.SharedPreferencePath.SP_CONFIG, "net_idc_key_current_using", new JSONObject(this.a).toString());
        } catch (Exception e) {
            nd.b("NetIdcStore", "saveCurrentUsingHost error", e);
        }
    }
}
