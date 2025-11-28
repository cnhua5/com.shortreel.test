package com.kwai.network.library.crash.model.message;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.kwai.network.a.f;
import com.kwai.network.a.nd;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class AnrExceptionMessage extends ExceptionMessage {
    public String G = "";
    public String H = "";
    public String I = "";
    public String J = "";

    @Keep
    public AnrExceptionMessage() {
        this.e = 3;
    }

    @Override // com.kwai.network.library.crash.model.message.ExceptionMessage
    /* renamed from: oOoooĚoOoooюĚ */
    public String mo11895oOooooOooo() {
        return "ANR_";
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

    @Override // com.kwai.network.library.crash.model.message.ExceptionMessage
    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        try {
            if (!TextUtils.isEmpty(this.G)) {
                sb.append("ANR 原因:\n");
                sb.append(this.G);
                sb.append("\n");
            }
            if (!TextUtils.isEmpty(this.J)) {
                sb.append("线程状态: \n");
                sb.append(this.J);
                sb.append("\n");
            }
            if (!TextUtils.isEmpty(this.I)) {
                sb.append("线程状态: \n");
                sb.append(this.I);
                sb.append("\n");
            }
            if (!TextUtils.isEmpty(this.H)) {
                sb.append("消息队列: \n");
                sb.append(this.H);
                sb.append("\n");
            }
        } catch (Exception e) {
            nd.d(e);
        }
        return sb.substring(0);
    }
}
