package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ce {
    public static void a(Context context, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("result", 0) == 1) {
                JSONObject jSONObject2 = new JSONObject(new bl(context).a(jSONObject.getString("dataRsp")));
                String string = jSONObject2.getString("conjure");
                if (jSONObject2.getInt("status") == 1) {
                    bv.a(context, string);
                    bv.b(context, string);
                }
            }
        } catch (Exception unused) {
        }
    }

    public static void a(final Context context, String str, String str2, boolean z) throws JSONException {
        JSONObject jSONObject;
        StringBuilder sb;
        String str3;
        try {
            String string = cs.a + cs.f;
            String strA = ct.a(context);
            if (!TextUtils.isEmpty(strA)) {
                if (!cs.a() || str2 == null) {
                    sb = new StringBuilder();
                    sb.append(string);
                    str3 = "?";
                } else {
                    sb = new StringBuilder();
                    sb.append(string);
                    sb.append("?logId=");
                    sb.append(str2);
                    str3 = "&";
                }
                sb.append(str3);
                sb.append(strA);
                string = sb.toString();
            }
            String str4 = string;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (z) {
                jSONObject = new JSONObject();
                String strC = new bl(context).c(str);
                if (!TextUtils.isEmpty(strC)) {
                    jSONObject.put("data", strC);
                }
            } else {
                jSONObject = new JSONObject(str);
            }
            n.a().a(new k(context, WeaponHI.cookieData, WeaponHI.encryENV, str4, jSONObject, new j() { // from class: com.kuaishou.weapon.p0.ce.1
                @Override // com.kuaishou.weapon.p0.j
                public void a(String str5) throws JSONException {
                    ce.a(context, str5);
                }

                @Override // com.kuaishou.weapon.p0.j
                public void b(String str5) {
                }
            }));
        } catch (Exception unused) {
        }
    }
}
