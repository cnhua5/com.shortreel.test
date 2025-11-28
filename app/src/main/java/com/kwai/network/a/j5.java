package com.kwai.network.a;

import com.adjust.sdk.Constants;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class j5 {

    @NotNull
    public static final j5 a = new j5();

    @JvmStatic
    public static final void a(boolean z, @Nullable String str, @Nullable Long l, boolean z2, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", z ? 1 : 0);
        jSONObject.put("status", z2 ? 1 : 0);
        if (str != null) {
            jSONObject.put("track_id", str);
        }
        if (l != null) {
            jSONObject.put("creative_id", l.longValue());
        }
        if (str5 != null) {
            jSONObject.put("msg", str5);
        }
        if (str3 != null) {
            jSONObject.put("url", str3);
        }
        if (str2 != null) {
            jSONObject.put("original_host", str2);
        }
        if (str4 != null) {
            jSONObject.put(Constants.DEEPLINK, str4);
        }
        ((ja) ia.b).a("alliance_open_land_page_finish", jSONObject);
    }
}
