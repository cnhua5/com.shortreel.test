package com.thinkup.core.common.o0m;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.thinkup.core.common.n.oo0;
import com.thinkup.core.common.o0m.m.o0;
import com.thinkup.core.common.o0m.m.oo;
import com.thinkup.core.common.o0m.n;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public class m {
    public static final int m = 1;
    private static volatile m n = null;
    public static final int o = 1;
    private final Map<String, o> o0 = new ConcurrentHashMap();

    private m() {
    }

    private o n(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return new com.thinkup.core.common.o0m.m.m();
        }
        if (context instanceof Activity) {
            context = context.getApplicationContext();
        }
        o oVar = this.o0.get(str);
        if (oVar != null) {
            return oVar;
        }
        o oVarO0 = o0(context, str);
        this.o0.put(str, oVarO0);
        return oVarO0;
    }

    public static m o() {
        if (n == null) {
            synchronized (m.class) {
                try {
                    if (n == null) {
                        n = new m();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return n;
    }

    private static o o0(Context context, String str) {
        return o0.n(new n.o().o(context).o(str).m(1).o(1).o());
    }

    public final o m(Context context, String str) {
        return n(context, str);
    }

    private static boolean m(String str) {
        return !o(str);
    }

    public static boolean o(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.endsWith(oo0.o.nm) || str.endsWith(oo0.o.no);
    }

    private void o(Context context) {
        String[] strArr = {oo0.m.o, oo0.m.n, oo0.m.o0, oo0.m.om, oo0.m.m0, oo0.m.mo, oo0.m.mm, oo0.m.mn, oo0.m.n0, oo0.m.no, oo0.m.nm, oo0.m.nn, oo0.m.o00, "thinkup_app_pl_cl_retry"};
        for (int i = 0; i < 14; i++) {
            o oVarN = n(context, strArr[i]);
            if (oVarN instanceof oo) {
                ((oo) oVarN).n();
            }
        }
    }

    public final o o(Context context, String str) {
        return n(context, str);
    }
}
