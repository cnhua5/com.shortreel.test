package com.kwai.network.a;

import com.kwai.network.library.crash.model.message.AnrReason;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class rt implements b9<AnrReason> {
    @Override // com.kwai.network.a.b9
    public void a(a9 a9Var, JSONObject jSONObject) {
        AnrReason anrReason = (AnrReason) a9Var;
        if (jSONObject == null) {
            return;
        }
        anrReason.a = jSONObject.optString("mTag");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(anrReason.a)) {
            anrReason.a = "";
        }
        anrReason.b = jSONObject.optString("mShortMsg");
        if (obj.toString().equals(anrReason.b)) {
            anrReason.b = "";
        }
        anrReason.c = jSONObject.optString("mLongMsg");
        if (obj.toString().equals(anrReason.c)) {
            anrReason.c = "";
        }
    }

    @Override // com.kwai.network.a.b9
    public JSONObject b(a9 a9Var, JSONObject jSONObject) {
        AnrReason anrReason = (AnrReason) a9Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = anrReason.a;
        if (str != null && !str.equals("")) {
            f.b(jSONObject, "mTag", anrReason.a);
        }
        String str2 = anrReason.b;
        if (str2 != null && !str2.equals("")) {
            f.b(jSONObject, "mShortMsg", anrReason.b);
        }
        String str3 = anrReason.c;
        if (str3 != null && !str3.equals("")) {
            f.b(jSONObject, "mLongMsg", anrReason.c);
        }
        return jSONObject;
    }
}
