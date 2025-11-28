package com.bytedance.sdk.openadsdk.core.dgx;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.settings.rlu;

/* loaded from: classes4.dex */
public class gff {
    public static String fxn(String str) {
        return TextUtils.isEmpty(str) ? str : fxn(rlu.jt().afz(), str);
    }

    public static String fxn(String str, String str2) {
        if (TextUtils.isEmpty(str2) || str2.startsWith("http://") || str2.startsWith("https://")) {
            return str2;
        }
        if (!TextUtils.isEmpty(str) && !str.endsWith("/")) {
            return str + "/static/" + str2;
        }
        return str + "static/" + str2;
    }
}
