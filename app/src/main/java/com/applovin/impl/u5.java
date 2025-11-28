package com.applovin.impl;

import android.content.Context;
import androidx.browser.trusted.sharing.ShareTarget;
import com.applovin.impl.q0;
import com.applovin.impl.s4;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.v;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class u5 extends g5 {
    private final q0.e g;

    public u5(q0.e eVar, com.applovin.impl.sdk.k kVar) {
        super("TaskFetchMediationDebuggerInfo", kVar, true);
        this.g = eVar;
    }

    public Map e() {
        HashMap map = new HashMap();
        map.put("sdk_version", AppLovinSdk.VERSION);
        if (!((Boolean) this.a.a(v4.a5)).booleanValue()) {
            map.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.a.j0());
        }
        Map mapE = this.a.B().E();
        map.put("package_name", String.valueOf(mapE.get("package_name")));
        map.put("app_version", String.valueOf(mapE.get("app_version")));
        Map mapL = this.a.B().L();
        map.put("platform", String.valueOf(mapL.get("platform")));
        map.put("os", String.valueOf(mapL.get("os")));
        return map;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        Map mapE = e();
        JSONObject jSONObjectA = a(a());
        if (((Boolean) this.a.a(v4.r5)).booleanValue() || ((Boolean) this.a.a(v4.o5)).booleanValue()) {
            JsonUtils.putAll(jSONObjectA, (Map<String, ?>) mapE);
            mapE = null;
        }
        a aVar = new a(com.applovin.impl.sdk.network.a.a(this.a).c(ShareTarget.METHOD_POST).b(i3.i(this.a)).a(i3.h(this.a)).b(mapE).a(jSONObjectA).a((Object) new JSONObject()).c(((Long) this.a.a(o3.k7)).intValue()).a(s4.a.a(((Integer) this.a.a(v4.h5)).intValue())).a(), this.a, d());
        aVar.c(o3.g7);
        aVar.b(o3.h7);
        this.a.r0().a(aVar);
    }

    public class a extends j6 {
        public a(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar, boolean z) {
            super(aVar, kVar, z);
        }

        @Override // com.applovin.impl.j6, com.applovin.impl.q0.e
        public void a(String str, JSONObject jSONObject, int i) {
            u5.this.g.a(str, jSONObject, i);
        }

        @Override // com.applovin.impl.j6, com.applovin.impl.q0.e
        public void a(String str, int i, String str2, JSONObject jSONObject) {
            u5.this.g.a(str, i, str2, jSONObject);
        }
    }

    private JSONObject a(Context context) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putJsonArrayIfValid(jSONObject, "installed_mediation_adapters", t3.b(this.a));
        JsonUtils.putBoolean(jSONObject, "is_tablet", AppLovinSdkUtils.isTablet(context));
        v.a aVarF = this.a.B().f();
        JsonUtils.putStringIfValid(jSONObject, "dnt_code", aVarF.b().b());
        JsonUtils.putStringIfValid(jSONObject, com.thinkup.expressad.foundation.on.o.onom, aVarF.a());
        Map mapL0 = this.a.l0();
        if (!CollectionUtils.isEmpty(mapL0)) {
            JsonUtils.putJSONObject(jSONObject, "segments", new JSONObject(mapL0));
        }
        return jSONObject;
    }
}
