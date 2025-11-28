package com.thinkup.basead.ui.component;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import com.thinkup.basead.o0.mm;
import com.thinkup.basead.ui.animplayerview.AlbumScaleAnimPlayerView;
import com.thinkup.basead.ui.animplayerview.BasePlayerView;
import com.thinkup.basead.ui.animplayerview.EmptyAnimPlayer;
import com.thinkup.basead.ui.animplayerview.GuideToClickAnimPlayerView;
import com.thinkup.basead.ui.animplayerview.RedPacketAnimPlayerView;
import com.thinkup.basead.ui.animplayerview.ViewPagerAnimPlayerView;
import com.thinkup.basead.ui.animplayerview.WebLandpagePlayerView;
import com.thinkup.basead.ui.improveclick.mn;
import com.thinkup.basead.ui.improveclick.om;
import com.thinkup.basead.webtemplet.WTWebContainerView;
import com.thinkup.core.api.IOfferClickHandler;
import com.thinkup.core.common.o.nm;
import com.thinkup.core.common.o.nn;
import com.thinkup.core.common.on.nn0;
import com.thinkup.core.common.on.nnm;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.oo0.oo;
import com.thinkup.core.common.ooo.no;
import com.thinkup.core.common.res.m.n;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public class o {
    Context m;
    BasePlayerView m0;
    InterfaceC0509o mm;
    long mn;
    BasePlayerView.o mo;
    oom n;
    long n0;
    ConcurrentHashMap<Integer, Boolean> nm;
    private com.thinkup.basead.o.o nn;
    BasePlayerView.o no;
    public final String o;
    ooo o0;
    private boolean o00;
    private WTWebContainerView o0m;
    private boolean o0n;
    private View o0o;
    boolean om;
    mn on;
    int oo;

    /* renamed from: com.thinkup.basead.ui.component.o$1 */
    public class AnonymousClass1 implements BasePlayerView.o {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
        public final void m() {
        }

        @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
        public final void n() {
            o.this.m(107);
            o.m(o.this);
            BasePlayerView.o oVar = o.this.mo;
            if (oVar != null) {
                oVar.n();
            }
        }

        @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
        public final void o() {
            o.this.m(101);
            o oVar = o.this;
            mn mnVar = oVar.on;
            if (mnVar != null) {
                mnVar.o(oVar.m0.getVideoLength());
            }
            o.this.mn = System.currentTimeMillis();
            o.o(o.this);
            BasePlayerView.o oVar2 = o.this.mo;
            if (oVar2 != null) {
                oVar2.o();
                o.this.mo.o(0L);
            }
        }

        @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
        public final void o0() {
            o.o(o.this, true);
            BasePlayerView.o oVar = o.this.mo;
            if (oVar != null) {
                oVar.o0();
            }
        }

        @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
        public final void om() {
            n.o().n(o.this.o0.onn());
            BasePlayerView.o oVar = o.this.mo;
            if (oVar != null) {
                oVar.om();
            }
        }

        @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
        public final void oo() {
            o.o(o.this, false);
            BasePlayerView.o oVar = o.this.mo;
            if (oVar != null) {
                oVar.oo();
            }
        }

        @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
        public final void m(int i) {
            o.o0(o.this);
            BasePlayerView.o oVar = o.this.mo;
            if (oVar != null) {
                oVar.m(i);
            }
        }

        @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
        public final void m(long j) {
            if (o.this.on != null) {
                HashMap map = new HashMap();
                map.put("video_length", Long.valueOf(j));
                o.this.on.o(map);
            }
            o.this.m(123);
            o.oo(o.this);
            BasePlayerView.o oVar = o.this.mo;
            if (oVar != null) {
                oVar.m(j);
            }
        }

        @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
        public final void o(long j) {
            if (o.this.on != null) {
                HashMap map = new HashMap();
                map.put(om.o.mn, Long.valueOf(j));
                o.this.on.o(map);
            }
            o.this.m(125);
            o.o(o.this, j);
            BasePlayerView.o oVar = o.this.mo;
            if (oVar != null) {
                oVar.o(j);
            }
        }

        @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
        public final void o(com.thinkup.basead.o0.om omVar) {
            omVar.n();
            if (o.this.on != null) {
                HashMap map = new HashMap();
                map.put(om.o.mo, omVar.n());
                o.this.on.o(map);
            }
            o.this.m(108);
            o.n(o.this);
            BasePlayerView.o oVar = o.this.mo;
            if (oVar != null) {
                oVar.o(omVar);
            }
        }

        @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
        public final void o(int i) {
            o.o(o.this, i);
            BasePlayerView.o oVar = o.this.mo;
            if (oVar != null) {
                oVar.o(i);
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.component.o$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ int o;

        public AnonymousClass2(int i) {
            i = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            long j;
            long jO0;
            nm nmVarO;
            long jMo = o.this.mo();
            long jM0 = o.this.m0();
            if (o.this.o0 == null || (nmVarO = nn.o().o(o.this.o0.onn())) == null) {
                j = 0;
                jO0 = 0;
            } else {
                long jOo = nmVarO.oo();
                jO0 = nmVarO.o0();
                j = jOo;
            }
            o oVar = o.this;
            oo.o(oVar.n, oVar.o0, i, jMo, j, jM0, jO0);
        }
    }

    /* renamed from: com.thinkup.basead.ui.component.o$o */
    public interface InterfaceC0509o {
        com.thinkup.basead.o0.o m();

        mm o();
    }

    public o(View view, oom oomVar, ooo oooVar) {
        this(view, oomVar, oooVar, no.om(view.getContext()));
    }

    private void o0m() {
        InterfaceC0509o interfaceC0509o = this.mm;
        if (interfaceC0509o != null) {
            mm mmVarO = interfaceC0509o.o();
            com.thinkup.basead.m.m.o(5, this.o0, mmVarO);
            com.thinkup.basead.m.m.o(31, this.o0, mmVarO);
        }
    }

    private void o0n() {
        InterfaceC0509o interfaceC0509o = this.mm;
        if (interfaceC0509o != null) {
            mm mmVarO = interfaceC0509o.o();
            mmVarO.mm = o0(false);
            com.thinkup.basead.m.m.o(17, this.o0, mmVarO);
        }
    }

    private void o0o() {
        InterfaceC0509o interfaceC0509o = this.mm;
        if (interfaceC0509o != null) {
            com.thinkup.basead.m.m.o(1, this.o0, interfaceC0509o.o());
        }
    }

    private void om0() {
        InterfaceC0509o interfaceC0509o = this.mm;
        if (interfaceC0509o != null) {
            com.thinkup.basead.m.m.o(11, this.o0, interfaceC0509o.o());
        }
    }

    private void omm() {
        com.thinkup.basead.o.o oVar = this.nn;
        if (oVar != null) {
            oVar.m();
            this.nn = null;
        }
    }

    private void omo() {
        if (this.o00) {
            if (this.nn == null) {
                com.thinkup.basead.o.o oVar = new com.thinkup.basead.o.o();
                this.nn = oVar;
                oVar.o(this.m);
            }
            this.nn.o();
        }
    }

    private void oo0() {
        InterfaceC0509o interfaceC0509o = this.mm;
        if (interfaceC0509o != null) {
            mm mmVarO = interfaceC0509o.o();
            mmVarO.mo = this.mm.m();
            com.thinkup.basead.m.m.o(14, this.o0, mmVarO);
        }
    }

    private void oom() {
        InterfaceC0509o interfaceC0509o = this.mm;
        if (interfaceC0509o != null) {
            mm mmVarO = interfaceC0509o.o();
            mmVarO.mo = this.mm.m();
            com.thinkup.basead.m.m.o(16, this.o0, mmVarO);
        }
    }

    private void oon() {
        if (this.mm != null) {
            this.mn = System.currentTimeMillis();
            long currentPosition = this.m0.getCurrentPosition();
            this.n0 = currentPosition;
            if (currentPosition != 0) {
                com.thinkup.basead.m.m.o(15, this.o0, this.mm.o());
            }
        }
    }

    private void ooo() {
        InterfaceC0509o interfaceC0509o = this.mm;
        if (interfaceC0509o != null) {
            com.thinkup.basead.m.m.o(35, this.o0, interfaceC0509o.o());
        }
    }

    public final void m(int i) {
        mn mnVar = this.on;
        if (mnVar != null) {
            mnVar.o(i);
        }
        if (this.o0m != null) {
            mn mnVar2 = this.on;
            this.o0m.notifyInnerAdEvent(i, mnVar2 != null ? mnVar2.m() : null);
        }
    }

    public final long m0() {
        BasePlayerView basePlayerView = this.m0;
        if (basePlayerView != null) {
            return basePlayerView.getVideoLength();
        }
        return 0L;
    }

    public final boolean mm() {
        BasePlayerView basePlayerView = this.m0;
        if (basePlayerView != null) {
            return basePlayerView.isPlaying();
        }
        return false;
    }

    public final boolean mn() {
        BasePlayerView basePlayerView = this.m0;
        if (basePlayerView != null) {
            return basePlayerView.isPlayCompletion();
        }
        return false;
    }

    public final long mo() {
        BasePlayerView basePlayerView = this.m0;
        if (basePlayerView != null) {
            return basePlayerView.getCurrentPosition();
        }
        return 0L;
    }

    public final void n(int i) {
        BasePlayerView basePlayerView = this.m0;
        if (basePlayerView != null) {
            basePlayerView.setVisibility(i);
        }
    }

    public final BasePlayerView n0() {
        return this.m0;
    }

    public final void nm() {
        BasePlayerView basePlayerView = this.m0;
        if (basePlayerView != null) {
            this.mm = null;
            this.on = null;
            basePlayerView.setListener(this.no);
            this.m0.rePlayVideo();
        }
    }

    public final void nn() {
        BasePlayerView basePlayerView = this.m0;
        if (basePlayerView != null) {
            basePlayerView.setNeedInterruptRelease(true);
        }
    }

    public final View no() {
        return this.o0o;
    }

    public final void o(int i) {
        BasePlayerView basePlayerView = this.m0;
        if (basePlayerView != null) {
            basePlayerView.setViewType(i);
        }
    }

    public final void o0() {
        BasePlayerView basePlayerView;
        if (this.o0n && (basePlayerView = this.m0) != null && basePlayerView.hasVideo()) {
            if (!this.m0.isPlaying()) {
                oon();
            }
            this.m0.start();
            if (this.om) {
                return;
            }
            omo();
        }
    }

    public final void o00() {
        com.thinkup.basead.o.o oVar = this.nn;
        if (oVar != null) {
            oVar.m();
            this.nn = null;
        }
    }

    public final boolean om() {
        BasePlayerView basePlayerView = this.m0;
        if (basePlayerView != null) {
            return basePlayerView.isMute();
        }
        return false;
    }

    public final boolean on() {
        BasePlayerView basePlayerView = this.m0;
        return basePlayerView != null && (basePlayerView instanceof WebLandpagePlayerView);
    }

    public final void oo() {
        BasePlayerView basePlayerView = this.m0;
        if (basePlayerView != null) {
            if (basePlayerView.isPlaying()) {
                om0();
            }
            this.m0.pause();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public o(android.view.View r5, com.thinkup.core.common.on.oom r6, com.thinkup.core.common.on.ooo r7, int r8) {
        /*
            r4 = this;
            r4.<init>()
            java.lang.Class<com.thinkup.basead.ui.component.o> r0 = com.thinkup.basead.ui.component.o.class
            java.lang.String r0 = r0.getSimpleName()
            r4.o = r0
            r0 = 1
            r4.o0n = r0
            android.content.Context r1 = r5.getContext()
            r4.m = r1
            r4.n = r6
            r4.o0 = r7
            r4.oo = r8
            java.lang.String r6 = "myoffer_player_view_id"
            java.lang.String r7 = "id"
            int r6 = com.thinkup.core.common.ooo.o0o.o(r1, r6, r7)
            android.view.View r6 = r5.findViewById(r6)
            com.thinkup.basead.ui.animplayerview.BasePlayerView r6 = (com.thinkup.basead.ui.animplayerview.BasePlayerView) r6
            r4.m0 = r6
            com.thinkup.core.common.on.ooo r6 = r4.o0
            com.thinkup.core.common.on.oom r8 = r4.n
            r1 = 0
            if (r8 == 0) goto L4c
            if (r6 == 0) goto L4c
            int r2 = r8.mm
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r2.getClass()
            java.lang.String r3 = "1"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L53
            java.lang.String r3 = "3"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L4e
        L4c:
            r6 = r1
            goto L5e
        L4e:
            boolean r6 = com.thinkup.basead.m.oo.o(r6, r8)
            goto L5e
        L53:
            java.lang.String r6 = r6.onn()
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            if (r6 != 0) goto L4c
            r6 = r0
        L5e:
            r4.o00 = r6
            android.content.Context r6 = r4.m
            java.lang.String r8 = "myoffer_player_view_container_id"
            int r6 = com.thinkup.core.common.ooo.o0o.o(r6, r8, r7)
            android.view.View r5 = r5.findViewById(r6)
            r4.o0o = r5
            if (r5 == 0) goto L79
            boolean r6 = r5 instanceof com.thinkup.basead.ui.RoundCornerRelativeLayout
            if (r6 == 0) goto L79
            com.thinkup.basead.ui.RoundCornerRelativeLayout r5 = (com.thinkup.basead.ui.RoundCornerRelativeLayout) r5
            r5.setRadius(r1)
        L79:
            r4.o0n = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.ui.component.o.<init>(android.view.View, com.thinkup.core.common.on.oom, com.thinkup.core.common.on.ooo, int):void");
    }

    private void on(int i) {
        InterfaceC0509o interfaceC0509o = this.mm;
        if (interfaceC0509o != null) {
            mm mmVarO = interfaceC0509o.o();
            if (i == 25) {
                com.thinkup.basead.m.m.o(2, this.o0, mmVarO);
            } else if (i == 50) {
                com.thinkup.basead.m.m.o(3, this.o0, mmVarO);
            } else {
                if (i != 75) {
                    return;
                }
                com.thinkup.basead.m.m.o(4, this.o0, mmVarO);
            }
        }
    }

    public final void n() {
        m(124);
        BasePlayerView basePlayerView = this.m0;
        if (basePlayerView == null || !basePlayerView.isPlaying()) {
            return;
        }
        this.m0.stop();
        this.m0.removeAllViews();
        InterfaceC0509o interfaceC0509o = this.mm;
        if (interfaceC0509o != null) {
            mm mmVarO = interfaceC0509o.o();
            mmVarO.mo = this.mm.m();
            com.thinkup.basead.m.m.o(16, this.o0, mmVarO);
        }
    }

    public final void o(BasePlayerView.o oVar) {
        this.mo = oVar;
    }

    public final void om(int i) {
        BasePlayerView basePlayerView = this.m0;
        if (basePlayerView != null) {
            basePlayerView.release(i);
        }
    }

    public final void o(InterfaceC0509o interfaceC0509o) {
        this.mm = interfaceC0509o;
    }

    public final void o(mn mnVar) {
        this.on = mnVar;
    }

    public final void oo(int i) {
        BasePlayerView emptyAnimPlayer;
        if (this.m0 != null) {
            Context context = this.m;
            if (i == 1) {
                emptyAnimPlayer = new EmptyAnimPlayer(context);
            } else if (i == 2) {
                emptyAnimPlayer = new GuideToClickAnimPlayerView(context);
            } else if (i == 3) {
                emptyAnimPlayer = new RedPacketAnimPlayerView(context);
            } else if (i == 4) {
                emptyAnimPlayer = new ViewPagerAnimPlayerView(context);
            } else if (i == 5) {
                emptyAnimPlayer = new AlbumScaleAnimPlayerView(context);
            } else if (i != 101) {
                emptyAnimPlayer = new EmptyAnimPlayer(context);
            } else {
                emptyAnimPlayer = new WebLandpagePlayerView(context);
            }
            emptyAnimPlayer.setVisibility(8);
            ViewGroup viewGroup = (ViewGroup) this.m0.getParent();
            viewGroup.addView(emptyAnimPlayer, viewGroup.indexOfChild(this.m0), this.m0.getLayoutParams());
            viewGroup.removeView(this.m0);
            this.m0 = emptyAnimPlayer;
        }
    }

    public final void o(WTWebContainerView wTWebContainerView) {
        this.o0m = wTWebContainerView;
    }

    public final void m() {
        BasePlayerView basePlayerView = this.m0;
        if (basePlayerView == null || basePlayerView.getParent() == null) {
            return;
        }
        ((ViewGroup) this.m0.getParent()).removeView(this.m0);
        this.m0 = null;
    }

    public final BasePlayerView o(boolean z, List<Bitmap> list, com.thinkup.basead.mm.oo ooVar) {
        this.om = z;
        if (this.m0 != null) {
            AnonymousClass1 anonymousClass1 = new BasePlayerView.o() { // from class: com.thinkup.basead.ui.component.o.1
                public AnonymousClass1() {
                }

                @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
                public final void m() {
                }

                @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
                public final void n() {
                    o.this.m(107);
                    o.m(o.this);
                    BasePlayerView.o oVar = o.this.mo;
                    if (oVar != null) {
                        oVar.n();
                    }
                }

                @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
                public final void o() {
                    o.this.m(101);
                    o oVar = o.this;
                    mn mnVar = oVar.on;
                    if (mnVar != null) {
                        mnVar.o(oVar.m0.getVideoLength());
                    }
                    o.this.mn = System.currentTimeMillis();
                    o.o(o.this);
                    BasePlayerView.o oVar2 = o.this.mo;
                    if (oVar2 != null) {
                        oVar2.o();
                        o.this.mo.o(0L);
                    }
                }

                @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
                public final void o0() {
                    o.o(o.this, true);
                    BasePlayerView.o oVar = o.this.mo;
                    if (oVar != null) {
                        oVar.o0();
                    }
                }

                @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
                public final void om() {
                    n.o().n(o.this.o0.onn());
                    BasePlayerView.o oVar = o.this.mo;
                    if (oVar != null) {
                        oVar.om();
                    }
                }

                @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
                public final void oo() {
                    o.o(o.this, false);
                    BasePlayerView.o oVar = o.this.mo;
                    if (oVar != null) {
                        oVar.oo();
                    }
                }

                @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
                public final void m(int i) {
                    o.o0(o.this);
                    BasePlayerView.o oVar = o.this.mo;
                    if (oVar != null) {
                        oVar.m(i);
                    }
                }

                @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
                public final void m(long j) {
                    if (o.this.on != null) {
                        HashMap map = new HashMap();
                        map.put("video_length", Long.valueOf(j));
                        o.this.on.o(map);
                    }
                    o.this.m(123);
                    o.oo(o.this);
                    BasePlayerView.o oVar = o.this.mo;
                    if (oVar != null) {
                        oVar.m(j);
                    }
                }

                @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
                public final void o(long j) {
                    if (o.this.on != null) {
                        HashMap map = new HashMap();
                        map.put(om.o.mn, Long.valueOf(j));
                        o.this.on.o(map);
                    }
                    o.this.m(125);
                    o.o(o.this, j);
                    BasePlayerView.o oVar = o.this.mo;
                    if (oVar != null) {
                        oVar.o(j);
                    }
                }

                @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
                public final void o(com.thinkup.basead.o0.om omVar) {
                    omVar.n();
                    if (o.this.on != null) {
                        HashMap map = new HashMap();
                        map.put(om.o.mo, omVar.n());
                        o.this.on.o(map);
                    }
                    o.this.m(108);
                    o.n(o.this);
                    BasePlayerView.o oVar = o.this.mo;
                    if (oVar != null) {
                        oVar.o(omVar);
                    }
                }

                @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
                public final void o(int i) {
                    o.o(o.this, i);
                    BasePlayerView.o oVar = o.this.mo;
                    if (oVar != null) {
                        oVar.o(i);
                    }
                }
            };
            this.no = anonymousClass1;
            this.m0.setListener(anonymousClass1);
            this.m0.init(this.o0, this.n, this.om, list, ooVar);
        }
        return this.m0;
    }

    public final void o0(int i) {
        boolean zMm = mm();
        oo();
        if (zMm) {
            com.thinkup.core.common.ooo.m.m.o().m((Runnable) new Runnable() { // from class: com.thinkup.basead.ui.component.o.2
                final /* synthetic */ int o;

                public AnonymousClass2(int i2) {
                    i = i2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    long j;
                    long jO0;
                    nm nmVarO;
                    long jMo = o.this.mo();
                    long jM0 = o.this.m0();
                    if (o.this.o0 == null || (nmVarO = nn.o().o(o.this.o0.onn())) == null) {
                        j = 0;
                        jO0 = 0;
                    } else {
                        long jOo = nmVarO.oo();
                        jO0 = nmVarO.o0();
                        j = jOo;
                    }
                    o oVar = o.this;
                    oo.o(oVar.n, oVar.o0, i, jMo, j, jM0, jO0);
                }
            }, 8);
        }
    }

    public final void m(boolean z) {
        this.o0n = z;
        oo();
    }

    public final void n(boolean z) {
        if (!z) {
            omo();
        }
        this.om = z;
        BasePlayerView basePlayerView = this.m0;
        if (basePlayerView != null) {
            basePlayerView.setMute(z);
        }
    }

    public static /* synthetic */ void m(o oVar) {
        InterfaceC0509o interfaceC0509o = oVar.mm;
        if (interfaceC0509o != null) {
            mm mmVarO = interfaceC0509o.o();
            com.thinkup.basead.m.m.o(5, oVar.o0, mmVarO);
            com.thinkup.basead.m.m.o(31, oVar.o0, mmVarO);
        }
    }

    public final com.thinkup.basead.o0.mn o0(boolean z) {
        BasePlayerView basePlayerView = this.m0;
        if (basePlayerView != null && !basePlayerView.hasVideo()) {
            return null;
        }
        com.thinkup.basead.o0.mn mnVar = new com.thinkup.basead.o0.mn();
        mnVar.n0 = this.oo == 2 ? 4 : 1;
        mnVar.o0m = 1;
        BasePlayerView basePlayerView2 = this.m0;
        mnVar.o = basePlayerView2 != null ? basePlayerView2.getVideoLength() / 1000 : 0L;
        mnVar.m = this.n0 / 1000;
        BasePlayerView basePlayerView3 = this.m0;
        mnVar.n = basePlayerView3 != null ? basePlayerView3.getCurrentPosition() / 1000 : 0L;
        long j = this.n0;
        mnVar.o0 = j == 0 ? 1 : 0;
        mnVar.nn = j == 0 ? 1 : 2;
        BasePlayerView basePlayerView4 = this.m0;
        mnVar.oo = (basePlayerView4 == null || basePlayerView4.getCurrentPosition() != this.m0.getVideoLength()) ? 0 : 1;
        mnVar.ooo = z ? 0 : 2;
        mnVar.om = this.mn;
        mnVar.on = System.currentTimeMillis();
        BasePlayerView basePlayerView5 = this.m0;
        mnVar.m0 = basePlayerView5 != null ? basePlayerView5.getCurrentPosition() : 0L;
        mnVar.toString();
        return mnVar;
    }

    public final boolean o() {
        BasePlayerView basePlayerView = this.m0;
        return (basePlayerView == null || basePlayerView.getParent() == null || !(this.m0.getParent() instanceof ViewGroup)) ? false : true;
    }

    public final void o(boolean z) {
        if (z) {
            this.o0n = z;
        }
        o0();
    }

    public static /* synthetic */ void n(o oVar) {
        InterfaceC0509o interfaceC0509o = oVar.mm;
        if (interfaceC0509o != null) {
            mm mmVarO = interfaceC0509o.o();
            mmVarO.mm = oVar.o0(false);
            com.thinkup.basead.m.m.o(17, oVar.o0, mmVarO);
        }
    }

    public final void o(int i, int i2, Intent intent) {
        if (on()) {
            ((WebLandpagePlayerView) this.m0).onActivityResult(i, i2, intent);
        }
    }

    public final boolean o(String str, IOfferClickHandler iOfferClickHandler) {
        BasePlayerView basePlayerView = this.m0;
        if (basePlayerView == null || !(basePlayerView instanceof WebLandpagePlayerView)) {
            return false;
        }
        return ((WebLandpagePlayerView) basePlayerView).openInternalWebView(str, iOfferClickHandler);
    }

    private void o(long j) {
        nnm nnmVarOoom;
        Map<Integer, String[]> mapOmm;
        ooo oooVar = this.o0;
        if (!(oooVar instanceof nn0) || (nnmVarOoom = ((nn0) oooVar).ooom()) == null || (mapOmm = nnmVarOoom.omm()) == null || mapOmm.size() <= 0) {
            return;
        }
        if (this.nm == null) {
            this.nm = new ConcurrentHashMap<>();
        }
        long j2 = j / 1000;
        for (Integer num : mapOmm.keySet()) {
            if (this.nm.get(num) == null || !this.nm.get(num).booleanValue()) {
                if (j2 >= num.intValue() && this.mm != null) {
                    this.nm.put(num, Boolean.TRUE);
                    mm mmVarO = this.mm.o();
                    mmVarO.mm.mo = num.intValue();
                    com.thinkup.basead.m.m.o(32, this.o0, mmVarO);
                }
            }
        }
    }

    private void oo(boolean z) {
        InterfaceC0509o interfaceC0509o = this.mm;
        if (interfaceC0509o != null) {
            if (z) {
                mm mmVarO = interfaceC0509o.o();
                mmVarO.mo = this.mm.m();
                com.thinkup.basead.m.m.o(12, this.o0, mmVarO);
            } else {
                mm mmVarO2 = interfaceC0509o.o();
                mmVarO2.mo = this.mm.m();
                com.thinkup.basead.m.m.o(13, this.o0, mmVarO2);
            }
        }
    }

    public static /* synthetic */ void o0(o oVar) {
        InterfaceC0509o interfaceC0509o = oVar.mm;
        if (interfaceC0509o != null) {
            mm mmVarO = interfaceC0509o.o();
            mmVarO.mo = oVar.mm.m();
            com.thinkup.basead.m.m.o(14, oVar.o0, mmVarO);
        }
    }

    public static /* synthetic */ void oo(o oVar) {
        InterfaceC0509o interfaceC0509o = oVar.mm;
        if (interfaceC0509o != null) {
            com.thinkup.basead.m.m.o(35, oVar.o0, interfaceC0509o.o());
        }
    }

    public static /* synthetic */ void o(o oVar) {
        InterfaceC0509o interfaceC0509o = oVar.mm;
        if (interfaceC0509o != null) {
            com.thinkup.basead.m.m.o(1, oVar.o0, interfaceC0509o.o());
        }
    }

    public static /* synthetic */ void o(o oVar, long j) {
        nnm nnmVarOoom;
        Map<Integer, String[]> mapOmm;
        ooo oooVar = oVar.o0;
        if (!(oooVar instanceof nn0) || (nnmVarOoom = ((nn0) oooVar).ooom()) == null || (mapOmm = nnmVarOoom.omm()) == null || mapOmm.size() <= 0) {
            return;
        }
        if (oVar.nm == null) {
            oVar.nm = new ConcurrentHashMap<>();
        }
        long j2 = j / 1000;
        for (Integer num : mapOmm.keySet()) {
            if (oVar.nm.get(num) == null || !oVar.nm.get(num).booleanValue()) {
                if (j2 >= num.intValue() && oVar.mm != null) {
                    oVar.nm.put(num, Boolean.TRUE);
                    mm mmVarO = oVar.mm.o();
                    mmVarO.mm.mo = num.intValue();
                    com.thinkup.basead.m.m.o(32, oVar.o0, mmVarO);
                }
            }
        }
    }

    public static /* synthetic */ void o(o oVar, int i) {
        InterfaceC0509o interfaceC0509o = oVar.mm;
        if (interfaceC0509o != null) {
            mm mmVarO = interfaceC0509o.o();
            if (i == 25) {
                com.thinkup.basead.m.m.o(2, oVar.o0, mmVarO);
            } else if (i == 50) {
                com.thinkup.basead.m.m.o(3, oVar.o0, mmVarO);
            } else {
                if (i != 75) {
                    return;
                }
                com.thinkup.basead.m.m.o(4, oVar.o0, mmVarO);
            }
        }
    }

    public static /* synthetic */ void o(o oVar, boolean z) {
        InterfaceC0509o interfaceC0509o = oVar.mm;
        if (interfaceC0509o != null) {
            if (z) {
                mm mmVarO = interfaceC0509o.o();
                mmVarO.mo = oVar.mm.m();
                com.thinkup.basead.m.m.o(12, oVar.o0, mmVarO);
            } else {
                mm mmVarO2 = interfaceC0509o.o();
                mmVarO2.mo = oVar.mm.m();
                com.thinkup.basead.m.m.o(13, oVar.o0, mmVarO2);
            }
        }
    }
}
