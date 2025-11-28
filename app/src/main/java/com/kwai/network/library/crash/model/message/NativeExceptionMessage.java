package com.kwai.network.library.crash.model.message;

import androidx.annotation.Keep;
import com.kwai.network.a.f;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class NativeExceptionMessage extends ExceptionMessage {
    public String G = "Unknown";
    public String H = "Unknown";
    public String I = "Unknown";
    public String J = "Unknown";
    public String K = "Unknown";
    public String L = "Unknown";
    public String M = "Unknown";
    public String N = "";

    @Keep
    public NativeExceptionMessage() {
        this.e = 4;
    }

    @Override // com.kwai.network.library.crash.model.message.ExceptionMessage
    /* renamed from: oOoooĚoOoooюĚ */
    public String mo11895oOooooOooo() {
        return "NATIVE_";
    }

    @Override // com.kwai.network.library.crash.model.message.ExceptionMessage, com.kwai.network.a.a9
    public void parseJson(JSONObject jSONObject) {
        super.parseJson(jSONObject);
        if (jSONObject == null) {
            return;
        }
        this.G = jSONObject.optString("mFingerprint");
        this.H = jSONObject.optString("mRevision");
        this.I = jSONObject.optString("mRegister");
        this.J = jSONObject.optString("mSignal");
        this.K = jSONObject.optString("mCode");
        this.L = jSONObject.optString("mManuallyKill");
        this.M = jSONObject.optString("mFaultAddr");
        this.N = jSONObject.optString("mAbortMsg");
    }

    @Override // com.kwai.network.library.crash.model.message.ExceptionMessage, com.kwai.network.a.a9
    public JSONObject toJson() {
        JSONObject json = super.toJson();
        f.b(json, "mFingerprint", this.G);
        f.b(json, "mRevision", this.H);
        f.b(json, "mRegister", this.I);
        f.b(json, "mSignal", this.J);
        f.b(json, "mCode", this.K);
        f.b(json, "mManuallyKill", this.L);
        f.b(json, "mFaultAddr", this.M);
        f.b(json, "mAbortMsg", this.N);
        return json;
    }
}
