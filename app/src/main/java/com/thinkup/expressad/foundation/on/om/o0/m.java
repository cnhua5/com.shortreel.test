package com.thinkup.expressad.foundation.on.om.o0;

import com.thinkup.expressad.foundation.on.om.mm;
import com.thinkup.expressad.foundation.on.om.mn;
import com.thinkup.expressad.foundation.on.om.n0;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public final class m {
    private mn o;
    private LinkedList<o> n = new LinkedList<>();
    private int m = 3;

    public class o {
        public static final int m = 1;
        public static final int n = 2;
        public static final int o = 0;
        public static final int o0 = 3;
        public static final int oo = 4;
        private File m0;
        private com.thinkup.expressad.foundation.on.om.o0.o mm;
        private int mn;
        private com.thinkup.expressad.foundation.on.om.oo<Void> mo;
        private String on;

        public /* synthetic */ o(m mVar, File file, String str, com.thinkup.expressad.foundation.on.om.oo ooVar, byte b) {
            this(file, str, (com.thinkup.expressad.foundation.on.om.oo<Void>) ooVar);
        }

        public static /* synthetic */ int n(o oVar) {
            oVar.mn = 3;
            return 3;
        }

        private int o0() {
            return this.mn;
        }

        private boolean om() {
            if (this.mn != 2) {
                return false;
            }
            this.mn = 0;
            m.this.m();
            return true;
        }

        private boolean oo() {
            int i = this.mn;
            if (i == 0) {
                this.mn = 2;
                m.this.m();
                return true;
            }
            if (i != 1) {
                return false;
            }
            this.mm.oo();
            this.mn = 2;
            m.this.m();
            return true;
        }

        public final boolean o() {
            return this.mn == 1;
        }

        private o(m mVar, String str, String str2, com.thinkup.expressad.foundation.on.om.oo<Void> ooVar) {
            this(new File(str), str2, ooVar);
        }

        private boolean n() {
            if (this.mn != 0) {
                return false;
            }
            com.thinkup.expressad.foundation.on.om.o0.o oVar = new com.thinkup.expressad.foundation.on.om.o0.o(this.m0, this.on);
            this.mm = oVar;
            oVar.o((com.thinkup.expressad.foundation.on.om.oo) new AnonymousClass1());
            this.mn = 1;
            m.this.o.o((mm) this.mm);
            return true;
        }

        public static /* synthetic */ boolean o(o oVar) {
            if (oVar.mn != 0) {
                return false;
            }
            com.thinkup.expressad.foundation.on.om.o0.o oVar2 = new com.thinkup.expressad.foundation.on.om.o0.o(oVar.m0, oVar.on);
            oVar.mm = oVar2;
            oVar2.o((com.thinkup.expressad.foundation.on.om.oo) oVar.new AnonymousClass1());
            oVar.mn = 1;
            m.this.o.o((mm) oVar.mm);
            return true;
        }

        public final boolean m() {
            int i = this.mn;
            if (i == 4 || i == 3) {
                return false;
            }
            if (i == 1) {
                this.mm.oo();
            }
            this.mn = 4;
            m.o(m.this, this);
            return true;
        }

        private o(File file, String str, com.thinkup.expressad.foundation.on.om.oo<Void> ooVar) {
            this.m0 = file;
            this.mo = ooVar;
            this.on = str;
        }

        /* renamed from: com.thinkup.expressad.foundation.on.om.o0.m$o$1 */
        public class AnonymousClass1 extends com.thinkup.expressad.foundation.on.om.om<Void> {
            boolean o;

            public AnonymousClass1() {
            }

            @Override // com.thinkup.expressad.foundation.on.om.om, com.thinkup.expressad.foundation.on.om.oo
            public final void m() {
                o.this.mo.m();
            }

            @Override // com.thinkup.expressad.foundation.on.om.om, com.thinkup.expressad.foundation.on.om.oo
            public final void n() {
                o.this.mo.n();
                this.o = true;
            }

            @Override // com.thinkup.expressad.foundation.on.om.om, com.thinkup.expressad.foundation.on.om.oo
            public final void o() {
                if (this.o) {
                    return;
                }
                o.n(o.this);
                o.this.mo.o();
                o oVar = o.this;
                m.o(m.this, oVar);
            }

            @Override // com.thinkup.expressad.foundation.on.om.om, com.thinkup.expressad.foundation.on.om.oo
            public final void o(n0 n0Var) {
                if (this.o) {
                    return;
                }
                o.this.mo.o(n0Var);
            }

            @Override // com.thinkup.expressad.foundation.on.om.om, com.thinkup.expressad.foundation.on.om.oo
            public final void o(com.thinkup.expressad.foundation.on.om.o.o oVar) {
                if (this.o) {
                    return;
                }
                o.this.mo.o(oVar);
            }

            @Override // com.thinkup.expressad.foundation.on.om.om, com.thinkup.expressad.foundation.on.om.oo
            public final void o(long j, long j2) {
                o.this.mo.o(j, j2);
            }
        }
    }

    public m(mn mnVar) {
        this.o = mnVar;
    }

    public void m() {
        synchronized (this) {
            try {
                Iterator<o> it = this.n.iterator();
                int i = 0;
                while (it.hasNext()) {
                    if (it.next().o()) {
                        i++;
                    }
                }
                if (i >= this.m) {
                    return;
                }
                Iterator<o> it2 = this.n.iterator();
                while (it2.hasNext()) {
                    if (o.o(it2.next()) && (i = i + 1) == this.m) {
                        return;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final o o(File file, String str, com.thinkup.expressad.foundation.on.om.oo<Void> ooVar) {
        o oVar = new o(this, file, str, ooVar, (byte) 0);
        synchronized (this) {
            this.n.add(oVar);
        }
        m();
        return oVar;
    }

    private o o(String str, String str2, com.thinkup.expressad.foundation.on.om.oo<Void> ooVar) {
        return o(new File(str), str2, ooVar);
    }

    private void o(o oVar) {
        synchronized (this) {
            this.n.remove(oVar);
        }
        m();
    }

    public final void o() {
        synchronized (this) {
            while (!this.n.isEmpty()) {
                try {
                    this.n.get(0).m();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static com.thinkup.expressad.foundation.on.om.o0.o o(File file, String str) {
        return new com.thinkup.expressad.foundation.on.om.o0.o(file, str);
    }

    public static /* synthetic */ void o(m mVar, o oVar) {
        synchronized (mVar) {
            mVar.n.remove(oVar);
        }
        mVar.m();
    }
}
