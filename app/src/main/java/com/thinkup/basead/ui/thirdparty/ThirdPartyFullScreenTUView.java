package com.thinkup.basead.ui.thirdparty;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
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
import com.thinkup.basead.ui.MuteImageView;
import com.thinkup.basead.ui.PanelView;
import com.thinkup.basead.ui.component.CTAButtonLayout;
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
import java.util.List;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes7.dex */
public class ThirdPartyFullScreenTUView extends BaseScreenTUView implements com.thinkup.core.common.mn.oo.o.n {
    private static final String nmn = "ThirdPartyFullScreenTUView";
    Timer nmm;
    View nmo;
    private BaseAd nn0;
    private final com.thinkup.core.common.o0n.m nnm;
    private com.thinkup.basead.mixad.om.m nnn;
    private final com.thinkup.core.common.o0n.o nno;
    private boolean o000;
    private FrameLayout o00m;
    private boolean o00o;

    /* renamed from: com.thinkup.basead.ui.thirdparty.ThirdPartyFullScreenTUView$1 */
    public class AnonymousClass1 implements com.thinkup.core.common.o0n.m {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ThirdPartyFullScreenTUView.this.mo0();
        }
    }

    /* renamed from: com.thinkup.basead.ui.thirdparty.ThirdPartyFullScreenTUView$2 */
    public class AnonymousClass2 implements nn {
        public AnonymousClass2() {
        }

        @Override // com.thinkup.core.common.n.nn
        public final void o(String str, String str2) {
            ThirdPartyFullScreenTUView.this.n0();
            ThirdPartyFullScreenTUView.this.o(on.o(str, str2));
        }

        @Override // com.thinkup.core.common.n.nm
        public final void onAdClicked(View view) {
            int iO = com.thinkup.basead.mixad.om.m.o;
            if (ThirdPartyFullScreenTUView.this.nnn != null) {
                iO = ThirdPartyFullScreenTUView.this.nnn.o();
            }
            if (((BaseScreenTUView) ThirdPartyFullScreenTUView.this).omn != null) {
                ((BaseScreenTUView) ThirdPartyFullScreenTUView.this).omn.m(new mm().o(1, iO));
            }
        }

        @Override // com.thinkup.core.common.n.nm
        public final void onAdDislikeButtonClick() {
        }

        @Override // com.thinkup.core.common.n.nm
        public final void onAdImpressed() {
            if (ThirdPartyFullScreenTUView.this.o000) {
                return;
            }
            ThirdPartyFullScreenTUView.m(ThirdPartyFullScreenTUView.this);
            if (((BaseScreenTUView) ThirdPartyFullScreenTUView.this).omn != null) {
                ((BaseScreenTUView) ThirdPartyFullScreenTUView.this).omn.o(new mm());
            }
        }

        @Override // com.thinkup.core.common.n.nm
        public final void onAdVideoEnd() {
            if (ThirdPartyFullScreenTUView.this.o00o) {
                return;
            }
            ThirdPartyFullScreenTUView.nm(ThirdPartyFullScreenTUView.this);
            ThirdPartyFullScreenTUView.nn(ThirdPartyFullScreenTUView.this);
            ThirdPartyFullScreenTUView.this.mo0();
            if (((BaseScreenTUView) ThirdPartyFullScreenTUView.this).omn != null) {
                ((BaseScreenTUView) ThirdPartyFullScreenTUView.this).omn.m();
            }
            ThirdPartyFullScreenTUView.this.n0();
        }

        @Override // com.thinkup.core.common.n.nm
        public final void onAdVideoProgress(int i) {
            ThirdPartyFullScreenTUView.nn(ThirdPartyFullScreenTUView.this);
            ThirdPartyFullScreenTUView.o(ThirdPartyFullScreenTUView.this, i);
        }

        @Override // com.thinkup.core.common.n.nm
        public final void onAdVideoStart() {
            ThirdPartyFullScreenTUView.m0(ThirdPartyFullScreenTUView.this);
            if (((BaseScreenTUView) ThirdPartyFullScreenTUView.this).omn != null) {
                ((BaseScreenTUView) ThirdPartyFullScreenTUView.this).omn.o();
            }
            if (ThirdPartyFullScreenTUView.this.o0oo() && ThirdPartyFullScreenTUView.this.o0m0()) {
                n.o(ThirdPartyFullScreenTUView.this.nmo);
            }
        }

        @Override // com.thinkup.core.common.n.nm
        public final void onDeeplinkCallback(boolean z) {
        }

        @Override // com.thinkup.core.common.n.nm
        public final void onDownloadConfirmCallback(Context context, View view, TUNetworkConfirmInfo tUNetworkConfirmInfo) {
        }
    }

    /* renamed from: com.thinkup.basead.ui.thirdparty.ThirdPartyFullScreenTUView$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ int o;

        public AnonymousClass3(int i) {
            this.o = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i = this.o * 1000;
            ThirdPartyFullScreenTUView.this.m(i);
            if (((BaseScreenTUView) ThirdPartyFullScreenTUView.this).on < 0 || i < ((BaseScreenTUView) ThirdPartyFullScreenTUView.this).on) {
                return;
            }
            ThirdPartyFullScreenTUView.this.mo0();
        }
    }

    /* renamed from: com.thinkup.basead.ui.thirdparty.ThirdPartyFullScreenTUView$4 */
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

    /* renamed from: com.thinkup.basead.ui.thirdparty.ThirdPartyFullScreenTUView$5 */
    public class AnonymousClass5 implements View.OnClickListener {
        public AnonymousClass5() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ThirdPartyFullScreenTUView thirdPartyFullScreenTUView = ThirdPartyFullScreenTUView.this;
            if (thirdPartyFullScreenTUView.nmo == null || ((BaseScreenTUView) thirdPartyFullScreenTUView).oon == null || ThirdPartyFullScreenTUView.this.nn0 == null) {
                return;
            }
            ((BaseScreenTUView) ThirdPartyFullScreenTUView.this).nn = !((BaseScreenTUView) r2).nn;
            ((BaseScreenTUView) ThirdPartyFullScreenTUView.this).oon.setMute(((BaseScreenTUView) ThirdPartyFullScreenTUView.this).nn);
            ThirdPartyFullScreenTUView.this.nn0.setVideoMute(((BaseScreenTUView) ThirdPartyFullScreenTUView.this).nn);
        }
    }

    /* renamed from: com.thinkup.basead.ui.thirdparty.ThirdPartyFullScreenTUView$6 */
    public class AnonymousClass6 extends TimerTask {
        public AnonymousClass6() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            ThirdPartyFullScreenTUView thirdPartyFullScreenTUView = ThirdPartyFullScreenTUView.this;
            ThirdPartyFullScreenTUView.o(thirdPartyFullScreenTUView, (int) thirdPartyFullScreenTUView.nn0.getVideoProgress());
        }
    }

    public ThirdPartyFullScreenTUView(Context context) {
        super(context);
        this.nno = com.thinkup.core.common.o0n.o0.o();
        this.nnm = new com.thinkup.core.common.o0n.m() { // from class: com.thinkup.basead.ui.thirdparty.ThirdPartyFullScreenTUView.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ThirdPartyFullScreenTUView.this.mo0();
            }
        };
        this.o000 = false;
        this.o00o = false;
    }

    public static /* synthetic */ boolean m(ThirdPartyFullScreenTUView thirdPartyFullScreenTUView) {
        thirdPartyFullScreenTUView.o000 = true;
        return true;
    }

    public static /* synthetic */ void m0(ThirdPartyFullScreenTUView thirdPartyFullScreenTUView) {
        if (thirdPartyFullScreenTUView.nmm == null) {
            Timer timer = new Timer();
            thirdPartyFullScreenTUView.nmm = timer;
            timer.schedule(thirdPartyFullScreenTUView.new AnonymousClass6(), 0L, 300L);
        }
    }

    public static /* synthetic */ boolean nm(ThirdPartyFullScreenTUView thirdPartyFullScreenTUView) {
        thirdPartyFullScreenTUView.o00o = true;
        return true;
    }

    private void nmm() {
        ArrayList arrayList = new ArrayList();
        View view = this.nmo;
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
        this.nnn = new m.o().o(arrayList).o(this.o0m.getTitleView()).m(this.o0m.getDescView()).n(this.o0m.getCTAButton()).o();
    }

    private void nmn() {
        int i = this.on;
        if (i < 0) {
            return;
        }
        if (i > 0) {
            this.nno.o(this.nnm, i, true);
        } else {
            mo0();
        }
    }

    public static /* synthetic */ void nn(ThirdPartyFullScreenTUView thirdPartyFullScreenTUView) {
        Timer timer = thirdPartyFullScreenTUView.nmm;
        if (timer != null) {
            timer.cancel();
        }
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
            if (o0on()) {
                m(arrayList);
            }
        } else if (iM0m == 1) {
            m(arrayList);
            if (o0om()) {
                n.n(this.nn0.getAdIconView());
            }
        } else if (iM0m == 2) {
            arrayList.addAll(this.o0m.getClickViews());
            arrayList.add(this.o0m);
            if (o0on()) {
                m(arrayList);
            }
        }
        o0 o0Var = new o0();
        o0Var.o(this.o0m.getTitleView());
        o0Var.o0(this.o0m.getDescView());
        if (this.o0m.getCTAButton() instanceof CTAButtonLayout) {
            o0Var.oo(((CTAButtonLayout) this.o0m.getCTAButton()).getMajorCTAButtonView());
        } else {
            o0Var.oo(this.o0m.getCTAButton());
        }
        o0Var.m(this.o0m.getIconView());
        m.o(this.o0o, this.nn0, new m.o() { // from class: com.thinkup.basead.ui.thirdparty.ThirdPartyFullScreenTUView.4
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
        this.nn0.registerListener(this.o00m, arrayList, com.thinkup.basead.mixad.om.o.o(this.mo0.om, 0, 0), o0Var2);
    }

    private void nnm() {
        if (this.nmm == null) {
            Timer timer = new Timer();
            this.nmm = timer;
            timer.schedule(new AnonymousClass6(), 0L, 300L);
        }
    }

    private void nnn() {
        Timer timer = this.nmm;
        if (timer != null) {
            timer.cancel();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void nno() {
        /*
            Method dump skipped, instructions count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.ui.thirdparty.ThirdPartyFullScreenTUView.nno():void");
    }

    private void o000() {
        Timer timer = this.nmm;
        if (timer != null) {
            timer.cancel();
            this.nmm = null;
        }
        this.nno.m(this.nnm);
    }

    private void o00m() {
        this.o0n.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        mn0().setVisibility(0);
        this.o0o.addView(this.o0n, 1);
    }

    private void o00n() {
        BaseAd baseAd = this.nn0;
        if (baseAd == null) {
            return;
        }
        baseAd.toString();
        baseAd.getTitle();
        baseAd.getDescriptionText();
        baseAd.getNativeType();
        Objects.toString(baseAd.getAdMediaView(new Object[0]));
        Objects.toString(baseAd.getAdIconView());
        baseAd.getIconImageUrl();
        baseAd.getMainImageUrl();
        baseAd.getMainImageWidth();
        baseAd.getMainImageHeight();
        baseAd.getVideoWidth();
        baseAd.getVideoHeight();
        baseAd.getAppPrice();
        baseAd.getAppCommentNum();
        baseAd.getCallToActionText();
        baseAd.getStarRating();
        baseAd.getVideoUrl();
        baseAd.getAdChoiceIconUrl();
        baseAd.getAdFrom();
        Objects.toString(baseAd.getImageUrlList());
        Objects.toString(baseAd.getNetworkInfoMap());
        Objects.toString(baseAd.getAdAppInfo());
        baseAd.getNativeAdInteractionType();
        baseAd.getVideoDuration();
        baseAd.getAdvertiserName();
        baseAd.getNativeType();
        baseAd.getAdType();
        Objects.toString(baseAd.getNativeCustomVideo());
        Objects.toString(baseAd.getAdLogo());
        baseAd.getNativeExpressWidth();
        baseAd.getNativeExpressHeight();
    }

    private boolean o00o() {
        if (this.nn0.isNativeExpress()) {
            return true;
        }
        BaseAd baseAd = this.nn0;
        if (baseAd != null) {
            return TextUtils.equals(baseAd.getAdType(), "1") && this.nmo != null;
        }
        return false;
    }

    public boolean o0m0() {
        oon oonVar;
        oom oomVar = this.mo0;
        return (oomVar == null || (oonVar = oomVar.nn) == null || oonVar.m0m() == 0) ? false : true;
    }

    private boolean o0mo() {
        return this.nn0.isNativeExpress();
    }

    private boolean o0o0() {
        ooo oooVar = this.moo;
        return (oooVar == null || !TextUtils.isEmpty(oooVar.on0()) || this.nmo == null) ? false : true;
    }

    private boolean o0om() {
        oom oomVar = this.mo0;
        return oomVar != null && oomVar.om == 59;
    }

    private boolean o0on() {
        oom oomVar = this.mo0;
        return oomVar != null && oomVar.om == 2;
    }

    public boolean o0oo() {
        oom oomVar = this.mo0;
        return oomVar != null && oomVar.om == 39;
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView, com.thinkup.basead.ui.BaseTUView
    public void destroy() {
        super.destroy();
        Timer timer = this.nmm;
        if (timer != null) {
            timer.cancel();
            this.nmm = null;
        }
        this.nno.m(this.nnm);
        BaseAd baseAd = this.nn0;
        if (baseAd != null) {
            baseAd.setNativeEventListener(null);
            this.nn0.clear(this);
            this.nn0.destroy();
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
        com.thinkup.basead.mixad.om.m mVar = this.nnn;
        if (mVar != null) {
            mVar.o(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public void handleFullScreenClick() {
        if (!this.nn0.isNativeExpress() && o0m0()) {
            View view = this.nmo;
            if (!o0oo()) {
                if (o0om()) {
                    n.n(view);
                }
            } else {
                Object parent = getParent();
                if (parent instanceof ViewGroup) {
                    n.n((View) parent);
                }
                n.n(view);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x003d  */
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
            com.thinkup.core.api.BaseAd r0 = r6.nn0
            com.thinkup.basead.ui.thirdparty.ThirdPartyFullScreenTUView$2 r1 = new com.thinkup.basead.ui.thirdparty.ThirdPartyFullScreenTUView$2
            r1.<init>()
            r0.setNativeEventListener(r1)
            boolean r0 = r6.no
            if (r0 != 0) goto L3d
            int r0 = r6.o
            r1 = 1
            if (r1 == r0) goto L40
            r2 = 3
            if (r2 != r0) goto L40
            boolean r0 = r6.o00o()
            if (r0 == 0) goto L3d
            r6.mn()
            int r0 = r6.on
            if (r0 < 0) goto L40
            if (r0 <= 0) goto L39
            com.thinkup.core.common.o0n.o r2 = r6.nno
            com.thinkup.core.common.o0n.m r3 = r6.nnm
            long r4 = (long) r0
            r2.o(r3, r4, r1)
            goto L40
        L39:
            r6.mo0()
            goto L40
        L3d:
            r6.n0()
        L40:
            r6.nmm()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.ui.thirdparty.ThirdPartyFullScreenTUView.init():void");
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
            this.nn0.setVideoMute(this.nn);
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
        super.mo0();
        this.nno.m(this.nnm);
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void mom() {
        if (this.nmo != null && !o0o0() && this.nmo.getParent() != null) {
            ((ViewGroup) this.nmo.getParent()).removeView(this.nmo);
        }
        o0(8);
        MuteImageView muteImageView = this.oon;
        if (muteImageView != null) {
            muteImageView.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x006c  */
    @Override // com.thinkup.basead.ui.BaseScreenTUView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void moo() {
        /*
            Method dump skipped, instructions count: 325
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.ui.thirdparty.ThirdPartyFullScreenTUView.moo():void");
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
        this.oon.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.thirdparty.ThirdPartyFullScreenTUView.5
            public AnonymousClass5() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThirdPartyFullScreenTUView thirdPartyFullScreenTUView = ThirdPartyFullScreenTUView.this;
                if (thirdPartyFullScreenTUView.nmo == null || ((BaseScreenTUView) thirdPartyFullScreenTUView).oon == null || ThirdPartyFullScreenTUView.this.nn0 == null) {
                    return;
                }
                ((BaseScreenTUView) ThirdPartyFullScreenTUView.this).nn = !((BaseScreenTUView) r2).nn;
                ((BaseScreenTUView) ThirdPartyFullScreenTUView.this).oon.setMute(((BaseScreenTUView) ThirdPartyFullScreenTUView.this).nn);
                ThirdPartyFullScreenTUView.this.nn0.setVideoMute(((BaseScreenTUView) ThirdPartyFullScreenTUView.this).nn);
            }
        });
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void ono() {
        super.m(1);
    }

    private void oo(int i) {
        post(new AnonymousClass3(i));
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void m() {
        super.m();
        ViewGroup viewGroup = this.oom;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void mn() {
        View view = this.nmo;
        if (view != null) {
            this.o0o.addView(view, 0, new RelativeLayout.LayoutParams(-1, -1));
            double videoDuration = this.nn0.getVideoDuration();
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
        }
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void n0() {
        if (this.nn0.isNativeExpress()) {
            return;
        }
        ooo oooVar = this.moo;
        if (oooVar != null && TextUtils.isEmpty(oooVar.on0()) && this.nmo == null) {
            return;
        }
        super.n0();
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final int no() {
        int i = this.mo;
        return i == 8 ? i : this.n < this.o0 ? this.onn >= this.m00 ? 1 : 5 : this.onn < this.m00 ? 2 : 6;
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void om0() {
        PanelView panelView = this.o0m;
        if (panelView != null) {
            panelView.setVisibility(4);
            this.o0m.init(this.moo, this.mo0, this.m, false, null);
            BaseAd baseAd = this.nn0;
            if (baseAd != null) {
                this.o0m.setBaseAdIconView(baseAd.getAdIconView());
            }
        }
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void omo() {
        super.omo();
        if (this.o0m != null) {
            if (oo.o(this.moo)) {
                this.mo = 0;
            } else {
                this.mo = 8;
            }
            this.o0m.setLayoutType(this.mo);
            if (this.mo == 8 && this.mo0.nn.m0m() == 0) {
                this.o0m.getCTAButton().setVisibility(8);
            }
            this.o0m.setVisibility(0);
        }
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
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

    private void m(List<View> list) {
        if (this.o0m.getCTAButton() != null) {
            if (this.o0m.getCTAButton() instanceof CTAButtonLayout) {
                list.add(((CTAButtonLayout) this.o0m.getCTAButton()).getMajorCTAButtonView());
            } else {
                list.add(this.o0m.getCTAButton());
            }
        }
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final void o() {
        this.o00m = new FrameLayout(getContext());
        this.o00m.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.o00m.addView(LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_thirdparty_full_screen", "layout"), (ViewGroup) this, false));
        addView(this.o00m);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ThirdPartyFullScreenTUView(Context context, oom oomVar, ooo oooVar, String str, int i, int i2, BaseAd baseAd, com.thinkup.core.common.mn.o oVar) {
        super(context, oomVar, oooVar, str, i, i2);
        this.nno = com.thinkup.core.common.o0n.o0.o();
        this.nnm = new com.thinkup.core.common.o0n.m() { // from class: com.thinkup.basead.ui.thirdparty.ThirdPartyFullScreenTUView.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ThirdPartyFullScreenTUView.this.mo0();
            }
        };
        this.o000 = false;
        this.o00o = false;
        this.nn0 = baseAd;
        View adMediaView = baseAd.getAdMediaView(new Object[0]);
        this.nmo = adMediaView;
        if (adMediaView != null && this.mo0.om == 28) {
            n.n(adMediaView);
        }
        if (oVar instanceof View) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            this.o00m.addView((View) oVar, layoutParams);
        }
    }

    private void m(View view) {
        if (view == null || this.mo0.om != 28) {
            return;
        }
        n.n(view);
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final boolean o(int i) {
        if (i == 0 || i == 1 || i == 2 || i == 5 || i == 6) {
            return oo.o(this.moo);
        }
        return i == 8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void o(com.thinkup.core.common.mn.o oVar) {
        if (oVar instanceof View) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            this.o00m.addView((View) oVar, layoutParams);
        }
    }

    private void o(ViewGroup.LayoutParams layoutParams) {
        View view = this.nmo;
        if (view == null || this.o0o == null) {
            return;
        }
        mon.o(view);
        this.o0o.addView(this.nmo, 1, layoutParams);
    }

    public static /* synthetic */ void o(ThirdPartyFullScreenTUView thirdPartyFullScreenTUView, int i) {
        thirdPartyFullScreenTUView.post(thirdPartyFullScreenTUView.new AnonymousClass3(i));
    }
}
