package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.utils.qhf;

/* loaded from: classes4.dex */
public class kg {
    private static String fxn;

    public static String bh() {
        return com.bytedance.sdk.component.utils.je.sg(com.bytedance.sdk.openadsdk.core.rmu.fxn());
    }

    public static String fxn() {
        return "open_news";
    }

    public static String gff() {
        return BuildConfig.VERSION_NAME;
    }

    public static String hm() {
        return qhf.tw();
    }

    public static String kg() {
        return "1371";
    }

    public static String rb() {
        return com.bytedance.sdk.openadsdk.core.jq.kg().tw();
    }

    public static String sg() {
        try {
            if (!TextUtils.isEmpty(fxn)) {
                return fxn;
            }
            String strFxn = com.bytedance.sdk.openadsdk.core.jq.fxn("sdk_app_sha1", 259200000L);
            fxn = strFxn;
            if (fxn(strFxn)) {
                return fxn;
            }
            String strFxn2 = com.bytedance.sdk.component.utils.gff.fxn(com.bytedance.sdk.openadsdk.core.rmu.fxn());
            fxn = strFxn2;
            if (!fxn(strFxn2)) {
                return "";
            }
            String upperCase = fxn.toUpperCase();
            fxn = upperCase;
            com.bytedance.sdk.openadsdk.core.jq.fxn("sdk_app_sha1", upperCase);
            return fxn;
        } catch (Exception unused) {
            return "";
        }
    }

    public static String fxn(Context context) {
        return com.bytedance.sdk.openadsdk.core.mvp.fxn(context);
    }

    private static boolean fxn(String str) {
        String[] strArrSplit;
        if (!TextUtils.isEmpty(str) && (strArrSplit = str.split(":")) != null && strArrSplit.length >= 20) {
            for (String str2 : strArrSplit) {
                if (!"00".equals(str2)) {
                    return true;
                }
            }
        }
        return false;
    }
}
