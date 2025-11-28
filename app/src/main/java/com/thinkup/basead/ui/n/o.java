package com.thinkup.basead.ui.n;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.thinkup.basead.ui.CountDownView;
import com.thinkup.basead.ui.improveclick.m;
import com.thinkup.basead.ui.improveclick.n;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.mon;
import com.thinkup.core.common.ooo.o.om;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.expressad.foundation.m0.mn;

/* loaded from: classes7.dex */
public abstract class o {
    ooo m;
    n.o m0;
    protected Thread mn;
    Handler mo;
    oom n;
    protected long n0;
    protected CountDownView nm;
    protected long no;
    Context o;
    m.o o0;
    private om.m o00;
    int om;
    ViewGroup on;
    private final String nn = getClass().getSimpleName();
    protected boolean mm = false;
    m.o oo = new m.o() { // from class: com.thinkup.basead.ui.n.o.1
        public AnonymousClass1() {
        }

        @Override // com.thinkup.basead.ui.improveclick.m.o
        public final void o(int i, int i2) {
            CountDownView countDownView = o.this.nm;
            if (countDownView != null) {
                countDownView.setClickViewAlpha(1.0d);
            }
            if (o.this.m() != null && (o.this.m() instanceof com.thinkup.basead.ui.m)) {
                ((com.thinkup.basead.ui.m) o.this.m()).setClickViewAlpha(1.0d);
            }
            m.o oVar = o.this.o0;
            if (oVar != null) {
                oVar.o(i, i2);
            }
        }
    };

    /* renamed from: com.thinkup.basead.ui.n.o$1 */
    public class AnonymousClass1 implements m.o {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.basead.ui.improveclick.m.o
        public final void o(int i, int i2) {
            CountDownView countDownView = o.this.nm;
            if (countDownView != null) {
                countDownView.setClickViewAlpha(1.0d);
            }
            if (o.this.m() != null && (o.this.m() instanceof com.thinkup.basead.ui.m)) {
                ((com.thinkup.basead.ui.m) o.this.m()).setClickViewAlpha(1.0d);
            }
            m.o oVar = o.this.o0;
            if (oVar != null) {
                oVar.o(i, i2);
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.n.o$2 */
    public class AnonymousClass2 extends Handler {
        public AnonymousClass2(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            o oVar = o.this;
            oVar.o(oVar.n0);
        }
    }

    /* renamed from: com.thinkup.basead.ui.n.o$3 */
    public class AnonymousClass3 implements Runnable {
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            while (true) {
                o oVar = o.this;
                if (!oVar.mm) {
                    return;
                }
                if (oVar.on != null && (oVar.om().getParent() instanceof View) && o.this.o00.o((View) o.this.om().getParent(), o.this.om(), 50, 0)) {
                    Handler handler = o.this.mo;
                    if (handler != null) {
                        try {
                            handler.sendEmptyMessage(1);
                        } catch (Throwable unused) {
                        }
                        try {
                            Thread.sleep(200L);
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    } else {
                        try {
                            Thread.sleep(10L);
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                    }
                    o oVar2 = o.this;
                    long j = oVar2.n0;
                    if (j >= oVar2.no) {
                        oVar2.n();
                    } else {
                        oVar2.n0 = j + 200;
                    }
                } else {
                    try {
                        Thread.sleep(1000L);
                    } catch (Throwable th3) {
                        th3.printStackTrace();
                    }
                }
            }
        }
    }

    public o(Context context, ooo oooVar, oom oomVar, m.o oVar, int i, ViewGroup viewGroup) {
        this.o = context.getApplicationContext();
        this.m = oooVar;
        this.n = oomVar;
        this.o0 = oVar;
        this.om = i;
        this.on = viewGroup;
        this.o00 = new om.m((oooVar == null || oooVar.o0m() == null) ? 1 : oooVar.o0m().m0nn());
        this.mo = new Handler(Looper.getMainLooper()) { // from class: com.thinkup.basead.ui.n.o.2
            public AnonymousClass2(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                o oVar2 = o.this;
                oVar2.o(oVar2.n0);
            }
        };
    }

    private void m0() {
        if (m() != null) {
            mon.o(m());
        }
    }

    private void mo() {
        View viewM = m();
        if (viewM == null || this.nm == null) {
            return;
        }
        ((ViewGroup) viewM.getParent()).addView(this.nm, viewM.getLayoutParams());
        if (m() != null) {
            mon.o(m());
        }
    }

    private void n(long j) {
        if (this.mn != null) {
            return;
        }
        this.n0 = 0L;
        this.no = j;
        this.mm = true;
        Thread thread = new Thread(new AnonymousClass3());
        this.mn = thread;
        thread.setName("thinkup_type_endcard_improve_progress");
        this.mn.start();
    }

    private View on() {
        n.o oVar = this.m0;
        if (oVar != null) {
            return oVar.n();
        }
        return null;
    }

    public final View m() {
        n.o oVar = this.m0;
        if (oVar != null) {
            return oVar.o();
        }
        return null;
    }

    public void o() {
    }

    public void o0() {
    }

    public View om() {
        return this.on;
    }

    public final void oo() {
        n();
    }

    public final void m(long j) {
        View viewM = m();
        if (j > 0) {
            j = Math.min(j, 30L);
        } else if (j < 0) {
            j = Math.max(j, -30L);
        }
        long j2 = j * 1000;
        if (viewM != null) {
            CountDownView countDownView = new CountDownView(this.o);
            this.nm = countDownView;
            Context context = this.o;
            countDownView.setCountDownEndDrawable(mon.o(context, o0o.o(context, "myoffer_base_close_icon", mn.n)));
            this.nm.setDuration(Math.abs(j2));
            if (Math.abs(j2) > 0) {
                long jAbs = Math.abs(j2);
                if (this.mn == null) {
                    this.n0 = 0L;
                    this.no = jAbs;
                    this.mm = true;
                    Thread thread = new Thread(new AnonymousClass3());
                    this.mn = thread;
                    thread.setName("thinkup_type_endcard_improve_progress");
                    this.mn.start();
                }
            } else {
                o(0L);
            }
            if (j2 >= 0) {
                this.nm.setVisibility(0);
            } else {
                this.nm.setVisibility(8);
            }
            View viewM2 = m();
            if (viewM2 == null || this.nm == null) {
                return;
            }
            ((ViewGroup) viewM2.getParent()).addView(this.nm, viewM2.getLayoutParams());
            if (m() != null) {
                mon.o(m());
            }
        }
    }

    public void o(ViewGroup viewGroup) {
        if (com.thinkup.basead.m.oo.oo(this.m, this.n)) {
            return;
        }
        o(false);
    }

    public final void o(boolean z) {
        String strValueOf;
        int iOm0n;
        int iO = com.thinkup.basead.m.oo.o(this.n, this.on.getContext());
        oon oonVar = this.n.nn;
        int iOono = oonVar.oono();
        if (iOono != 3) {
            iOm0n = 0;
            if (iOono != 4) {
                strValueOf = iOono != 5 ? "" : String.valueOf(oonVar.omoo());
            } else {
                strValueOf = String.valueOf(oonVar.omno());
            }
        } else {
            strValueOf = String.valueOf(oonVar.omo0());
            iOm0n = oonVar.om0n();
        }
        com.thinkup.core.common.oo0.oo.o(this.m, this.n, iO, z, oonVar.oono(), strValueOf, iOm0n, oonVar.oono());
    }

    public final void n() {
        this.mm = false;
        this.mn = null;
    }

    public final void o(n.o oVar) {
        this.m0 = oVar;
    }

    public void o(long j) {
        CountDownView countDownView = this.nm;
        if (countDownView != null) {
            countDownView.refresh(j);
            if (this.n0 >= this.no) {
                this.nm.setVisibility(0);
            }
        }
    }
}
