package com.thinkup.basead.ui.thirdparty;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.camera.video.AudioStats;
import com.thinkup.basead.m.om;
import com.thinkup.basead.m.oo;
import com.thinkup.basead.mixad.om.m;
import com.thinkup.basead.o0.on;
import com.thinkup.basead.on.mm;
import com.thinkup.basead.ui.BaseEndCardView;
import com.thinkup.basead.ui.BaseScreenTUView;
import com.thinkup.basead.ui.HalfScreenTUView;
import com.thinkup.basead.ui.MuteImageView;
import com.thinkup.basead.ui.PanelView;
import com.thinkup.basead.ui.animplayerview.BasePlayerView;
import com.thinkup.basead.ui.thirdparty.m;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.TUNetworkConfirmInfo;
import com.thinkup.core.basead.m.o0;
import com.thinkup.core.common.n.nn;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.m0;
import com.thinkup.core.common.ooo.mon;
import com.thinkup.core.common.ooo.o0o;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes7.dex */
public class ThirdPartyHalfScreenTUView extends HalfScreenTUView implements com.thinkup.core.common.mn.oo.o.n {
    private static final String nnn = "ThirdPartyHalfScreenTUView";
    private final com.thinkup.core.common.o0n.o o000;
    private View o00m;
    private Timer o00n;
    private BaseAd o00o;
    private final com.thinkup.core.common.o0n.m o0m0;
    private com.thinkup.basead.mixad.om.m o0o0;
    private boolean o0om;
    private FrameLayout o0on;
    private boolean o0oo;

    /* renamed from: com.thinkup.basead.ui.thirdparty.ThirdPartyHalfScreenTUView$1 */
    public class AnonymousClass1 implements com.thinkup.core.common.o0n.m {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ThirdPartyHalfScreenTUView.this.mo0();
        }
    }

    /* renamed from: com.thinkup.basead.ui.thirdparty.ThirdPartyHalfScreenTUView$2 */
    public class AnonymousClass2 implements nn {
        public AnonymousClass2() {
        }

        @Override // com.thinkup.core.common.n.nn
        public final void o(String str, String str2) {
            ThirdPartyHalfScreenTUView.this.n0();
            ThirdPartyHalfScreenTUView.this.o(on.o(str, str2));
        }

        @Override // com.thinkup.core.common.n.nm
        public final void onAdClicked(View view) {
            int iO = com.thinkup.basead.mixad.om.m.o;
            if (ThirdPartyHalfScreenTUView.this.o0o0 != null) {
                iO = ThirdPartyHalfScreenTUView.this.o0o0.o();
            }
            if (((BaseScreenTUView) ThirdPartyHalfScreenTUView.this).omn != null) {
                ((BaseScreenTUView) ThirdPartyHalfScreenTUView.this).omn.m(new mm().o(1, iO));
            }
        }

        @Override // com.thinkup.core.common.n.nm
        public final void onAdDislikeButtonClick() {
        }

        @Override // com.thinkup.core.common.n.nm
        public final void onAdImpressed() {
            if (ThirdPartyHalfScreenTUView.this.o0oo) {
                return;
            }
            ThirdPartyHalfScreenTUView.m(ThirdPartyHalfScreenTUView.this);
            if (((BaseScreenTUView) ThirdPartyHalfScreenTUView.this).omn != null) {
                ((BaseScreenTUView) ThirdPartyHalfScreenTUView.this).omn.o(new mm());
            }
        }

        @Override // com.thinkup.core.common.n.nm
        public final void onAdVideoEnd() {
            if (ThirdPartyHalfScreenTUView.this.o0om) {
                return;
            }
            ThirdPartyHalfScreenTUView.nn(ThirdPartyHalfScreenTUView.this);
            ThirdPartyHalfScreenTUView.o00(ThirdPartyHalfScreenTUView.this);
            ThirdPartyHalfScreenTUView.this.mo0();
            if (((BaseScreenTUView) ThirdPartyHalfScreenTUView.this).omn != null) {
                ((BaseScreenTUView) ThirdPartyHalfScreenTUView.this).omn.m();
            }
            ThirdPartyHalfScreenTUView.this.n0();
        }

        @Override // com.thinkup.core.common.n.nm
        public final void onAdVideoProgress(int i) {
            ThirdPartyHalfScreenTUView.o00(ThirdPartyHalfScreenTUView.this);
            ThirdPartyHalfScreenTUView.o(ThirdPartyHalfScreenTUView.this, i);
        }

        @Override // com.thinkup.core.common.n.nm
        public final void onAdVideoStart() {
            ThirdPartyHalfScreenTUView.m0(ThirdPartyHalfScreenTUView.this);
            if (((BaseScreenTUView) ThirdPartyHalfScreenTUView.this).omn != null) {
                ((BaseScreenTUView) ThirdPartyHalfScreenTUView.this).omn.o();
            }
            if (ThirdPartyHalfScreenTUView.this.o0oo() && ThirdPartyHalfScreenTUView.this.o0on()) {
                n.o(ThirdPartyHalfScreenTUView.this.o00m);
            }
        }

        @Override // com.thinkup.core.common.n.nm
        public final void onDeeplinkCallback(boolean z) {
        }

        @Override // com.thinkup.core.common.n.nm
        public final void onDownloadConfirmCallback(Context context, View view, TUNetworkConfirmInfo tUNetworkConfirmInfo) {
        }
    }

    /* renamed from: com.thinkup.basead.ui.thirdparty.ThirdPartyHalfScreenTUView$3 */
    public class AnonymousClass3 implements View.OnClickListener {
        public AnonymousClass3() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (ThirdPartyHalfScreenTUView.this.o00m == null || ((BaseScreenTUView) ThirdPartyHalfScreenTUView.this).oon == null || ThirdPartyHalfScreenTUView.this.o00o == null) {
                return;
            }
            ((BaseScreenTUView) ThirdPartyHalfScreenTUView.this).nn = !((BaseScreenTUView) r2).nn;
            ((BaseScreenTUView) ThirdPartyHalfScreenTUView.this).oon.setMute(((BaseScreenTUView) ThirdPartyHalfScreenTUView.this).nn);
            ThirdPartyHalfScreenTUView.this.o00o.setVideoMute(((BaseScreenTUView) ThirdPartyHalfScreenTUView.this).nn);
        }
    }

    /* renamed from: com.thinkup.basead.ui.thirdparty.ThirdPartyHalfScreenTUView$4 */
    public class AnonymousClass4 implements m.o {
        final /* synthetic */ o0 o;

        public AnonymousClass4(o0 o0Var) {
            o0Var = o0Var;
        }

        @Override // com.thinkup.basead.ui.thirdparty.m.o
        public final void o(View view, View view2, View view3) {
            o0Var.on(view);
            o0Var.m0(view2);
            o0Var.om(view3);
        }
    }

    /* renamed from: com.thinkup.basead.ui.thirdparty.ThirdPartyHalfScreenTUView$5 */
    public class AnonymousClass5 extends TimerTask {
        public AnonymousClass5() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            ThirdPartyHalfScreenTUView thirdPartyHalfScreenTUView = ThirdPartyHalfScreenTUView.this;
            ThirdPartyHalfScreenTUView.o(thirdPartyHalfScreenTUView, (int) thirdPartyHalfScreenTUView.o00o.getVideoProgress());
        }
    }

    /* renamed from: com.thinkup.basead.ui.thirdparty.ThirdPartyHalfScreenTUView$6 */
    public class AnonymousClass6 implements Runnable {
        final /* synthetic */ int o;

        public AnonymousClass6(int i) {
            this.o = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i = this.o * 1000;
            ThirdPartyHalfScreenTUView.this.m(i);
            if (((BaseScreenTUView) ThirdPartyHalfScreenTUView.this).on < 0 || i < ((BaseScreenTUView) ThirdPartyHalfScreenTUView.this).on) {
                return;
            }
            ThirdPartyHalfScreenTUView.this.mo0();
        }
    }

    public ThirdPartyHalfScreenTUView(Context context) {
        super(context);
        this.o000 = com.thinkup.core.common.o0n.o0.o();
        this.o0oo = false;
        this.o0om = false;
        this.o0m0 = new com.thinkup.core.common.o0n.m() { // from class: com.thinkup.basead.ui.thirdparty.ThirdPartyHalfScreenTUView.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ThirdPartyHalfScreenTUView.this.mo0();
            }
        };
    }

    public static /* synthetic */ boolean m(ThirdPartyHalfScreenTUView thirdPartyHalfScreenTUView) {
        thirdPartyHalfScreenTUView.o0oo = true;
        return true;
    }

    public static /* synthetic */ void m0(ThirdPartyHalfScreenTUView thirdPartyHalfScreenTUView) {
        if (thirdPartyHalfScreenTUView.o00n == null) {
            Timer timer = new Timer();
            thirdPartyHalfScreenTUView.o00n = timer;
            timer.schedule(thirdPartyHalfScreenTUView.new AnonymousClass5(), 0L, 300L);
        }
    }

    public static /* synthetic */ boolean nn(ThirdPartyHalfScreenTUView thirdPartyHalfScreenTUView) {
        thirdPartyHalfScreenTUView.o0om = true;
        return true;
    }

    private void nn0() {
        ArrayList arrayList = new ArrayList();
        int iM0m = this.mo0.nn.m0m();
        if (iM0m == 0) {
            arrayList.addAll(this.o0m.getClickViews());
            arrayList.add(this.o0m);
            BaseEndCardView baseEndCardView = this.o0n;
            if (baseEndCardView != null) {
                arrayList.add(baseEndCardView);
            }
        } else if (iM0m == 1) {
            if (this.o0m.getCTAButton() != null) {
                arrayList.add(this.o0m.getCTAButton());
            }
            if (o0om()) {
                n.n(this.o00o.getAdIconView());
            }
        } else if (iM0m == 2) {
            arrayList.addAll(this.o0m.getClickViews());
            arrayList.add(this.o0m);
        }
        o0 o0Var = new o0();
        o0Var.o(this.o0m.getTitleView());
        o0Var.o0(this.o0m.getDescView());
        o0Var.oo(this.o0m.getCTAButton());
        o0Var.m(this.o0m.getIconView());
        m.o(this.o0o, this.o00o, new m.o() { // from class: com.thinkup.basead.ui.thirdparty.ThirdPartyHalfScreenTUView.4
            final /* synthetic */ o0 o;

            public AnonymousClass4(o0 o0Var2) {
                o0Var = o0Var2;
            }

            @Override // com.thinkup.basead.ui.thirdparty.m.o
            public final void o(View view, View view2, View view3) {
                o0Var.on(view);
                o0Var.m0(view2);
                o0Var.om(view3);
            }
        });
        this.o00o.registerListener(this.o0on, arrayList, com.thinkup.basead.mixad.om.o.o(this.mo0.om, 0, 0), o0Var2);
    }

    private void nnm() {
        if (this.o00n == null) {
            Timer timer = new Timer();
            this.o00n = timer;
            timer.schedule(new AnonymousClass5(), 0L, 300L);
        }
    }

    private void nnn() {
        Timer timer = this.o00n;
        if (timer != null) {
            timer.cancel();
        }
    }

    private void nno() {
        int i = this.on;
        if (i < 0) {
            return;
        }
        if (i > 0) {
            this.o000.o(this.o0m0, i, true);
        } else {
            mo0();
        }
    }

    public static /* synthetic */ void o00(ThirdPartyHalfScreenTUView thirdPartyHalfScreenTUView) {
        Timer timer = thirdPartyHalfScreenTUView.o00n;
        if (timer != null) {
            timer.cancel();
        }
    }

    private void o000() {
        Timer timer = this.o00n;
        if (timer != null) {
            timer.cancel();
            this.o00n = null;
        }
        this.o000.m(this.o0m0);
    }

    private void o00m() {
        ViewGroup customAdContainer;
        if (this.o0o == null || (customAdContainer = this.o00o.getCustomAdContainer()) == null) {
            return;
        }
        if (!this.o00o.isNativeExpress() && o0on()) {
            View view = this.o00m;
            if (o0oo()) {
                n.n(customAdContainer);
                n.n(view);
            } else if (o0om()) {
                n.n(view);
            }
        }
        ViewParent parent = this.o0o.getParent();
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            int iIndexOfChild = viewGroup.indexOfChild(this.o0o);
            if (iIndexOfChild >= 0) {
                viewGroup.removeViewAt(iIndexOfChild);
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, this.o0o.getLayoutParams().height);
            layoutParams.gravity = 17;
            customAdContainer.addView(this.o0o, layoutParams);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.addRule(15);
            layoutParams2.leftMargin = o0o.o(getContext(), 26.0f);
            layoutParams2.rightMargin = o0o.o(getContext(), 26.0f);
            viewGroup.addView(customAdContainer, iIndexOfChild, layoutParams2);
        }
    }

    private void o00n() {
        ArrayList arrayList = new ArrayList();
        View view = this.o00m;
        if (view != null) {
            arrayList.add(view);
        }
        BaseEndCardView baseEndCardView = this.o0n;
        if (baseEndCardView != null) {
            arrayList.add(baseEndCardView);
        }
        PanelView panelView = this.o0m;
        if (panelView != null) {
            arrayList.add(panelView.getIconView());
        }
        this.o0o0 = new m.o().o(arrayList).o(this.o0m.getTitleView()).m(this.o0m.getDescView()).n(this.o0m.getCTAButton()).o();
    }

    private boolean o00o() {
        if (this.o00o.isNativeExpress()) {
            return true;
        }
        BaseAd baseAd = this.o00o;
        if (baseAd != null) {
            return TextUtils.equals(baseAd.getAdType(), "1") && this.o00m != null;
        }
        return false;
    }

    private boolean o0m0() {
        return this.o00o.isNativeExpress();
    }

    private boolean o0o0() {
        ooo oooVar = this.moo;
        return (oooVar == null || !TextUtils.isEmpty(oooVar.on0()) || this.o00m == null) ? false : true;
    }

    private boolean o0om() {
        oom oomVar = this.mo0;
        return oomVar != null && oomVar.om == 59;
    }

    public boolean o0on() {
        oon oonVar;
        oom oomVar = this.mo0;
        return (oomVar == null || (oonVar = oomVar.nn) == null || oonVar.m0m() == 0) ? false : true;
    }

    public boolean o0oo() {
        oom oomVar = this.mo0;
        return oomVar != null && oomVar.om == 39;
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView, com.thinkup.basead.ui.BaseTUView
    public void destroy() {
        super.destroy();
        Timer timer = this.o00n;
        if (timer != null) {
            timer.cancel();
            this.o00n = null;
        }
        this.o000.m(this.o0m0);
        BaseAd baseAd = this.o00o;
        if (baseAd != null) {
            baseAd.setNativeEventListener(null);
            this.o00o.clear(this);
            this.o00o.destroy();
        }
        RelativeLayout relativeLayout = this.o0o;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
        PanelView panelView = this.o0m;
        if (panelView != null) {
            panelView.removeAllViews();
        }
        BaseEndCardView baseEndCardView = this.o0n;
        if (baseEndCardView != null) {
            baseEndCardView.mListener = null;
        }
        ViewGroup viewGroup = this.oom;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(null);
            this.oom.removeAllViews();
        }
        removeAllViews();
    }

    @Override // com.thinkup.basead.ui.BaseTUView, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        com.thinkup.basead.mixad.om.m mVar = this.o0o0;
        if (mVar != null) {
            mVar.o(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0057  */
    @Override // com.thinkup.basead.ui.BaseScreenTUView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void init() {
        /*
            r6 = this;
            r6.m()
            int r0 = r6.mo
            boolean r0 = r6.o(r0)
            r6.m0 = r0
            com.thinkup.core.api.BaseAd r0 = r6.o00o
            com.thinkup.basead.ui.thirdparty.ThirdPartyHalfScreenTUView$2 r1 = new com.thinkup.basead.ui.thirdparty.ThirdPartyHalfScreenTUView$2
            r1.<init>()
            r0.setNativeEventListener(r1)
            boolean r0 = r6.no
            if (r0 != 0) goto L57
            r0 = 3
            int r1 = r6.o
            if (r0 != r1) goto L5a
            com.thinkup.core.api.BaseAd r0 = r6.o00o
            boolean r0 = r0.isNativeExpress()
            r1 = 1
            if (r0 == 0) goto L29
        L27:
            r2 = r1
            goto L3f
        L29:
            com.thinkup.core.api.BaseAd r0 = r6.o00o
            r2 = 0
            if (r0 == 0) goto L3f
            java.lang.String r0 = r0.getAdType()
            java.lang.String r3 = "1"
            boolean r0 = android.text.TextUtils.equals(r0, r3)
            if (r0 == 0) goto L3f
            android.view.View r0 = r6.o00m
            if (r0 == 0) goto L3f
            goto L27
        L3f:
            if (r2 == 0) goto L57
            r6.mn()
            int r0 = r6.on
            if (r0 < 0) goto L5a
            if (r0 <= 0) goto L53
            com.thinkup.core.common.o0n.o r2 = r6.o000
            com.thinkup.core.common.o0n.m r3 = r6.o0m0
            long r4 = (long) r0
            r2.o(r3, r4, r1)
            goto L5a
        L53:
            r6.mo0()
            goto L5a
        L57:
            r6.n0()
        L5a:
            r6.o00n()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.ui.thirdparty.ThirdPartyHalfScreenTUView.init():void");
    }

    @Override // com.thinkup.basead.ui.HalfScreenTUView
    public boolean isAttachRoot() {
        return false;
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void m00() {
        super.m00();
        oom oomVar = this.mo0;
        if (oomVar == null) {
            return;
        }
        int i = oomVar.om;
        if (i == 22) {
            this.o00o.setVideoMute(this.nn);
        }
        MuteImageView muteImageView = this.oon;
        if (muteImageView != null && i != 8) {
            muteImageView.setVisibility(8);
        }
        if (i == 28 || i == 22) {
            o0(8);
            mo0();
        }
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void mo0() {
        if (mmo() != null && mmo().getVisibility() != 0) {
            mmo().setVisibility(0);
            mmo().setClickAreaScaleFactor(this.o00);
        }
        this.o000.m(this.o0m0);
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void mom() {
        if (this.o00m != null && !o0o0() && this.o00m.getParent() != null) {
            ((ViewGroup) this.o00m.getParent()).removeView(this.o00m);
        }
        o0(8);
        MuteImageView muteImageView = this.oon;
        if (muteImageView != null) {
            muteImageView.setVisibility(8);
        }
    }

    @Override // com.thinkup.basead.ui.HalfScreenTUView, com.thinkup.basead.ui.BaseScreenTUView
    public final void moo() {
        if (o0o0()) {
            mon.o(this.o00m);
            BasePlayerView basePlayerViewN0 = this.n00.n0();
            if (basePlayerViewN0 != null) {
                this.o0o.addView(this.o00m, 1, basePlayerViewN0.getLayoutParams());
            }
            mo0();
        } else {
            super.moo();
        }
        o00n();
        nn0();
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void omn() {
        MuteImageView muteImageView = this.oon;
        if (muteImageView == null) {
            return;
        }
        if (this.nn) {
            muteImageView.setMute(true);
        } else {
            muteImageView.setMute(false);
        }
        this.oon.setVisibility(4);
        this.oon.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.thirdparty.ThirdPartyHalfScreenTUView.3
            public AnonymousClass3() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (ThirdPartyHalfScreenTUView.this.o00m == null || ((BaseScreenTUView) ThirdPartyHalfScreenTUView.this).oon == null || ThirdPartyHalfScreenTUView.this.o00o == null) {
                    return;
                }
                ((BaseScreenTUView) ThirdPartyHalfScreenTUView.this).nn = !((BaseScreenTUView) r2).nn;
                ((BaseScreenTUView) ThirdPartyHalfScreenTUView.this).oon.setMute(((BaseScreenTUView) ThirdPartyHalfScreenTUView.this).nn);
                ThirdPartyHalfScreenTUView.this.o00o.setVideoMute(((BaseScreenTUView) ThirdPartyHalfScreenTUView.this).nn);
            }
        });
    }

    @Override // com.thinkup.basead.ui.HalfScreenTUView, com.thinkup.basead.ui.BaseScreenTUView
    public final void ono() {
        super.m(1);
    }

    private void oo(int i) {
        post(new AnonymousClass6(i));
    }

    @Override // com.thinkup.basead.ui.HalfScreenTUView, com.thinkup.basead.ui.BaseScreenTUView
    public final void m() {
        ViewGroup customAdContainer;
        super.m();
        ViewGroup viewGroup = this.oom;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        com.thinkup.basead.ui.om.o0 o0Var = ((HalfScreenTUView) this).nmm;
        if (o0Var != null) {
            o0Var.o();
        }
        if (this.o0o != null && (customAdContainer = this.o00o.getCustomAdContainer()) != null) {
            if (!this.o00o.isNativeExpress() && o0on()) {
                View view = this.o00m;
                if (o0oo()) {
                    n.n(customAdContainer);
                    n.n(view);
                } else if (o0om()) {
                    n.n(view);
                }
            }
            ViewParent parent = this.o0o.getParent();
            if (parent instanceof ViewGroup) {
                ViewGroup viewGroup2 = (ViewGroup) parent;
                int iIndexOfChild = viewGroup2.indexOfChild(this.o0o);
                if (iIndexOfChild >= 0) {
                    viewGroup2.removeViewAt(iIndexOfChild);
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, this.o0o.getLayoutParams().height);
                layoutParams.gravity = 17;
                customAdContainer.addView(this.o0o, layoutParams);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams2.addRule(15);
                layoutParams2.leftMargin = o0o.o(getContext(), 26.0f);
                layoutParams2.rightMargin = o0o.o(getContext(), 26.0f);
                viewGroup2.addView(customAdContainer, iIndexOfChild, layoutParams2);
            }
        }
        View viewFindViewById = findViewById(o0o.o(getContext(), "myoffer_ad_lable", "id"));
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void mn() {
        BaseAd baseAd;
        try {
            if (this.o00m == null || (baseAd = this.o00o) == null || this.n00 == null) {
                return;
            }
            double videoDuration = baseAd.getVideoDuration();
            BasePlayerView basePlayerViewN0 = this.n00.n0();
            if (basePlayerViewN0 != null) {
                this.o0o.addView(this.o00m, 1, basePlayerViewN0.getLayoutParams());
            }
            if (o0oo()) {
                mo0();
                videoDuration = 0.0d;
            }
            n(((int) videoDuration) * 1000);
            m00();
            nn0();
            if (videoDuration <= AudioStats.AUDIO_AMPLITUDE_NONE) {
                o0(8);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void n0() {
        if (this.o00o.isNativeExpress()) {
            return;
        }
        ooo oooVar = this.moo;
        if (oooVar != null && TextUtils.isEmpty(oooVar.on0()) && this.o00m == null) {
            return;
        }
        super.n0();
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void om0() {
        PanelView panelView = this.o0m;
        if (panelView != null) {
            panelView.setVisibility(4);
            this.o0m.init(this.moo, this.mo0, this.m, false, null);
            BaseAd baseAd = this.o00o;
            if (baseAd != null) {
                this.o0m.setBaseAdIconView(baseAd.getAdIconView());
            }
        }
    }

    @Override // com.thinkup.basead.ui.HalfScreenTUView, com.thinkup.basead.ui.BaseScreenTUView
    public final void oon() {
        String strOn0 = this.moo.on0();
        if (TextUtils.isEmpty(strOn0)) {
            return;
        }
        om.o();
        int[] iArrO = m0.o(om.o(2, strOn0));
        if (iArrO != null) {
            int i = iArrO[0];
            this.m0o = i;
            int i2 = iArrO[1];
            this.m0m = i2;
            this.onn = i;
            this.m00 = i2;
        }
    }

    @Override // com.thinkup.basead.ui.HalfScreenTUView, com.thinkup.basead.ui.BaseTUView
    public final void o() {
        super.o();
        this.o0on = new FrameLayout(getContext());
        this.o0on.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.o0on.addView(((HalfScreenTUView) this).nmo);
        addView(this.o0on);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ThirdPartyHalfScreenTUView(Context context, oom oomVar, ooo oooVar, String str, int i, int i2, BaseAd baseAd, com.thinkup.core.common.mn.o oVar) {
        FrameLayout.LayoutParams layoutParams;
        super(context, oomVar, oooVar, str, i, i2);
        this.o000 = com.thinkup.core.common.o0n.o0.o();
        this.o0oo = false;
        this.o0om = false;
        this.o0m0 = new com.thinkup.core.common.o0n.m() { // from class: com.thinkup.basead.ui.thirdparty.ThirdPartyHalfScreenTUView.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ThirdPartyHalfScreenTUView.this.mo0();
            }
        };
        this.o00o = baseAd;
        this.o00m = baseAd.getAdMediaView(new Object[0]);
        if (oVar instanceof View) {
            View view = (View) oVar;
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams = new FrameLayout.LayoutParams(layoutParams2.width, layoutParams2.height);
            } else {
                layoutParams = new FrameLayout.LayoutParams(-2, -2);
            }
            layoutParams.gravity = 17;
            this.o0on.addView(view, layoutParams);
        }
    }

    @Override // com.thinkup.basead.ui.HalfScreenTUView, com.thinkup.basead.ui.BaseScreenTUView
    public final boolean o(int i) {
        if (i == 3 || i == 4) {
            return oo.o(this.moo);
        }
        return i == 7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void o(com.thinkup.core.common.mn.o oVar) {
        FrameLayout.LayoutParams layoutParams;
        if (oVar instanceof View) {
            View view = (View) oVar;
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams = new FrameLayout.LayoutParams(layoutParams2.width, layoutParams2.height);
            } else {
                layoutParams = new FrameLayout.LayoutParams(-2, -2);
            }
            layoutParams.gravity = 17;
            this.o0on.addView(view, layoutParams);
        }
    }

    private void o(ViewGroup viewGroup) {
        if (!this.o00o.isNativeExpress() && o0on()) {
            View view = this.o00m;
            if (o0oo()) {
                n.n(viewGroup);
                n.n(view);
            } else if (o0om()) {
                n.n(view);
            }
        }
    }

    public static /* synthetic */ void o(ThirdPartyHalfScreenTUView thirdPartyHalfScreenTUView, int i) {
        thirdPartyHalfScreenTUView.post(thirdPartyHalfScreenTUView.new AnonymousClass6(i));
    }
}
