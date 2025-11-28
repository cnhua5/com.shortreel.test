package com.bytedance.bdtracker;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.bdtracker.O00ooO00oo;
import com.google.android.gms.common.Scopes;
import com.thinkup.expressad.foundation.on.o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p186o00o0o00o0.OO0OOO0O;

/* renamed from: com.bytedance.bdtracker.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes3.dex */
public class oOoOoOoO extends OO0OOO0O {

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public String f8285OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public String f8286Oo00oOo00o;

    public oOoOoOoO() {
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public OO0OOO0O mo6943O000oO000o(JSONObject jSONObject) {
        super.mo6943O000oO000o(jSONObject);
        this.f8286Oo00oOo00o = jSONObject.optString("event", null);
        this.f8285OOoOOOoO = jSONObject.optString("params", null);
        return this;
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public List mo6944O0OooO0Ooo() {
        List listMo6944O0OooO0Ooo = super.mo6944O0OooO0Ooo();
        ArrayList arrayList = new ArrayList(listMo6944O0OooO0Ooo.size());
        arrayList.addAll(listMo6944O0OooO0Ooo);
        arrayList.addAll(Arrays.asList("event", "varchar", "params", "varchar"));
        return arrayList;
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public void mo6945O0o00O0o00(ContentValues contentValues) {
        super.mo6945O0o00O0o00(contentValues);
        contentValues.put("event", this.f8286Oo00oOo00o);
        contentValues.put("params", this.f8285OOoOOOoO);
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public void mo6946O0o0OO0o0O(JSONObject jSONObject) throws JSONException {
        super.mo6946O0o0OO0o0O(jSONObject);
        jSONObject.put("event", this.f8286Oo00oOo00o);
        jSONObject.put("params", this.f8285OOoOOOoO);
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public String mo6947O0o0oO0o0o() {
        return this.f8286Oo00oOo00o;
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public String mo6948O0oOoO0oOo() {
        return this.f8285OOoOOOoO;
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public String mo6915O0oo0O0oo0() {
        return Scopes.PROFILE;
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
        jSONObject.put("event", this.f8286Oo00oOo00o);
        m16453O0O0oO0O0o(jSONObject, this.f8285OOoOOOoO);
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

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int mo6949oOooOoOooO(Cursor cursor) {
        super.mo6949oOooOoOooO(cursor);
        this.f8286Oo00oOo00o = cursor.getString(14);
        this.f8285OOoOOOoO = cursor.getString(15);
        return 16;
    }

    public oOoOoOoO(String str, String str2) {
        this.f8286Oo00oOo00o = str;
        this.f8285OOoOOOoO = str2;
    }
}
