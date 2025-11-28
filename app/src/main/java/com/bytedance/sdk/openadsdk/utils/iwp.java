package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.browser.customtabs.CustomTabsIntent;
import com.bytedance.sdk.openadsdk.activity.TTBaseActivity;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class iwp {
    private static com.bytedance.sdk.openadsdk.ckl.fxn.kg fxn(String str, int i, com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        com.bytedance.sdk.openadsdk.ckl.fxn.kg kgVar = new com.bytedance.sdk.openadsdk.ckl.fxn.kg();
        kgVar.fxn(str);
        kgVar.fxn(jzVar);
        kgVar.kg(qhf.fxn(jzVar));
        kgVar.fxn(i);
        kgVar.fxn(false);
        kgVar.kg(jzVar.lu());
        return kgVar;
    }

    public static boolean kg(Context context, String str, com.bytedance.sdk.openadsdk.core.model.jz jzVar, String str2) {
        if (!(context instanceof Activity)) {
            Activity activityKg = com.bytedance.sdk.openadsdk.core.ckl.fxn().rb().kg();
            if (activityKg != null && fxn(activityKg)) {
                context = activityKg;
            }
        } else if (!fxn((Activity) context)) {
            context = null;
        }
        if (context == null) {
            context = com.bytedance.sdk.openadsdk.core.rmu.fxn();
        }
        Context context2 = context;
        if (context2 == null || !fxn(str)) {
            return false;
        }
        Uri uri = Uri.parse(str);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        HashMap map = new HashMap();
        map.put("deeplink_url", str);
        map.put("jsb_deeplink", 1);
        if (com.bytedance.sdk.openadsdk.ud.fxn.fxn.gff.fxn()) {
            return com.bytedance.sdk.openadsdk.ud.fxn.fxn.gff.fxn(context2, str, jzVar, qhf.kg(jzVar), map, true);
        }
        try {
            if (!(context2 instanceof Activity)) {
                intent.addFlags(268435456);
            }
            com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, str2, "open_url_app", map);
            context2.startActivity(intent);
            com.bytedance.sdk.openadsdk.hm.rlu.fxn().fxn(map).fxn(jzVar, str2);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean fxn(Context context, String str, com.bytedance.sdk.openadsdk.core.model.jz jzVar, String str2) {
        if (context instanceof Activity) {
            if (!fxn((Activity) context)) {
                context = null;
            }
        } else {
            Activity activityKg = com.bytedance.sdk.openadsdk.core.ckl.fxn().rb().kg();
            if (activityKg != null && fxn(activityKg)) {
                context = activityKg;
            }
        }
        if (context == null) {
            context = com.bytedance.sdk.openadsdk.core.rmu.fxn();
        }
        if (context == null) {
            return false;
        }
        String strFxn = qhf.fxn(jzVar);
        if (!com.bytedance.sdk.component.utils.je.fxn(str)) {
            com.bytedance.sdk.openadsdk.hm.gff.fxn(fxn(str2, 5, jzVar));
            return false;
        }
        String strKg = com.bytedance.sdk.openadsdk.core.model.jz.kg(context, jzVar);
        if (!TextUtils.isEmpty(strKg)) {
            try {
                CustomTabsIntent.Builder builder = new CustomTabsIntent.Builder();
                builder.setUrlBarHidingEnabled(false);
                builder.setShareState(2);
                try {
                    CustomTabsIntent customTabsIntentBuild = builder.build();
                    if (!(context instanceof Activity)) {
                        customTabsIntentBuild.intent.addFlags(268435456);
                    }
                    com.bytedance.sdk.openadsdk.core.fxn.fxn.fxn(context, strKg, customTabsIntentBuild, Uri.parse(str));
                    if (context instanceof TTBaseActivity) {
                        ((TTBaseActivity) context).gff(true);
                    }
                    com.bytedance.sdk.openadsdk.ckl.fxn.kg kgVarFxn = fxn(str2, 100, jzVar);
                    kgVarFxn.fxn(true);
                    kgVarFxn.kg(8);
                    com.bytedance.sdk.openadsdk.hm.gff.fxn(kgVarFxn);
                } catch (Throwable th) {
                    String message = th.getMessage();
                    com.bytedance.sdk.component.utils.dx.gff("OpenUtils", message);
                    com.bytedance.sdk.openadsdk.ckl.fxn.kg kgVarFxn2 = fxn(str2, 13, jzVar);
                    kgVarFxn2.gff(message);
                    com.bytedance.sdk.openadsdk.hm.gff.fxn(kgVarFxn2);
                    fxn(context, str, jzVar, str2, strFxn);
                }
                return true;
            } catch (Throwable th2) {
                String message2 = th2.getMessage();
                com.bytedance.sdk.component.utils.dx.gff("OpenUtils", message2);
                com.bytedance.sdk.openadsdk.ckl.fxn.kg kgVarFxn3 = fxn(str2, 12, jzVar);
                kgVarFxn3.gff(message2);
                com.bytedance.sdk.openadsdk.hm.gff.fxn(kgVarFxn3);
                return fxn(context, str, jzVar, str2, strFxn);
            }
        }
        return fxn(context, str, jzVar, str2, strFxn);
    }

    private static boolean fxn(Context context, String str, com.bytedance.sdk.openadsdk.core.model.jz jzVar, String str2, String str3) {
        Intent intent = new Intent("android.intent.action.VIEW");
        try {
            intent.setData(Uri.parse(str));
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            try {
                context.startActivity(intent);
                com.bytedance.sdk.openadsdk.ckl.fxn.kg kgVarFxn = fxn(str2, 100, jzVar);
                kgVarFxn.fxn(true);
                kgVarFxn.kg(2);
                com.bytedance.sdk.openadsdk.hm.gff.fxn(kgVarFxn);
                return true;
            } catch (Throwable th) {
                String message = th.getMessage();
                com.bytedance.sdk.openadsdk.ckl.fxn.kg kgVarFxn2 = fxn(str2, 7, jzVar);
                kgVarFxn2.gff(message);
                kgVarFxn2.kg(2);
                com.bytedance.sdk.openadsdk.hm.gff.fxn(kgVarFxn2);
                return false;
            }
        } catch (Throwable th2) {
            String message2 = th2.getMessage();
            com.bytedance.sdk.openadsdk.ckl.fxn.kg kgVarFxn3 = fxn(str2, 6, jzVar);
            kgVarFxn3.gff(message2);
            kgVarFxn3.kg(2);
            com.bytedance.sdk.openadsdk.hm.gff.fxn(kgVarFxn3);
            return false;
        }
    }

    public static boolean fxn(String str) {
        return !TextUtils.isEmpty(str);
    }

    public static boolean fxn(Activity activity) {
        return (activity == null || activity.isDestroyed() || activity.isFinishing()) ? false : true;
    }
}
