package p186o00o0o00o0;

import android.content.Context;
import android.text.TextUtils;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.ooo0oȈooo0oʹȈ */
/* loaded from: classes3.dex */
public class C6316ooo0oooo0o extends AbstractC6282oOOOooOOOo {

    /* renamed from: O000oŠO000o͗Š */
    public final C6210OOo0OOo0 f16877O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final C6322oooooooo f16878O00ooO00oo;

    public C6316ooo0oooo0o(C6210OOo0OOo0 c6210OOo0OOo0, Context context, C6322oooooooo c6322oooooooo) {
        super(false, false);
        this.f16877O000oO000o = c6210OOo0OOo0;
        this.f16878O00ooO00oo = c6322oooooooo;
    }

    @Override // p186o00o0o00o0.AbstractC6282oOOOooOOOo
    /* renamed from: oOooOęoOooOၑę */
    public String mo16365oOooOoOooO() {
        return "Config";
    }

    @Override // p186o00o0o00o0.AbstractC6282oOOOooOOOo
    /* renamed from: oOoooĚoOoooюĚ */
    public boolean mo16366oOooooOooo(JSONObject jSONObject) throws JSONException {
        jSONObject.put("sdk_version", 6170490);
        jSONObject.put("sdk_version_code", 16170089);
        jSONObject.put("sdk_version_name", "6.17.4");
        jSONObject.put("channel", this.f16878O00ooO00oo.m16693O0O0oO0O0o());
        jSONObject.put("not_request_sender", this.f16878O00ooO00oo.f16918oOoOoOoO.getNotReuqestSender() ? 1 : 0);
        OO00OOO00O.m16409O0OOoO0OOo(jSONObject, TTVideoEngineInterface.PLAY_API_KEY_APPID, this.f16878O00ooO00oo.f16918oOoOoOoO.getAid());
        OO00OOO00O.m16409O0OOoO0OOo(jSONObject, "release_build", this.f16878O00ooO00oo.f16918oOoOoOoO.getReleaseBuild());
        OO00OOO00O.m16409O0OOoO0OOo(jSONObject, "user_agent", this.f16878O00ooO00oo.f16903O00ooO00oo.getString("user_agent", null));
        OO00OOO00O.m16409O0OOoO0OOo(jSONObject, "ab_sdk_version", this.f16878O00ooO00oo.f16917oOOoooOOoo.getString("ab_sdk_version", ""));
        String language = this.f16878O00ooO00oo.f16918oOoOoOoO.getLanguage();
        if (TextUtils.isEmpty(language)) {
            language = this.f16878O00ooO00oo.f16903O00ooO00oo.getString("app_language", null);
        }
        OO00OOO00O.m16409O0OOoO0OOo(jSONObject, "app_language", language);
        String region = this.f16878O00ooO00oo.f16918oOoOoOoO.getRegion();
        if (TextUtils.isEmpty(region)) {
            region = this.f16878O00ooO00oo.f16903O00ooO00oo.getString("app_region", null);
        }
        if (TextUtils.isEmpty(region)) {
            region = Locale.getDefault().getCountry();
        }
        OO00OOO00O.m16409O0OOoO0OOo(jSONObject, "app_region", region);
        String string = this.f16878O00ooO00oo.f16917oOOoooOOoo.getString("app_track", null);
        if (!TextUtils.isEmpty(string)) {
            try {
                jSONObject.put("app_track", new JSONObject(string));
            } catch (Throwable th) {
                this.f16877O000oO000o.f16562OoO0OOoO0O.error("JSON handle appTrack failed", th, new Object[0]);
            }
        }
        String string2 = this.f16878O00ooO00oo.f16917oOOoooOOoo.getString("header_custom_info", null);
        if (string2 != null && string2.length() > 0) {
            try {
                JSONObject jSONObject2 = new JSONObject(string2);
                jSONObject2.remove("_debug_flag");
                jSONObject.put("custom", jSONObject2);
            } catch (Throwable th2) {
                this.f16877O000oO000o.f16562OoO0OOoO0O.error("JSON handle failed", th2, new Object[0]);
            }
        }
        String strM16697O0o00O0o00 = this.f16878O00ooO00oo.m16697O0o00O0o00();
        if (!TextUtils.isEmpty(strM16697O0o00O0o00)) {
            OO00OOO00O.m16409O0OOoO0OOo(jSONObject, "user_unique_id", strM16697O0o00O0o00);
        }
        String strM16698O0o0OO0o0O = this.f16878O00ooO00oo.m16698O0o0OO0o0O();
        if (TextUtils.isEmpty(strM16698O0o0OO0o0O)) {
            return true;
        }
        OO00OOO00O.m16409O0OOoO0OOo(jSONObject, "user_unique_id_type", strM16698O0o0OO0o0O);
        return true;
    }
}
