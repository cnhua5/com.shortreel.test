package com.thinkup.basead.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.thinkup.basead.o0.mm;
import com.thinkup.basead.o0.om;
import com.thinkup.basead.ui.BaseEndCardView;
import com.thinkup.basead.ui.animplayerview.BasePlayerView;
import com.thinkup.basead.ui.component.o;
import com.thinkup.basead.ui.improveclick.mn;
import com.thinkup.core.api.TUSDKGlobalSetting;
import com.thinkup.core.common.on.n0n;
import com.thinkup.core.common.on.n0o;
import com.thinkup.core.common.on.nn0;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.oo0.oo;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.res.m;
import com.thinkup.core.common.ui.component.RoundImageView;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class BaseSdkSplashTUView extends BaseSplashTUView {
    public static final int TYPE_ASSEBLEM = 1;
    public static final int TYPE_SINGLE_PICTURE = 0;
    private ValueAnimator m;
    protected MuteImageView m0;
    ImageView mm;
    protected final View.OnClickListener mn;
    ImageView mo;
    protected boolean n0;
    private SplashEndCardView o;
    protected RoundImageView on;

    /* renamed from: com.thinkup.basead.ui.BaseSdkSplashTUView$1 */
    public class AnonymousClass1 implements View.OnClickListener {
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            oon oonVar = BaseSdkSplashTUView.this.mo0.nn;
            if (oonVar == null || oonVar.m0m() != 0) {
                return;
            }
            BaseSdkSplashTUView.this.o(1, 3);
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseSdkSplashTUView$2 */
    public class AnonymousClass2 implements BaseEndCardView.m {
        public AnonymousClass2() {
        }

        @Override // com.thinkup.basead.ui.BaseEndCardView.m
        public final void m() {
            BaseSdkSplashTUView.this.o(true, 1);
        }

        @Override // com.thinkup.basead.ui.BaseEndCardView.o
        public final void o() {
        }

        @Override // com.thinkup.basead.ui.BaseEndCardView.o
        public final void o(int i) {
            BaseSdkSplashTUView.this.o(i != 9 ? 1 : 4, i);
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseSdkSplashTUView$3 */
    public class AnonymousClass3 implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ View o;

        public AnonymousClass3(View view) {
            view = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BaseSdkSplashTUView.this.o != null) {
                BaseSdkSplashTUView.this.o.setAlpha(fFloatValue);
            }
            View view = view;
            if (view != null) {
                view.setAlpha((float) (1.0d - ((fFloatValue - 0.2d) * 1.25d)));
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseSdkSplashTUView$4 */
    public class AnonymousClass4 extends AnimatorListenerAdapter {
        final /* synthetic */ View o;

        public AnonymousClass4(View view) {
            view = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            View view = view;
            if (view != null) {
                view.setVisibility(8);
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseSdkSplashTUView$5 */
    public class AnonymousClass5 implements o.InterfaceC0509o {
        public AnonymousClass5() {
        }

        @Override // com.thinkup.basead.ui.component.o.InterfaceC0509o
        public final com.thinkup.basead.o0.o m() {
            return BaseSdkSplashTUView.this.no0();
        }

        @Override // com.thinkup.basead.ui.component.o.InterfaceC0509o
        public final mm o() {
            return BaseSdkSplashTUView.this.mo();
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseSdkSplashTUView$6 */
    public class AnonymousClass6 implements BasePlayerView.o {
        public AnonymousClass6() {
        }

        @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
        public final void m() {
        }

        @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
        public final void n() {
            BaseSdkSplashTUView.m(BaseSdkSplashTUView.this);
        }

        @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
        public final void o(int i) {
        }

        @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
        public final void o0() {
        }

        @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
        public final void om() {
        }

        @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
        public final void oo() {
        }

        @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
        public final void m(long j) {
        }

        @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
        public final void o(long j) {
        }

        @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
        public final void m(int i) {
            if (BaseSdkSplashTUView.this.mo0.nn.m0m() != 1) {
                BaseSdkSplashTUView.this.o(i, 3);
            }
        }

        @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
        public final void o() {
            ImageView imageView = BaseSdkSplashTUView.this.mm;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = BaseSdkSplashTUView.this.mo;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        }

        @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView.o
        public final void o(om omVar) {
            BaseSdkSplashTUView.m(BaseSdkSplashTUView.this);
            BaseSdkSplashTUView baseSdkSplashTUView = BaseSdkSplashTUView.this;
            oo.o(baseSdkSplashTUView.mo0, baseSdkSplashTUView.moo, 2, omVar.n());
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseSdkSplashTUView$7 */
    public class AnonymousClass7 implements View.OnClickListener {
        public AnonymousClass7() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseSdkSplashTUView baseSdkSplashTUView = BaseSdkSplashTUView.this;
            com.thinkup.basead.ui.component.o oVar = baseSdkSplashTUView.n00;
            if (oVar == null || baseSdkSplashTUView.m0 == null) {
                return;
            }
            if (oVar.om()) {
                BaseSdkSplashTUView.this.m0.setMute(false);
                BaseSdkSplashTUView.this.n00.n(false);
            } else {
                BaseSdkSplashTUView.this.m0.setMute(true);
                BaseSdkSplashTUView.this.n00.n(true);
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseSdkSplashTUView$8 */
    public class AnonymousClass8 implements m.o {
        public AnonymousClass8() {
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onFail(String str, String str2) {
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onSuccess(String str, Bitmap bitmap) {
            if (TextUtils.equals(str, BaseSdkSplashTUView.this.moo.on0())) {
                ImageView imageView = BaseSdkSplashTUView.this.mm;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                BaseSdkSplashTUView.this.mo.setImageBitmap(bitmap);
            }
        }
    }

    public BaseSdkSplashTUView(Context context) {
        super(context);
        this.mn = new View.OnClickListener() { // from class: com.thinkup.basead.ui.BaseSdkSplashTUView.1
            public AnonymousClass1() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                oon oonVar = BaseSdkSplashTUView.this.mo0.nn;
                if (oonVar == null || oonVar.m0m() != 0) {
                    return;
                }
                BaseSdkSplashTUView.this.o(1, 3);
            }
        };
        this.n0 = false;
    }

    public static boolean isSinglePicture(ooo oooVar, oon oonVar) {
        return ((oooVar instanceof n0o) && (oonVar instanceof n0n)) ? 2 == ((n0n) oonVar).o() : (oooVar instanceof nn0) && 1 == ((nn0) oooVar).oom0();
    }

    public static /* synthetic */ void m(BaseSdkSplashTUView baseSdkSplashTUView) {
        baseSdkSplashTUView.n0 = true;
        baseSdkSplashTUView.ooo();
        if (baseSdkSplashTUView.ono) {
            baseSdkSplashTUView.o(true, 7);
        }
    }

    private void o0m() {
        com.thinkup.basead.ui.component.o oVar = new com.thinkup.basead.ui.component.o(this, this.mo0, this.moo);
        this.n00 = oVar;
        oVar.o(om());
        mn mnVar = this.n0o;
        if (mnVar != null) {
            this.n00.o(mnVar);
        }
        int i = 0;
        this.n0 = this.n00.n0() == null;
        this.n00.nn();
        this.n00.o(new AnonymousClass5());
        this.n00.o(new AnonymousClass6());
        if (nm0()) {
            this.n00.n(0);
            this.n00.o(true, (List<Bitmap>) null, this.nm0);
        }
        MuteImageView muteImageView = (MuteImageView) findViewById(o0o.o(getContext(), "myoffer_btn_mute_id", "id"));
        this.m0 = muteImageView;
        if (muteImageView != null) {
            muteImageView.setMute(true);
            this.m0.setVisibility(0);
            this.m0.setOnClickListener(new AnonymousClass7());
            if (this.moo.m() == 4) {
                try {
                    if (TUSDKGlobalSetting.getDirectlySplashMuteIconVisible() != null) {
                        MuteImageView muteImageView2 = this.m0;
                        if (!TUSDKGlobalSetting.getDirectlySplashMuteIconVisible().booleanValue()) {
                            i = 8;
                        }
                        muteImageView2.setVisibility(i);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    private void o0n() {
        if (!com.thinkup.basead.m.oo.o(this.moo, this.mo0)) {
            ImageView imageView = this.mm;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = this.mo;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
                return;
            }
            return;
        }
        if (this.mo == null || TextUtils.isEmpty(this.moo.on0())) {
            return;
        }
        ImageView imageView3 = this.mm;
        if (imageView3 != null) {
            imageView3.setVisibility(0);
        }
        ImageView imageView4 = this.mo;
        if (imageView4 != null) {
            imageView4.setVisibility(0);
        }
        com.thinkup.core.common.res.m.o(getContext()).o(new com.thinkup.core.common.res.oo(1, this.moo.on0()), getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels, new AnonymousClass8());
    }

    private void oo0() {
        this.n0 = true;
        ooo();
        if (this.ono) {
            o(true, 7);
        }
    }

    private void ooo() {
        com.thinkup.basead.ui.component.o oVar = this.n00;
        if (oVar != null) {
            oVar.o0(2);
        }
    }

    @Override // com.thinkup.basead.ui.BaseSplashTUView, com.thinkup.basead.ui.BaseTUView
    public void a_(int i) {
        super.a_(i);
        if (i == 110) {
            n0();
        } else {
            if (i != 111) {
                return;
            }
            ooo();
        }
    }

    @Override // com.thinkup.basead.ui.BaseSplashTUView
    public void beforeSplashEndCardShow() {
        super.beforeSplashEndCardShow();
        TextView textView = this.no;
        if (textView != null) {
            textView.setVisibility(8);
        }
        View view = this.mnn;
        if (view != null) {
            view.setVisibility(8);
        }
        View viewFindViewById = findViewById(o0o.o(getContext(), "myoffer_fl_invalid_btn", "id"));
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        com.thinkup.basead.ui.component.o oVar = this.n00;
        if (oVar != null) {
            oVar.o0(5);
        }
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final void e_() {
        super.e_();
        com.thinkup.basead.ui.component.o oVar = this.n00;
        if (oVar != null) {
            oVar.o(this.n0o);
        }
    }

    public abstract void m();

    public void m0() {
        m();
        this.on = (RoundImageView) findViewById(o0o.o(getContext(), "myoffer_ad_logo", "id"));
        this.mo = (ImageView) findViewById(o0o.o(getContext(), "myoffer_player_view_cover_img_id", "id"));
        this.mm = (ImageView) findViewById(o0o.o(getContext(), "myoffer_player_view_cover_icon_id", "id"));
        this.nn = (ViewGroup) findViewById(o0o.o(getContext(), "myoffer_feedback_ll_id", "id"));
        if (!com.thinkup.basead.m.oo.o(this.moo, this.mo0)) {
            ImageView imageView = this.mm;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = this.mo;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        } else if (this.mo != null && !TextUtils.isEmpty(this.moo.on0())) {
            ImageView imageView3 = this.mm;
            if (imageView3 != null) {
                imageView3.setVisibility(0);
            }
            ImageView imageView4 = this.mo;
            if (imageView4 != null) {
                imageView4.setVisibility(0);
            }
            com.thinkup.core.common.res.m.o(getContext()).o(new com.thinkup.core.common.res.oo(1, this.moo.on0()), getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels, new AnonymousClass8());
        }
        if (!com.thinkup.basead.m.oo.o(this.moo, this.mo0)) {
            n();
            return;
        }
        com.thinkup.basead.ui.component.o oVar = new com.thinkup.basead.ui.component.o(this, this.mo0, this.moo);
        this.n00 = oVar;
        oVar.o(om());
        mn mnVar = this.n0o;
        if (mnVar != null) {
            this.n00.o(mnVar);
        }
        this.n0 = this.n00.n0() == null;
        this.n00.nn();
        this.n00.o(new AnonymousClass5());
        this.n00.o(new AnonymousClass6());
        if (nm0()) {
            this.n00.n(0);
            this.n00.o(true, (List<Bitmap>) null, this.nm0);
        }
        MuteImageView muteImageView = (MuteImageView) findViewById(o0o.o(getContext(), "myoffer_btn_mute_id", "id"));
        this.m0 = muteImageView;
        if (muteImageView != null) {
            muteImageView.setMute(true);
            this.m0.setVisibility(0);
            this.m0.setOnClickListener(new AnonymousClass7());
            if (this.moo.m() == 4) {
                try {
                    if (TUSDKGlobalSetting.getDirectlySplashMuteIconVisible() != null) {
                        this.m0.setVisibility(TUSDKGlobalSetting.getDirectlySplashMuteIconVisible().booleanValue() ? 0 : 8);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    @Override // com.thinkup.basead.ui.BaseSplashTUView
    public void mm() {
        super.mm();
        setOnClickListener(this.mn);
    }

    @Override // com.thinkup.basead.ui.BaseSplashTUView
    public final boolean mn() {
        return !this.n0 && this.mo0.nn.ooom() == 1;
    }

    public void n() {
        this.n0 = true;
    }

    public final void n0() {
        if (this.n00 != null) {
            com.thinkup.basead.oo ooVar = this.oom;
            if ((ooVar == null || !ooVar.o()) && !this.n0) {
                if (!this.ono || this.mo0.nn.ooom() == 1) {
                    this.n00.o0();
                }
            }
        }
    }

    public abstract void o0();

    /* JADX WARN: Removed duplicated region for block: B:34:0x001e  */
    @Override // com.thinkup.basead.ui.BaseSplashTUView, com.thinkup.basead.ui.BaseTUView, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDetachedFromWindow() {
        /*
            r5 = this;
            super.onDetachedFromWindow()
            android.animation.ValueAnimator r0 = r5.m
            if (r0 == 0) goto La
            r0.cancel()
        La:
            com.thinkup.basead.ui.component.o r0 = r5.n00
            if (r0 == 0) goto L22
            int r1 = r5.omo
            r2 = 2
            r3 = 1
            if (r1 == r3) goto L1f
            if (r1 == r2) goto L1e
            r4 = 6
            if (r1 == r4) goto L1f
            r2 = 7
            if (r1 == r2) goto L1e
            r2 = 4
            goto L1f
        L1e:
            r2 = r3
        L1f:
            r0.om(r2)
        L22:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.ui.BaseSdkSplashTUView.onDetachedFromWindow():void");
    }

    @Override // com.thinkup.basead.ui.BaseSplashTUView
    public void onSplashEndCardCountDownTick(long j) {
        super.onSplashEndCardCountDownTick(j);
        if (this.o == null) {
            beforeSplashEndCardShow();
            SplashEndCardView splashEndCardView = new SplashEndCardView(getContext(), this.moo, this.mo0);
            this.o = splashEndCardView;
            splashEndCardView.init(new BaseEndCardView.m() { // from class: com.thinkup.basead.ui.BaseSdkSplashTUView.2
                public AnonymousClass2() {
                }

                @Override // com.thinkup.basead.ui.BaseEndCardView.m
                public final void m() {
                    BaseSdkSplashTUView.this.o(true, 1);
                }

                @Override // com.thinkup.basead.ui.BaseEndCardView.o
                public final void o() {
                }

                @Override // com.thinkup.basead.ui.BaseEndCardView.o
                public final void o(int i) {
                    BaseSdkSplashTUView.this.o(i != 9 ? 1 : 4, i);
                }
            }, this.noo);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            this.o.setAlpha(0.2f);
            addView(this.o, layoutParams);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.2f, 1.0f);
            this.m = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(500L);
            this.m.setRepeatCount(0);
            View viewFindViewById = findViewById(o0o.o(getContext(), "myoffer_splash_ad_content_image_area", "id"));
            this.m.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.thinkup.basead.ui.BaseSdkSplashTUView.3
                final /* synthetic */ View o;

                public AnonymousClass3(View viewFindViewById2) {
                    view = viewFindViewById2;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    if (BaseSdkSplashTUView.this.o != null) {
                        BaseSdkSplashTUView.this.o.setAlpha(fFloatValue);
                    }
                    View view = view;
                    if (view != null) {
                        view.setAlpha((float) (1.0d - ((fFloatValue - 0.2d) * 1.25d)));
                    }
                }
            });
            this.m.addListener(new AnimatorListenerAdapter() { // from class: com.thinkup.basead.ui.BaseSdkSplashTUView.4
                final /* synthetic */ View o;

                public AnonymousClass4(View viewFindViewById2) {
                    view = viewFindViewById2;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    View view = view;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                }
            });
            this.m.start();
        }
        this.o.onCountDownTick(j);
    }

    public BaseSdkSplashTUView(Context context, oom oomVar, ooo oooVar, com.thinkup.basead.on.o oVar) {
        super(context, oomVar, oooVar, oVar);
        this.mn = new View.OnClickListener() { // from class: com.thinkup.basead.ui.BaseSdkSplashTUView.1
            public AnonymousClass1() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                oon oonVar = BaseSdkSplashTUView.this.mo0.nn;
                if (oonVar == null || oonVar.m0m() != 0) {
                    return;
                }
                BaseSdkSplashTUView.this.o(1, 3);
            }
        };
        this.n0 = false;
        o0();
        mm();
        o((m) this.nm, false);
    }
}
