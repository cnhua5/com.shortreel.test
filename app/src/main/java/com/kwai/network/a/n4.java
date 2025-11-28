package com.kwai.network.a;

import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class n4 {

    @NotNull
    public static final n4 a = new n4();

    public final void a(@Nullable String str, @Nullable Long l, @Nullable String str2, @Nullable String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("track_id", str);
        jSONObject.put("creative_id", l);
        jSONObject.put("url", str2);
        if (TextUtils.isEmpty(str3)) {
            jSONObject.put("success", 1);
        } else {
            jSONObject.put("success", 0);
            jSONObject.put("msg", str3);
        }
        a("alliance_preload_video_status", jSONObject);
    }

    public final void a(@Nullable String str, @Nullable Long l, @Nullable String str2, boolean z, @Nullable String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("track_id", str);
        jSONObject.put("success", z ? 1 : 0);
        jSONObject.put("msg", str3);
        jSONObject.put("riaid_id", str2);
        jSONObject.put("creative_id", l);
        a("alliance_page_show_finish", jSONObject);
    }

    @JvmStatic
    public static final void a(boolean z, @Nullable String str, @Nullable Long l, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", z ? 1 : 0);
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
        ((ja) ia.c).a("alliance_open_land_page_finish", jSONObject);
    }

    public final void a(String str, JSONObject jSONObject) {
        ((ja) ia.c).a(str, jSONObject);
    }

    public final void a(@Nullable String str, @Nullable Long l, boolean z, boolean z2, @Nullable String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("track_id", str);
        jSONObject.put("success", z ? 1 : 0);
        jSONObject.put("has_riaid", z2 ? 1 : 0);
        jSONObject.put("msg", str2);
        jSONObject.put("creative_id", l);
        e0 e0Var = (e0) ServiceManager.get(e0.class);
        jSONObject.put("original_host", e0Var != null ? e0Var.a() : null);
        a("alliance_request_finish", jSONObject);
        if (!z || z2) {
            return;
        }
        ((ja) ia.c).b("alliance_riaid_empty", jSONObject);
    }
}
