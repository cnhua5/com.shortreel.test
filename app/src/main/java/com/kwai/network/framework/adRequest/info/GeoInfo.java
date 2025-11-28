package com.kwai.network.framework.adRequest.info;

import androidx.annotation.Keep;
import com.kwai.network.a.a9;
import com.kwai.network.a.f;
import com.kwai.network.sdk.api.SdkConfig;
import com.thinkup.core.common.n0.oo;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class GeoInfo implements a9 {

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static GeoInfo f13287O0O0oO0O0o;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public double f13288O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public String f13289O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public double f13290oOOoooOOoo;

    @Keep
    public GeoInfo() {
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x004c  */
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.kwai.network.framework.adRequest.info.GeoInfo m11889oOooOoOooO() {
        /*
            Method dump skipped, instructions count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.framework.adRequest.info.GeoInfo.m11889oOooOoOooO():com.kwai.network.framework.adRequest.info.GeoInfo");
    }

    @Override // com.kwai.network.a.a9
    public void parseJson(JSONObject jSONObject) {
    }

    @Override // com.kwai.network.a.a9
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        f.a(jSONObject, "lat", this.f13290oOOoooOOoo);
        f.a(jSONObject, oo.onm, this.f13288O000oO000o);
        try {
            SdkConfig sdkConfig = f.b;
            f.b(jSONObject, "country", "500000".equals(sdkConfig == null ? "" : sdkConfig.appId) ? "BR" : this.f13289O00ooO00oo);
        } catch (Exception unused) {
            f.b(jSONObject, "country", this.f13289O00ooO00oo);
        }
        if (jSONObject.length() == 0) {
            return null;
        }
        return jSONObject;
    }
}
