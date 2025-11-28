package com.applovin.impl;

import androidx.browser.trusted.sharing.ShareTarget;
import com.applovin.impl.q0;
import com.applovin.impl.s4;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class o6 extends g5 {
    public o6(String str, com.applovin.impl.sdk.k kVar) {
        super(str, kVar);
    }

    public abstract void a(JSONObject jSONObject);

    public void a(JSONObject jSONObject, q0.e eVar) throws JSONException {
        Map mapC = r0.c(this.a);
        if (((Boolean) this.a.a(v4.v5)).booleanValue() || ((Boolean) this.a.a(v4.o5)).booleanValue()) {
            JsonUtils.putAll(jSONObject, (Map<String, ?>) mapC);
            mapC = null;
        }
        a aVar = new a(com.applovin.impl.sdk.network.a.a(this.a).b(r0.b(f(), this.a)).a(r0.a(f(), this.a)).b(mapC).a(jSONObject).c(ShareTarget.METHOD_POST).b(((Boolean) this.a.a(v4.E5)).booleanValue()).a((Object) new JSONObject()).a(g()).a(s4.a.a(((Integer) this.a.a(v4.n5)).intValue())).a(), this.a, eVar);
        aVar.c(v4.q0);
        aVar.b(v4.r0);
        this.a.r0().a(aVar);
    }

    public JSONObject e() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String strE = this.a.x0().e();
        if (((Boolean) this.a.a(v4.y3)).booleanValue() && StringUtils.isValidString(strE)) {
            JsonUtils.putString(jSONObject, "cuid", strE);
        }
        if (((Boolean) this.a.a(v4.A3)).booleanValue()) {
            JsonUtils.putString(jSONObject, "compass_random_token", this.a.v());
        }
        if (((Boolean) this.a.a(v4.C3)).booleanValue()) {
            JsonUtils.putString(jSONObject, "applovin_random_token", this.a.i0());
        }
        a(jSONObject);
        return jSONObject;
    }

    public abstract String f();

    public abstract int g();

    public class a extends j6 {
        final /* synthetic */ q0.e m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar, q0.e eVar) {
            super(aVar, kVar);
            this.m = eVar;
        }

        @Override // com.applovin.impl.j6, com.applovin.impl.q0.e
        public void a(String str, JSONObject jSONObject, int i) {
            this.m.a(str, jSONObject, i);
        }

        @Override // com.applovin.impl.j6, com.applovin.impl.q0.e
        public void a(String str, int i, String str2, JSONObject jSONObject) {
            this.m.a(str, i, str2, jSONObject);
        }
    }

    public void a(int i) {
        r0.a(i, this.a);
    }
}
