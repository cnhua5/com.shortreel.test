package com.kwai.network.library.crash.model.message;

import androidx.annotation.Keep;
import com.kwai.network.a.a9;
import com.kwai.network.a.f;
import java.io.Serializable;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class ThreadInfo implements a9, Serializable {
    public String a;
    public String b;
    public int c;
    public int d;

    @Keep
    public ThreadInfo() {
    }

    @Override // com.kwai.network.a.a9
    public void parseJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.a = jSONObject.optString("mName");
        this.b = jSONObject.optString("mTrace");
        this.c = jSONObject.optInt("mTid");
        this.d = jSONObject.optInt("mIndex");
    }

    @Override // com.kwai.network.a.a9
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        f.b(jSONObject, "mName", this.a);
        f.b(jSONObject, "mTrace", this.b);
        f.a(jSONObject, "mTid", this.c);
        f.a(jSONObject, "mIndex", this.d);
        return jSONObject;
    }
}
