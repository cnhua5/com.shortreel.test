package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.thinkup.core.m.o0.n;
import java.util.Map;

/* loaded from: classes4.dex */
public class ax {
    public static void fxn(com.bytedance.sdk.openadsdk.core.model.jz jzVar, Double d) {
        if (jzVar == null || jzVar.of() == null) {
            return;
        }
        Map<String, Object> mapOf = jzVar.of();
        try {
            Object obj = jzVar.of().get(TTAdConstant.SDK_BIDDING_TYPE);
            if (obj != null && Integer.parseInt(obj.toString()) == 2) {
                String strReplace = (String) mapOf.get("nurl");
                if (TextUtils.isEmpty(strReplace)) {
                    return;
                }
                if (d != null) {
                    strReplace = strReplace.replace(n.om, String.valueOf(d));
                }
                com.bytedance.sdk.openadsdk.core.rmu.gff().fxn(strReplace);
            }
        } catch (Throwable unused) {
            com.bytedance.sdk.component.utils.dx.gff("report Win error", new Object[0]);
        }
    }

    public static void fxn(com.bytedance.sdk.openadsdk.core.model.jz jzVar, Double d, String str, String str2) {
        if (jzVar == null || jzVar.of() == null) {
            return;
        }
        Map<String, Object> mapOf = jzVar.of();
        try {
            Object obj = jzVar.of().get(TTAdConstant.SDK_BIDDING_TYPE);
            if (obj != null && Integer.parseInt(obj.toString()) == 2) {
                String strReplace = (String) mapOf.get("lurl");
                if (TextUtils.isEmpty(strReplace)) {
                    return;
                }
                if (d != null) {
                    strReplace = strReplace.replace("${AUCTION_PRICE}", String.valueOf(d));
                }
                if (str != null) {
                    strReplace = strReplace.replace(n.o0, str);
                }
                if (str2 != null) {
                    strReplace = strReplace.replace("${AUCTION_WINNER}", str2);
                }
                com.bytedance.sdk.openadsdk.core.rmu.gff().fxn(strReplace);
            }
        } catch (Throwable unused) {
            com.bytedance.sdk.component.utils.dx.gff("report Loss error", new Object[0]);
        }
    }
}
