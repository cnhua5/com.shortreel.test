package com.thinkup.basead.ui.improveclick;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.thinkup.basead.ui.improveclick.incentivetask.BaseIncentiveTaskView;
import com.thinkup.basead.ui.improveclick.incentivetask.CountDownSkipIncentiveTaskView;
import com.thinkup.basead.ui.improveclick.incentivetask.QAIncentiveTaskView;
import com.thinkup.basead.ui.improveclick.m;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.mon;
import java.util.Map;

/* loaded from: classes7.dex */
public final class on extends m {
    BaseIncentiveTaskView m;
    private long nm;
    private long nn;
    com.thinkup.core.common.o0n.n o;
    private boolean o00;
    private int o0o;
    private final int n = 1;
    private final int n0 = 2;
    private final int no = 3;
    private int o0m = 3;

    public static /* synthetic */ boolean on(on onVar) {
        onVar.o00 = true;
        return true;
    }

    /* renamed from: com.thinkup.basead.ui.improveclick.on$2, reason: invalid class name */
    public class AnonymousClass2 implements BaseIncentiveTaskView.o {
        public AnonymousClass2() {
        }

        @Override // com.thinkup.basead.ui.improveclick.incentivetask.BaseIncentiveTaskView.o
        public final void m() {
            on.on(on.this);
            on onVar = on.this;
            m.o oVar = onVar.mn;
            if (oVar != null) {
                oVar.o(16, onVar.o0o == 3 ? 42 : 13);
            }
        }

        @Override // com.thinkup.basead.ui.improveclick.incentivetask.BaseIncentiveTaskView.o
        public final void o() {
            on onVar = on.this;
            com.thinkup.core.common.oo0.oo.o(onVar.om, onVar.oo, onVar.nn, on.this.o00, on.this.nm, on.this.o0m);
            on.this.n();
        }

        @Override // com.thinkup.basead.ui.improveclick.incentivetask.BaseIncentiveTaskView.o
        public final void o(long j) {
            m.o oVar = on.this.mn;
            if (oVar instanceof m.InterfaceC0512m) {
                ((m.InterfaceC0512m) oVar).o(j);
            }
        }

        @Override // com.thinkup.basead.ui.improveclick.incentivetask.BaseIncentiveTaskView.o
        public final void o(int i) {
            on.this.o0m = i;
        }
    }

    private void m() {
        int iOnm0 = this.om.nn.onm0();
        this.o0o = iOnm0;
        if (iOnm0 == 2) {
            this.m = new QAIncentiveTaskView(this.o0);
        } else if (iOnm0 == 3) {
            this.m = new CountDownSkipIncentiveTaskView(this.o0);
        }
        if (this.m != null) {
            this.nn = System.currentTimeMillis();
            this.m.initSetting(this.oo, this.om.nn, this.nm, new AnonymousClass2());
            if (this.mo != null) {
                this.mo.addView(this.m, new RelativeLayout.LayoutParams(-1, -1));
                m.o oVar = this.mn;
                if (oVar instanceof m.InterfaceC0512m) {
                    ((m.InterfaceC0512m) oVar).m();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        BaseIncentiveTaskView baseIncentiveTaskView = this.m;
        if (baseIncentiveTaskView != null) {
            mon.o((View) baseIncentiveTaskView);
            m.o oVar = this.mn;
            if (oVar instanceof m.InterfaceC0512m) {
                ((m.InterfaceC0512m) oVar).o();
            }
            this.m.release();
            this.m = null;
        }
    }

    @Override // com.thinkup.basead.ui.improveclick.m
    public final void o(Context context, ooo oooVar, oom oomVar, ViewGroup viewGroup, RelativeLayout relativeLayout, View view, int i, m.o oVar) {
        super.o(context, oooVar, oomVar, viewGroup, relativeLayout, view, i, oVar);
    }

    @Override // com.thinkup.basead.ui.improveclick.m
    public final void o(int i, Map<String, Object> map) {
        if (i != 107 && i != 108) {
            if (i == 114) {
                if (this.o == null) {
                    this.o = new com.thinkup.core.common.o0n.n(this.om.nn.onmo(), new Runnable() { // from class: com.thinkup.basead.ui.improveclick.on.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            on.o(on.this);
                        }
                    }, true);
                }
                Object obj = map.get("video_length");
                if (obj != null && (obj instanceof Long)) {
                    this.nm = ((Long) obj).longValue();
                }
                com.thinkup.core.common.o0n.n nVar = this.o;
                if (nVar != null) {
                    nVar.o();
                    return;
                }
                return;
            }
            if (i != 120) {
                switch (i) {
                    case 110:
                        com.thinkup.core.common.o0n.n nVar2 = this.o;
                        if (nVar2 != null) {
                            nVar2.o();
                        }
                        BaseIncentiveTaskView baseIncentiveTaskView = this.m;
                        if (baseIncentiveTaskView != null) {
                            baseIncentiveTaskView.onResume();
                            break;
                        }
                        break;
                    case 111:
                        com.thinkup.core.common.o0n.n nVar3 = this.o;
                        if (nVar3 != null) {
                            nVar3.m();
                        }
                        BaseIncentiveTaskView baseIncentiveTaskView2 = this.m;
                        if (baseIncentiveTaskView2 != null) {
                            baseIncentiveTaskView2.onPause();
                            break;
                        }
                        break;
                }
                return;
            }
        }
        o();
    }

    @Override // com.thinkup.basead.ui.improveclick.m
    public final void o() {
        com.thinkup.core.common.o0n.n nVar = this.o;
        if (nVar != null) {
            nVar.n();
            this.o = null;
        }
        n();
    }

    public static /* synthetic */ void o(on onVar) {
        int iOnm0 = onVar.om.nn.onm0();
        onVar.o0o = iOnm0;
        if (iOnm0 == 2) {
            onVar.m = new QAIncentiveTaskView(onVar.o0);
        } else if (iOnm0 == 3) {
            onVar.m = new CountDownSkipIncentiveTaskView(onVar.o0);
        }
        if (onVar.m != null) {
            onVar.nn = System.currentTimeMillis();
            onVar.m.initSetting(onVar.oo, onVar.om.nn, onVar.nm, onVar.new AnonymousClass2());
            if (onVar.mo != null) {
                onVar.mo.addView(onVar.m, new RelativeLayout.LayoutParams(-1, -1));
                m.o oVar = onVar.mn;
                if (oVar instanceof m.InterfaceC0512m) {
                    ((m.InterfaceC0512m) oVar).m();
                }
            }
        }
    }
}
