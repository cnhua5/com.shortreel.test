package com.thinkup.expressad.video.dynview.m;

import android.view.View;
import com.thinkup.expressad.video.dynview.n;

/* loaded from: classes7.dex */
public class m {
    private static volatile m o;

    private m() {
    }

    private static void m(View view, n nVar) {
        new com.thinkup.expressad.video.dynview.mm.m().o(view, nVar);
    }

    private static void n() {
        new com.thinkup.expressad.video.dynview.mm.m();
    }

    public static m o() {
        m mVar;
        if (o != null) {
            return o;
        }
        synchronized (m.class) {
            try {
                if (o == null) {
                    o = new m();
                }
                mVar = o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return mVar;
    }

    private static void o0(View view, n nVar) {
        new com.thinkup.expressad.video.dynview.mm.m().n(view, nVar);
    }

    public static void m() {
        if (o != null) {
            o = null;
        }
    }

    private static void n(View view, n nVar) {
        new com.thinkup.expressad.video.dynview.mm.m().m(view, nVar);
    }

    public static void o(View view, n nVar) {
        if (nVar == null) {
            return;
        }
        int iM0 = nVar.m0();
        if (iM0 == 1) {
            new com.thinkup.expressad.video.dynview.mm.m().o(view);
            return;
        }
        if (iM0 == 2) {
            new com.thinkup.expressad.video.dynview.mm.m().o(view, nVar);
            return;
        }
        if (iM0 == 3) {
            new com.thinkup.expressad.video.dynview.mm.m().m(view, nVar);
        } else if (iM0 == 4) {
            new com.thinkup.expressad.video.dynview.mm.m().n(view, nVar);
        } else {
            if (iM0 != 5) {
                return;
            }
            new com.thinkup.expressad.video.dynview.mm.m();
        }
    }

    private static void o(View view) {
        new com.thinkup.expressad.video.dynview.mm.m().o(view);
    }
}
