package com.thinkup.basead.om.m;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.thinkup.basead.o0.om;
import com.thinkup.basead.om.m.o.oo;
import com.thinkup.basead.on.m;
import com.thinkup.basead.on.mm;
import com.thinkup.basead.on.mn;
import com.thinkup.basead.ui.BaseATActivity;
import com.thinkup.basead.ui.BaseBannerTUView;
import com.thinkup.basead.ui.BaseSplashTUView;
import com.thinkup.basead.ui.MraidBannerTUView;
import com.thinkup.basead.ui.SdkBannerTUView;
import com.thinkup.core.common.on.nn0;
import com.thinkup.core.common.on.oom;
import java.util.Map;

/* loaded from: classes7.dex */
public final class o0 implements m {
    oom m;
    com.thinkup.basead.on.o n;
    nn0 o;
    BaseSplashTUView o0;
    BaseBannerTUView oo;

    public o0(nn0 nn0Var, oom oomVar) {
        this.o = nn0Var;
        this.m = oomVar;
    }

    @Override // com.thinkup.basead.om.m.m
    public final void m() {
        BaseSplashTUView baseSplashTUView = this.o0;
        if (baseSplashTUView != null) {
            baseSplashTUView.destroy();
            this.o0 = null;
        }
        BaseBannerTUView baseBannerTUView = this.oo;
        if (baseBannerTUView != null) {
            baseBannerTUView.destroy();
            this.oo = null;
        }
    }

    @Override // com.thinkup.basead.om.m.m
    public final boolean o() {
        nn0 nn0Var = this.o;
        if (nn0Var == null) {
            return false;
        }
        if (nn0Var.no() != 2 || this.o.nmn()) {
            return com.thinkup.basead.m.n.o0.o(this.o, this.m);
        }
        return false;
    }

    @Override // com.thinkup.basead.om.m.m
    public final void o(com.thinkup.basead.on.o oVar) {
        this.n = oVar;
    }

    @Override // com.thinkup.basead.om.m.m
    public final void o(Activity activity, Map<String, Object> map, int i, final String str, String str2, String str3) {
        com.thinkup.basead.on.m.o().o(str, new m.AbstractC0500m(map, str3) { // from class: com.thinkup.basead.om.m.o0.1
            @Override // com.thinkup.basead.on.m.AbstractC0500m
            public final void m() {
                com.thinkup.basead.on.o oVar = o0.this.n;
                if (oVar == null || !(oVar instanceof mn)) {
                    return;
                }
                ((mn) oVar).onVideoAdPlayEnd();
            }

            @Override // com.thinkup.basead.on.m.AbstractC0500m
            public final void n() {
                com.thinkup.basead.on.o oVar = o0.this.n;
                if (oVar == null || !(oVar instanceof mn)) {
                    return;
                }
                ((mn) oVar).onRewarded();
            }

            @Override // com.thinkup.basead.on.m.AbstractC0500m
            public final void o(mm mmVar) {
                com.thinkup.basead.on.o oVar = o0.this.n;
                if (oVar != null) {
                    oVar.onAdShow(mmVar);
                }
                o0.this.o = null;
            }

            @Override // com.thinkup.basead.on.m.AbstractC0500m
            public final void o0() {
                super.o0();
                com.thinkup.basead.on.o oVar = o0.this.n;
                if (oVar != null) {
                    oVar.onAdClosed();
                }
                com.thinkup.basead.on.m.o().m(str);
            }

            @Override // com.thinkup.basead.on.m.AbstractC0500m
            public final void m(mm mmVar) {
                com.thinkup.basead.on.o oVar = o0.this.n;
                if (oVar != null) {
                    oVar.onAdClick(mmVar);
                }
            }

            @Override // com.thinkup.basead.on.m.AbstractC0500m
            public final void o(om omVar) {
                com.thinkup.basead.on.o oVar = o0.this.n;
                if (oVar != null) {
                    oVar.onShowFailed(omVar);
                }
                o0.this.o = null;
            }

            @Override // com.thinkup.basead.on.m.AbstractC0500m
            public final void o() {
                com.thinkup.basead.on.o oVar = o0.this.n;
                if (oVar == null || !(oVar instanceof mn)) {
                    return;
                }
                ((mn) oVar).onVideoAdPlayStart();
            }

            @Override // com.thinkup.basead.on.m.AbstractC0500m
            public final void o(boolean z) {
                com.thinkup.basead.on.o oVar = o0.this.n;
                if (oVar != null) {
                    oVar.onDeeplinkCallback(z);
                }
            }
        });
        com.thinkup.core.basead.m.o oVar = new com.thinkup.core.basead.m.o();
        oVar.n = this.o;
        oVar.o0 = str;
        oVar.o = 1;
        oVar.m0 = this.m;
        oVar.oo = i;
        oVar.m = str2;
        BaseATActivity.o(activity, oVar);
    }

    @Override // com.thinkup.basead.om.m.m
    public final void m(Activity activity, Map<String, Object> map, int i, final String str, String str2, String str3) {
        com.thinkup.basead.on.m.o().o(str, new m.AbstractC0500m(map, str3) { // from class: com.thinkup.basead.om.m.o0.2
            @Override // com.thinkup.basead.on.m.AbstractC0500m
            public final void m() {
                com.thinkup.basead.on.o oVar = o0.this.n;
                if (oVar == null || !(oVar instanceof mn)) {
                    return;
                }
                ((mn) oVar).onVideoAdPlayEnd();
            }

            @Override // com.thinkup.basead.on.m.AbstractC0500m
            public final void n() {
            }

            @Override // com.thinkup.basead.on.m.AbstractC0500m
            public final void o(mm mmVar) {
                com.thinkup.basead.on.o oVar = o0.this.n;
                if (oVar != null) {
                    oVar.onAdShow(mmVar);
                }
                o0.this.o = null;
            }

            @Override // com.thinkup.basead.on.m.AbstractC0500m
            public final void o0() {
                super.o0();
                com.thinkup.basead.on.o oVar = o0.this.n;
                if (oVar != null) {
                    oVar.onAdClosed();
                }
                com.thinkup.basead.on.m.o().m(str);
            }

            @Override // com.thinkup.basead.on.m.AbstractC0500m
            public final void m(mm mmVar) {
                com.thinkup.basead.on.o oVar = o0.this.n;
                if (oVar != null) {
                    oVar.onAdClick(mmVar);
                }
            }

            @Override // com.thinkup.basead.on.m.AbstractC0500m
            public final void o(om omVar) {
                com.thinkup.basead.on.o oVar = o0.this.n;
                if (oVar != null) {
                    oVar.onShowFailed(omVar);
                }
                o0.this.o = null;
            }

            @Override // com.thinkup.basead.on.m.AbstractC0500m
            public final void o() {
                com.thinkup.basead.on.o oVar = o0.this.n;
                if (oVar == null || !(oVar instanceof mn)) {
                    return;
                }
                ((mn) oVar).onVideoAdPlayStart();
            }

            @Override // com.thinkup.basead.on.m.AbstractC0500m
            public final void o(boolean z) {
                com.thinkup.basead.on.o oVar = o0.this.n;
                if (oVar != null) {
                    oVar.onDeeplinkCallback(z);
                }
            }
        });
        com.thinkup.core.basead.m.o oVar = new com.thinkup.core.basead.m.o();
        oVar.n = this.o;
        oVar.o0 = str;
        oVar.o = 3;
        oVar.m0 = this.m;
        oVar.oo = i;
        oVar.m = str2;
        BaseATActivity.o(activity, oVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0089  */
    @Override // com.thinkup.basead.om.m.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(android.view.ViewGroup r6, java.util.Map<java.lang.String, java.lang.Object> r7, boolean r8) {
        /*
            r5 = this;
            com.thinkup.core.common.on.nn0 r0 = r5.o
            int r0 = r0.o00n()
            r1 = 2
            if (r0 == r1) goto Lc1
            r2 = 3
            if (r0 == r2) goto Ld
            goto L45
        Ld:
            com.thinkup.core.common.on.nn0 r0 = r5.o
            boolean r0 = com.thinkup.basead.m.n.o0.m(r0)
            if (r0 == 0) goto L28
            com.thinkup.basead.ui.h5template.WTWebViewSplashTUView r0 = new com.thinkup.basead.ui.h5template.WTWebViewSplashTUView
            android.content.Context r1 = r6.getContext()
            com.thinkup.core.common.on.oom r2 = r5.m
            com.thinkup.core.common.on.nn0 r3 = r5.o
            com.thinkup.basead.on.o r4 = r5.n
            r0.<init>(r1, r2, r3, r4)
            r5.o0 = r0
            goto Ld2
        L28:
            com.thinkup.core.common.on.nn0 r0 = r5.o
            com.thinkup.core.common.on.oon r0 = r0.o0m()
            int r0 = r0.m0om()
            r2 = 1
            if (r0 == r2) goto L45
            com.thinkup.basead.on.o r6 = r5.n
            if (r6 == 0) goto L44
            java.lang.String r7 = "40002"
            java.lang.String r8 = "Splash show without h5 template html!"
            com.thinkup.basead.o0.om r7 = com.thinkup.basead.o0.on.o(r7, r8)
            r6.onShowFailed(r7)
        L44:
            return
        L45:
            com.thinkup.core.common.on.nn0 r0 = r5.o
            com.thinkup.core.common.on.oom r2 = r5.m
            com.thinkup.core.common.on.oon r2 = r2.nn
            boolean r0 = com.thinkup.basead.ui.BaseSdkSplashTUView.isSinglePicture(r0, r2)
            if (r0 == 0) goto L89
            com.thinkup.core.common.on.oom r0 = r5.m
            com.thinkup.core.common.on.oon r0 = r0.nn
            int r0 = r0.onnm()
            if (r0 != r1) goto L77
            com.thinkup.core.common.on.oom r0 = r5.m
            com.thinkup.core.common.on.oon r0 = r0.nn
            int r0 = r0.omn()
            if (r0 == r1) goto L77
            com.thinkup.basead.ui.SinglePictureBottomSlideSplashTUView r0 = new com.thinkup.basead.ui.SinglePictureBottomSlideSplashTUView
            android.content.Context r1 = r6.getContext()
            com.thinkup.core.common.on.oom r2 = r5.m
            com.thinkup.core.common.on.nn0 r3 = r5.o
            com.thinkup.basead.on.o r4 = r5.n
            r0.<init>(r1, r2, r3, r4)
            r5.o0 = r0
            goto Ld2
        L77:
            com.thinkup.basead.ui.SinglePictureSplashTUView r0 = new com.thinkup.basead.ui.SinglePictureSplashTUView
            android.content.Context r1 = r6.getContext()
            com.thinkup.core.common.on.oom r2 = r5.m
            com.thinkup.core.common.on.nn0 r3 = r5.o
            com.thinkup.basead.on.o r4 = r5.n
            r0.<init>(r1, r2, r3, r4)
            r5.o0 = r0
            goto Ld2
        L89:
            com.thinkup.core.common.on.oom r0 = r5.m
            com.thinkup.core.common.on.oon r0 = r0.nn
            int r0 = r0.onno()
            if (r0 != r1) goto Laf
            com.thinkup.core.common.on.oom r0 = r5.m
            com.thinkup.core.common.on.oon r0 = r0.nn
            int r0 = r0.omn()
            if (r0 == r1) goto Laf
            com.thinkup.basead.ui.AsseblemCardSplashTUView r0 = new com.thinkup.basead.ui.AsseblemCardSplashTUView
            android.content.Context r1 = r6.getContext()
            com.thinkup.core.common.on.oom r2 = r5.m
            com.thinkup.core.common.on.nn0 r3 = r5.o
            com.thinkup.basead.on.o r4 = r5.n
            r0.<init>(r1, r2, r3, r4)
            r5.o0 = r0
            goto Ld2
        Laf:
            com.thinkup.basead.ui.AsseblemSplashTUView r0 = new com.thinkup.basead.ui.AsseblemSplashTUView
            android.content.Context r1 = r6.getContext()
            com.thinkup.core.common.on.oom r2 = r5.m
            com.thinkup.core.common.on.nn0 r3 = r5.o
            com.thinkup.basead.on.o r4 = r5.n
            r0.<init>(r1, r2, r3, r4)
            r5.o0 = r0
            goto Ld2
        Lc1:
            com.thinkup.basead.ui.MraidSplashTUView r0 = new com.thinkup.basead.ui.MraidSplashTUView
            android.content.Context r1 = r6.getContext()
            com.thinkup.core.common.on.oom r2 = r5.m
            com.thinkup.core.common.on.nn0 r3 = r5.o
            com.thinkup.basead.on.o r4 = r5.n
            r0.<init>(r1, r2, r3, r4)
            r5.o0 = r0
        Ld2:
            com.thinkup.basead.ui.BaseSplashTUView r0 = r5.o0
            r0.setAdExtraInfoMap(r7)
            com.thinkup.basead.ui.BaseSplashTUView r7 = r5.o0
            r7.setDontCountDown(r8)
            com.thinkup.basead.ui.BaseSplashTUView r7 = r5.o0
            r8 = -1
            r6.addView(r7, r8, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.om.m.o0.o(android.view.ViewGroup, java.util.Map, boolean):void");
    }

    @Override // com.thinkup.basead.om.m.m
    public final View o(Context context) {
        if (this.oo == null && o()) {
            if (this.o.nm()) {
                this.oo = new MraidBannerTUView(context, this.m, this.o, this.n);
            } else {
                this.oo = new SdkBannerTUView(context, this.m, this.o, this.n);
            }
        }
        return this.oo;
    }

    @Override // com.thinkup.basead.om.m.m
    public final com.thinkup.basead.om.m.o.o o(Context context, nn0 nn0Var, oom oomVar, boolean z) {
        if (z) {
            return new oo(context, nn0Var, oomVar, z);
        }
        return new com.thinkup.basead.om.m.o.o0(context, nn0Var, oomVar, z);
    }
}
