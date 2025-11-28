package com.thinkup.core.basead;

import android.content.Context;
import com.thinkup.core.common.n.oo0;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.ooo.m00;

/* loaded from: classes7.dex */
public class m {
    private static volatile m o;

    private m() {
    }

    public static void m(Context context, String str) {
        m00.o(context, oo0.m.om, str);
    }

    public static m o() {
        if (o == null) {
            synchronized (m.class) {
                try {
                    if (o == null) {
                        o = new m();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return o;
    }

    public static void o(Context context, String str, String str2) {
        m00.m(context, oo0.m.om, str, str2);
    }

    public static String o(Context context, String str) {
        return m00.n(context, oo0.m.om, str, "");
    }

    public static String o(oom oomVar) {
        if (oomVar == null) {
            return "";
        }
        return o(oomVar.m, oomVar.n, oomVar.om);
    }

    public static String o(String str, String str2, int i) {
        return str + "_" + str2 + "_" + i;
    }
}
