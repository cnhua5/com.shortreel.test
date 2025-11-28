package com.kwai.network.a;

import com.kwai.network.library.crash.report.ReportEvent;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class y9 extends n6 {
    public y9(List<ReportEvent> list) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        f.a(jSONObject2, "event", (List<?>) list);
        f.a(jSONObject, "eventList", jSONObject2);
        a(jSONObject.toString());
    }

    @Override // com.kwai.network.a.p6, com.kwai.network.a.e0.c
    public String b() {
        return r6.c;
    }
}
