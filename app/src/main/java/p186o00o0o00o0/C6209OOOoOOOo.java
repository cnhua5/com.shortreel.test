package p186o00o0o00o0;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.OOOoɃOOOoअɃ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C6209OOOoOOOo extends OO0OOO0O {

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public String f16535OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public String f16536Oo00oOo00o;

    public C6209OOOoOOOo() {
        this.f16535OOoOOOoO = null;
        this.f16536Oo00oOo00o = null;
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O000oŠO000o͗Š */
    public OO0OOO0O mo6943O000oO000o(JSONObject jSONObject) {
        super.mo6943O000oO000o(jSONObject);
        this.f16536Oo00oOo00o = jSONObject.optString("params", null);
        this.f16535OOoOOOoO = jSONObject.optString("category", null);
        return this;
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0OooūO0Oooېū */
    public List mo6944O0OooO0Ooo() {
        List listMo6944O0OooO0Ooo = super.mo6944O0OooO0Ooo();
        ArrayList arrayList = new ArrayList(listMo6944O0OooO0Ooo.size());
        arrayList.addAll(listMo6944O0OooO0Ooo);
        arrayList.addAll(Arrays.asList("params", "varchar", "category", "varchar"));
        return arrayList;
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public void mo6945O0o00O0o00(ContentValues contentValues) {
        super.mo6945O0o00O0o00(contentValues);
        contentValues.put("params", this.f16536Oo00oOo00o);
        contentValues.put("category", this.f16535OOoOOOoO);
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public void mo6946O0o0OO0o0O(JSONObject jSONObject) throws JSONException {
        super.mo6946O0o0OO0o0O(jSONObject);
        jSONObject.put("params", this.f16536Oo00oOo00o);
        jSONObject.put("category", this.f16535OOoOOOoO);
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0o0oůO0o0oͻů */
    public String mo6947O0o0oO0o0o() {
        StringBuilder sbM16348oOooooOooo = O0O0oO0O0o.m16348oOooooOooo("param:");
        sbM16348oOooooOooo.append(this.f16536Oo00oOo00o);
        sbM16348oOooooOooo.append(" category:");
        sbM16348oOooooOooo.append(this.f16535OOoOOOoO);
        return sbM16348oOooooOooo.toString();
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public String mo6915O0oo0O0oo0() {
        return "custom_event";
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
        if (AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(this.f16536Oo00oOo00o)) {
            try {
                JSONObject jSONObject2 = new JSONObject(this.f16536Oo00oOo00o);
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object obj = jSONObject2.get(next);
                    if (jSONObject.opt(next) != null) {
                        m16456O0oOOO0oOO().warn(4, this.f16490oOOoooOOoo, "自定义事件存在重复的key", new Object[0]);
                    }
                    jSONObject.put(next, obj);
                }
            } catch (Exception e) {
                m16456O0oOOO0oOO().warn(4, this.f16490oOOoooOOoo, "解析事件参数失败", e);
            }
        }
        return jSONObject;
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: oOooOęoOooOၑę */
    public int mo6949oOooOoOooO(Cursor cursor) {
        super.mo6949oOooOoOooO(cursor);
        this.f16536Oo00oOo00o = cursor.getString(14);
        this.f16535OOoOOOoO = cursor.getString(15);
        return 16;
    }

    public C6209OOOoOOOo(String str, JSONObject jSONObject) {
        this.f16536Oo00oOo00o = null;
        this.f16535OOoOOOoO = str;
        if (jSONObject != null) {
            this.f16536Oo00oOo00o = jSONObject.toString();
        }
        this.f16485O0oOOO0oOO = 0;
    }
}
