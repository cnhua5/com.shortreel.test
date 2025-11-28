package com.kwai.network.a;

import com.kwai.network.library.crash.model.ExceptionRemoteConfig;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class bu implements b9<ExceptionRemoteConfig> {
    @Override // com.kwai.network.a.b9
    public void a(a9 a9Var, JSONObject jSONObject) {
        ExceptionRemoteConfig exceptionRemoteConfig = (ExceptionRemoteConfig) a9Var;
        if (jSONObject == null) {
            return;
        }
        exceptionRemoteConfig.f13333oOOoooOOoo = jSONObject.optInt("funcSwitch");
        exceptionRemoteConfig.f13326O000oO000o = jSONObject.optString("minSdkVersion");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(exceptionRemoteConfig.f13326O000oO000o)) {
            exceptionRemoteConfig.f13326O000oO000o = "";
        }
        exceptionRemoteConfig.f13327O00ooO00oo = jSONObject.optInt("sdkType");
        exceptionRemoteConfig.f13328O0O0oO0O0o = jSONObject.optString("md5V7");
        if (obj.toString().equals(exceptionRemoteConfig.f13328O0O0oO0O0o)) {
            exceptionRemoteConfig.f13328O0O0oO0O0o = "";
        }
        exceptionRemoteConfig.f13329O0OOoO0OOo = jSONObject.optString("md5V8");
        if (obj.toString().equals(exceptionRemoteConfig.f13329O0OOoO0OOo)) {
            exceptionRemoteConfig.f13329O0OOoO0OOo = "";
        }
        exceptionRemoteConfig.f13330O0Oo0O0Oo0 = jSONObject.optString("version");
        if (obj.toString().equals(exceptionRemoteConfig.f13330O0Oo0O0Oo0)) {
            exceptionRemoteConfig.f13330O0Oo0O0Oo0 = "";
        }
        exceptionRemoteConfig.f13331O0OooO0Ooo = jSONObject.optString("v7Url");
        if (obj.toString().equals(exceptionRemoteConfig.f13331O0OooO0Ooo)) {
            exceptionRemoteConfig.f13331O0OooO0Ooo = "";
        }
        exceptionRemoteConfig.f13332O0o00O0o00 = jSONObject.optString("v8Url");
        if (obj.toString().equals(exceptionRemoteConfig.f13332O0o00O0o00)) {
            exceptionRemoteConfig.f13332O0o00O0o00 = "";
        }
    }

    @Override // com.kwai.network.a.b9
    public JSONObject b(a9 a9Var, JSONObject jSONObject) {
        ExceptionRemoteConfig exceptionRemoteConfig = (ExceptionRemoteConfig) a9Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = exceptionRemoteConfig.f13333oOOoooOOoo;
        if (i != 0) {
            f.a(jSONObject, "funcSwitch", i);
        }
        String str = exceptionRemoteConfig.f13326O000oO000o;
        if (str != null && !str.equals("")) {
            f.b(jSONObject, "minSdkVersion", exceptionRemoteConfig.f13326O000oO000o);
        }
        int i2 = exceptionRemoteConfig.f13327O00ooO00oo;
        if (i2 != 0) {
            f.a(jSONObject, "sdkType", i2);
        }
        String str2 = exceptionRemoteConfig.f13328O0O0oO0O0o;
        if (str2 != null && !str2.equals("")) {
            f.b(jSONObject, "md5V7", exceptionRemoteConfig.f13328O0O0oO0O0o);
        }
        String str3 = exceptionRemoteConfig.f13329O0OOoO0OOo;
        if (str3 != null && !str3.equals("")) {
            f.b(jSONObject, "md5V8", exceptionRemoteConfig.f13329O0OOoO0OOo);
        }
        String str4 = exceptionRemoteConfig.f13330O0Oo0O0Oo0;
        if (str4 != null && !str4.equals("")) {
            f.b(jSONObject, "version", exceptionRemoteConfig.f13330O0Oo0O0Oo0);
        }
        String str5 = exceptionRemoteConfig.f13331O0OooO0Ooo;
        if (str5 != null && !str5.equals("")) {
            f.b(jSONObject, "v7Url", exceptionRemoteConfig.f13331O0OooO0Ooo);
        }
        String str6 = exceptionRemoteConfig.f13332O0o00O0o00;
        if (str6 != null && !str6.equals("")) {
            f.b(jSONObject, "v8Url", exceptionRemoteConfig.f13332O0o00O0o00);
        }
        return jSONObject;
    }
}
