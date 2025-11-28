package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import java.security.SecureRandom;
import java.util.UUID;

/* loaded from: classes3.dex */
public class br {
    public static String a;

    public static String a(int i) {
        int iNextInt;
        StringBuilder sb = new StringBuilder();
        if (i < 3) {
            i = 3;
        }
        SecureRandom secureRandom = new SecureRandom();
        for (int i2 = 0; i2 < i; i2++) {
            int iNextInt2 = secureRandom.nextInt(3);
            if (iNextInt2 != 0) {
                if (iNextInt2 == 1) {
                    iNextInt = secureRandom.nextInt(25) + 65;
                } else if (iNextInt2 == 2) {
                    iNextInt = secureRandom.nextInt(25) + 97;
                }
                sb.append((char) iNextInt);
            } else {
                sb.append(secureRandom.nextInt(10));
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static synchronized String a(Context context) {
        if (!TextUtils.isEmpty(a)) {
            return a;
        }
        h hVarA = h.a(context, "re_po_rt");
        boolean zE = hVarA.e("a1_p_s_p_s");
        boolean zE2 = hVarA.e("a1_p_s_p_s_c_b");
        String strA = bs.a(context, dd.a(context));
        if (!TextUtils.isEmpty(strA)) {
            a = strA;
            return strA;
        }
        String strC = "";
        String strF = "";
        if (zE || zE2) {
            strC = bf.c(context);
            strF = bf.f(context);
        }
        String str = (TextUtils.isEmpty(strC) || strC.startsWith("RISK")) ? "0" : strC;
        String strA2 = new bl(context).a(a(context, strC, strF).toUpperCase() + com.thinkup.expressad.foundation.on.o.moon + new StringBuffer(str).reverse().toString().toUpperCase(), bg.u);
        if (!TextUtils.isEmpty(strA2)) {
            bs.a(strA2, context, dd.a(context));
            a = strA2;
            return strA2;
        }
        return "";
    }

    public static String a(Context context, String str, String str2) {
        try {
            String string = UUID.randomUUID().toString();
            String strA = f.a(str + str2 + (context != null ? context.getPackageName() : "") + string);
            return TextUtils.isEmpty(strA) ? "" : strA;
        } catch (Throwable unused) {
            return "";
        }
    }
}
