package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwai.network.a.p3;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class ja implements ha {
    @NonNull
    public o3 a() {
        return o3.OTHER;
    }

    public abstract float b(String str);

    @NonNull
    public abstract String b();

    public void b(@NonNull String str, @NonNull String str2) {
        nd.d("BaseLogger", str + str2);
        if (!TextUtils.isEmpty(str)) {
            JSONObject jSONObject = new JSONObject();
            f.b(jSONObject, str, str2);
            b(str, jSONObject);
            return;
        }
        nd.c(b(), "logCustomEvent failed. eventId:" + str + " message:" + str2);
    }

    public void a(@NonNull String str, @NonNull String str2) {
        if (!TextUtils.isEmpty(str)) {
            JSONObject jSONObject = new JSONObject();
            f.b(jSONObject, str, str2);
            a(str, jSONObject);
            return;
        }
        nd.c(b(), "logCustomEvent failed. eventId:" + str + " message:" + str2);
    }

    public void b(@NonNull String str, @NonNull JSONObject jSONObject) {
        String strTrim = str.trim();
        nd.a("BaseLogger", "eventId:" + strTrim + "|msg:" + jSONObject);
        if (a(strTrim)) {
            return;
        }
        p3.a aVar = new p3.a("ad_client_error_log");
        long j = p3.a.l + 1;
        p3.a.l = j;
        aVar.i = j;
        aVar.d = b();
        aVar.e = q3.b;
        aVar.h = strTrim;
        aVar.f = jSONObject;
        aVar.j = ra.c.a(strTrim, 1.0f);
        n3.a().a(aVar.a());
    }

    public final boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            nd.c(b(), "logCustomEvent failed with empty eventId");
            return true;
        }
        float fA = ra.c.a(str, b(str));
        if (ta.a(fA)) {
            return false;
        }
        nd.d(b(), "logCustomEvent block by ratio " + fA);
        return true;
    }

    public void a(@NonNull String str, @NonNull JSONObject jSONObject) {
        String strTrim = str.trim();
        nd.a("BaseLogger", "eventId:" + strTrim + "|msg:" + jSONObject);
        if (a(strTrim)) {
            return;
        }
        p3.a aVar = new p3.a("ad_client_apm_log");
        long j = p3.a.k + 1;
        p3.a.k = j;
        aVar.i = j;
        aVar.b = a();
        aVar.d = b();
        aVar.e = q3.b;
        aVar.h = strTrim;
        aVar.f = jSONObject;
        n3.a().a(aVar.a());
    }
}
