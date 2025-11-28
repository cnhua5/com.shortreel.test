package com.bytedance.adsdk.ugeno.gff;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.gff.fxn;
import com.bytedance.adsdk.ugeno.rb;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class kg {
    public static String fxn(String str, JSONObject jSONObject) {
        fxn fxnVarGff;
        fxn.InterfaceC0136fxn interfaceC0136fxnFxn;
        if (!TextUtils.isEmpty(str) && jSONObject != null) {
            try {
                if (str.startsWith("${") && str.endsWith("}") && (fxnVarGff = rb.fxn().gff()) != null && (interfaceC0136fxnFxn = fxnVarGff.fxn(str.substring(2, str.length() - 1))) != null) {
                    return (String) interfaceC0136fxnFxn.fxn(jSONObject);
                }
            } catch (Throwable unused) {
            }
        }
        return str;
    }
}
