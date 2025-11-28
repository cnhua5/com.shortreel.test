package p186o00o0o00o0;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.OoO0oƋOoO0oǯƋ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C6227OoO0oOoO0o extends OO0OOO0O {

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public int f16617OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public String f16618Oo00oOo00o;

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public boolean f16619Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public String f16620Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public int f16621Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public String f16622Oo0oOOo0oO;

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public boolean f16623OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public String f16624OoO0OoO0;

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O000oŠO000o͗Š */
    public OO0OOO0O mo6943O000oO000o(JSONObject jSONObject) {
        m16456O0oOOO0oOO().error(4, this.f16490oOOoooOOoo, "Not allowed", new Object[0]);
        return null;
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0OooūO0Oooېū */
    public List mo6944O0OooO0Ooo() {
        List listMo6944O0OooO0Ooo = super.mo6944O0OooO0Ooo();
        ArrayList arrayList = new ArrayList(listMo6944O0OooO0Ooo.size());
        arrayList.addAll(listMo6944O0OooO0Ooo);
        arrayList.addAll(Arrays.asList("ver_name", "varchar", "ver_code", TypedValues.Custom.S_INT, "last_session", "varchar", "is_first_time", TypedValues.Custom.S_INT, "page_title", "varchar", "page_key", "varchar", "resume_from_background", TypedValues.Custom.S_INT));
        return arrayList;
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public void mo6945O0o00O0o00(ContentValues contentValues) {
        super.mo6945O0o00O0o00(contentValues);
        contentValues.put("ver_name", this.f16618Oo00oOo00o);
        contentValues.put("ver_code", Integer.valueOf(this.f16617OOoOOOoO));
        contentValues.put("last_session", this.f16620Oo0OoOo0Oo);
        contentValues.put("is_first_time", Integer.valueOf(this.f16621Oo0o0Oo0o0));
        contentValues.put("page_title", this.f16622Oo0oOOo0oO);
        contentValues.put("page_key", this.f16624OoO0OoO0);
        contentValues.put("resume_from_background", Integer.valueOf(this.f16623OoO0oOoO0o ? 1 : 0));
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public void mo6946O0o0OO0o0O(JSONObject jSONObject) {
        m16456O0oOOO0oOO().error(4, this.f16490oOOoooOOoo, "Not allowed", new Object[0]);
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0o0oůO0o0oͻů */
    public String mo6947O0o0oO0o0o() {
        return this.f16619Oo0OOOo0OO ? "bg" : "fg";
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public String mo6915O0oo0O0oo0() {
        return "launch";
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
        boolean z = this.f16619Oo0OOOo0OO;
        if (z) {
            jSONObject.put("is_background", z);
        }
        jSONObject.put("datetime", this.f16487O0oo0O0oo0);
        if (!TextUtils.isEmpty(this.f16483O0o0oO0o0o)) {
            jSONObject.put("ab_sdk_version", this.f16483O0o0oO0o0o);
        }
        C6210OOo0OOo0 c6210OOo0OOo0M16359oOooooOooo = O0OOoO0OOo.m16359oOooooOooo(this.f16486O0oOoO0oOo);
        if (c6210OOo0OOo0M16359oOooooOooo != null) {
            String deepLinkUrl = c6210OOo0OOo0M16359oOooooOooo.getDeepLinkUrl();
            if (!TextUtils.isEmpty(deepLinkUrl)) {
                jSONObject.put("$deeplink_url", deepLinkUrl);
            }
        }
        if (!TextUtils.isEmpty(this.f16620Oo0OoOo0Oo)) {
            jSONObject.put("uuid_changed", true);
            jSONObject.put("original_session_id", this.f16620Oo0OoOo0Oo);
        }
        if (this.f16621Oo0o0Oo0o0 == 1) {
            jSONObject.put("$is_first_time", "true");
        }
        jSONObject.put("$page_title", TextUtils.isEmpty(this.f16622Oo0oOOo0oO) ? "" : this.f16622Oo0oOOo0oO);
        jSONObject.put("$page_key", TextUtils.isEmpty(this.f16624OoO0OoO0) ? "" : this.f16624OoO0OoO0);
        jSONObject.put("$resume_from_background", this.f16623OoO0oOoO0o ? "true" : "false");
        return jSONObject;
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: oOooOęoOooOၑę */
    public int mo6949oOooOoOooO(Cursor cursor) {
        super.mo6949oOooOoOooO(cursor);
        this.f16618Oo00oOo00o = cursor.getString(14);
        this.f16617OOoOOOoO = cursor.getInt(15);
        this.f16620Oo0OoOo0Oo = cursor.getString(16);
        this.f16621Oo0o0Oo0o0 = cursor.getInt(17);
        this.f16622Oo0oOOo0oO = cursor.getString(18);
        this.f16624OoO0OoO0 = cursor.getString(19);
        this.f16623OoO0oOoO0o = cursor.getInt(20) == 1;
        return 21;
    }
}
