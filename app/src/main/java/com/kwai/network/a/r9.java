package com.kwai.network.a;

import android.text.TextUtils;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class r9 {
    public JSONObject a = new JSONObject();

    public final void a(String str, Object obj) {
        try {
            this.a.put(str, obj);
        } catch (Throwable th) {
            nd.d(th);
        }
    }

    public String toString() {
        return this.a.toString();
    }

    public void a(String str, String str2) {
        if (TextUtils.isEmpty(str2) || str2.length() > 100) {
            nd.a("AdExceptionCollector", "string value to long ,max is 100");
        } else {
            a(str, (Object) str2);
        }
    }
}
