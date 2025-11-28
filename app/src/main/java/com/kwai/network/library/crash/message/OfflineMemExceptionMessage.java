package com.kwai.network.library.crash.message;

import androidx.annotation.Keep;
import com.kwai.network.a.f;
import com.kwai.network.library.crash.model.message.ExceptionMessage;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class OfflineMemExceptionMessage extends ExceptionMessage {
    public String G = "";
    public String H = "";
    public String I = "";
    public String J = "";

    @Keep
    public OfflineMemExceptionMessage() {
    }

    @Override // com.kwai.network.library.crash.model.message.ExceptionMessage
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public String mo11895oOooooOooo() {
        return "offline_mem_";
    }

    @Override // com.kwai.network.library.crash.model.message.ExceptionMessage, com.kwai.network.a.a9
    public void parseJson(JSONObject jSONObject) {
        super.parseJson(jSONObject);
        if (jSONObject == null) {
            return;
        }
        this.G = jSONObject.optString("mReason");
        this.H = jSONObject.optString("mMessageQueueDetail");
        this.I = jSONObject.optString("mThreadDetail");
        this.J = jSONObject.optString("mThreadStatus");
    }

    @Override // com.kwai.network.library.crash.model.message.ExceptionMessage, com.kwai.network.a.a9
    public JSONObject toJson() {
        JSONObject json = super.toJson();
        f.b(json, "mReason", this.G);
        f.b(json, "mMessageQueueDetail", this.H);
        f.b(json, "mThreadDetail", this.I);
        f.b(json, "mThreadStatus", this.J);
        return json;
    }
}
