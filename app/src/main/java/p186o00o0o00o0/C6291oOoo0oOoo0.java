package p186o00o0o00o0;

import android.os.Build;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.oOoo0ǬoOoo0ŒǬ */
/* loaded from: classes3.dex */
public class C6291oOoo0oOoo0 extends AbstractC6282oOOOooOOOo {

    /* renamed from: O000oŠO000o͗Š */
    public final C6322oooooooo f16805O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final C6210OOo0OOo0 f16806O00ooO00oo;

    public C6291oOoo0oOoo0(C6210OOo0OOo0 c6210OOo0OOo0, C6322oooooooo c6322oooooooo) {
        super(true, false);
        this.f16806O00ooO00oo = c6210OOo0OOo0;
        this.f16805O000oO000o = c6322oooooooo;
    }

    @Override // p186o00o0o00o0.AbstractC6282oOOOooOOOo
    /* renamed from: oOooOęoOooOၑę */
    public String mo16365oOooOoOooO() {
        return "Build";
    }

    @Override // p186o00o0o00o0.AbstractC6282oOOOooOOOo
    /* renamed from: oOoooĚoOoooюĚ */
    public boolean mo16366oOooooOooo(JSONObject jSONObject) throws JSONException {
        jSONObject.put("platform", "Android");
        jSONObject.put("sdk_lib", "Android");
        jSONObject.put("device_model", Build.MODEL);
        jSONObject.put("device_brand", Build.BRAND);
        jSONObject.put("device_manufacturer", Build.MANUFACTURER);
        if (this.f16805O000oO000o.f16918oOoOoOoO.isCPUAbiEnabled()) {
            jSONObject.put("cpu_abi", Build.CPU_ABI);
        }
        jSONObject.put("sdk_target_version", 29);
        jSONObject.put("git_hash", "43ff8ba");
        if (!((Boolean) AbstractC6223Oo0OoOo0Oo.f16604oOoOoOoO.m16602oOooooOooo(new Object[0])).booleanValue() || !this.f16805O000oO000o.f16918oOoOoOoO.isHarmonyEnabled()) {
            jSONObject.put("os", "Android");
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            return true;
        }
        jSONObject.put("os", "Harmony");
        try {
            jSONObject.put("os_api", AbstractC6234Ooo0oOoo0o.m16510oOooOoOooO("hw_sc.build.os.apiversion"));
            jSONObject.put("os_version", AbstractC6234Ooo0oOoo0o.m16510oOooOoOooO("hw_sc.build.platform.version"));
            return true;
        } catch (Throwable th) {
            this.f16806O00ooO00oo.f16562OoO0OOoO0O.error("loadHarmonyInfo failed", th, new Object[0]);
            return true;
        }
    }
}
