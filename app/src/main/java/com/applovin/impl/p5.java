package com.applovin.impl;

import androidx.browser.trusted.sharing.ShareTarget;
import com.applovin.impl.s4;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.network.a;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.sdk.AppLovinWebViewActivity;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class p5 extends g5 {
    protected final u g;
    private final String h;

    public p5(u uVar, String str, com.applovin.impl.sdk.k kVar) {
        super(str, kVar);
        this.g = uVar;
        this.h = kVar.b();
    }

    private Map g() {
        HashMap map = new HashMap(3);
        map.put("AppLovin-Zone-Id", this.g.e());
        if (this.g.f() != null) {
            map.put("AppLovin-Ad-Size", this.g.f().getLabel());
        }
        if (this.g.g() != null) {
            map.put("AppLovin-Ad-Type", this.g.g().getLabel());
        }
        return map;
    }

    public abstract g5 a(JSONObject jSONObject);

    public void a(int i, String str) {
        if (com.applovin.impl.sdk.o.a()) {
            this.c.b(this.b, "Unable to fetch " + this.g + " ad: server returned " + i);
        }
        this.a.g().a(c2.m, this.g, new AppLovinError(i, str));
    }

    public void b(JSONObject jSONObject) {
        r0.c(jSONObject, this.a);
        r0.b(jSONObject, this.a);
        r0.a(jSONObject, this.a);
        u.a(jSONObject);
        this.a.r0().a(a(jSONObject));
    }

    public abstract String e();

    public abstract String f();

    public Map h() {
        HashMap map = new HashMap(4);
        map.put("zone_id", this.g.e());
        if (this.g.f() != null) {
            map.put("size", this.g.f().getLabel());
        }
        if (this.g.g() != null) {
            map.put("require", this.g.g().getLabel());
        }
        return map;
    }

    @Override // java.lang.Runnable
    public void run() {
        s4.a aVarA;
        Map map;
        if (com.applovin.impl.sdk.o.a()) {
            this.c.a(this.b, "Fetching next ad of zone: " + this.g);
        }
        if (((Boolean) this.a.a(v4.Q3)).booleanValue() && k7.j() && com.applovin.impl.sdk.o.a()) {
            this.c.a(this.b, "User is connected to a VPN");
        }
        k7.a(this.a, this.b);
        this.a.g().a(c2.k, this.g, (AppLovinError) null);
        try {
            JSONObject andResetCustomPostBody = this.a.k().getAndResetCustomPostBody();
            boolean zBooleanValue = ((Boolean) this.a.a(v4.f3)).booleanValue();
            String str = ShareTarget.METHOD_POST;
            if (zBooleanValue) {
                aVarA = s4.a.a(((Integer) this.a.a(v4.i5)).intValue());
                JSONObject jSONObject = new JSONObject(this.a.B().a(h(), false, true));
                map = new HashMap();
                if (!((Boolean) this.a.a(v4.s5)).booleanValue() && !((Boolean) this.a.a(v4.o5)).booleanValue()) {
                    map.put("rid", UUID.randomUUID().toString());
                }
                if (!((Boolean) this.a.a(v4.a5)).booleanValue()) {
                    map.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.a.j0());
                }
                JsonUtils.putAll(jSONObject, andResetCustomPostBody);
                andResetCustomPostBody = jSONObject;
            } else {
                s4.a aVarA2 = s4.a.a(((Integer) this.a.a(v4.j5)).intValue());
                Map mapA = k7.a(this.a.B().a(h(), false, false));
                if (!((Boolean) this.a.a(v4.A6)).booleanValue()) {
                    mapA.remove("video_decoders");
                }
                if (andResetCustomPostBody == null) {
                    str = ShareTarget.METHOD_GET;
                    andResetCustomPostBody = null;
                }
                aVarA = aVarA2;
                map = mapA;
            }
            if (k7.h(a()) || k7.j(a())) {
                map.putAll(this.a.k().getAndResetCustomQueryParams());
            }
            if (StringUtils.isValidString(this.h)) {
                map.put("sts", this.h);
            }
            a.C0113a c0113aF = com.applovin.impl.sdk.network.a.a(this.a).b(f()).a(e()).b(map).c(str).a(g()).a((Object) new JSONObject()).a(((Integer) this.a.a(v4.U2)).intValue()).c(((Boolean) this.a.a(v4.V2)).booleanValue()).d(((Boolean) this.a.a(v4.W2)).booleanValue()).c(((Integer) this.a.a(v4.T2)).intValue()).a(aVarA).f(true);
            if (andResetCustomPostBody != null) {
                c0113aF.a(andResetCustomPostBody);
                c0113aF.b(((Boolean) this.a.a(v4.C5)).booleanValue());
            }
            a aVar = new a(c0113aF.a(), this.a);
            aVar.c(v4.o0);
            aVar.b(v4.p0);
            this.a.r0().a(aVar);
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.o.a()) {
                this.c.a(this.b, "Unable to fetch ad for zone id: " + this.g, th);
            }
            a(0, th.getMessage());
        }
    }

    public class a extends j6 {
        public a(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar) {
            super(aVar, kVar);
        }

        @Override // com.applovin.impl.j6, com.applovin.impl.q0.e
        public void a(String str, JSONObject jSONObject, int i) throws JSONException {
            if (i == 200) {
                JsonUtils.putLong(jSONObject, "ad_fetch_latency_millis", this.l.a());
                JsonUtils.putLong(jSONObject, "ad_fetch_response_size", this.l.b());
                HashMap map = new HashMap(5);
                CollectionUtils.putStringIfValid("url", StringUtils.getHost(str), map);
                CollectionUtils.putStringIfValid("code", String.valueOf(i), map);
                CollectionUtils.putStringIfValid("ad_zone_id", p5.this.g.e(), map);
                CollectionUtils.putStringIfValid("latency_ms", String.valueOf(this.l.a()), map);
                CollectionUtils.putStringIfValid("response_size", String.valueOf(this.l.b()), map);
                this.a.g().d(c2.l, map);
                p5.this.b(jSONObject);
                return;
            }
            p5.this.a(i, MaxAdapterError.NO_FILL.getErrorMessage());
        }

        @Override // com.applovin.impl.j6, com.applovin.impl.q0.e
        public void a(String str, int i, String str2, JSONObject jSONObject) {
            p5.this.a(i, str2);
            this.a.E().a("fetchAd", str, i, str2);
        }
    }
}
