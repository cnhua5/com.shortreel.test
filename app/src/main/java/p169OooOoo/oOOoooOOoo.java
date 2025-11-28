package p169OooOoo;

import android.os.Bundle;
import org.json.JSONException;
import org.json.JSONObject;
import p156OooOOooO.InterfaceC1421oOooooOooo;
import p156OooOOooO.oOooOoOooO;
import p303oo0ooo0o.O00ooO00oo;

/* renamed from: OooɯOooఉɯ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes5.dex */
public class oOOoooOOoo implements InterfaceC1453oOooooOooo, InterfaceC1421oOooooOooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public oOooOoOooO f4789oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static String m4204oOooooOooo(String str, Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : bundle.keySet()) {
            jSONObject2.put(str2, bundle.get(str2));
        }
        jSONObject.put("name", str);
        jSONObject.put("parameters", jSONObject2);
        return jSONObject.toString();
    }

    @Override // p156OooOOooO.InterfaceC1421oOooooOooo
    /* renamed from: oOooOęoOooOၑę */
    public void mo4004oOooOoOooO(oOooOoOooO oooooooooo) {
        this.f4789oOooOoOooO = oooooooooo;
        O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Registered Firebase Analytics event receiver for breadcrumbs");
    }

    @Override // p169OooOoo.InterfaceC1453oOooooOooo
    public void onEvent(String str, Bundle bundle) {
        oOooOoOooO oooooooooo = this.f4789oOooOoOooO;
        if (oooooooooo != null) {
            try {
                oooooooooo.mo3831oOooOoOooO("$A$:" + m4204oOooooOooo(str, bundle));
            } catch (JSONException unused) {
                O00ooO00oo.m18593O00ooO00oo().m18599O0o00O0o00("Unable to serialize Firebase Analytics event to breadcrumb.");
            }
        }
    }
}
