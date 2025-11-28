package com.kwai.network.framework.adRequest.info;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.kwai.network.a.a9;
import com.kwai.network.a.f;
import com.kwai.network.sdk.event.AllianceConstants;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class ExtInfo implements a9 {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public String f13286oOOoooOOoo = "1.0.1689593247";

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public String f13283O000oO000o = "1.2.21";

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f13284O00ooO00oo = 0;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public String f13285O0O0oO0O0o = "";

    @Keep
    public ExtInfo() {
    }

    @Override // com.kwai.network.a.a9
    public void parseJson(JSONObject jSONObject) {
    }

    @Override // com.kwai.network.a.a9
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        f.b(jSONObject, "riaidVersion", this.f13286oOOoooOOoo);
        f.b(jSONObject, "sdkVersion", this.f13283O000oO000o);
        f.a(jSONObject, AllianceConstants.Request.MEDIATION_TYPE, this.f13284O00ooO00oo);
        if (!TextUtils.isEmpty(this.f13285O0O0oO0O0o)) {
            f.b(jSONObject, AllianceConstants.Request.MEDIATION_EXT_INFO, this.f13285O0O0oO0O0o);
        }
        if (jSONObject.length() == 0) {
            return null;
        }
        return jSONObject;
    }
}
