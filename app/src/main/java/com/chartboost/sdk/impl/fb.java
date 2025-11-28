package com.chartboost.sdk.impl;

import java.net.URL;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class fb {
    public final String a;
    public final URL b;
    public final String c;

    public fb(String str, URL url, String str2) {
        this.a = str;
        this.b = url;
        this.c = str2;
    }

    public static fb a(String str, URL url, String str2) {
        ld.a(str, "VendorKey is null or empty");
        ld.a(url, "ResourceURL is null");
        ld.a(str2, "VerificationParameters is null or empty");
        return new fb(str, url, str2);
    }

    public String b() {
        return this.a;
    }

    public String c() {
        return this.c;
    }

    public JSONObject d() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        vc.a(jSONObject, "vendorKey", this.a);
        vc.a(jSONObject, "resourceUrl", this.b.toString());
        vc.a(jSONObject, "verificationParameters", this.c);
        return jSONObject;
    }

    public URL a() {
        return this.b;
    }
}
