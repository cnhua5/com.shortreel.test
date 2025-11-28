package com.thinkup.basead.ui.improveclick;

import android.content.Context;
import android.hardware.SensorEvent;
import com.thinkup.basead.ui.ShakeNativeBorderThumbView;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.ooo.no;
import com.thinkup.core.common.ooo.o0o;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class m0 {
    private static volatile m0 oo;
    private final String o0 = m0.class.getSimpleName();
    Object o = new Object();
    private boolean om = true;
    private final int on = 148;
    private final int m0 = 50;
    private int mo = 0;
    private int mm = 0;
    private int mn = 0;
    private int n0 = 0;
    private float no = 0.0f;
    private float nm = 0.0f;
    private float nn = 0.0f;
    com.thinkup.basead.o0.o0 n = new com.thinkup.basead.o0.o0() { // from class: com.thinkup.basead.ui.improveclick.m0.1
        public AnonymousClass1() {
        }

        /* JADX WARN: Removed duplicated region for block: B:63:0x0020  */
        @Override // com.thinkup.basead.o0.o0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean o(android.hardware.SensorEvent r12) {
            /*
                Method dump skipped, instructions count: 234
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.ui.improveclick.m0.AnonymousClass1.o(android.hardware.SensorEvent):boolean");
        }
    };
    List<m> m = new ArrayList();

    /* renamed from: com.thinkup.basead.ui.improveclick.m0$1 */
    public class AnonymousClass1 extends com.thinkup.basead.o0.o0 {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.basead.o0.o0
        public final boolean o(SensorEvent v) {
            /*
                Method dump skipped, instructions count: 234
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.ui.improveclick.m0.AnonymousClass1.o(android.hardware.SensorEvent):boolean");
        }
    }

    public interface m {
        ShakeNativeBorderThumbView.o m();

        int o();
    }

    public class o implements Comparable {
        public m m;
        public int o;

        public o(int i, m mVar) {
            this.o = i;
            this.m = mVar;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            if (obj instanceof o) {
                return this.o - ((o) obj).o;
            }
            return 0;
        }
    }

    public static /* synthetic */ boolean om(m0 m0Var) {
        m0Var.om = false;
        return false;
    }

    public final int o0() {
        if (this.n0 == 0) {
            this.n0 = no.mn(o0n.m().on());
        }
        return this.n0;
    }

    public static m0 o() {
        if (oo == null) {
            synchronized (m0.class) {
                try {
                    if (oo == null) {
                        oo = new m0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return oo;
    }

    public final void m(m mVar) {
        synchronized (this.o) {
            try {
                this.m.remove(mVar);
                mVar.hashCode();
                this.m.size();
                if (this.m.size() == 0) {
                    com.thinkup.core.express.n.o.o().m(this.n);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int n() {
        if (this.mn == 0) {
            this.mn = no.mm(o0n.m().on());
        }
        return this.mn;
    }

    public final void m() {
        synchronized (this.o) {
            this.om = true;
        }
    }

    public final void o(m mVar) {
        synchronized (this.o) {
            try {
                if (this.m.contains(mVar)) {
                    return;
                }
                this.m.add(mVar);
                mVar.hashCode();
                this.m.size();
                if (this.m.size() == 1) {
                    this.om = true;
                    com.thinkup.core.express.n.o.o().o(this.n);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int m(Context context) {
        if (this.mm == 0) {
            this.mm = o0o.o(context, 50.0f);
        }
        return this.mm;
    }

    public final int o(Context context) {
        if (this.mo == 0) {
            this.mo = o0o.o(context, 148.0f);
        }
        return this.mo;
    }
}
