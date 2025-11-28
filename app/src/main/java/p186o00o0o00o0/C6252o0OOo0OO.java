package p186o00o0o00o0;

import android.content.ContentValues;
import android.text.TextUtils;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.o0OOƵo0OOཱྀƵ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C6252o0OOo0OO extends OO0OOO0O {

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public long f16708OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public long f16709Oo00oOo00o;

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public String f16710Oo0OOOo0OO;

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O000oŠO000o͗Š */
    public OO0OOO0O mo6943O000oO000o(JSONObject jSONObject) {
        m16456O0oOOO0oOO().error(4, this.f16490oOOoooOOoo, "Not allowed", new Object[0]);
        return this;
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0OooūO0Oooېū */
    public List mo6944O0OooO0Ooo() {
        return null;
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public void mo6945O0o00O0o00(ContentValues contentValues) {
        m16456O0oOOO0oOO().error(4, this.f16490oOOoooOOoo, "Not allowed", new Object[0]);
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public void mo6946O0o0OO0o0O(JSONObject jSONObject) {
        m16456O0oOOO0oOO().error(4, this.f16490oOOoooOOoo, "Not allowed", new Object[0]);
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0o0oůO0o0oͻů */
    public String mo6947O0o0oO0o0o() {
        return String.valueOf(this.f16708OOoOOOoO);
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public String mo6915O0oo0O0oo0() {
        return "terminate";
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: OOOoźOOOoօź */
    public JSONObject mo6916OOOoOOOo() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("local_time_ms", this.f16476O00ooO00oo);
        jSONObject.put("tea_event_index", this.f16477O0O0oO0O0o);
        jSONObject.put("session_id", this.f16478O0OOoO0OOo);
        jSONObject.put("stop_timestamp", this.f16709Oo00oOo00o / 1000);
        jSONObject.put("duration", this.f16708OOoOOOoO / 1000);
        jSONObject.put("datetime", this.f16487O0oo0O0oo0);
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
        if (!TextUtils.isEmpty(this.f16483O0o0oO0o0o)) {
            jSONObject.put("ab_sdk_version", this.f16483O0o0oO0o0o);
        }
        if (!TextUtils.isEmpty(this.f16710Oo0OOOo0OO)) {
            jSONObject.put("uuid_changed", true);
            if (!TextUtils.equals(this.f16710Oo0OOOo0OO, this.f16478O0OOoO0OOo)) {
                jSONObject.put("original_session_id", this.f16710Oo0OOOo0OO);
            }
        }
        return jSONObject;
    }
}
