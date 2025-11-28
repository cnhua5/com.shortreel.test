package com.bytedance.sdk.openadsdk.gff;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.iwp;
import com.bytedance.sdk.openadsdk.core.rmu;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class kg {
    private static volatile kg fxn;
    private final iwp<com.bytedance.sdk.openadsdk.hm.fxn> kg = rmu.gff();

    private kg() {
    }

    public static kg fxn() {
        if (fxn == null) {
            synchronized (kg.class) {
                try {
                    if (fxn == null) {
                        fxn = new kg();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return fxn;
    }

    public void fxn(@NonNull String str, List<FilterWord> list, String str2) {
        fxn(str, list, null, null, str2);
    }

    public void fxn(@NonNull String str, List<FilterWord> list, JSONObject jSONObject, String str2, String str3) {
        this.kg.fxn(str, list, jSONObject, str2, str3);
    }
}
