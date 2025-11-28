package com.bytedance.bdtracker;

import android.text.TextUtils;
import com.bytedance.applog.log.LoggerImpl;
import com.bytedance.bdtracker.O00ooO00oo;
import com.thinkup.expressad.foundation.on.o;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;
import p186o00o0o00o0.OO0OOO0O;

/* renamed from: com.bytedance.bdtracker.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes3.dex */
public class O000oO000o extends OO0OOO0O {

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public static final JSONObject f8178OOoOOOoO;

    static {
        JSONObject jSONObject = new JSONObject();
        f8178OOoOOOoO = jSONObject;
        try {
            jSONObject.put("_staging_flag", 1);
            jSONObject.put("params_for_special", "applog_trace");
        } catch (Throwable th) {
            LoggerImpl.global().error(4, Collections.singletonList("trace"), "JSON handle failed", th, new Object[0]);
        }
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public String mo6915O0oo0O0oo0() {
        return "trace";
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public JSONObject mo6916OOOoOOOo() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("local_time_ms", this.f16476O00ooO00oo);
        jSONObject.put("tea_event_index", this.f16477O0O0oO0O0o);
        jSONObject.put("session_id", this.f16478O0OOoO0OOo);
        long j = this.f16479O0Oo0O0Oo0;
        if (j > 0) {
            jSONObject.put("user_id", j);
        }
        jSONObject.put("user_unique_id", TextUtils.isEmpty(this.f16480O0OooO0Ooo) ? JSONObject.NULL : this.f16480O0OooO0Ooo);
        if (!TextUtils.isEmpty(this.f16481O0o00O0o00)) {
            jSONObject.put("$user_unique_id_type", this.f16481O0o00O0o00);
        }
        if (!TextUtils.isEmpty(this.f16482O0o0OO0o0O)) {
            jSONObject.put("ssid", this.f16482O0o0OO0o0O);
        }
        jSONObject.put("event", "rangersapplog_trace");
        m16454O0OOoO0OOo(jSONObject, f8178OOoOOOoO);
        int i = this.f16484O0oO0O0oO0;
        if (i != O00ooO00oo.oOooOoOooO.UNKNOWN.a) {
            jSONObject.put(o.n0o, i);
        }
        jSONObject.put("datetime", this.f16487O0oo0O0oo0);
        return jSONObject;
    }
}
