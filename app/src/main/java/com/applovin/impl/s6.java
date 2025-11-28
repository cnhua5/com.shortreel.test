package com.applovin.impl;

import com.applovin.impl.q0;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import java.util.Collections;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class s6 extends o6 {
    public s6(String str, com.applovin.impl.sdk.k kVar) {
        super(str, kVar);
    }

    private l4 b(JSONObject jSONObject) {
        Map<String, String> stringMap;
        String string;
        JSONObject jSONObject2 = JsonUtils.getJSONObject(JsonUtils.getJSONArray(jSONObject, "results", new JSONArray()), 0, new JSONObject());
        r0.c(jSONObject2, this.a);
        r0.b(jSONObject, this.a);
        r0.a(jSONObject, this.a);
        try {
            stringMap = JsonUtils.toStringMap((JSONObject) jSONObject2.get("params"));
        } catch (Throwable unused) {
            stringMap = Collections.EMPTY_MAP;
        }
        try {
            string = jSONObject2.getString("result");
        } catch (Throwable unused2) {
            string = IVideoEventLogger.FEATURE_KEY_NETWORK_TIMEOUT;
        }
        return l4.a(string, stringMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(JSONObject jSONObject) {
        l4 l4VarB = b(jSONObject);
        a(l4VarB);
        if (com.applovin.impl.sdk.o.a()) {
            this.c.a(this.b, "Pending reward handled: " + l4VarB);
        }
    }

    public abstract void a(l4 l4Var);

    @Override // com.applovin.impl.o6
    public int g() {
        return ((Integer) this.a.a(v4.d1)).intValue();
    }

    public abstract boolean h();

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        a(e(), new a());
    }

    public class a implements q0.e {
        public a() {
        }

        @Override // com.applovin.impl.q0.e
        public void a(String str, JSONObject jSONObject, int i) {
            if (s6.this.h()) {
                com.applovin.impl.sdk.o oVar = s6.this.c;
                if (com.applovin.impl.sdk.o.a()) {
                    s6 s6Var = s6.this;
                    s6Var.c.b(s6Var.b, "Reward validation succeeded with code " + i + " but task was cancelled already");
                }
                com.applovin.impl.sdk.o oVar2 = s6.this.c;
                if (com.applovin.impl.sdk.o.a()) {
                    s6 s6Var2 = s6.this;
                    s6Var2.c.b(s6Var2.b, "Response: " + jSONObject);
                    return;
                }
                return;
            }
            com.applovin.impl.sdk.o oVar3 = s6.this.c;
            if (com.applovin.impl.sdk.o.a()) {
                s6 s6Var3 = s6.this;
                s6Var3.c.a(s6Var3.b, "Reward validation succeeded with code " + i + " and response: " + jSONObject);
            }
            s6.this.c(jSONObject);
        }

        @Override // com.applovin.impl.q0.e
        public void a(String str, int i, String str2, JSONObject jSONObject) {
            if (s6.this.h()) {
                com.applovin.impl.sdk.o oVar = s6.this.c;
                if (com.applovin.impl.sdk.o.a()) {
                    s6 s6Var = s6.this;
                    s6Var.c.b(s6Var.b, "Reward validation failed with error code " + i + " but task was cancelled already");
                    return;
                }
                return;
            }
            com.applovin.impl.sdk.o oVar2 = s6.this.c;
            if (com.applovin.impl.sdk.o.a()) {
                s6 s6Var2 = s6.this;
                s6Var2.c.b(s6Var2.b, "Reward validation failed with code " + i + " and error: " + str2);
            }
            s6.this.a(i);
        }
    }
}
