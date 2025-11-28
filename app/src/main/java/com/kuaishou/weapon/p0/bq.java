package com.kuaishou.weapon.p0;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import java.util.UUID;

/* loaded from: classes3.dex */
public final class bq {
    public static final String a = "weapon.set";
    public static String e;
    public static String b = c.b("Y29tLmt3YWkud2VhcG9u", 2);
    public static String c = c.b(c, 2);
    public static String c = c.b(c, 2);
    public static String d = c.b(d, 2);
    public static String d = c.b(d, 2);

    public static synchronized String a(Context context) {
        if (!TextUtils.isEmpty(e)) {
            return e;
        }
        String strC = c(context);
        e = strC;
        return strC;
    }

    public static void b(Context context, String str) {
        c(context, str);
        d(context, str);
    }

    public static String c(Context context) {
        String strE = e(context);
        if (!TextUtils.isEmpty(strE)) {
            return strE;
        }
        String strD = d(context);
        if (!TextUtils.isEmpty(strD)) {
            b(context, strD);
        }
        return strD;
    }

    public static String d(Context context) {
        try {
            h hVarA = h.a(context, "re_po_rt");
            boolean zE = hVarA.e("a1_p_s_p_s");
            boolean zE2 = hVarA.e("a1_p_s_p_s_c_b");
            String strF = (zE || zE2) ? bf.f(context) : "";
            if (TextUtils.isEmpty(strF)) {
                strF = UUID.randomUUID().toString();
            }
            String str = strF + b;
            String strC = (zE || zE2) ? bf.c(context) : "";
            if (TextUtils.isEmpty(strC) || strC.startsWith("RISK")) {
                strC = "0";
            }
            String string = new StringBuffer(strC).reverse().toString();
            return new bl(context).a(f.a(str).toUpperCase() + com.thinkup.expressad.foundation.on.o.moon + string.toUpperCase(), bg.u);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String e(Context context) {
        String strA = a(context, c);
        String strF = f(context);
        if (!TextUtils.isEmpty(strA) && TextUtils.equals(strA, strF)) {
            return strA;
        }
        if (!TextUtils.isEmpty(strA)) {
            d(context, strA);
            return strA;
        }
        if (TextUtils.isEmpty(strF)) {
            return "";
        }
        c(context, strF);
        return strF;
    }

    public static String f(Context context) {
        try {
            return dd.a(context).d();
        } catch (Exception unused) {
            return "";
        }
    }

    public static String a(Context context, String str) {
        try {
            return Settings.System.getString(context.getContentResolver(), str);
        } catch (Exception unused) {
            return "";
        }
    }

    public static boolean b(Context context) {
        return Settings.System.canWrite(context.getApplicationContext());
    }

    public static void c(Context context, String str) {
        try {
            if (b(context)) {
                ContentResolver contentResolver = context.getContentResolver();
                Settings.System.putString(contentResolver, c, str);
                Settings.System.putString(contentResolver, a, "" + System.currentTimeMillis());
            }
        } catch (Exception unused) {
        }
    }

    public static void d(Context context, String str) {
        dd.a(context).c(str);
    }
}
