package com.thinkup.basead.om;

import android.content.Context;
import android.view.ViewGroup;
import com.thinkup.basead.om.n;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.ooo.mon;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public class m0 extends n {
    private static final String mm = "m0";
    private final Map<String, Object> mn;
    boolean mo;

    /* renamed from: com.thinkup.basead.om.m0$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ ViewGroup o;

        public AnonymousClass1(ViewGroup viewGroup) {
            viewGroup = viewGroup;
        }

        @Override // java.lang.Runnable
        public final void run() {
            m0 m0Var = m0.this;
            m0Var.m0.o(viewGroup, m0Var.mn, m0.this.mo);
        }
    }

    public m0(Context context, n.m mVar, oom oomVar) {
        super(context, mVar, oomVar);
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.mn = concurrentHashMap;
        o(concurrentHashMap);
    }

    @Override // com.thinkup.basead.om.n
    public final void m() {
        super.m();
    }

    public final boolean m0() {
        return (this.on != null || com.thinkup.basead.m.oo.m(this.o0, this.m) || com.thinkup.basead.m.oo.o(this.o0, this.m)) ? false : true;
    }

    public final void o() {
        this.mo = true;
    }

    public final void o(ViewGroup viewGroup) {
        if (n()) {
            mon.o(false);
            o0n.m().m(new Runnable() { // from class: com.thinkup.basead.om.m0.1
                final /* synthetic */ ViewGroup o;

                public AnonymousClass1(ViewGroup viewGroup2) {
                    viewGroup = viewGroup2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    m0 m0Var = m0.this;
                    m0Var.m0.o(viewGroup, m0Var.mn, m0.this.mo);
                }
            });
        } else {
            com.thinkup.basead.on.o oVar = this.oo;
            if (oVar != null) {
                oVar.onShowFailed(com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.mo, com.thinkup.basead.o0.on.onm));
            }
        }
    }
}
