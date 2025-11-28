package com.chartboost.sdk.impl;

import android.content.SharedPreferences;
import com.chartboost.sdk.impl.ma;
import com.chartboost.sdk.privacy.model.DataUseConsent;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class p8 {
    public final HashMap<String, DataUseConsent> a = new HashMap<>();
    public final SharedPreferences b;
    public final l4 c;

    public p8(SharedPreferences sharedPreferences, l4 l4Var) throws JSONException {
        this.b = sharedPreferences;
        this.c = l4Var;
        b();
    }

    public HashMap<String, DataUseConsent> a() {
        return this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cb A[Catch: JSONException -> 0x005c, TryCatch #0 {JSONException -> 0x005c, blocks: (B:6:0x0016, B:8:0x0022, B:42:0x00cb, B:44:0x00da, B:45:0x00e4, B:17:0x0049, B:19:0x0051, B:22:0x005f, B:24:0x0067, B:25:0x0071, B:27:0x0079, B:29:0x0085, B:30:0x008b, B:32:0x0097, B:33:0x009d, B:35:0x00a5, B:37:0x00b1, B:38:0x00b7, B:40:0x00c3), top: B:49:0x0016 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chartboost.sdk.impl.p8.b():void");
    }

    public final void c() {
        if (this.b != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator<DataUseConsent> it = this.a.values().iterator();
            while (it.hasNext()) {
                jSONArray.put(a(it.next()));
            }
            a(this.b, jSONArray);
        }
    }

    public void a(String str) {
        this.a.remove(str);
        c();
    }

    public final void a(SharedPreferences sharedPreferences, JSONArray jSONArray) {
        if (sharedPreferences == null || jSONArray == null) {
            return;
        }
        sharedPreferences.edit().putString("privacy_standards", jSONArray.toString()).apply();
    }

    public final void a(JSONException jSONException) {
        this.c.mo7160track(r3.a(ma.d.DECODING_ERROR, jSONException.getMessage(), "", ""));
    }

    public final JSONObject a(DataUseConsent dataUseConsent) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("privacyStandard", dataUseConsent.getPrivacyStandard());
            jSONObject.put("consent", dataUseConsent.getConsent());
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    public void b(DataUseConsent dataUseConsent) {
        b7.a("Added privacy standard: " + dataUseConsent.getPrivacyStandard() + " with consent: " + dataUseConsent.getConsent(), null);
        this.a.put(dataUseConsent.getPrivacyStandard(), dataUseConsent);
        c();
    }

    public final void b(String str) {
        this.c.mo7160track(r3.a(ma.d.PERSISTED_DATA_READING_ERROR, str, "", ""));
    }
}
