package com.thinkup.expressad.o;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import com.thinkup.basead.m.n;
import com.thinkup.basead.o0.on;
import com.thinkup.basead.om.n.o0;
import com.thinkup.basead.on.mm;
import com.thinkup.basead.on.mn;
import com.thinkup.core.api.IOfferClickHandler;
import com.thinkup.core.common.n.no;
import com.thinkup.core.common.o.m;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.expressad.advanced.view.TUOutNativeAdvancedViewGroup;
import com.thinkup.expressad.out.TemplateBannerView;
import com.thinkup.expressad.out.o0n;
import com.thinkup.expressad.reward.player.TURewardVideoActivity;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class o extends o0 {
    protected ConcurrentHashMap<String, n> m;
    public com.thinkup.basead.on.o m0;
    Context n;
    ooo o0;
    com.thinkup.basead.om.n.n om;
    protected n on;
    oom oo;
    final String o = o.class.getSimpleName();
    private boolean mo = false;

    /* renamed from: com.thinkup.expressad.o.o$1 */
    public class AnonymousClass1 implements n.o {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.basead.m.n.o
        public final void m() {
        }

        @Override // com.thinkup.basead.m.n.o
        public final void n() {
        }

        @Override // com.thinkup.basead.m.n.o
        public final boolean o(String str, IOfferClickHandler iOfferClickHandler) {
            return false;
        }

        @Override // com.thinkup.basead.m.n.o
        public final void o() {
            com.thinkup.basead.on.o oVar = o.this.m0;
            if (oVar != null) {
                oVar.onAdClick(new mm().o(1, 13));
            }
        }

        @Override // com.thinkup.basead.m.n.o
        public final void o(boolean z) {
            com.thinkup.basead.on.o oVar = o.this.m0;
            if (oVar != null) {
                oVar.onDeeplinkCallback(z);
            }
        }
    }

    /* renamed from: com.thinkup.expressad.o.o$2 */
    public class AnonymousClass2 implements n.o {
        final /* synthetic */ Runnable o;

        public AnonymousClass2(Runnable runnable) {
            runnable = runnable;
        }

        @Override // com.thinkup.basead.m.n.o
        public final void m() {
        }

        @Override // com.thinkup.basead.m.n.o
        public final void n() {
        }

        @Override // com.thinkup.basead.m.n.o
        public final boolean o(String str, IOfferClickHandler iOfferClickHandler) {
            return false;
        }

        @Override // com.thinkup.basead.m.n.o
        public final void o() {
            com.thinkup.basead.on.o oVar = o.this.m0;
            if (oVar != null) {
                oVar.onAdClick(new mm().o(1, 13));
            }
            Runnable runnable = runnable;
            if (runnable != null) {
                runnable.run();
            }
        }

        @Override // com.thinkup.basead.m.n.o
        public final void o(boolean z) {
            com.thinkup.basead.on.o oVar = o.this.m0;
            if (oVar != null) {
                oVar.onDeeplinkCallback(z);
            }
        }
    }

    /* renamed from: com.thinkup.expressad.o.o$3 */
    public class AnonymousClass3 implements com.thinkup.expressad.out.mm {
        public AnonymousClass3() {
        }

        @Override // com.thinkup.expressad.out.mm
        public final void m() {
            com.thinkup.basead.on.o oVar = o.this.m0;
            if (oVar != null) {
                oVar.onAdShow(new mm());
            }
            if (o.this.mo) {
                return;
            }
            o.m(o.this);
            o.n(o.this);
        }

        @Override // com.thinkup.expressad.out.mm
        public final void n() {
        }

        @Override // com.thinkup.expressad.out.mm
        public final void o() {
        }

        @Override // com.thinkup.expressad.out.mm
        public final void o0() {
        }

        @Override // com.thinkup.expressad.out.mm
        public final void om() {
            com.thinkup.basead.on.o oVar = o.this.m0;
            if (oVar != null) {
                oVar.onAdClosed();
            }
        }

        @Override // com.thinkup.expressad.out.mm
        public final void oo() {
        }

        @Override // com.thinkup.expressad.out.mm
        public final void o(String str) {
        }

        @Override // com.thinkup.expressad.out.mm
        public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var) {
            o.this.o(o0Var, "");
        }
    }

    /* renamed from: com.thinkup.expressad.o.o$4 */
    public class AnonymousClass4 implements com.thinkup.expressad.out.m {

        /* renamed from: com.thinkup.expressad.o.o$4$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 o;

            public AnonymousClass1(com.thinkup.expressad.foundation.o0.o0 o0Var) {
                o0Var = o0Var;
            }

            @Override // java.lang.Runnable
            public final void run() {
                o.this.o(o0Var, "");
            }
        }

        public AnonymousClass4() {
        }

        @Override // com.thinkup.expressad.out.m
        public final void m() {
            com.thinkup.basead.on.o oVar = o.this.m0;
            if (oVar != null) {
                oVar.onAdShow(new mm());
            }
            if (o.this.mo) {
                return;
            }
            o.m(o.this);
            o.n(o.this);
        }

        @Override // com.thinkup.expressad.out.m
        public final void n() {
        }

        @Override // com.thinkup.expressad.out.m
        public final void o() {
        }

        @Override // com.thinkup.expressad.out.m
        public final void o0() {
        }

        @Override // com.thinkup.expressad.out.m
        public final void om() {
            com.thinkup.basead.on.o oVar = o.this.m0;
            if (oVar != null) {
                oVar.onAdClosed();
            }
            o.this.mm();
        }

        @Override // com.thinkup.expressad.out.m
        public final void oo() {
        }

        @Override // com.thinkup.expressad.out.m
        public final void o(String str) {
        }

        @Override // com.thinkup.expressad.out.m
        public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var) {
            com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.expressad.o.o.4.1
                final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 o;

                public AnonymousClass1(com.thinkup.expressad.foundation.o0.o0 o0Var2) {
                    o0Var = o0Var2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    o.this.o(o0Var, "");
                }
            });
        }
    }

    /* renamed from: com.thinkup.expressad.o.o$5 */
    public class AnonymousClass5 extends com.thinkup.expressad.videocommon.o0.m {
        final /* synthetic */ boolean[] m;
        final /* synthetic */ String o;

        /* renamed from: com.thinkup.expressad.o.o$5$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 o;

            /* renamed from: com.thinkup.expressad.o.o$5$1$1 */
            public class RunnableC05781 implements Runnable {
                public RunnableC05781() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    oon oonVar;
                    try {
                        oom oomVar = o.this.oo;
                        if (oomVar == null || (oonVar = oomVar.nn) == null || !oonVar.oo0n()) {
                            return;
                        }
                        Intent intent = new Intent();
                        intent.setAction(TURewardVideoActivity.nn);
                        if (o.this.oo != null) {
                            intent.setAction(TURewardVideoActivity.nn + o.this.oo.o0);
                        }
                        no.o(o.this.n).o(intent);
                    } catch (Exception unused) {
                    }
                }
            }

            public AnonymousClass1(com.thinkup.expressad.foundation.o0.o0 o0Var) {
                o0Var = o0Var;
            }

            @Override // java.lang.Runnable
            public final void run() {
                AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                o.this.o(o0Var, anonymousClass5.o, new Runnable() { // from class: com.thinkup.expressad.o.o.5.1.1
                    public RunnableC05781() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        oon oonVar;
                        try {
                            oom oomVar = o.this.oo;
                            if (oomVar == null || (oonVar = oomVar.nn) == null || !oonVar.oo0n()) {
                                return;
                            }
                            Intent intent = new Intent();
                            intent.setAction(TURewardVideoActivity.nn);
                            if (o.this.oo != null) {
                                intent.setAction(TURewardVideoActivity.nn + o.this.oo.o0);
                            }
                            no.o(o.this.n).o(intent);
                        } catch (Exception unused) {
                        }
                    }
                });
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(Map map, String str, String str2, boolean[] zArr) {
            super(map, str);
            this.o = str2;
            this.m = zArr;
        }

        @Override // com.thinkup.expressad.videocommon.o0.o
        public final void m() {
        }

        @Override // com.thinkup.expressad.videocommon.o0.o
        public final void n() {
            com.thinkup.basead.on.o oVar = o.this.m0;
            if (oVar != null) {
                oVar.onAdShow(new mm());
            }
            if (!o.this.mo) {
                o.m(o.this);
                o.n(o.this);
            }
            o.this.o0 = null;
        }

        @Override // com.thinkup.expressad.videocommon.o0.o
        public final void o() {
        }

        @Override // com.thinkup.expressad.videocommon.o0.o
        public final void o0() {
            com.thinkup.basead.on.o oVar = o.this.m0;
            if (oVar == null || !(oVar instanceof mn)) {
                return;
            }
            boolean[] zArr = this.m;
            if (zArr[0]) {
                return;
            }
            zArr[0] = true;
            ((mn) oVar).onVideoAdPlayEnd();
        }

        @Override // com.thinkup.expressad.videocommon.o0.o
        public final void om() {
        }

        @Override // com.thinkup.expressad.videocommon.o0.o
        public final void oo() {
        }

        @Override // com.thinkup.expressad.videocommon.o0.o
        public final void m(String str) {
            com.thinkup.basead.on.o oVar = o.this.m0;
            if (oVar != null) {
                oVar.onShowFailed(on.o(on.mn, str));
            }
            o.this.o0 = null;
        }

        @Override // com.thinkup.expressad.videocommon.o0.o
        public final void o(String str) {
        }

        @Override // com.thinkup.expressad.videocommon.o0.m, com.thinkup.expressad.videocommon.o0.o
        public final void o(boolean z, String str, float f) {
            super.o(z, str, f);
            com.thinkup.basead.on.o oVar = o.this.m0;
            if (oVar != null) {
                oVar.onAdClosed();
            }
            o.this.mm();
        }

        @Override // com.thinkup.expressad.videocommon.o0.o
        public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var) {
            com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.expressad.o.o.5.1
                final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 o;

                /* renamed from: com.thinkup.expressad.o.o$5$1$1 */
                public class RunnableC05781 implements Runnable {
                    public RunnableC05781() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        oon oonVar;
                        try {
                            oom oomVar = o.this.oo;
                            if (oomVar == null || (oonVar = oomVar.nn) == null || !oonVar.oo0n()) {
                                return;
                            }
                            Intent intent = new Intent();
                            intent.setAction(TURewardVideoActivity.nn);
                            if (o.this.oo != null) {
                                intent.setAction(TURewardVideoActivity.nn + o.this.oo.o0);
                            }
                            no.o(o.this.n).o(intent);
                        } catch (Exception unused) {
                        }
                    }
                }

                public AnonymousClass1(com.thinkup.expressad.foundation.o0.o0 o0Var2) {
                    o0Var = o0Var2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                    o.this.o(o0Var, anonymousClass5.o, new Runnable() { // from class: com.thinkup.expressad.o.o.5.1.1
                        public RunnableC05781() {
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            oon oonVar;
                            try {
                                oom oomVar = o.this.oo;
                                if (oomVar == null || (oonVar = oomVar.nn) == null || !oonVar.oo0n()) {
                                    return;
                                }
                                Intent intent = new Intent();
                                intent.setAction(TURewardVideoActivity.nn);
                                if (o.this.oo != null) {
                                    intent.setAction(TURewardVideoActivity.nn + o.this.oo.o0);
                                }
                                no.o(o.this.n).o(intent);
                            } catch (Exception unused) {
                            }
                        }
                    });
                }
            });
        }
    }

    /* renamed from: com.thinkup.expressad.o.o$6 */
    public class AnonymousClass6 extends com.thinkup.expressad.videocommon.o0.m {
        final /* synthetic */ boolean[] m;
        final /* synthetic */ String n;
        boolean o;
        final /* synthetic */ boolean[] o0;

        /* renamed from: com.thinkup.expressad.o.o$6$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 o;

            public AnonymousClass1(com.thinkup.expressad.foundation.o0.o0 o0Var) {
                o0Var = o0Var;
            }

            @Override // java.lang.Runnable
            public final void run() {
                AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                o.this.o(o0Var, str);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(Map map, String str, boolean[] zArr, String str2, boolean[] zArr2) {
            super(map, str);
            zArr = zArr;
            str = str2;
            zArr = zArr2;
        }

        @Override // com.thinkup.expressad.videocommon.o0.o
        public final void m() {
        }

        @Override // com.thinkup.expressad.videocommon.o0.o
        public final void n() {
            this.o = false;
            com.thinkup.basead.on.o oVar = o.this.m0;
            if (oVar != null) {
                mm mmVar = new mm();
                mmVar.n = 9;
                oVar.onAdShow(mmVar);
            }
            if (!o.this.mo) {
                o.m(o.this);
                o.n(o.this);
            }
            com.thinkup.basead.on.o oVar2 = o.this.m0;
            if (oVar2 != null && (oVar2 instanceof mn)) {
                boolean[] zArr = zArr;
                if (!zArr[0]) {
                    zArr[0] = true;
                    ((mn) oVar2).onVideoAdPlayStart();
                }
            }
            o.this.o0 = null;
        }

        @Override // com.thinkup.expressad.videocommon.o0.o
        public final void o() {
        }

        @Override // com.thinkup.expressad.videocommon.o0.o
        public final void o0() {
            com.thinkup.basead.on.o oVar = o.this.m0;
            if (oVar == null || !(oVar instanceof mn)) {
                return;
            }
            boolean[] zArr = zArr;
            if (zArr[0]) {
                return;
            }
            zArr[0] = true;
            ((mn) oVar).onVideoAdPlayEnd();
        }

        @Override // com.thinkup.expressad.videocommon.o0.o
        public final void om() {
        }

        @Override // com.thinkup.expressad.videocommon.o0.o
        public final void oo() {
        }

        @Override // com.thinkup.expressad.videocommon.o0.o
        public final void m(String str) {
            this.o = true;
            com.thinkup.basead.on.o oVar = o.this.m0;
            if (oVar != null) {
                oVar.onShowFailed(on.o(on.mn, str));
            }
            o.this.o0 = null;
        }

        @Override // com.thinkup.expressad.videocommon.o0.o
        public final void o(String str) {
        }

        @Override // com.thinkup.expressad.videocommon.o0.m, com.thinkup.expressad.videocommon.o0.o
        public final void o(boolean z, String str, float f) {
            oon oonVar;
            super.o(z, str, f);
            o oVar = o.this;
            com.thinkup.basead.on.o oVar2 = oVar.m0;
            if (oVar2 != null && (oVar2 instanceof mn)) {
                if (z) {
                    ((mn) oVar2).onRewarded();
                } else if (this.o && (oonVar = oVar.oo.nn) != null && oonVar.o00() == 1) {
                    ((mn) o.this.m0).onRewarded();
                }
            }
            com.thinkup.basead.on.o oVar3 = o.this.m0;
            if (oVar3 != null) {
                oVar3.onAdClosed();
            }
            o.this.mm();
        }

        @Override // com.thinkup.expressad.videocommon.o0.o
        public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var) {
            com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.expressad.o.o.6.1
                final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 o;

                public AnonymousClass1(com.thinkup.expressad.foundation.o0.o0 o0Var2) {
                    o0Var = o0Var2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                    o.this.o(o0Var, str);
                }
            });
        }
    }

    /* renamed from: com.thinkup.expressad.o.o$8 */
    public class AnonymousClass8 implements View.OnAttachStateChangeListener {
        final /* synthetic */ Map m;
        final /* synthetic */ boolean[] o;

        public AnonymousClass8(boolean[] zArr, Map map) {
            zArr = zArr;
            map = map;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            if (zArr[0]) {
                return;
            }
            try {
                map.put(m.C0541m.o, 3);
                com.thinkup.basead.on.o oVar = o.this.m0;
                if (oVar != null) {
                    oVar.onAdClosed();
                }
                o.this.mm();
            } catch (Throwable unused) {
            }
        }
    }

    public o(Context context, oom oomVar, ooo oooVar, com.thinkup.basead.om.n.n nVar) {
        this.om = nVar;
        this.n = context;
        this.oo = oomVar;
        this.o0 = oooVar;
        n nVar2 = new n(context, oomVar, oooVar, null);
        this.on = nVar2;
        nVar2.o(new n.o() { // from class: com.thinkup.expressad.o.o.1
            public AnonymousClass1() {
            }

            @Override // com.thinkup.basead.m.n.o
            public final void m() {
            }

            @Override // com.thinkup.basead.m.n.o
            public final void n() {
            }

            @Override // com.thinkup.basead.m.n.o
            public final boolean o(String str, IOfferClickHandler iOfferClickHandler) {
                return false;
            }

            @Override // com.thinkup.basead.m.n.o
            public final void o() {
                com.thinkup.basead.on.o oVar = o.this.m0;
                if (oVar != null) {
                    oVar.onAdClick(new mm().o(1, 13));
                }
            }

            @Override // com.thinkup.basead.m.n.o
            public final void o(boolean z) {
                com.thinkup.basead.on.o oVar = o.this.m0;
                if (oVar != null) {
                    oVar.onDeeplinkCallback(z);
                }
            }
        });
    }

    public static /* synthetic */ boolean m(o oVar) {
        oVar.mo = true;
        return true;
    }

    @Override // com.thinkup.basead.om.n.o0
    public final void m0() {
        com.thinkup.basead.om.n.n nVar = this.om;
        if (nVar == null || !(nVar instanceof TemplateBannerView)) {
            return;
        }
        ((TemplateBannerView) nVar).setBannerAdListener(new com.thinkup.expressad.out.m() { // from class: com.thinkup.expressad.o.o.4

            /* renamed from: com.thinkup.expressad.o.o$4$1 */
            public class AnonymousClass1 implements Runnable {
                final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 o;

                public AnonymousClass1(com.thinkup.expressad.foundation.o0.o0 o0Var2) {
                    o0Var = o0Var2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    o.this.o(o0Var, "");
                }
            }

            public AnonymousClass4() {
            }

            @Override // com.thinkup.expressad.out.m
            public final void m() {
                com.thinkup.basead.on.o oVar = o.this.m0;
                if (oVar != null) {
                    oVar.onAdShow(new mm());
                }
                if (o.this.mo) {
                    return;
                }
                o.m(o.this);
                o.n(o.this);
            }

            @Override // com.thinkup.expressad.out.m
            public final void n() {
            }

            @Override // com.thinkup.expressad.out.m
            public final void o() {
            }

            @Override // com.thinkup.expressad.out.m
            public final void o0() {
            }

            @Override // com.thinkup.expressad.out.m
            public final void om() {
                com.thinkup.basead.on.o oVar = o.this.m0;
                if (oVar != null) {
                    oVar.onAdClosed();
                }
                o.this.mm();
            }

            @Override // com.thinkup.expressad.out.m
            public final void oo() {
            }

            @Override // com.thinkup.expressad.out.m
            public final void o(String str) {
            }

            @Override // com.thinkup.expressad.out.m
            public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var2) {
                com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.expressad.o.o.4.1
                    final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 o;

                    public AnonymousClass1(com.thinkup.expressad.foundation.o0.o0 o0Var22) {
                        o0Var = o0Var22;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        o.this.o(o0Var, "");
                    }
                });
            }
        });
    }

    public final void mm() {
        n nVar = this.on;
        if (nVar != null) {
            nVar.o0();
            this.on = null;
        }
        ConcurrentHashMap<String, n> concurrentHashMap = this.m;
        if (concurrentHashMap == null || concurrentHashMap.size() <= 0) {
            return;
        }
        Iterator<Map.Entry<String, n>> it = this.m.entrySet().iterator();
        while (it.hasNext()) {
            n value = it.next().getValue();
            if (value != null) {
                value.o0();
                it.remove();
            }
        }
    }

    @Override // com.thinkup.basead.om.n.o0
    public final void mo() {
        com.thinkup.basead.om.n.n nVar = this.om;
        if (nVar instanceof TemplateBannerView) {
            ((TemplateBannerView) nVar).release();
            this.om = null;
        }
        com.thinkup.basead.om.n.n nVar2 = this.om;
        if (nVar2 != null && (nVar2 instanceof com.thinkup.expressad.splash.o0.n)) {
            ((com.thinkup.expressad.splash.o0.n) nVar2).on();
        }
        com.thinkup.basead.om.n.n nVar3 = this.om;
        if (nVar3 != null && (nVar3 instanceof com.thinkup.expressad.advanced.o0.n)) {
            ((com.thinkup.expressad.advanced.o0.n) nVar3).oo();
        }
        this.m0 = null;
    }

    @Override // com.thinkup.basead.om.n.o0
    public final int n() {
        com.thinkup.basead.om.n.n nVar = this.om;
        if (nVar instanceof com.thinkup.expressad.advanced.o0.n) {
            return ((com.thinkup.expressad.advanced.o0.n) nVar).om();
        }
        return 0;
    }

    @Override // com.thinkup.basead.om.n.o0
    public final View o0() {
        com.thinkup.basead.om.n.n nVar = this.om;
        if (nVar instanceof com.thinkup.expressad.advanced.o0.n) {
            return ((com.thinkup.expressad.advanced.o0.n) nVar).n();
        }
        return null;
    }

    @Override // com.thinkup.basead.om.n.o0
    public final void om() {
        com.thinkup.basead.om.n.n nVar = this.om;
        if (nVar instanceof com.thinkup.expressad.advanced.o0.n) {
            ((com.thinkup.expressad.advanced.o0.n) nVar).oo(3);
        }
    }

    @Override // com.thinkup.basead.om.n.o0
    public final View on() {
        com.thinkup.basead.om.n.n nVar = this.om;
        if (nVar == null || !(nVar instanceof TemplateBannerView)) {
            return null;
        }
        return (TemplateBannerView) nVar;
    }

    @Override // com.thinkup.basead.om.n.o0
    public final void oo() {
        com.thinkup.basead.om.n.n nVar = this.om;
        if (nVar instanceof com.thinkup.expressad.advanced.o0.n) {
            ((com.thinkup.expressad.advanced.o0.n) nVar).o0(3);
        }
    }

    @Override // com.thinkup.basead.om.n.o0
    public final void m() {
        com.thinkup.basead.om.n.n nVar = this.om;
        if (nVar instanceof com.thinkup.expressad.advanced.o0.n) {
            ((com.thinkup.expressad.advanced.o0.n) nVar).o(new com.thinkup.expressad.out.mm() { // from class: com.thinkup.expressad.o.o.3
                public AnonymousClass3() {
                }

                @Override // com.thinkup.expressad.out.mm
                public final void m() {
                    com.thinkup.basead.on.o oVar = o.this.m0;
                    if (oVar != null) {
                        oVar.onAdShow(new mm());
                    }
                    if (o.this.mo) {
                        return;
                    }
                    o.m(o.this);
                    o.n(o.this);
                }

                @Override // com.thinkup.expressad.out.mm
                public final void n() {
                }

                @Override // com.thinkup.expressad.out.mm
                public final void o() {
                }

                @Override // com.thinkup.expressad.out.mm
                public final void o0() {
                }

                @Override // com.thinkup.expressad.out.mm
                public final void om() {
                    com.thinkup.basead.on.o oVar = o.this.m0;
                    if (oVar != null) {
                        oVar.onAdClosed();
                    }
                }

                @Override // com.thinkup.expressad.out.mm
                public final void oo() {
                }

                @Override // com.thinkup.expressad.out.mm
                public final void o(String str) {
                }

                @Override // com.thinkup.expressad.out.mm
                public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var) {
                    o.this.o(o0Var, "");
                }
            });
        }
    }

    @Override // com.thinkup.basead.om.n.o0
    public final void n(int i) throws JSONException {
        com.thinkup.basead.om.n.n nVar = this.om;
        if (nVar instanceof com.thinkup.expressad.advanced.o0.n) {
            ((com.thinkup.expressad.advanced.o0.n) nVar).n(i);
        }
    }

    public final synchronized void o(com.thinkup.expressad.foundation.o0.o0 o0Var, String str) {
        o(o0Var, str, null);
    }

    private void o0(int i) {
        com.thinkup.basead.m.m.o(i, this.o0, new com.thinkup.basead.o0.mm(this.oo, ""));
    }

    public static /* synthetic */ void n(o oVar) {
        com.thinkup.basead.m.m.o(8, oVar.o0, new com.thinkup.basead.o0.mm(oVar.oo, ""));
    }

    @Override // com.thinkup.basead.om.n.o0
    public final void m(int i) throws JSONException {
        com.thinkup.basead.om.n.n nVar = this.om;
        if (nVar instanceof com.thinkup.expressad.advanced.o0.n) {
            ((com.thinkup.expressad.advanced.o0.n) nVar).m(i);
        }
    }

    public final synchronized void o(com.thinkup.expressad.foundation.o0.o0 o0Var, String str, Runnable runnable) {
        try {
            if (this.on == null) {
                return;
            }
            if (this.m == null) {
                this.m = new ConcurrentHashMap<>(2);
            }
            n nVarO = this.m.get(o0Var.on00());
            if (nVarO == null) {
                nVarO = m.o(this.on, o0Var);
                this.m.put(o0Var.on00(), nVarO);
            }
            if (nVarO != null) {
                com.thinkup.basead.o0.mm mmVar = new com.thinkup.basead.o0.mm(this.oo, str);
                com.thinkup.basead.om.n.n nVar = this.om;
                TUOutNativeAdvancedViewGroup tUOutNativeAdvancedViewGroupN = nVar instanceof com.thinkup.expressad.advanced.o0.n ? ((com.thinkup.expressad.advanced.o0.n) nVar).n() : null;
                if (tUOutNativeAdvancedViewGroupN != null) {
                    mmVar.m0 = tUOutNativeAdvancedViewGroupN.getHeight();
                    mmVar.on = tUOutNativeAdvancedViewGroupN.getWidth();
                    try {
                        int[] iArr = new int[2];
                        tUOutNativeAdvancedViewGroupN.getLocationOnScreen(iArr);
                        mmVar.nm = iArr[0];
                        mmVar.nn = iArr[1];
                    } catch (Throwable unused) {
                    }
                    mmVar.o00 = 100;
                }
                mmVar.mo = new com.thinkup.basead.o0.o();
                nVarO.o(new n.o() { // from class: com.thinkup.expressad.o.o.2
                    final /* synthetic */ Runnable o;

                    public AnonymousClass2(Runnable runnable2) {
                        runnable = runnable2;
                    }

                    @Override // com.thinkup.basead.m.n.o
                    public final void m() {
                    }

                    @Override // com.thinkup.basead.m.n.o
                    public final void n() {
                    }

                    @Override // com.thinkup.basead.m.n.o
                    public final boolean o(String str2, IOfferClickHandler iOfferClickHandler) {
                        return false;
                    }

                    @Override // com.thinkup.basead.m.n.o
                    public final void o() {
                        com.thinkup.basead.on.o oVar = o.this.m0;
                        if (oVar != null) {
                            oVar.onAdClick(new mm().o(1, 13));
                        }
                        Runnable runnable2 = runnable;
                        if (runnable2 != null) {
                            runnable2.run();
                        }
                    }

                    @Override // com.thinkup.basead.m.n.o
                    public final void o(boolean z) {
                        com.thinkup.basead.on.o oVar = o.this.m0;
                        if (oVar != null) {
                            oVar.onDeeplinkCallback(z);
                        }
                    }
                });
                nVarO.o(mmVar);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: com.thinkup.expressad.o.o$7 */
    public class AnonymousClass7 implements o0n {
        final /* synthetic */ boolean[] m;
        final /* synthetic */ Map n;
        final /* synthetic */ boolean[] o;

        /* renamed from: com.thinkup.expressad.o.o$7$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 o;

            /* renamed from: com.thinkup.expressad.o.o$7$1$1 */
            public class RunnableC05791 implements Runnable {

                /* renamed from: com.thinkup.expressad.o.o$7$1$1$1 */
                public class RunnableC05801 implements Runnable {
                    public RunnableC05801() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        ((com.thinkup.expressad.splash.o0.n) o.this.om).m0();
                    }
                }

                public RunnableC05791() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    com.thinkup.core.common.n.o0n.m().m(new Runnable() { // from class: com.thinkup.expressad.o.o.7.1.1.1
                        public RunnableC05801() {
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((com.thinkup.expressad.splash.o0.n) o.this.om).m0();
                        }
                    });
                }
            }

            public AnonymousClass1(com.thinkup.expressad.foundation.o0.o0 o0Var) {
                this.o = o0Var;
            }

            @Override // java.lang.Runnable
            public final void run() {
                AnonymousClass7 anonymousClass7 = AnonymousClass7.this;
                if (anonymousClass7.o[0]) {
                    o.this.o(this.o, "", new Runnable() { // from class: com.thinkup.expressad.o.o.7.1.1

                        /* renamed from: com.thinkup.expressad.o.o$7$1$1$1 */
                        public class RunnableC05801 implements Runnable {
                            public RunnableC05801() {
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                ((com.thinkup.expressad.splash.o0.n) o.this.om).m0();
                            }
                        }

                        public RunnableC05791() {
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            com.thinkup.core.common.n.o0n.m().m(new Runnable() { // from class: com.thinkup.expressad.o.o.7.1.1.1
                                public RunnableC05801() {
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    ((com.thinkup.expressad.splash.o0.n) o.this.om).m0();
                                }
                            });
                        }
                    });
                } else {
                    o.this.o(this.o, "");
                }
            }
        }

        public AnonymousClass7(boolean[] zArr, boolean[] zArr2, Map map) {
            this.o = zArr;
            this.m = zArr2;
            this.n = map;
        }

        @Override // com.thinkup.expressad.out.o0n
        public final void m() {
        }

        @Override // com.thinkup.expressad.out.o0n
        public final void n() {
        }

        @Override // com.thinkup.expressad.out.o0n
        public final void o() {
            com.thinkup.basead.on.o oVar = o.this.m0;
            if (oVar != null) {
                oVar.onAdShow(new mm());
            }
            if (o.this.mo) {
                return;
            }
            o.m(o.this);
            o.n(o.this);
        }

        @Override // com.thinkup.expressad.out.o0n
        public final void o0() {
        }

        @Override // com.thinkup.expressad.out.o0n
        public final void o(String str) {
            com.thinkup.basead.on.o oVar = o.this.m0;
            if (oVar != null) {
                oVar.onShowFailed(on.o(on.mn, str));
            }
        }

        @Override // com.thinkup.expressad.out.o0n
        public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var) {
            com.thinkup.core.common.ooo.m.m.o().o(new AnonymousClass1(o0Var));
        }

        @Override // com.thinkup.expressad.out.o0n
        public final void o(int i) {
            this.m[0] = true;
            this.n.put(m.C0541m.o, Integer.valueOf(i));
            com.thinkup.basead.on.o oVar = o.this.m0;
            if (oVar != null) {
                oVar.onAdClosed();
            }
            o.this.mm();
        }
    }

    @Override // com.thinkup.basead.om.n.o0
    public final boolean m(Activity activity, Map<String, Object> map, String str, String str2) {
        boolean[] zArr = {false};
        boolean[] zArr2 = {false};
        com.thinkup.basead.om.n.n nVar = this.om;
        if (!(nVar instanceof com.thinkup.expressad.reward.m.o)) {
            return false;
        }
        ((com.thinkup.expressad.reward.m.o) nVar).o(new com.thinkup.expressad.videocommon.o0.m(map, str) { // from class: com.thinkup.expressad.o.o.6
            final /* synthetic */ boolean[] m;
            final /* synthetic */ String n;
            boolean o;
            final /* synthetic */ boolean[] o0;

            /* renamed from: com.thinkup.expressad.o.o$6$1 */
            public class AnonymousClass1 implements Runnable {
                final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 o;

                public AnonymousClass1(com.thinkup.expressad.foundation.o0.o0 o0Var2) {
                    o0Var = o0Var2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                    o.this.o(o0Var, str);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass6(Map map2, String str3, boolean[] zArr22, String str22, boolean[] zArr3) {
                super(map2, str3);
                zArr = zArr22;
                str = str22;
                zArr = zArr3;
            }

            @Override // com.thinkup.expressad.videocommon.o0.o
            public final void m() {
            }

            @Override // com.thinkup.expressad.videocommon.o0.o
            public final void n() {
                this.o = false;
                com.thinkup.basead.on.o oVar = o.this.m0;
                if (oVar != null) {
                    mm mmVar = new mm();
                    mmVar.n = 9;
                    oVar.onAdShow(mmVar);
                }
                if (!o.this.mo) {
                    o.m(o.this);
                    o.n(o.this);
                }
                com.thinkup.basead.on.o oVar2 = o.this.m0;
                if (oVar2 != null && (oVar2 instanceof mn)) {
                    boolean[] zArr3 = zArr;
                    if (!zArr3[0]) {
                        zArr3[0] = true;
                        ((mn) oVar2).onVideoAdPlayStart();
                    }
                }
                o.this.o0 = null;
            }

            @Override // com.thinkup.expressad.videocommon.o0.o
            public final void o() {
            }

            @Override // com.thinkup.expressad.videocommon.o0.o
            public final void o0() {
                com.thinkup.basead.on.o oVar = o.this.m0;
                if (oVar == null || !(oVar instanceof mn)) {
                    return;
                }
                boolean[] zArr3 = zArr;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                ((mn) oVar).onVideoAdPlayEnd();
            }

            @Override // com.thinkup.expressad.videocommon.o0.o
            public final void om() {
            }

            @Override // com.thinkup.expressad.videocommon.o0.o
            public final void oo() {
            }

            @Override // com.thinkup.expressad.videocommon.o0.o
            public final void m(String str3) {
                this.o = true;
                com.thinkup.basead.on.o oVar = o.this.m0;
                if (oVar != null) {
                    oVar.onShowFailed(on.o(on.mn, str3));
                }
                o.this.o0 = null;
            }

            @Override // com.thinkup.expressad.videocommon.o0.o
            public final void o(String str3) {
            }

            @Override // com.thinkup.expressad.videocommon.o0.m, com.thinkup.expressad.videocommon.o0.o
            public final void o(boolean z, String str3, float f) {
                oon oonVar;
                super.o(z, str3, f);
                o oVar = o.this;
                com.thinkup.basead.on.o oVar2 = oVar.m0;
                if (oVar2 != null && (oVar2 instanceof mn)) {
                    if (z) {
                        ((mn) oVar2).onRewarded();
                    } else if (this.o && (oonVar = oVar.oo.nn) != null && oonVar.o00() == 1) {
                        ((mn) o.this.m0).onRewarded();
                    }
                }
                com.thinkup.basead.on.o oVar3 = o.this.m0;
                if (oVar3 != null) {
                    oVar3.onAdClosed();
                }
                o.this.mm();
            }

            @Override // com.thinkup.expressad.videocommon.o0.o
            public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var2) {
                com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.expressad.o.o.6.1
                    final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 o;

                    public AnonymousClass1(com.thinkup.expressad.foundation.o0.o0 o0Var22) {
                        o0Var = o0Var22;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                        o.this.o(o0Var, str);
                    }
                });
            }
        });
        ((com.thinkup.expressad.reward.m.o) this.om).o(activity, "", "", "", this.oo);
        return true;
    }

    @Override // com.thinkup.basead.om.n.o0
    public final void o(com.thinkup.basead.on.o oVar) {
        this.m0 = oVar;
    }

    @Override // com.thinkup.basead.om.n.o0
    public final boolean o() {
        com.thinkup.basead.om.n.n nVar = this.om;
        return nVar != null && nVar.isReady();
    }

    @Override // com.thinkup.basead.om.n.o0
    public final void o(int i, int i2) {
        com.thinkup.basead.om.n.n nVar = this.om;
        if (nVar instanceof com.thinkup.expressad.advanced.o0.n) {
            ((com.thinkup.expressad.advanced.o0.n) nVar).o(i, i2);
        }
    }

    @Override // com.thinkup.basead.om.n.o0
    public final void o(int i) throws JSONException {
        com.thinkup.basead.om.n.n nVar = this.om;
        if (nVar instanceof com.thinkup.expressad.advanced.o0.n) {
            ((com.thinkup.expressad.advanced.o0.n) nVar).o(i);
        }
    }

    @Override // com.thinkup.basead.om.n.o0
    public final boolean o(Activity activity, Map<String, Object> map, String str, String str2) {
        com.thinkup.basead.om.n.n nVar = this.om;
        if (!(nVar instanceof com.thinkup.expressad.reward.m.o)) {
            return false;
        }
        ((com.thinkup.expressad.reward.m.o) nVar).o(new AnonymousClass5(map, str, str2, new boolean[]{false}));
        ((com.thinkup.expressad.reward.m.o) this.om).o(activity, "", "", "", this.oo);
        return true;
    }

    @Override // com.thinkup.basead.om.n.o0
    public final boolean o(ViewGroup viewGroup, Map<String, Object> map) {
        if (!(this.om instanceof com.thinkup.expressad.splash.o0.n)) {
            return false;
        }
        boolean[] zArr = {false};
        boolean[] zArr2 = {false};
        ooo oooVar = this.o0;
        if (oooVar != null && oooVar.o0m() != null) {
            zArr2[0] = this.o0.o0m().oo0n();
        }
        ((com.thinkup.expressad.splash.o0.n) this.om).o(new AnonymousClass7(zArr2, zArr, map));
        viewGroup.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.thinkup.expressad.o.o.8
            final /* synthetic */ Map m;
            final /* synthetic */ boolean[] o;

            public AnonymousClass8(boolean[] zArr3, Map map2) {
                zArr = zArr3;
                map = map2;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view) {
                if (zArr[0]) {
                    return;
                }
                try {
                    map.put(m.C0541m.o, 3);
                    com.thinkup.basead.on.o oVar = o.this.m0;
                    if (oVar != null) {
                        oVar.onAdClosed();
                    }
                    o.this.mm();
                } catch (Throwable unused) {
                }
            }
        });
        ((com.thinkup.expressad.splash.o0.n) this.om).o(viewGroup);
        return true;
    }
}
