package com.kuaishou.weapon.p0;

import android.content.Context;
import com.kwad.sdk.datacollection.KsSafetyPrivateDataController;
import com.thinkup.basead.o0.on;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class cf {
    public Context a;
    public int b;

    public cf(Context context, int i) {
        this.a = context;
        this.b = i;
    }

    public String a(String str) {
        JSONObject jSONObjectA;
        try {
            JSONObject jSONObjectA2 = new ck(str, ci.j).a(this.a);
            if (jSONObjectA2 != null && (jSONObjectA = a()) != null && jSONObjectA.length() != 0) {
                jSONObjectA2.put("module_section", jSONObjectA);
                return jSONObjectA2.toString();
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public JSONObject a() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (h.a(this.a, "re_po_rt").b(dd.y, 1) != 1) {
                return null;
            }
            try {
                JSONArray jSONArrayA = new x().a(this.a);
                if (jSONArrayA != null && jSONArrayA.length() > 0) {
                    jSONObject.put(on.m, jSONArrayA);
                    jSONObject.put("11301", bf.c(KsSafetyPrivateDataController.getInstance().getSdkType()));
                    jSONObject.put("11302", bf.c(KsSafetyPrivateDataController.getInstance().getSdkVersion()));
                    jSONObject.put("11303", bf.c(KsSafetyPrivateDataController.getInstance().getAppId()));
                }
            } catch (Throwable unused) {
            }
            return jSONObject;
        } catch (Throwable unused2) {
            return null;
        }
    }
}
