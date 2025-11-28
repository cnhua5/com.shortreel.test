package com.thinkup.basead.ui;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.thinkup.basead.m;
import com.thinkup.basead.m.n;
import com.thinkup.basead.mm.oo;
import com.thinkup.basead.o0.mm;
import com.thinkup.basead.ui.component.CTAButtonLayout;
import com.thinkup.basead.ui.guidetoclickv2.o0;
import com.thinkup.basead.ui.improveclick.m;
import com.thinkup.basead.ui.improveclick.mn;
import com.thinkup.basead.ui.improveclick.om;
import com.thinkup.core.api.IExHandlerBaseAd;
import com.thinkup.core.api.IOfferClickHandler;
import com.thinkup.core.common.on.n0o;
import com.thinkup.core.common.on.nn0;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o.om;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class BaseTUView extends RelativeLayout implements o0 {
    String m0n;
    volatile boolean mm0;
    protected boolean mmm;
    String mmn;
    volatile boolean mmo;
    protected List<View> mn0;
    protected boolean mnm;
    protected View mnn;
    View mno;
    protected oom mo0;
    com.thinkup.core.common.ooo.o.n mom;
    com.thinkup.basead.m.n mon;
    protected ooo moo;
    protected com.thinkup.basead.ui.component.o n00;
    com.thinkup.basead.ui.guidetoclickv2.n n0m;
    protected com.thinkup.basead.ui.om.n n0n;
    protected mn n0o;
    protected oo nm0;
    protected long no0;
    protected boolean nom;
    protected boolean non;
    protected long noo;
    private IExHandlerBaseAd.DataFetchListener o;

    /* renamed from: com.thinkup.basead.ui.BaseTUView$1 */
    public class AnonymousClass1 extends mn {
        public AnonymousClass1(ViewGroup viewGroup, ooo oooVar, oom oomVar, int i, m.o oVar) {
            super(viewGroup, oooVar, oomVar, i, oVar);
        }

        @Override // com.thinkup.basead.ui.improveclick.mn
        public final ViewGroup.LayoutParams o() {
            return BaseTUView.this.oo();
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseTUView$3 */
    public class AnonymousClass3 extends com.thinkup.core.common.ooo.o.o {
        final /* synthetic */ int m;
        final /* synthetic */ Runnable o;

        public AnonymousClass3(Runnable runnable, int i) {
            runnable = runnable;
            i = i;
        }

        @Override // com.thinkup.core.common.ooo.o.o, com.thinkup.core.common.ooo.o.m
        public final int getImpressionMinTimeViewed() {
            int i = i;
            if (i > 0) {
                return i;
            }
            return 50;
        }

        @Override // com.thinkup.core.common.ooo.o.o, com.thinkup.core.common.ooo.o.m
        public final void recordImpression(View view) {
            Runnable runnable = runnable;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseTUView$4 */
    public class AnonymousClass4 extends m.o {
        public AnonymousClass4(ooo oooVar) {
            super(oooVar);
        }

        @Override // com.thinkup.core.api.IExHandlerBaseAd.DataFetchListener
        public final void onStatusChanged(String str) {
            View view = BaseTUView.this.mnn;
            if (view != null && (view instanceof CTAButtonLayout)) {
                ((CTAButtonLayout) view).setMajorCTAText(str);
            }
            if (BaseTUView.this.n0o != null) {
                HashMap map = new HashMap();
                map.put(om.o.m0, str);
                BaseTUView.this.n0o.o(map);
            }
            BaseTUView.this.a_(121);
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseTUView$5 */
    public class AnonymousClass5 implements Runnable {
        final /* synthetic */ ooo o;

        public AnonymousClass5(ooo oooVar) {
            this.o = oooVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (!(BaseTUView.this.mnn instanceof ScanningAnimButton) || this.o.o0m() == null) {
                return;
            }
            ((ScanningAnimButton) BaseTUView.this.mnn).startAnimation(this.o.o0m().ooo0());
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseTUView$6 */
    public class AnonymousClass6 implements m.o {
        public AnonymousClass6() {
        }

        @Override // com.thinkup.basead.ui.improveclick.m.o
        public final void o(int i, int i2) {
            BaseTUView.this.o(i, i2);
        }
    }

    public static class m {
        public static final int m = 1;
        public static final int m0 = 100;
        public static final int n = 2;
        public static final int o = 0;
        public static final int o0 = 3;
        public static final int om = 5;
        public static final int on = 6;
        public static final int oo = 4;
    }

    public static class o {
        public static final int m = 102;
        public static final int m0 = 108;
        public static final int m00 = 207;
        public static final int m0m = 209;
        public static final int m0n = 210;
        public static final int m0o = 208;
        public static final int mm = 111;
        public static final int mm0 = 303;
        public static final int mmm = 305;
        public static final int mmo = 304;
        public static final int mn = 112;
        public static final int mo = 110;
        public static final int mo0 = 211;
        public static final int mom = 301;
        public static final int mon = 302;
        public static final int moo = 212;
        public static final int n = 103;
        public static final int n0 = 113;
        public static final int nm = 115;
        public static final int nn = 116;
        public static final int no = 114;
        public static final int o = 101;
        public static final int o0 = 104;
        public static final int o00 = 117;
        public static final int o0m = 119;
        public static final int o0n = 120;
        public static final int o0o = 118;
        public static final int om = 106;
        public static final int om0 = 125;
        public static final int omm = 201;
        public static final int omn = 202;
        public static final int omo = 125;
        public static final int on = 107;
        public static final int on0 = 203;
        public static final int onm = 205;
        public static final int onn = 206;
        public static final int ono = 204;
        public static final int oo = 105;
        public static final int oo0 = 121;
        public static final int oom = 123;
        public static final int oon = 124;
        public static final int ooo = 122;
    }

    public BaseTUView(Context context, oom oomVar, ooo oooVar, String str) {
        super(context);
        this.m0n = "BaseTUView";
        this.mm0 = false;
        this.mmo = false;
        this.mmm = false;
        this.mnm = false;
        this.mo0 = oomVar;
        this.moo = oooVar;
        this.mmn = str;
        this.mn0 = new ArrayList();
        this.n0n = new com.thinkup.basead.ui.om.n(this.moo);
        this.nm0 = new oo(this.moo, this.mo0);
        on();
        o();
        e_();
        ooo oooVar2 = this.moo;
        if (oooVar2 != null && !oooVar2.n()) {
            setFocusable(true);
            setClickable(true);
        }
        if (oooVar != null && oooVar.nmo()) {
            this.o = new AnonymousClass4(oooVar);
            com.thinkup.basead.m.o().addDataFetchListener(this.o);
        }
        post(new AnonymousClass5(oooVar));
    }

    private void m() {
        ooo oooVar = this.moo;
        if (oooVar instanceof n0o) {
            com.thinkup.basead.m0.o.m.o(getContext()).o((n0o) this.moo);
        } else if (oooVar instanceof nn0) {
            com.thinkup.basead.om.om.n nVarO = com.thinkup.basead.om.om.n.o();
            Context context = getContext();
            oom oomVar = this.mo0;
            nVarO.o(context, com.thinkup.basead.om.om.n.o(oomVar.m, oomVar.n), this.moo, this.mo0.nn);
        }
        ooo oooVar2 = this.moo;
        if ((oooVar2 instanceof nn0) && this.mo0.om == 67) {
            if (((nn0) oooVar2).o(true, true)) {
                com.thinkup.core.common.oo.n.o(getContext()).o(this.moo.oom(), 0, 1);
            }
            if (((nn0) this.moo).o(false, true)) {
                com.thinkup.core.common.oo.m.o(getContext()).o(this.moo.oon(), 0, 1);
            }
        }
    }

    private View m0() {
        return this;
    }

    public void a_(int i) {
        if (i == 114) {
            this.noo = System.currentTimeMillis();
        }
        oo ooVar = this.nm0;
        if (ooVar != null) {
            ooVar.o(i, this);
        }
        mn mnVar = this.n0o;
        if (mnVar != null) {
            mnVar.o(i);
        }
    }

    public void destroy() {
        a_(112);
        com.thinkup.basead.m.n nVar = this.mon;
        if (nVar != null) {
            nVar.o0();
        }
        com.thinkup.core.common.ooo.o.n nVar2 = this.mom;
        if (nVar2 != null) {
            nVar2.m();
        }
        if (this.o != null) {
            com.thinkup.basead.m.o().removeDataFetchListener(this.o);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        com.thinkup.basead.ui.om.n nVar;
        int action = motionEvent.getAction();
        if (action == 0) {
            com.thinkup.basead.ui.om.n nVar2 = this.n0n;
            if (nVar2 != null) {
                nVar2.o((int) motionEvent.getRawX(), (int) motionEvent.getRawY(), (int) motionEvent.getX(), (int) motionEvent.getY());
            }
        } else if ((action == 1 || action == 3) && (nVar = this.n0n) != null) {
            nVar.m((int) motionEvent.getRawX(), (int) motionEvent.getRawY(), (int) motionEvent.getX(), (int) motionEvent.getY());
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void e_() {
        this.n0o = new mn(this, this.moo, this.mo0, om(), non()) { // from class: com.thinkup.basead.ui.BaseTUView.1
            public AnonymousClass1(ViewGroup this, ooo oooVar, oom oomVar, int i, m.o oVar) {
                super(this, oooVar, oomVar, i, oVar);
            }

            @Override // com.thinkup.basead.ui.improveclick.mn
            public final ViewGroup.LayoutParams o() {
                return BaseTUView.this.oo();
            }
        };
    }

    public abstract void f_();

    public boolean getHasPerformClick() {
        return this.mmm;
    }

    public boolean isShowingEndCardAfterVideoPlay() {
        return this.mnm;
    }

    public boolean mm0() {
        return false;
    }

    public mm mo() {
        mm mmVar = new mm(this.mo0, "");
        mmVar.on = getWidth();
        mmVar.m0 = getHeight();
        try {
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            mmVar.nm = iArr[0];
            mmVar.nn = iArr[1];
        } catch (Throwable unused) {
        }
        mmVar.o00 = 100;
        oom oomVar = this.mo0;
        if (oomVar != null && oomVar.mm == 2) {
            mmVar.o00 = om.m.o(this);
        }
        mmVar.o0o = this.no0;
        return mmVar;
    }

    public final synchronized void n0m() {
        if (this.mm0) {
            return;
        }
        this.mm0 = true;
        if (nmo()) {
            com.thinkup.core.common.oo0.oo.n(this.moo, this.mo0, 3);
            n0o();
            this.mmo = true;
            return;
        }
        ooo oooVar = this.moo;
        if (oooVar instanceof n0o) {
            com.thinkup.basead.m0.o.m.o(getContext()).o((n0o) this.moo);
        } else if (oooVar instanceof nn0) {
            com.thinkup.basead.om.om.n nVarO = com.thinkup.basead.om.om.n.o();
            Context context = getContext();
            oom oomVar = this.mo0;
            nVarO.o(context, com.thinkup.basead.om.om.n.o(oomVar.m, oomVar.n), this.moo, this.mo0.nn);
        }
        ooo oooVar2 = this.moo;
        if ((oooVar2 instanceof nn0) && this.mo0.om == 67) {
            if (((nn0) oooVar2).o(true, true)) {
                com.thinkup.core.common.oo.n.o(getContext()).o(this.moo.oom(), 0, 1);
            }
            if (((nn0) this.moo).o(false, true)) {
                com.thinkup.core.common.oo.m.o(getContext()).o(this.moo.oon(), 0, 1);
            }
        }
        a_(114);
        com.thinkup.basead.m.m.o(8, this.moo, mo());
        f_();
    }

    public final void n0n() {
        ooo oooVar = this.moo;
        if ((oooVar instanceof nn0) && this.mo0.om == 67) {
            if (((nn0) oooVar).o(true, false)) {
                com.thinkup.core.common.oo.n.o(getContext()).o(this.moo.oom(), 1, 0);
            }
            if (((nn0) this.moo).o(false, false)) {
                com.thinkup.core.common.oo.m.o(getContext()).o(this.moo.oon(), 1, 0);
            }
        }
    }

    public void n0o() {
    }

    public boolean nm0() {
        return true;
    }

    public final boolean nmo() {
        ooo oooVar = this.moo;
        if (oooVar instanceof nn0) {
            return ((nn0) oooVar).o0no();
        }
        return false;
    }

    public void nn() {
    }

    public final com.thinkup.basead.o0.o no0() {
        com.thinkup.basead.ui.om.n nVar = this.n0n;
        if (nVar != null) {
            return nVar.o();
        }
        return null;
    }

    public final boolean nom() {
        return com.thinkup.basead.m.oo.m(this.moo);
    }

    public m.o non() {
        return new m.o() { // from class: com.thinkup.basead.ui.BaseTUView.6
            public AnonymousClass6() {
            }

            @Override // com.thinkup.basead.ui.improveclick.m.o
            public final void o(int i, int i2) {
                BaseTUView.this.o(i, i2);
            }
        };
    }

    public boolean noo() {
        return com.thinkup.basead.m.oo.o(this.mo0);
    }

    public abstract void o();

    public abstract void o(com.thinkup.basead.on.mm mmVar);

    public abstract void o(boolean z);

    public boolean o(String str, IOfferClickHandler iOfferClickHandler) {
        return false;
    }

    public void o00() {
    }

    public int om() {
        return 0;
    }

    public void on() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.no0 == 0) {
            this.no0 = System.currentTimeMillis();
            if (!this.nm0.o()) {
                a_(201);
            }
        }
        a_(116);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a_(117);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        o(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (o(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public RelativeLayout.LayoutParams oo() {
        return null;
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.o0
    public void setCallback(com.thinkup.basead.ui.guidetoclickv2.n nVar) {
        synchronized (this) {
            this.n0m = nVar;
        }
    }

    public void setHasPerformClick(boolean z) {
        this.mmm = z;
    }

    public void setShowingEndCardAfterVideoPlay(boolean z) {
        this.mnm = z;
    }

    public void o(int i, int i2) {
        this.mmm = true;
        n0m();
        if (this.mon == null) {
            this.mon = new com.thinkup.basead.m.n(getContext(), this.mo0, this.moo, this);
        }
        if (this.mon.o()) {
            return;
        }
        if (this.moo.nmo() && i == 1 && ((i2 == 1 || i2 == 6) && this.moo.noo() == 4 && this.mo0.nn.oomn())) {
            com.thinkup.basead.m.o().pause(this.moo);
            return;
        }
        if (i != 5 && i != 6 && i != 7) {
            int iO = com.thinkup.basead.ui.om.n.o(i, i2);
            if (iO == 0 || iO == 1) {
                this.non = true;
            } else if (iO == 2) {
                this.nom = true;
            }
        }
        if (this.mnm) {
            if (i2 == 1) {
                i2 = 6;
            } else if (i2 == 2 || i2 == 3) {
                i2 = 7;
            } else if (i2 == 4) {
                i2 = 8;
            } else if (i2 == 5) {
                i2 = 9;
            }
        }
        this.mon.o(new n.o() { // from class: com.thinkup.basead.ui.BaseTUView.2
            final /* synthetic */ com.thinkup.basead.on.mm o;

            public AnonymousClass2(com.thinkup.basead.on.mm mmVar) {
                mmVar = mmVar;
            }

            @Override // com.thinkup.basead.m.n.o
            public final void m() {
                BaseTUView.this.nn();
            }

            @Override // com.thinkup.basead.m.n.o
            public final void n() {
                BaseTUView.this.o00();
            }

            @Override // com.thinkup.basead.m.n.o
            public final void o() {
                if (BaseTUView.this.mmo) {
                    return;
                }
                if (BaseTUView.this.nmo()) {
                    ooo oooVar = BaseTUView.this.moo;
                    if (oooVar == null || oooVar.o0m() == null || BaseTUView.this.moo.o0m().m0nm() != 2) {
                        BaseTUView baseTUView = BaseTUView.this;
                        com.thinkup.core.common.oo0.oo.n(baseTUView.moo, baseTUView.mo0, 1);
                        return;
                    } else {
                        BaseTUView baseTUView2 = BaseTUView.this;
                        com.thinkup.core.common.oo0.oo.n(baseTUView2.moo, baseTUView2.mo0, 2);
                    }
                }
                BaseTUView.this.o(mmVar);
                BaseTUView.this.n0n();
            }

            @Override // com.thinkup.basead.m.n.o
            public final void o(boolean z) {
                ooo oooVar;
                if (BaseTUView.this.mmo) {
                    return;
                }
                if (!BaseTUView.this.nmo() || (oooVar = BaseTUView.this.moo) == null || oooVar.o0m() == null || BaseTUView.this.moo.o0m().m0nm() == 2) {
                    BaseTUView.this.o(z);
                }
            }

            @Override // com.thinkup.basead.m.n.o
            public final boolean o(String str, IOfferClickHandler iOfferClickHandler) {
                return BaseTUView.this.o(str, iOfferClickHandler);
            }
        });
        mm mmVarMo = mo();
        com.thinkup.basead.ui.om.n nVar = this.n0n;
        if (nVar != null) {
            if (i != 1) {
                View view = this.mno;
                if (view != null) {
                    mmVarMo.mo = nVar.o(view, i, i2);
                } else {
                    mmVarMo.mo = nVar.o(this, i, i2);
                }
            } else {
                mmVarMo.mo = nVar.o();
            }
        }
        this.mon.o(mmVarMo);
        if (this.n0o != null) {
            HashMap map = new HashMap();
            map.put("click_type", Integer.valueOf(i));
            map.put(om.o.on, Integer.valueOf(i2));
            this.n0o.o(map);
        }
        a_(113);
    }

    /* renamed from: com.thinkup.basead.ui.BaseTUView$2 */
    public class AnonymousClass2 implements n.o {
        final /* synthetic */ com.thinkup.basead.on.mm o;

        public AnonymousClass2(com.thinkup.basead.on.mm mmVar) {
            mmVar = mmVar;
        }

        @Override // com.thinkup.basead.m.n.o
        public final void m() {
            BaseTUView.this.nn();
        }

        @Override // com.thinkup.basead.m.n.o
        public final void n() {
            BaseTUView.this.o00();
        }

        @Override // com.thinkup.basead.m.n.o
        public final void o() {
            if (BaseTUView.this.mmo) {
                return;
            }
            if (BaseTUView.this.nmo()) {
                ooo oooVar = BaseTUView.this.moo;
                if (oooVar == null || oooVar.o0m() == null || BaseTUView.this.moo.o0m().m0nm() != 2) {
                    BaseTUView baseTUView = BaseTUView.this;
                    com.thinkup.core.common.oo0.oo.n(baseTUView.moo, baseTUView.mo0, 1);
                    return;
                } else {
                    BaseTUView baseTUView2 = BaseTUView.this;
                    com.thinkup.core.common.oo0.oo.n(baseTUView2.moo, baseTUView2.mo0, 2);
                }
            }
            BaseTUView.this.o(mmVar);
            BaseTUView.this.n0n();
        }

        @Override // com.thinkup.basead.m.n.o
        public final void o(boolean z) {
            ooo oooVar;
            if (BaseTUView.this.mmo) {
                return;
            }
            if (!BaseTUView.this.nmo() || (oooVar = BaseTUView.this.moo) == null || oooVar.o0m() == null || BaseTUView.this.moo.o0m().m0nm() == 2) {
                BaseTUView.this.o(z);
            }
        }

        @Override // com.thinkup.basead.m.n.o
        public final boolean o(String str, IOfferClickHandler iOfferClickHandler) {
            return BaseTUView.this.o(str, iOfferClickHandler);
        }
    }

    private void m(View view) {
        this.mno = view;
    }

    private void m(ooo oooVar) {
        post(new AnonymousClass5(oooVar));
    }

    public BaseTUView(Context context, oom oomVar, ooo oooVar) {
        this(context, oomVar, oooVar, "");
    }

    public BaseTUView(Context context) {
        super(context);
        this.m0n = "BaseTUView";
        this.mm0 = false;
        this.mmo = false;
        this.mmm = false;
        this.mnm = false;
    }

    public void o(int i, Runnable runnable) {
        ooo oooVar = this.moo;
        int iM0nn = (oooVar == null || oooVar.o0m() == null) ? 1 : this.moo.o0m().m0nn();
        if (i > 0) {
            getContext();
            this.mom = new com.thinkup.core.common.ooo.o.n(iM0nn, i);
        } else {
            getContext();
            this.mom = new com.thinkup.core.common.ooo.o.n(iM0nn);
        }
        this.mom.o(this, new com.thinkup.core.common.ooo.o.o() { // from class: com.thinkup.basead.ui.BaseTUView.3
            final /* synthetic */ int m;
            final /* synthetic */ Runnable o;

            public AnonymousClass3(Runnable runnable2, int i2) {
                runnable = runnable2;
                i = i2;
            }

            @Override // com.thinkup.core.common.ooo.o.o, com.thinkup.core.common.ooo.o.m
            public final int getImpressionMinTimeViewed() {
                int i2 = i;
                if (i2 > 0) {
                    return i2;
                }
                return 50;
            }

            @Override // com.thinkup.core.common.ooo.o.o, com.thinkup.core.common.ooo.o.m
            public final void recordImpression(View view) {
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
    }

    public float o(com.thinkup.basead.ui.m mVar, boolean z) {
        return com.thinkup.basead.ui.om.m.o(mVar, z, this.mo0, true);
    }

    private boolean o(MotionEvent motionEvent) {
        synchronized (this) {
            try {
                com.thinkup.basead.ui.guidetoclickv2.n nVar = this.n0m;
                if (nVar != null) {
                    if (nVar.o(motionEvent)) {
                        return true;
                    }
                }
            } catch (Throwable unused) {
            }
            return false;
        }
    }

    private void o(ooo oooVar) {
        if (oooVar == null || !oooVar.nmo()) {
            return;
        }
        this.o = new AnonymousClass4(oooVar);
        com.thinkup.basead.m.o().addDataFetchListener(this.o);
    }

    public final void o(View view) {
        if (this.nm0 == null || view == null || !(view instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            this.nm0.m(viewGroup.getChildAt(i));
        }
    }
}
