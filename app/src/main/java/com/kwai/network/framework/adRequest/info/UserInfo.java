package com.kwai.network.framework.adRequest.info;

import androidx.annotation.Keep;
import com.kwai.network.a.a9;
import com.kwai.network.a.f;
import com.thinkup.core.api.TUCustomRuleKeys;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class UserInfo implements a9 {
    @Keep
    public UserInfo() {
    }

    @Override // com.kwai.network.a.a9
    public void parseJson(JSONObject jSONObject) {
    }

    @Override // com.kwai.network.a.a9
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        JSONObject json = GeoInfo.m11889oOooOoOooO().toJson();
        if (json != null) {
            f.a(jSONObject, "geo", json);
        }
        f.b(jSONObject, "id", null);
        f.a(jSONObject, "yob", 0);
        f.b(jSONObject, TUCustomRuleKeys.GENDER, null);
        f.b(jSONObject, "keywords", null);
        if (jSONObject.length() == 0) {
            return null;
        }
        return jSONObject;
    }
}
