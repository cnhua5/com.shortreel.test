package p186o00o0o00o0;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.applog.log.LoggerImpl;
import com.bytedance.applog.store.kv.IKVStore;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.oo00oǰoo00o݂ǰ */
/* loaded from: classes3.dex */
public final class C6297oo00ooo00o {

    /* renamed from: oOooOęoOooOၑę */
    public final IKVStore f16827oOooOoOooO;

    public C6297oo00ooo00o(Context context) {
        this.f16827oOooOoOooO = AbstractC6276oO0ooO0o.m16577oOooOoOooO(context, "device_register_oaid_refine");
    }

    /* renamed from: oOooOęoOooOၑę */
    public C6288oOo0OoOo0O m16620oOooOoOooO() {
        String string = this.f16827oOooOoOooO.getString("oaid", "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            return new C6288oOo0OoOo0O(jSONObject.optString("id", null), jSONObject.optString("req_id", null), jSONObject.has("is_track_limited") ? Boolean.valueOf(jSONObject.optBoolean("is_track_limited")) : null, jSONObject.has("take_ms") ? Long.valueOf(jSONObject.optLong("take_ms", -1L)) : null, jSONObject.has("time") ? Long.valueOf(jSONObject.optLong("time", -1L)) : null, jSONObject.has("query_times") ? Integer.valueOf(jSONObject.optInt("query_times", -1)) : null, jSONObject.has("hw_id_version_code") ? Long.valueOf(jSONObject.optLong("hw_id_version_code", -1L)) : null);
        } catch (Throwable th) {
            LoggerImpl.global().error(1, "Oaid#Create model failed", th, new Object[0]);
            return null;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public void m16621oOooooOooo(C6288oOo0OoOo0O c6288oOo0OoOo0O) {
        if (c6288oOo0OoOo0O == null) {
            return;
        }
        this.f16827oOooOoOooO.putString("oaid", c6288oOo0OoOo0O.m16604oOooooOooo().toString());
    }
}
