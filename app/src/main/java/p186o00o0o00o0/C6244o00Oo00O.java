package p186o00o0o00o0;

import android.content.Context;
import com.bytedance.applog.store.kv.IKVStore;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.o00OƦo00O॔Ʀ */
/* loaded from: classes3.dex */
public class C6244o00Oo00O extends AbstractC6282oOOOooOOOo {

    /* renamed from: O000oŠO000o͗Š */
    public final C6322oooooooo f16687O000oO000o;

    public C6244o00Oo00O(Context context, C6322oooooooo c6322oooooooo, OO00OOO00O oo00ooo00o) {
        super(true, false, false);
        this.f16687O000oO000o = c6322oooooooo;
    }

    @Override // p186o00o0o00o0.AbstractC6282oOOOooOOOo
    /* renamed from: oOooOęoOooOၑę */
    public String mo16365oOooOoOooO() {
        return "ServerId";
    }

    @Override // p186o00o0o00o0.AbstractC6282oOOOooOOOo
    /* renamed from: oOoooĚoOoooюĚ */
    public boolean mo16366oOooooOooo(JSONObject jSONObject) throws JSONException {
        IKVStore iKVStore = this.f16687O000oO000o.f16903O00ooO00oo;
        String string = iKVStore.getString("device_id", null);
        OO00OOO00O.m16409O0OOoO0OOo(jSONObject, "device_id", string);
        String string2 = iKVStore.getString("bd_did", null);
        OO00OOO00O.m16409O0OOoO0OOo(jSONObject, "bd_did", string2);
        String string3 = iKVStore.getString("install_id", null);
        String string4 = iKVStore.getString(this.f16687O000oO000o.m16696O0OooO0Ooo(), null);
        OO00OOO00O.m16409O0OOoO0OOo(jSONObject, "install_id", string3);
        OO00OOO00O.m16409O0OOoO0OOo(jSONObject, "ssid", string4);
        long j = 0;
        long j2 = iKVStore.getLong("register_time", 0L);
        if ((AbstractC6307ooO0OooO0O.m16653O0oo0O0oo0(string3) && ((AbstractC6307ooO0OooO0O.m16653O0oo0O0oo0(string) || AbstractC6307ooO0OooO0O.m16653O0oo0O0oo0(string2)) && AbstractC6307ooO0OooO0O.m16653O0oo0O0oo0(string4))) || j2 == 0) {
            j = j2;
        } else {
            this.f16687O000oO000o.f16903O00ooO00oo.putLong("register_time", 0L);
        }
        jSONObject.put("register_time", j);
        return true;
    }
}
