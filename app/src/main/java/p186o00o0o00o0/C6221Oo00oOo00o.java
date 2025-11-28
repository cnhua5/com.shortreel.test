package p186o00o0o00o0;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.applog.DynamicValueCallback;
import com.bytedance.applog.log.LoggerImpl;
import com.bytedance.applog.store.kv.IKVStore;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.Oo00oƀOo00oરƀ */
/* loaded from: classes3.dex */
public final class C6221Oo00oOo00o extends AbstractC6282oOOOooOOOo {

    /* renamed from: O000oŠO000o͗Š */
    public final Context f16601O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final C6322oooooooo f16602O00ooO00oo;

    public C6221Oo00oOo00o(Context context, C6322oooooooo c6322oooooooo) {
        super(true, false);
        this.f16601O000oO000o = context;
        this.f16602O00ooO00oo = c6322oooooooo;
    }

    @Override // p186o00o0o00o0.AbstractC6282oOOOooOOOo
    /* renamed from: oOooOęoOooOၑę */
    public String mo16365oOooOoOooO() {
        return "Oaid";
    }

    @Override // p186o00o0o00o0.AbstractC6282oOOOooOOOo
    /* renamed from: oOoooĚoOoooюĚ */
    public boolean mo16366oOooooOooo(JSONObject jSONObject) throws JSONException {
        C6322oooooooo c6322oooooooo = this.f16602O00ooO00oo;
        IKVStore iKVStore = c6322oooooooo.f16903O00ooO00oo;
        if (!c6322oooooooo.m16702O0oOoO0oOo()) {
            return true;
        }
        DynamicValueCallback<String> customOaidCallback = this.f16602O00ooO00oo.f16918oOoOoOoO.getCustomOaidCallback();
        if (customOaidCallback == null || TextUtils.isEmpty(customOaidCallback.get())) {
            LoggerImpl.global().debug("use default oaid", new Object[0]);
            Map mapM16570oOoOoOoO = AbstractC6271oO0OOoO0OO.m16570oOoOoOoO(this.f16601O000oO000o);
            if (mapM16570oOoOoOoO == null) {
                return false;
            }
            jSONObject.put("oaid", new JSONObject(mapM16570oOoOoOoO));
            return true;
        }
        LoggerImpl.global().debug("use custom oaid", new Object[0]);
        HashMap map = new HashMap();
        map.put("id", customOaidCallback.get());
        map.put("req_id", UUID.randomUUID().toString());
        map.put("take_ms", "1");
        map.put("time", "" + System.currentTimeMillis());
        map.put("query_times", "1");
        map.put("is_track_limited", "false");
        jSONObject.put("oaid", new JSONObject(map));
        return true;
    }
}
