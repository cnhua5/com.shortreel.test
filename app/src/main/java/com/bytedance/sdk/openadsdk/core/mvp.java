package com.bytedance.sdk.openadsdk.core;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.LocaleList;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.RequiresPermission;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.kuaishou.weapon.p0.g;
import com.thinkup.expressad.video.dynview.o.o;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class mvp {
    private static String fxn;
    private static String gff;
    private static boolean hm;
    private static String kg;

    /* renamed from: com.bytedance.sdk.openadsdk.core.mvp$1 */
    public static class AnonymousClass1 extends com.bytedance.sdk.component.tw.tw {
        public AnonymousClass1(String str) {
            super(str);
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("time", SystemClock.elapsedRealtime());
                jSONObject.put("abcd", mvp.fxn);
                gff.fxn().fxn("abcd", com.bytedance.sdk.component.utils.fxn.fxn(jSONObject).toString());
            } catch (Throwable unused) {
            }
        }
    }

    private static void bh(Context context) {
        if (hm(context) == null) {
            return;
        }
        String strKg = gff.fxn().kg("abcd", (String) null);
        if (TextUtils.isEmpty(strKg)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(strKg);
            int iOptInt = jSONObject.optInt("cypher", -1);
            String strOptString = jSONObject.optString(PglCryptUtils.KEY_MESSAGE);
            if (iOptInt == 3) {
                String strGff = com.bytedance.sdk.component.utils.fxn.gff(strOptString);
                if (TextUtils.isEmpty(strGff)) {
                    return;
                }
                fxn = new JSONObject(strGff).optString("abcd");
                fxn();
            }
        } catch (Throwable unused) {
        }
    }

    public static String fxn(Context context) {
        if (!TextUtils.isEmpty(fxn)) {
            return fxn;
        }
        bh(context);
        return fxn;
    }

    private static Context hm(Context context) {
        return context == null ? rmu.fxn() : context;
    }

    public static String kg(Context context) {
        if (kg == null && !hm) {
            synchronized (mvp.class) {
                try {
                    if (!hm) {
                        rb(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return kg;
    }

    @RequiresPermission(anyOf = {g.d})
    @SuppressLint({"HardwareIds"})
    private static void rb(Context context) {
        if (hm || hm(context) == null) {
            return;
        }
        kg = String.valueOf(Build.TIME);
        gff = gff.fxn().kg("uuid", (String) null);
        hm = true;
    }

    public static String gff(Context context) {
        if (TextUtils.isEmpty(gff) && !hm) {
            synchronized (mvp.class) {
                try {
                    if (!hm) {
                        rb(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gff;
    }

    public static void fxn(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (!str.equals(fxn)) {
                fxn = str;
            }
            fxn();
        }
        if (TextUtils.isEmpty(fxn)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.hie.gff.kg(fxn);
        dgx.fxn(fxn);
    }

    public static String kg() {
        try {
            Locale locale = LocaleList.getDefault().get(0);
            String language = locale != null ? locale.getLanguage() : "";
            if (locale == null || !o.mno.equals(language)) {
                return language;
            }
            String string = locale.toString();
            if (locale.toString().length() >= 5) {
                string = string.substring(0, 5);
            }
            if (Locale.SIMPLIFIED_CHINESE.toString().equals(string)) {
                return o.mno;
            }
            return "zh-Hant";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void fxn() {
        if (TextUtils.isEmpty(fxn)) {
            return;
        }
        com.bytedance.sdk.openadsdk.utils.yws.kg((com.bytedance.sdk.component.tw.tw) new com.bytedance.sdk.component.tw.tw("update_did") { // from class: com.bytedance.sdk.openadsdk.core.mvp.1
            public AnonymousClass1(String str) {
                super(str);
            }

            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("time", SystemClock.elapsedRealtime());
                    jSONObject.put("abcd", mvp.fxn);
                    gff.fxn().fxn("abcd", com.bytedance.sdk.component.utils.fxn.fxn(jSONObject).toString());
                } catch (Throwable unused) {
                }
            }
        });
    }
}
