package com.kwai.network.framework.adCommon.util;

import androidx.annotation.Keep;
import com.applovin.sdk.AppLovinEventTypes;
import com.kwai.network.a.a9;
import com.kwai.network.a.f;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class WifiUtil$AdWifiInfo implements a9 {
    @Keep
    public WifiUtil$AdWifiInfo() {
    }

    @Override // com.kwai.network.a.a9
    public void parseJson(JSONObject jSONObject) {
    }

    @Override // com.kwai.network.a.a9
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        f.a(jSONObject, AppLovinEventTypes.USER_COMPLETED_LEVEL, 0);
        f.b(jSONObject, "ssid", null);
        f.b(jSONObject, "bssid", null);
        return jSONObject;
    }
}
