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

/* renamed from: o00o0Ʃo00o0శƩ.o0000Ơo0000ୋƠ, reason: invalid class name */
/* loaded from: classes3.dex */
public class o0000o0000 extends OO0OOO0O {

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public long f16653OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public String f16654Oo00oOo00o;

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public String f16655Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public String f16656Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public String f16657Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public String f16658Oo0oOOo0oO;

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public int f16659OoO0OOoO0O;

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public long f16660OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public String f16661OoO0OoO0;

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public String f16662OoOO0OoOO0;

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public boolean f16663OoOoOOoOoO;

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public Class f16664OoOooOoOoo;

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public boolean f16665OoOoOoOo;

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O000oŠO000o͗Š */
    public OO0OOO0O mo6943O000oO000o(JSONObject jSONObject) {
        super.mo6943O000oO000o(jSONObject);
        this.f16655Oo0OOOo0OO = jSONObject.optString("page_key", "");
        this.f16654Oo00oOo00o = jSONObject.optString("refer_page_key", null);
        this.f16653OOoOOOoO = jSONObject.optLong("duration", 0L);
        this.f16659OoO0OOoO0O = jSONObject.optInt("is_back", 0);
        this.f16656Oo0OoOo0Oo = jSONObject.optString("page_title", "");
        this.f16657Oo0o0Oo0o0 = jSONObject.optString("refer_page_title", null);
        this.f16658Oo0oOOo0oO = jSONObject.optString("page_path", null);
        this.f16661OoO0OoO0 = jSONObject.optString("referrer_page_path", null);
        this.f16665OoOoOoOo = jSONObject.optBoolean("is_custom", false);
        this.f16663OoOoOOoOoO = jSONObject.optBoolean("is_fragment", false);
        this.f16660OoO0oOoO0o = jSONObject.optLong("resume_at", 0L);
        return this;
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0OooūO0Oooېū */
    public List mo6944O0OooO0Ooo() {
        List listMo6944O0OooO0Ooo = super.mo6944O0OooO0Ooo();
        ArrayList arrayList = new ArrayList(listMo6944O0OooO0Ooo.size());
        arrayList.addAll(listMo6944O0OooO0Ooo);
        arrayList.addAll(Arrays.asList("page_key", "varchar", "refer_page_key", "varchar", "duration", TypedValues.Custom.S_INT, "is_back", TypedValues.Custom.S_INT, "last_session", "varchar", "page_title", "varchar", "refer_page_title", "varchar", "page_path", "varchar", "referrer_page_path", "varchar", "is_custom", TypedValues.Custom.S_INT, "is_fragment", TypedValues.Custom.S_INT, "resume_at", TypedValues.Custom.S_INT));
        return arrayList;
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public void mo6945O0o00O0o00(ContentValues contentValues) {
        super.mo6945O0o00O0o00(contentValues);
        contentValues.put("page_key", AbstractC6307ooO0OooO0O.m16675oOoOoOoO(this.f16655Oo0OOOo0OO));
        contentValues.put("refer_page_key", this.f16654Oo00oOo00o);
        contentValues.put("duration", Long.valueOf(this.f16653OOoOOOoO));
        contentValues.put("is_back", Integer.valueOf(this.f16659OoO0OOoO0O));
        contentValues.put("last_session", this.f16662OoOO0OoOO0);
        contentValues.put("page_title", this.f16656Oo0OoOo0Oo);
        contentValues.put("refer_page_title", this.f16657Oo0o0Oo0o0);
        contentValues.put("page_path", this.f16658Oo0oOOo0oO);
        contentValues.put("referrer_page_path", this.f16661OoO0OoO0);
        contentValues.put("is_custom", Integer.valueOf(this.f16665OoOoOoOo ? 1 : 0));
        contentValues.put("is_fragment", Integer.valueOf(this.f16663OoOoOOoOoO ? 1 : 0));
        long j = this.f16660OoO0oOoO0o;
        if (j <= 0) {
            j = this.f16476O00ooO00oo;
        }
        contentValues.put("resume_at", Long.valueOf(j));
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public void mo6946O0o0OO0o0O(JSONObject jSONObject) throws JSONException {
        super.mo6946O0o0OO0o0O(jSONObject);
        jSONObject.put("page_key", AbstractC6307ooO0OooO0O.m16675oOoOoOoO(this.f16655Oo0OOOo0OO));
        jSONObject.put("refer_page_key", this.f16654Oo00oOo00o);
        jSONObject.put("duration", this.f16653OOoOOOoO);
        jSONObject.put("is_back", this.f16659OoO0OOoO0O);
        jSONObject.put("page_title", this.f16656Oo0OoOo0Oo);
        jSONObject.put("refer_page_title", this.f16657Oo0o0Oo0o0);
        jSONObject.put("page_path", this.f16658Oo0oOOo0oO);
        jSONObject.put("referrer_page_path", this.f16661OoO0OoO0);
        jSONObject.put("is_custom", this.f16665OoOoOoOo);
        jSONObject.put("is_fragment", this.f16663OoOoOOoOoO);
        jSONObject.put("resume_at", this.f16660OoO0oOoO0o);
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0o0oůO0o0oͻů */
    public String mo6947O0o0oO0o0o() {
        return AbstractC6307ooO0OooO0O.m16675oOoOoOoO(this.f16655Oo0OOOo0OO) + ", " + this.f16653OOoOOOoO;
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public String mo6915O0oo0O0oo0() {
        return "page";
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: OOOoźOOOoօź */
    public JSONObject mo6916OOOoOOOo() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        long j = this.f16660OoO0oOoO0o;
        if (j <= 0) {
            j = this.f16476O00ooO00oo;
        }
        jSONObject.put("local_time_ms", j);
        jSONObject.put("datetime", OO0OOO0O.m16449O0Oo0O0Oo0(j));
        jSONObject.put("tea_event_index", this.f16477O0O0oO0O0o);
        jSONObject.put("session_id", this.f16478O0OOoO0OOo);
        long j2 = this.f16479O0Oo0O0Oo0;
        if (j2 > 0) {
            jSONObject.put("user_id", j2);
        }
        jSONObject.put("user_unique_id", TextUtils.isEmpty(this.f16480O0OooO0Ooo) ? JSONObject.NULL : this.f16480O0OooO0Ooo);
        if (!TextUtils.isEmpty(this.f16481O0o00O0o00)) {
            jSONObject.put("$user_unique_id_type", this.f16481O0o00O0o00);
        }
        if (!TextUtils.isEmpty(this.f16482O0o0OO0o0O)) {
            jSONObject.put("ssid", this.f16482O0o0OO0o0O);
        }
        jSONObject.put("event", "bav2b_page");
        jSONObject.put("is_bav", 1);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("page_key", AbstractC6307ooO0OooO0O.m16675oOoOoOoO(this.f16655Oo0OOOo0OO));
        jSONObject2.put("refer_page_key", this.f16654Oo00oOo00o);
        jSONObject2.put("is_back", this.f16659OoO0OOoO0O);
        jSONObject2.put("duration", this.f16653OOoOOOoO);
        jSONObject2.put("page_title", this.f16656Oo0OoOo0Oo);
        jSONObject2.put("refer_page_title", this.f16657Oo0o0Oo0o0);
        jSONObject2.put("page_path", this.f16658Oo0oOOo0oO);
        jSONObject2.put("referrer_page_path", this.f16661OoO0OoO0);
        m16454O0OOoO0OOo(jSONObject, jSONObject2);
        return jSONObject;
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public boolean m16511OOoOOOoO() {
        return this.f16653OOoOOOoO == -1;
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: oOooOęoOooOၑę */
    public int mo6949oOooOoOooO(Cursor cursor) {
        super.mo6949oOooOoOooO(cursor);
        this.f16655Oo0OOOo0OO = cursor.getString(14);
        this.f16654Oo00oOo00o = cursor.getString(15);
        this.f16653OOoOOOoO = cursor.getLong(16);
        this.f16659OoO0OOoO0O = cursor.getInt(17);
        this.f16662OoOO0OoOO0 = cursor.getString(18);
        this.f16656Oo0OoOo0Oo = cursor.getString(19);
        this.f16657Oo0o0Oo0o0 = cursor.getString(20);
        this.f16658Oo0oOOo0oO = cursor.getString(21);
        this.f16661OoO0OoO0 = cursor.getString(22);
        this.f16665OoOoOoOo = cursor.getInt(23) == 1;
        this.f16663OoOoOOoOoO = cursor.getInt(24) == 1;
        this.f16660OoO0oOoO0o = cursor.getLong(25);
        return 26;
    }
}
