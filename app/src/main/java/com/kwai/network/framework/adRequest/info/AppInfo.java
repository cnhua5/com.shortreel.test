package com.kwai.network.framework.adRequest.info;

import androidx.annotation.Keep;
import com.kwai.network.a.a9;
import com.kwai.network.a.f;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class AppInfo implements a9 {

    /* renamed from: O0OooūO0Oooېū */
    public static JSONObject f13237O0OooO0Ooo;

    /* renamed from: O000oŠO000o͗Š */
    public String f13238O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public String f13239O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public String f13240O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public String f13241O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public String f13242O0Oo0O0Oo0;

    /* renamed from: oOOooşoOOooವş */
    public String f13243oOOoooOOoo;

    @Keep
    public AppInfo() {
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0033  */
    /* renamed from: oOooOęoOooOၑę */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static org.json.JSONObject m11887oOooOoOooO() {
        /*
            org.json.JSONObject r0 = com.kwai.network.framework.adRequest.info.AppInfo.f13237O0OooO0Ooo
            if (r0 != 0) goto L5
            goto L33
        L5:
            java.lang.String r1 = "id"
            java.lang.String r1 = r0.optString(r1)
            java.lang.String r2 = "name"
            java.lang.String r0 = r0.optString(r2)
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L33
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 == 0) goto L1e
            goto L33
        L1e:
            com.kwai.network.sdk.api.SdkConfig r2 = com.kwai.network.a.f.b
            java.lang.String r2 = r2.appId
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L33
            com.kwai.network.sdk.api.SdkConfig r1 = com.kwai.network.a.f.b
            java.lang.String r1 = r1.appName
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L33
            goto L70
        L33:
            com.kwai.network.framework.adRequest.info.AppInfo r0 = new com.kwai.network.framework.adRequest.info.AppInfo
            r0.<init>()
            com.kwai.network.sdk.api.SdkConfig r1 = com.kwai.network.a.f.b
            java.lang.String r2 = r1.appId
            r0.f13243oOOoooOOoo = r2
            java.lang.String r1 = r1.appName
            r0.f13238O000oO000o = r1
            android.content.Context r1 = com.kuaishou.commercial.utility.ioc.ServiceManager.getContext()
            android.content.Context r1 = r1.getApplicationContext()
            java.lang.String r1 = r1.getPackageName()
            r0.f13239O00ooO00oo = r1
            com.kwai.network.sdk.api.SdkConfig r1 = com.kwai.network.a.f.b
            if (r1 == 0) goto L5c
            java.lang.String r2 = r1.appDomain
            r0.f13241O0OOoO0OOo = r2
            java.lang.String r1 = r1.appStoreUrl
            r0.f13242O0Oo0O0Oo0 = r1
        L5c:
            android.content.Context r1 = com.kuaishou.commercial.utility.ioc.ServiceManager.getContext()
            android.content.Context r1 = r1.getApplicationContext()
            java.lang.String r1 = com.kwai.network.a.f.a(r1)
            r0.f13240O0O0oO0O0o = r1
            org.json.JSONObject r0 = r0.toJson()
            com.kwai.network.framework.adRequest.info.AppInfo.f13237O0OooO0Ooo = r0
        L70:
            org.json.JSONObject r0 = com.kwai.network.framework.adRequest.info.AppInfo.f13237O0OooO0Ooo
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.framework.adRequest.info.AppInfo.m11887oOooOoOooO():org.json.JSONObject");
    }

    @Override // com.kwai.network.a.a9
    public void parseJson(JSONObject jSONObject) {
    }

    @Override // com.kwai.network.a.a9
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        f.b(jSONObject, "id", this.f13243oOOoooOOoo);
        f.b(jSONObject, "name", this.f13238O000oO000o);
        f.b(jSONObject, "bundle", this.f13239O00ooO00oo);
        f.b(jSONObject, "domain", this.f13241O0OOoO0OOo);
        f.b(jSONObject, "storeurl", this.f13242O0Oo0O0Oo0);
        f.b(jSONObject, "ver", this.f13240O0O0oO0O0o);
        return jSONObject;
    }
}
