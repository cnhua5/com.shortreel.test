package com.tramini.plugin.o;

import android.text.TextUtils;
import com.tramini.plugin.o.m.o;

/* loaded from: classes7.dex */
public class o {
    private static volatile o o;

    private o() {
    }

    public static String m() {
        com.tramini.plugin.m.m mVarM = com.tramini.plugin.m.n.m(com.tramini.plugin.o.m.n.o().m());
        return mVarM != null ? o(mVarM.nn(), o.C0640o.m) : o.C0640o.m;
    }

    public static String n() {
        com.tramini.plugin.m.m mVarM = com.tramini.plugin.m.n.m(com.tramini.plugin.o.m.n.o().m());
        return mVarM != null ? o(mVarM.o00(), o.C0640o.n) : o.C0640o.n;
    }

    public static o o() {
        if (o == null) {
            synchronized (o.class) {
                try {
                    if (o == null) {
                        o = new o();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return o;
    }

    private static String o(String str, String str2) {
        return TextUtils.isEmpty(str) ? str2 : str;
    }
}
