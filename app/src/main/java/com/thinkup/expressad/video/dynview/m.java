package com.thinkup.expressad.video.dynview;

import android.content.Context;
import android.view.View;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.video.dynview.om.m0;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class m {
    private static volatile m m;
    public Map<String, SoftReference<View>> o = new HashMap();

    private m() {
    }

    private static void m() {
    }

    private static void n() {
        com.thinkup.expressad.video.dynview.m.m.o();
        com.thinkup.expressad.video.dynview.m.m.m();
        com.thinkup.expressad.video.dynview.m.o.o();
        com.thinkup.expressad.video.dynview.m.o.n();
    }

    public static m o() {
        m mVar;
        if (m != null) {
            return m;
        }
        synchronized (m.class) {
            try {
                if (m == null) {
                    m = new m();
                }
                mVar = m;
            } catch (Throwable th) {
                throw th;
            }
        }
        return mVar;
    }

    public static void o(Context context, List<o0> list, m0 m0Var, Map<String, Object> map) {
        new com.thinkup.expressad.video.dynview.m0.o(context, list, m0Var, map);
    }

    public static void o(n nVar, m0 m0Var) {
        new com.thinkup.expressad.video.dynview.m0.o(nVar, m0Var, new HashMap());
    }

    public static void o(n nVar, m0 m0Var, Map<String, Object> map) {
        new com.thinkup.expressad.video.dynview.m0.o(nVar, m0Var, map);
    }
}
