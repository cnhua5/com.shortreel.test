package p186o00o0o00o0;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.bytedance.applog.log.AbstractAppLogLogger;
import com.bytedance.applog.log.IAppLogLogger;
import com.bytedance.applog.log.LoggerImpl;
import com.bytedance.bdtracker.C2762oOooOoOooO;
import com.bytedance.bdtracker.O000oO000o;
import com.bytedance.bdtracker.oOoOoOoO;
import com.google.android.gms.common.Scopes;
import com.thinkup.expressad.foundation.on.o;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.OO0OȲOO0OൊȲ */
/* loaded from: classes3.dex */
public abstract class OO0OOO0O implements Cloneable {

    /* renamed from: OOOoźOOOoօź */
    public static final SimpleDateFormat f16473OOOoOOOo = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);

    /* renamed from: OOo0ŻOOo0૭Ż */
    public static final AbstractC6287oOo00oOo00 f16474OOo0OOo0 = new oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š */
    public long f16475O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public long f16476O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public long f16477O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public String f16478O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public long f16479O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public String f16480O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public String f16481O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public String f16482O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů */
    public String f16483O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű */
    public int f16484O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public int f16485O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų */
    public String f16486O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public String f16487O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ */
    public String f16488O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ */
    public JSONObject f16489O0ooO0oo;

    /* renamed from: oOOooşoOOooವş */
    public List f16490oOOoooOOoo;

    /* renamed from: o00o0Ʃo00o0శƩ.OO0OȲOO0OൊȲ$oOooOęoOooOၑę */
    public static class oOooOoOooO extends AbstractC6287oOo00oOo00 {
        @Override // p186o00o0o00o0.AbstractC6287oOo00oOo00
        /* renamed from: oOooOęoOooOၑę */
        public Object mo16373oOooOoOooO(Object[] objArr) {
            return OO0OOO0O.m16450OOo0OOo0();
        }
    }

    public OO0OOO0O() {
        m16452O00ooO00oo(0L);
        this.f16490oOOoooOOoo = Collections.singletonList(mo6915O0oo0O0oo0());
        this.f16488O0oooO0ooo = AbstractC6307ooO0OooO0O.m16665OoO0oOoO0o();
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static String m16449O0Oo0O0Oo0(long j) {
        return f16473OOOoOOOo.format(new Date(j));
    }

    /* renamed from: OOo0ŻOOo0૭Ż */
    public static HashMap m16450OOo0OOo0() {
        HashMap map = new HashMap();
        map.put("page", new o0000o0000());
        map.put("launch", new C6227OoO0oOoO0o());
        map.put("terminate", new C6252o0OOo0OO());
        map.put("packV2", new C6233Ooo0OOoo0O());
        map.put("eventv3", new C2762oOooOoOooO());
        map.put("custom_event", new C6209OOOoOOOo());
        map.put(Scopes.PROFILE, new oOoOoOoO(null, null));
        map.put("trace", new O000oO000o());
        return map;
    }

    /* renamed from: oOOooşoOOooವş */
    public static OO0OOO0O m16451oOOoooOOoo(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return ((OO0OOO0O) ((HashMap) f16474OOo0OOo0.m16602oOooooOooo(new Object[0])).get(jSONObject.optString("k_cls", ""))).clone().mo6943O000oO000o(jSONObject);
        } catch (Throwable th) {
            LoggerImpl.global().error(4, "JSON handle failed", th, new Object[0]);
            return null;
        }
    }

    /* renamed from: O000oŠO000o͗Š */
    public OO0OOO0O mo6943O000oO000o(JSONObject jSONObject) {
        this.f16476O00ooO00oo = jSONObject.optLong("local_time_ms", 0L);
        this.f16475O000oO000o = 0L;
        this.f16477O0O0oO0O0o = 0L;
        this.f16484O0oO0O0oO0 = 0;
        this.f16479O0Oo0O0Oo0 = 0L;
        this.f16478O0OOoO0OOo = null;
        this.f16480O0OooO0Ooo = null;
        this.f16481O0o00O0o00 = null;
        this.f16482O0o0OO0o0O = null;
        this.f16483O0o0oO0o0o = null;
        this.f16486O0oOoO0oOo = jSONObject.optString("_app_id");
        this.f16489O0ooO0oo = jSONObject.optJSONObject("properties");
        this.f16488O0oooO0ooo = jSONObject.optString("local_event_id", AbstractC6307ooO0OooO0O.m16665OoO0oOoO0o());
        return this;
    }

    /* renamed from: O00ooťO00ooӂť */
    public void m16452O00ooO00oo(long j) {
        if (j == 0) {
            j = System.currentTimeMillis();
        }
        this.f16476O00ooO00oo = j;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public void m16453O0O0oO0O0o(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            m16454O0OOoO0OOo(jSONObject, new JSONObject());
            return;
        }
        try {
            m16454O0OOoO0OOo(jSONObject, new JSONObject(str));
        } catch (Throwable th) {
            m16456O0oOOO0oOO().error(4, this.f16490oOOoooOOoo, "Merge params failed", th, new Object[0]);
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public void m16454O0OOoO0OOo(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObject3 = new JSONObject();
        if (jSONObject2 != null && jSONObject2.length() > 0) {
            AbstractC6307ooO0OooO0O.m16667OoOO0OoOO0(jSONObject2, jSONObject3);
        }
        JSONObject jSONObject4 = this.f16489O0ooO0oo;
        if (jSONObject4 != null && jSONObject4.length() > 0) {
            AbstractC6307ooO0OooO0O.m16667OoOO0OoOO0(this.f16489O0ooO0oo, jSONObject3);
        }
        try {
            jSONObject.put("params", jSONObject3);
        } catch (Throwable th) {
            m16456O0oOOO0oOO().error(4, this.f16490oOOoooOOoo, "Merge params failed", th, new Object[0]);
        }
    }

    /* renamed from: O0OooūO0Oooېū */
    public List mo6944O0OooO0Ooo() {
        return Arrays.asList("_id", "integer primary key autoincrement", "local_time_ms", TypedValues.Custom.S_INT, "tea_event_index", TypedValues.Custom.S_INT, o.n0o, TypedValues.Custom.S_INT, "user_id", TypedValues.Custom.S_INT, "session_id", "varchar", "user_unique_id", "varchar", "user_unique_id_type", "varchar", "ssid", "varchar", "ab_sdk_version", "varchar", "event_type", TypedValues.Custom.S_INT, "_app_id", "varchar", "properties", "varchar", "local_event_id", "varchar");
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public void mo6945O0o00O0o00(ContentValues contentValues) {
        contentValues.put("local_time_ms", Long.valueOf(this.f16476O00ooO00oo));
        contentValues.put("tea_event_index", Long.valueOf(this.f16477O0O0oO0O0o));
        contentValues.put(o.n0o, Integer.valueOf(this.f16484O0oO0O0oO0));
        contentValues.put("user_id", Long.valueOf(this.f16479O0Oo0O0Oo0));
        contentValues.put("session_id", this.f16478O0OOoO0OOo);
        contentValues.put("user_unique_id", AbstractC6307ooO0OooO0O.m16675oOoOoOoO(this.f16480O0OooO0Ooo));
        contentValues.put("user_unique_id_type", this.f16481O0o00O0o00);
        contentValues.put("ssid", this.f16482O0o0OO0o0O);
        contentValues.put("ab_sdk_version", this.f16483O0o0oO0o0o);
        contentValues.put("event_type", Integer.valueOf(this.f16485O0oOOO0oOO));
        contentValues.put("_app_id", this.f16486O0oOoO0oOo);
        JSONObject jSONObject = this.f16489O0ooO0oo;
        contentValues.put("properties", jSONObject != null ? jSONObject.toString() : "");
        contentValues.put("local_event_id", this.f16488O0oooO0ooo);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public void mo6946O0o0OO0o0O(JSONObject jSONObject) throws JSONException {
        jSONObject.put("local_time_ms", this.f16476O00ooO00oo);
        jSONObject.put("_app_id", this.f16486O0oOoO0oOo);
        jSONObject.put("properties", this.f16489O0ooO0oo);
        jSONObject.put("local_event_id", this.f16488O0oooO0ooo);
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public String mo6947O0o0oO0o0o() {
        StringBuilder sbM16348oOooooOooo = O0O0oO0O0o.m16348oOooooOooo("sid:");
        sbM16348oOooooOooo.append(this.f16478O0OOoO0OOo);
        return sbM16348oOooooOooo.toString();
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public OO0OOO0O clone() {
        try {
            OO0OOO0O oo0ooo0o = (OO0OOO0O) super.clone();
            oo0ooo0o.f16488O0oooO0ooo = AbstractC6307ooO0OooO0O.m16665OoO0oOoO0o();
            return oo0ooo0o;
        } catch (CloneNotSupportedException e) {
            m16456O0oOOO0oOO().error(4, this.f16490oOOoooOOoo, "Clone data failed", e, new Object[0]);
            return null;
        }
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public IAppLogLogger m16456O0oOOO0oOO() {
        IAppLogLogger logger = AbstractAppLogLogger.getLogger(this.f16486O0oOoO0oOo);
        return logger != null ? logger : LoggerImpl.global();
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public String mo6948O0oOoO0oOo() {
        return null;
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public abstract String mo6915O0oo0O0oo0();

    /* renamed from: O0oooŷO0oooـŷ */
    public final JSONObject m16457O0oooO0ooo() {
        JSONObject jSONObject = new JSONObject();
        try {
            this.f16487O0oo0O0oo0 = m16449O0Oo0O0Oo0(this.f16476O00ooO00oo);
            return mo6916OOOoOOOo();
        } catch (JSONException e) {
            m16456O0oOOO0oOO().error(4, this.f16490oOOoooOOoo, "JSON handle failed", e, new Object[0]);
            return jSONObject;
        }
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public final JSONObject m16458O0ooO0oo() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("k_cls", mo6915O0oo0O0oo0());
            mo6946O0o0OO0o0O(jSONObject);
            return jSONObject;
        } catch (JSONException e) {
            m16456O0oOOO0oOO().error(4, this.f16490oOOoooOOoo, "JSON handle failed", e, new Object[0]);
            return jSONObject;
        }
    }

    /* renamed from: OOOoźOOOoօź */
    public abstract JSONObject mo6916OOOoOOOo();

    /* renamed from: oOoOŞoOoO๓Ş */
    public final String m16459oOoOoOoO() {
        List listMo6944O0OooO0Ooo = mo6944O0OooO0Ooo();
        if (listMo6944O0OooO0Ooo == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(128);
        sb.append("create table if not exists ");
        sb.append(mo6915O0oo0O0oo0());
        sb.append("(");
        for (int i = 0; i < listMo6944O0OooO0Ooo.size(); i += 2) {
            sb.append((String) listMo6944O0OooO0Ooo.get(i));
            sb.append(" ");
            sb.append((String) listMo6944O0OooO0Ooo.get(i + 1));
            sb.append(",");
        }
        sb.delete(sb.length() - 1, sb.length());
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: oOooOęoOooOၑę */
    public int mo6949oOooOoOooO(Cursor cursor) {
        this.f16475O000oO000o = cursor.getLong(0);
        this.f16476O00ooO00oo = cursor.getLong(1);
        this.f16477O0O0oO0O0o = cursor.getLong(2);
        this.f16484O0oO0O0oO0 = cursor.getInt(3);
        this.f16479O0Oo0O0Oo0 = cursor.getLong(4);
        this.f16478O0OOoO0OOo = cursor.getString(5);
        this.f16480O0OooO0Ooo = cursor.getString(6);
        this.f16481O0o00O0o00 = cursor.getString(7);
        this.f16482O0o0OO0o0O = cursor.getString(8);
        this.f16483O0o0oO0o0o = cursor.getString(9);
        this.f16485O0oOOO0oOO = cursor.getInt(10);
        this.f16486O0oOoO0oOo = cursor.getString(11);
        String string = cursor.getString(12);
        this.f16488O0oooO0ooo = cursor.getString(13);
        this.f16489O0ooO0oo = new JSONObject();
        if (!TextUtils.isEmpty(string)) {
            try {
                this.f16489O0ooO0oo = new JSONObject(string);
            } catch (Exception unused) {
            }
        }
        return 14;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public final ContentValues m16460oOooooOooo(ContentValues contentValues) {
        if (contentValues == null) {
            contentValues = new ContentValues();
        } else {
            contentValues.clear();
        }
        mo6945O0o00O0o00(contentValues);
        return contentValues;
    }

    public String toString() {
        String strMo6915O0oo0O0oo0 = mo6915O0oo0O0oo0();
        if (!getClass().getSimpleName().equalsIgnoreCase(strMo6915O0oo0O0oo0)) {
            strMo6915O0oo0O0oo0 = strMo6915O0oo0O0oo0 + ", " + getClass().getSimpleName();
        }
        String strSubstring = this.f16478O0OOoO0OOo;
        if (strSubstring != null) {
            int iIndexOf = strSubstring.indexOf("-");
            if (iIndexOf >= 0) {
                strSubstring = strSubstring.substring(0, iIndexOf);
            }
        } else {
            strSubstring = "-";
        }
        return "{" + strMo6915O0oo0O0oo0 + ", " + mo6947O0o0oO0o0o() + ", " + strSubstring + ", " + this.f16476O00ooO00oo + ", " + this.f16477O0O0oO0O0o + ", " + this.f16478O0OOoO0OOo + "}";
    }
}
