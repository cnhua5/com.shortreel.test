package com.thinkup.basead.om.m.o;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.thinkup.basead.m;
import com.thinkup.basead.m.n;
import com.thinkup.basead.o0.mm;
import com.thinkup.basead.ui.OwnNativeTUView;
import com.thinkup.basead.ui.component.o;
import com.thinkup.basead.ui.improveclick.m;
import com.thinkup.basead.ui.improveclick.m0;
import com.thinkup.basead.ui.improveclick.mn;
import com.thinkup.basead.ui.improveclick.om;
import com.thinkup.core.api.IExHandlerBaseAd;
import com.thinkup.core.api.IOfferClickHandler;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.nmn;
import com.thinkup.core.common.on.nn0;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class n extends o {
    volatile boolean nm;
    volatile boolean nn;
    OwnNativeTUView o00;
    com.thinkup.basead.ui.o o0m;
    o.InterfaceC0509o o0n;
    WeakReference<View> o0o;
    com.thinkup.core.common.ooo.o.n om0;
    com.thinkup.basead.mm.oo omm;
    View.OnClickListener omn;
    HashMap<String, Object> omo;
    View.OnClickListener on0;
    private IExHandlerBaseAd.DataFetchListener onm;
    private boolean onn;
    private final String ono;
    com.thinkup.basead.m.n oo0;
    com.thinkup.basead.ui.om.n oom;
    com.thinkup.core.common.ooo.o.n oon;
    mn ooo;

    /* renamed from: com.thinkup.basead.om.m.o.n$10, reason: invalid class name */
    public class AnonymousClass10 extends mn {
        public AnonymousClass10(ViewGroup viewGroup, ooo oooVar, oom oomVar, int i, m.o oVar) {
            super(viewGroup, oooVar, oomVar, i, oVar);
        }

        @Override // com.thinkup.basead.ui.improveclick.mn
        public final ViewGroup.LayoutParams o() {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            if (n.this.o00 != null) {
                layoutParams.gravity = 81;
                layoutParams.setMargins(0, 0, 0, 0);
            }
            return layoutParams;
        }
    }

    /* renamed from: com.thinkup.basead.om.m.o.n$11, reason: invalid class name */
    public class AnonymousClass11 implements OwnNativeTUView.o {
        public AnonymousClass11() {
        }

        @Override // com.thinkup.basead.ui.OwnNativeTUView.o
        public final void m() {
            n.this.o(111);
        }

        @Override // com.thinkup.basead.ui.OwnNativeTUView.o
        public final void o() {
            n.this.o(110);
        }
    }

    /* renamed from: com.thinkup.basead.om.m.o.n$8, reason: invalid class name */
    public class AnonymousClass8 extends m.o {
        public AnonymousClass8(ooo oooVar) {
            super(oooVar);
        }

        @Override // com.thinkup.core.api.IExHandlerBaseAd.DataFetchListener
        public final void onStatusChanged(String str) {
            WeakReference<View> weakReference = n.this.o0o;
            if (weakReference == null || weakReference.get() == null) {
                n.this.mon();
            }
            WeakReference<View> weakReference2 = n.this.o0o;
            View view = weakReference2 != null ? weakReference2.get() : null;
            if (view == null || !(view instanceof TextView)) {
                return;
            }
            ((TextView) view).setText(str);
        }
    }

    /* renamed from: com.thinkup.basead.om.m.o.n$9, reason: invalid class name */
    public class AnonymousClass9 implements m.o {
        public AnonymousClass9() {
        }

        @Override // com.thinkup.basead.ui.improveclick.m.o
        public final void o(int i, int i2) {
            n nVar = n.this;
            nVar.o(nVar.mon(), i, i2);
        }
    }

    public n(Context context, nn0 nn0Var, oom oomVar, boolean z) {
        super(context, nn0Var, oomVar, z);
        this.ono = n.class.getSimpleName();
        this.nm = false;
        this.nn = false;
        this.omo = new HashMap<>();
        this.onn = false;
        this.omn = new View.OnClickListener() { // from class: com.thinkup.basead.om.m.o.n.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                n.this.o(view, false);
            }
        };
        this.on0 = new View.OnClickListener() { // from class: com.thinkup.basead.om.m.o.n.4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                n.this.o(view, true);
            }
        };
        this.oom = new com.thinkup.basead.ui.om.n(this.m);
        this.o0n = new o.InterfaceC0509o() { // from class: com.thinkup.basead.om.m.o.n.6
            @Override // com.thinkup.basead.ui.component.o.InterfaceC0509o
            public final com.thinkup.basead.o0.o m() {
                OwnNativeTUView ownNativeTUView = n.this.o00;
                if (ownNativeTUView != null) {
                    return ownNativeTUView.getAdClickRecord();
                }
                return null;
            }

            @Override // com.thinkup.basead.ui.component.o.InterfaceC0509o
            public final mm o() {
                return n.this.m0o();
            }
        };
        this.omm = new com.thinkup.basead.mm.oo(nn0Var, oomVar);
    }

    private void mm0() {
        nn0 nn0Var;
        oom oomVar;
        OwnNativeTUView ownNativeTUView = this.o00;
        if (ownNativeTUView == null || (nn0Var = this.m) == null || (oomVar = this.n) == null) {
            return;
        }
        this.ooo = new AnonymousClass10(ownNativeTUView, nn0Var, oomVar, this.o0 ? 5 : 6, new AnonymousClass9());
        this.omo.put(om.o.n, this.oo);
        this.ooo.o(this.omo);
        this.o00.setLifeCallback(new AnonymousClass11());
        com.thinkup.basead.ui.o oVar = this.o0m;
        if (oVar != null) {
            oVar.setTUImproveClickViewController(this.ooo);
        }
        if (this.nm) {
            o(114);
        }
    }

    @Override // com.thinkup.basead.om.m.o.o, com.thinkup.basead.om.o
    public final void m(boolean z) {
        super.m(z);
        com.thinkup.basead.ui.o oVar = this.o0m;
        if (oVar != null) {
            oVar.setIsMuted(z);
        }
    }

    @Override // com.thinkup.basead.om.m.o.o
    public View m0m() {
        return this.o00;
    }

    public final OwnNativeTUView m0n() {
        OwnNativeTUView ownNativeTUView = this.o00;
        if (ownNativeTUView != null) {
            ownNativeTUView.releaseAllCallback();
            com.thinkup.basead.mm.oo ooVar = this.omm;
            if (ooVar != null) {
                ooVar.m();
                this.omm = null;
            }
        }
        OwnNativeTUView ownNativeTUView2 = new OwnNativeTUView(this.o);
        ownNativeTUView2.setClickRecordHelper(this.oom);
        this.onn = false;
        return ownNativeTUView2;
    }

    public void mo0() {
        if (this.nm) {
            return;
        }
        this.nm = true;
        nn0 nn0Var = this.m;
        if (nn0Var != null && nn0Var.o0no()) {
            com.thinkup.core.common.oo0.oo.n(this.m, this.n, 3);
            this.nn = true;
            return;
        }
        if (this.m instanceof nmn) {
            com.thinkup.basead.om.om.n nVarO = com.thinkup.basead.om.om.n.o();
            Context context = this.o;
            oom oomVar = this.n;
            nVarO.o(context, com.thinkup.basead.om.om.n.o(oomVar.m, oomVar.n), this.m, this.n.nn);
        }
        if (m0m() != null) {
            com.thinkup.basead.m.m.o(8, this.m, m0o());
            com.thinkup.basead.on.o oVar = this.oo;
            if (oVar != null) {
                com.thinkup.basead.on.mm mmVar = new com.thinkup.basead.on.mm();
                mmVar.oo = this.n.nn.omnn();
                oVar.onAdShow(mmVar);
            }
        }
        o(114);
        nn0 nn0Var2 = this.m;
        if (nn0Var2 == null || !nn0Var2.nmo()) {
            return;
        }
        this.onm = new AnonymousClass8(nn0Var2);
        com.thinkup.basead.m.o().addDataFetchListener(this.onm);
    }

    public void mom() {
    }

    public abstract View mon();

    public List<View> moo() {
        return null;
    }

    public final void o(View view, boolean z) {
        WeakReference<View> weakReference = this.o0o;
        View view2 = weakReference != null ? weakReference.get() : null;
        if (view2 != null && view == view2) {
            o(view, 1, 1, z);
        } else if (moo() == null || !moo().contains(view)) {
            o(view, 1, 2, z);
        } else {
            o(view, 1, 3, z);
        }
    }

    @Override // com.thinkup.basead.om.m.o.o, com.thinkup.basead.om.o
    public void o0m() {
        super.o0m();
        o(112);
        OwnNativeTUView ownNativeTUView = this.o00;
        if (ownNativeTUView != null) {
            ownNativeTUView.releaseAllCallback();
        }
        this.o00 = null;
        this.o0o = null;
        com.thinkup.basead.mm.oo ooVar = this.omm;
        if (ooVar != null) {
            ooVar.m();
        }
        com.thinkup.basead.m.n nVar = this.oo0;
        if (nVar != null) {
            nVar.o0();
            this.oo0 = null;
        }
        if (this.onm != null) {
            com.thinkup.basead.m.o().removeDataFetchListener(this.onm);
        }
        com.thinkup.basead.ui.o oVar = this.o0m;
        if (oVar != null) {
            oVar.destroyPlayerView(3);
        }
        com.thinkup.core.common.ooo.o.n nVar2 = this.oon;
        if (nVar2 != null) {
            nVar2.m();
            this.oon = null;
        }
        com.thinkup.core.common.ooo.o.n nVar3 = this.om0;
        if (nVar3 != null) {
            nVar3.m();
            this.om0 = null;
        }
    }

    @Override // com.thinkup.basead.om.m.o.o, com.thinkup.basead.om.o
    public final void o0o() {
        super.o0o();
        com.thinkup.core.common.ooo.o.n nVar = this.oon;
        if (nVar != null) {
            nVar.o();
        }
    }

    @Override // com.thinkup.basead.om.m.o.o, com.thinkup.basead.om.o
    public final long ono() {
        com.thinkup.basead.ui.o oVar = this.o0m;
        if (oVar != null) {
            return oVar.getVideoCurrentPosition();
        }
        return 0L;
    }

    @Override // com.thinkup.basead.om.m.o.o, com.thinkup.basead.om.o
    public final void oom() {
        super.oom();
        com.thinkup.basead.ui.o oVar = this.o0m;
        if (oVar != null) {
            oVar.pauseVideo();
        }
    }

    @Override // com.thinkup.basead.om.m.o.o, com.thinkup.basead.om.o
    public final void ooo() {
        super.ooo();
        com.thinkup.basead.ui.o oVar = this.o0m;
        if (oVar != null) {
            oVar.resumeVideo();
        }
    }

    public final void o(View view, int i, int i2) {
        o(view, i, i2, false);
    }

    private void o(View view, final int i, final int i2, boolean z) {
        if (this.o00 != null) {
            mo0();
            if (this.oo0 == null) {
                this.oo0 = new com.thinkup.basead.m.n(o0n.m().on(), this.n, this.m, this.o00);
            }
            if (this.oo0.o()) {
                return;
            }
            if (this.m.nmo() && ((i2 == 1 || i2 == 6) && this.m.noo() == 4 && this.n.nn.oomn())) {
                com.thinkup.basead.m.o().pause(this.m);
                return;
            }
            this.oo0.o(new n.o() { // from class: com.thinkup.basead.om.m.o.n.5
                @Override // com.thinkup.basead.m.n.o
                public final void m() {
                    n.this.mom();
                }

                @Override // com.thinkup.basead.m.n.o
                public final void n() {
                    m0.o().m();
                }

                @Override // com.thinkup.basead.m.n.o
                public final boolean o(String str, IOfferClickHandler iOfferClickHandler) {
                    return false;
                }

                @Override // com.thinkup.basead.m.n.o
                public final void o() {
                    if (n.this.nn) {
                        return;
                    }
                    nn0 nn0Var = n.this.m;
                    if (nn0Var != null && nn0Var.o0no()) {
                        if (n.this.m.o0m() == null || n.this.m.o0m().m0nm() != 2) {
                            n nVar = n.this;
                            com.thinkup.core.common.oo0.oo.n(nVar.m, nVar.n, 1);
                            return;
                        } else {
                            n nVar2 = n.this;
                            com.thinkup.core.common.oo0.oo.n(nVar2.m, nVar2.n, 2);
                        }
                    }
                    com.thinkup.basead.on.o oVar = n.this.oo;
                    if (oVar != null) {
                        com.thinkup.basead.on.mm mmVarO = new com.thinkup.basead.on.mm().o(i, i2);
                        mmVarO.oo = n.this.n.nn.omnn();
                        oVar.onAdClick(mmVarO);
                    }
                }

                @Override // com.thinkup.basead.m.n.o
                public final void o(boolean z2) {
                    com.thinkup.basead.on.o oVar;
                    if (n.this.nn) {
                        return;
                    }
                    nn0 nn0Var = n.this.m;
                    if ((nn0Var == null || !nn0Var.o0no() || n.this.m.o0m() == null || n.this.m.o0m().m0nm() == 2) && (oVar = n.this.oo) != null) {
                        oVar.onDeeplinkCallback(z2);
                    }
                }
            });
            mm mmVarM0o = m0o();
            if (i == 1) {
                OwnNativeTUView ownNativeTUView = this.o00;
                mmVarM0o.mo = ownNativeTUView != null ? ownNativeTUView.getAdClickRecord() : null;
            } else {
                com.thinkup.basead.ui.om.n nVar = this.oom;
                mmVarM0o.mo = nVar != null ? nVar.o(view, i, i2) : null;
            }
            if (z) {
                mmVarM0o.no = true;
            }
            this.oo0.o(mmVarM0o);
            if (this.ooo != null) {
                HashMap map = new HashMap();
                map.put("click_type", Integer.valueOf(i));
                map.put(om.o.on, Integer.valueOf(i2));
                this.ooo.o(map);
            }
            o(113);
        }
    }

    @Override // com.thinkup.basead.om.o
    public void o(View view, List<View> list, List<View> list2, FrameLayout.LayoutParams layoutParams, View view2) {
        nn0 nn0Var;
        oom oomVar;
        if (this.o00 == null || this.onn) {
            return;
        }
        int iM0nn = 1;
        this.onn = true;
        com.thinkup.basead.mm.oo ooVar = this.omm;
        if (ooVar != null && view2 != null) {
            ooVar.o(view2);
        }
        if (!this.nm && this.om0 == null) {
            com.thinkup.core.common.ooo.o.o oVar = new com.thinkup.core.common.ooo.o.o() { // from class: com.thinkup.basead.om.m.o.n.7
                @Override // com.thinkup.core.common.ooo.o.o, com.thinkup.core.common.ooo.o.m
                public final int getImpressionMinPercentageViewed() {
                    return 25;
                }

                @Override // com.thinkup.core.common.ooo.o.o, com.thinkup.core.common.ooo.o.m
                public final void recordImpression(View view3) {
                    n nVar = n.this;
                    if (nVar.no == 0) {
                        nVar.no = System.currentTimeMillis();
                    }
                }
            };
            nn0 nn0Var2 = this.m;
            if (nn0Var2 != null && nn0Var2.o0m() != null) {
                iM0nn = this.m.o0m().m0nn();
            }
            view.getContext();
            com.thinkup.core.common.ooo.o.n nVar = new com.thinkup.core.common.ooo.o.n(iM0nn, 0);
            this.om0 = nVar;
            nVar.o(view, oVar);
            o(201);
        }
        nn0 nn0Var3 = this.m;
        if (nn0Var3 != null && !nn0Var3.nm()) {
            o(view);
            if (list != null && list.size() > 0) {
                for (View view3 : list) {
                    if (view3 != null) {
                        view3.setOnClickListener(this.omn);
                    }
                }
            } else {
                o(view, this.omn);
            }
            if (list2 != null && list2.size() > 0) {
                for (View view4 : list2) {
                    if (view4 != null) {
                        view4.setOnClickListener(this.on0);
                    }
                }
            }
        }
        OwnNativeTUView ownNativeTUView = this.o00;
        if (ownNativeTUView != null && (nn0Var = this.m) != null && (oomVar = this.n) != null) {
            this.ooo = new AnonymousClass10(ownNativeTUView, nn0Var, oomVar, this.o0 ? 5 : 6, new AnonymousClass9());
            this.omo.put(om.o.n, this.oo);
            this.ooo.o(this.omo);
            this.o00.setLifeCallback(new AnonymousClass11());
            com.thinkup.basead.ui.o oVar2 = this.o0m;
            if (oVar2 != null) {
                oVar2.setTUImproveClickViewController(this.ooo);
            }
            if (this.nm) {
                o(114);
            }
        }
        mon();
    }

    private void o(nn0 nn0Var) {
        if (nn0Var == null || !nn0Var.nmo()) {
            return;
        }
        this.onm = new AnonymousClass8(nn0Var);
        com.thinkup.basead.m.o().addDataFetchListener(this.onm);
    }

    public final void o(int i) {
        mn mnVar = this.ooo;
        if (mnVar != null) {
            mnVar.o(i);
        }
        com.thinkup.basead.mm.oo ooVar = this.omm;
        if (ooVar != null) {
            ooVar.o(i, this.o00);
        }
    }

    private void o(View view, View.OnClickListener onClickListener) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                o(viewGroup.getChildAt(i), onClickListener);
            }
            return;
        }
        view.setOnClickListener(onClickListener);
    }

    public final void o(View view) {
        com.thinkup.core.common.ooo.o.o oVar = new com.thinkup.core.common.ooo.o.o() { // from class: com.thinkup.basead.om.m.o.n.2
            @Override // com.thinkup.core.common.ooo.o.o, com.thinkup.core.common.ooo.o.m
            public final void recordImpression(View view2) {
                n.this.mo0();
            }
        };
        if (this.oon == null) {
            nn0 nn0Var = this.m;
            int iM0nn = (nn0Var == null || nn0Var.o0m() == null) ? 1 : this.m.o0m().m0nn();
            view.getContext();
            this.oon = new com.thinkup.core.common.ooo.o.n(iM0nn, this.n.nn.no0() <= 0 ? 100 : this.n.nn.no0());
        }
        this.oon.o(view, oVar);
    }

    public final void o(com.thinkup.basead.ui.o oVar) {
        this.o0m = oVar;
        oVar.initPlayerView(this.m, this.n, this.o0n, this.omm);
        this.o0m.setIsMuted(this.on);
        this.o0m.setAutoPlay(this.m0);
        this.o0m.setVideoListener(this.om);
        this.o0m.setPlayerOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.om.m.o.n.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                n.this.omn.onClick(view);
            }
        });
    }
}
