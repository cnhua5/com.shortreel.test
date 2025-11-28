package com.thinkup.expressad.video.dynview.m;

import android.view.View;
import com.thinkup.expressad.video.dynview.n;
import com.thinkup.expressad.video.dynview.om.oo;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes7.dex */
public class o {
    private static volatile o m;
    public com.thinkup.expressad.video.dynview.oo.o o;

    private o() {
    }

    private static void m(n nVar, View view, Map map, oo ooVar) {
        new com.thinkup.expressad.video.dynview.mm.o().m(nVar, view, map, ooVar);
    }

    private static void n(n nVar, View view, Map map, oo ooVar) {
        new com.thinkup.expressad.video.dynview.mm.o().n(nVar, view, map, ooVar);
    }

    public static o o() {
        o oVar;
        if (m != null) {
            return m;
        }
        synchronized (o.class) {
            try {
                if (m == null) {
                    m = new o();
                }
                oVar = m;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oVar;
    }

    private void o0() {
        com.thinkup.expressad.video.dynview.oo.o oVar = this.o;
        if (oVar != null) {
            oVar.o();
        }
    }

    private void oo() {
        com.thinkup.expressad.video.dynview.oo.o oVar = this.o;
        if (oVar != null) {
            oVar.m();
        }
    }

    public static void n() {
        if (m != null) {
            m = null;
        }
    }

    public final void m() {
        com.thinkup.expressad.video.dynview.oo.o oVar = this.o;
        if (oVar != null) {
            oVar.n();
        }
    }

    public final void o(View view, n nVar, Map map, oo ooVar) {
        int iM0 = nVar.m0();
        if (iM0 == 1) {
            com.thinkup.expressad.video.dynview.mm.o oVar = new com.thinkup.expressad.video.dynview.mm.o();
            oVar.o(nVar, view, map, ooVar);
            this.o = oVar.m;
        } else {
            if (iM0 == 2) {
                new com.thinkup.expressad.video.dynview.mm.o().m(nVar, view, map, ooVar);
                return;
            }
            if (iM0 == 4) {
                new com.thinkup.expressad.video.dynview.mm.o().o(nVar, view, ooVar);
            } else if (iM0 != 5) {
                ooVar.o(view, new ArrayList());
            } else {
                new com.thinkup.expressad.video.dynview.mm.o().n(nVar, view, map, ooVar);
            }
        }
    }

    private void o(n nVar, View view, Map map, oo ooVar) {
        com.thinkup.expressad.video.dynview.mm.o oVar = new com.thinkup.expressad.video.dynview.mm.o();
        oVar.o(nVar, view, map, ooVar);
        this.o = oVar.m;
    }

    private static void o(n nVar, View view, oo ooVar) {
        new com.thinkup.expressad.video.dynview.mm.o().o(nVar, view, ooVar);
    }
}
