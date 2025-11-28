package com.bytedance.bdtracker;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.bytedance.bdtracker.O00ooO00oo;
import com.thinkup.expressad.foundation.on.o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p186o00o0o00o0.OO0OOO0O;

/* renamed from: com.bytedance.bdtracker.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C2762oOooOoOooO extends OO0OOO0O {

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public String f8287OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public boolean f8288Oo00oOo00o;

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public String f8289Oo0OOOo0OO;

    public C2762oOooOoOooO() {
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O000oŠO000o͗Š */
    public OO0OOO0O mo6943O000oO000o(JSONObject jSONObject) {
        super.mo6943O000oO000o(jSONObject);
        this.f8289Oo0OOOo0OO = jSONObject.optString("event", null);
        this.f8287OOoOOOoO = jSONObject.optString("params", null);
        this.f8288Oo00oOo00o = jSONObject.optBoolean("is_bav", false);
        return this;
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0OooūO0Oooېū */
    public List mo6944O0OooO0Ooo() {
        List listMo6944O0OooO0Ooo = super.mo6944O0OooO0Ooo();
        ArrayList arrayList = new ArrayList(listMo6944O0OooO0Ooo.size());
        arrayList.addAll(listMo6944O0OooO0Ooo);
        arrayList.addAll(Arrays.asList("event", "varchar", "params", "varchar", "is_bav", TypedValues.Custom.S_INT));
        return arrayList;
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public void mo6945O0o00O0o00(ContentValues contentValues) {
        super.mo6945O0o00O0o00(contentValues);
        contentValues.put("event", this.f8289Oo0OOOo0OO);
        if (this.f8288Oo00oOo00o && this.f8287OOoOOOoO == null) {
            try {
                mo6950OOoOOOoO();
            } catch (Throwable th) {
                m16456O0oOOO0oOO().error(4, this.f16490oOOoooOOoo, "Fill params failed", th, new Object[0]);
            }
        }
        contentValues.put("params", this.f8287OOoOOOoO);
        contentValues.put("is_bav", Integer.valueOf(this.f8288Oo00oOo00o ? 1 : 0));
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public void mo6946O0o0OO0o0O(JSONObject jSONObject) throws JSONException {
        super.mo6946O0o0OO0o0O(jSONObject);
        jSONObject.put("event", this.f8289Oo0OOOo0OO);
        if (this.f8288Oo00oOo00o && this.f8287OOoOOOoO == null) {
            mo6950OOoOOOoO();
        }
        jSONObject.put("params", this.f8287OOoOOOoO);
        jSONObject.put("is_bav", this.f8288Oo00oOo00o);
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0o0oůO0o0oͻů */
    public String mo6947O0o0oO0o0o() {
        return this.f8289Oo0OOOo0OO;
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0oOoųO0oOoৈų */
    public String mo6948O0oOoO0oOo() {
        return this.f8287OOoOOOoO;
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public String mo6915O0oo0O0oo0() {
        return "eventv3";
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: OOOoźOOOoօź */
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
        jSONObject.put("event", this.f8289Oo0OOOo0OO);
        if (this.f8288Oo00oOo00o) {
            jSONObject.put("is_bav", 1);
        }
        if (this.f8288Oo00oOo00o && this.f8287OOoOOOoO == null) {
            mo6950OOoOOOoO();
        }
        m16453O0O0oO0O0o(jSONObject, this.f8287OOoOOOoO);
        int i = this.f16484O0oO0O0oO0;
        if (i != O00ooO00oo.oOooOoOooO.UNKNOWN.a) {
            jSONObject.put(o.n0o, i);
        }
        jSONObject.put("datetime", this.f16487O0oo0O0oo0);
        if (!TextUtils.isEmpty(this.f16483O0o0oO0o0o)) {
            jSONObject.put("ab_sdk_version", this.f16483O0o0oO0o0o);
        }
        return jSONObject;
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public void mo6950OOoOOOoO() {
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: oOooOęoOooOၑę */
    public int mo6949oOooOoOooO(Cursor cursor) {
        super.mo6949oOooOoOooO(cursor);
        this.f8289Oo0OOOo0OO = cursor.getString(14);
        this.f8287OOoOOOoO = cursor.getString(15);
        this.f8288Oo00oOo00o = cursor.getInt(16) == 1;
        return 17;
    }

    public C2762oOooOoOooO(String str) {
        this.f8289Oo0OOOo0OO = str;
    }

    public C2762oOooOoOooO(String str, String str2, boolean z, String str3) {
        this.f16486O0oOoO0oOo = str;
        this.f8289Oo0OOOo0OO = str2;
        this.f8288Oo00oOo00o = z;
        this.f8287OOoOOOoO = str3;
        this.f16485O0oOOO0oOO = 0;
    }

    public C2762oOooOoOooO(String str, String str2, boolean z, String str3, int i) {
        this.f16486O0oOoO0oOo = str;
        this.f8289Oo0OOOo0OO = str2;
        this.f8288Oo00oOo00o = z;
        this.f8287OOoOOOoO = str3;
        this.f16485O0oOOO0oOO = i;
    }

    public C2762oOooOoOooO(String str, boolean z) {
        this.f8289Oo0OOOo0OO = str;
        this.f8288Oo00oOo00o = z;
    }

    public C2762oOooOoOooO(String str, JSONObject jSONObject) {
        this.f8289Oo0OOOo0OO = str;
        this.f16489O0ooO0oo = jSONObject;
    }
}
