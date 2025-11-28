package com.thinkup.basead.ui.thirdparty;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.thinkup.basead.ui.AsseblemSplashTUView;
import com.thinkup.basead.ui.BaseSdkSplashTUView;
import com.thinkup.basead.ui.component.CTAButtonLayout;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.basead.m.o0;
import com.thinkup.core.common.mn.oo.o.om;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.ui.component.RoundImageView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class ThirdPartySplashTUView extends AsseblemSplashTUView implements om {
    private View om;
    BaseAd oo;

    /* renamed from: com.thinkup.basead.ui.thirdparty.ThirdPartySplashTUView$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            BaseAd baseAd = ThirdPartySplashTUView.this.oo;
            if (baseAd != null) {
                baseAd.destroy();
                ThirdPartySplashTUView.this.oo = null;
            }
        }
    }

    public ThirdPartySplashTUView(Context context) {
        super(context);
    }

    private void m(View view) {
        FrameLayout.LayoutParams layoutParamsO = com.thinkup.basead.mixad.om.o.o(this.mo0.om, 0, 0);
        if (this.oo != null) {
            o0 o0Var = new o0();
            com.thinkup.basead.ui.om.o oVar = this.omm;
            if (oVar != null) {
                oVar.o(this.oo, o0Var, true);
            }
            o0Var.o(((AsseblemSplashTUView) this).o);
            View view2 = this.mnn;
            if (view2 instanceof CTAButtonLayout) {
                o0Var.oo(((CTAButtonLayout) view2).getMajorCTAButtonView());
            } else {
                o0Var.oo(view2);
            }
            o0Var.o0(((AsseblemSplashTUView) this).m);
            o0Var.m(getIconView());
            if (this.mo0.nn.m0m() == 0) {
                this.mn0.add(this);
                this.oo.registerListener(view, this.mn0, layoutParamsO, o0Var);
                return;
            }
            if (this.mo0.nn.m0m() == 2) {
                n(this.om);
                ArrayList arrayList = new ArrayList();
                View view3 = ((AsseblemSplashTUView) this).o0;
                if (view3 != null) {
                    arrayList.add(view3);
                }
                this.oo.registerListener(view, arrayList, layoutParamsO, o0Var);
                return;
            }
            oom oomVar = this.mo0;
            if (oomVar != null && oomVar.om == 59) {
                n.n(this.oo.getAdIconView());
            }
            n(this.om);
            ArrayList arrayList2 = new ArrayList();
            View view4 = this.mnn;
            if (view4 instanceof CTAButtonLayout) {
                arrayList2.add(((CTAButtonLayout) view4).getMajorCTAButtonView());
            } else {
                arrayList2.add(view4);
            }
            this.oo.registerListener(view, arrayList2, layoutParamsO, o0Var);
        }
    }

    private void n(View view) {
        if (view != null && oom()) {
            if (om0()) {
                n.n(view);
            }
            if (!o0n() || oon()) {
                return;
            }
            n.m(view);
        }
    }

    private void o0m() {
        BaseAd baseAd;
        BaseAd baseAd2;
        BaseAd baseAd3;
        FrameLayout frameLayout = (FrameLayout) findViewById(o0o.o(getContext(), "myoffer_splash_ad_lable_area", "id"));
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
            this.mn0.add(frameLayout);
        }
        FrameLayout frameLayout2 = (FrameLayout) findViewById(o0o.o(getContext(), "myoffer_splash_ad_content_image_area", "id"));
        if (frameLayout2 != null && (baseAd3 = this.oo) != null && baseAd3.getAdMediaView(new Object[0]) != null) {
            View adMediaView = this.oo.getAdMediaView(new Object[0]);
            this.om = adMediaView;
            if (adMediaView.getParent() != null) {
                ((ViewGroup) this.om.getParent()).removeView(this.om);
            }
            frameLayout2.addView(this.om, new FrameLayout.LayoutParams(-1, -1));
        }
        RoundImageView roundImageView = (RoundImageView) findViewById(o0o.o(getContext(), "myoffer_splash_icon", "id"));
        if (roundImageView != null && (baseAd2 = this.oo) != null && baseAd2.getAdIconView() != null && roundImageView.getParent() != null && (roundImageView.getParent() instanceof ViewGroup)) {
            TextView textView = (TextView) findViewById(o0o.o(getContext(), "myoffer_splash_ad_title", "id"));
            if (textView != null) {
                textView.setGravity(3);
            }
            TextView textView2 = (TextView) findViewById(o0o.o(getContext(), "myoffer_splash_desc", "id"));
            if (textView2 != null) {
                textView2.setGravity(3);
            }
            roundImageView.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = roundImageView.getLayoutParams();
            layoutParams.width = layoutParams.height;
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                if (this.mo0.nn.omn() == 2) {
                    ((RelativeLayout.LayoutParams) layoutParams).rightMargin = o0o.o(getContext(), 18.0f);
                } else {
                    ((RelativeLayout.LayoutParams) layoutParams).rightMargin = o0o.o(getContext(), 12.0f);
                }
            }
            roundImageView.setLayoutParams(layoutParams);
            ((ViewGroup) roundImageView.getParent()).addView(this.oo.getAdIconView(), roundImageView.getLayoutParams());
        }
        if (((BaseSdkSplashTUView) this).on == null || (baseAd = this.oo) == null || baseAd.getAdLogoView() == null || ((BaseSdkSplashTUView) this).on.getParent() == null || !(((BaseSdkSplashTUView) this).on.getParent() instanceof ViewGroup)) {
            return;
        }
        ((BaseSdkSplashTUView) this).on.setVisibility(4);
        ((ViewGroup) ((BaseSdkSplashTUView) this).on.getParent()).addView(this.oo.getAdLogoView(), ((BaseSdkSplashTUView) this).on.getLayoutParams());
    }

    private boolean o0n() {
        oom oomVar = this.mo0;
        return oomVar != null && oomVar.om == 39;
    }

    private boolean om0() {
        oom oomVar = this.mo0;
        int i = oomVar != null ? oomVar.om : 0;
        return i == 2 || i == 39 || i == 47 || i == 50 || i == 59;
    }

    private boolean oo0() {
        oom oomVar = this.mo0;
        return oomVar != null && oomVar.om == 59;
    }

    private boolean oom() {
        oon oonVar;
        oom oomVar = this.mo0;
        return (oomVar == null || (oonVar = oomVar.nn) == null || oonVar.m0m() == 0) ? false : true;
    }

    private boolean oon() {
        BaseAd baseAd = this.oo;
        return (baseAd == null || !TextUtils.equals(baseAd.getAdType(), "1") || this.om == null) ? false : true;
    }

    private boolean ooo() {
        oom oomVar = this.mo0;
        return oomVar != null && oomVar.om == 2;
    }

    public void disableHWVideoViewClickable() {
        if (oom() && o0n()) {
            n.o(this.om);
        }
    }

    public View getIconView() {
        BaseAd baseAd = this.oo;
        if (baseAd == null) {
            return null;
        }
        if (!TextUtils.isEmpty(baseAd.getIconImageUrl())) {
            return ((AsseblemSplashTUView) this).n;
        }
        View adIconView = this.oo.getAdIconView();
        if (adIconView != null) {
            return adIconView;
        }
        return null;
    }

    @Override // com.thinkup.core.common.mn.oo.o.om
    public void handleFullScreenClick(View view) {
        if (view != null && o0n() && oom()) {
            n.n(view);
        }
    }

    @Override // com.thinkup.basead.ui.BaseSdkSplashTUView
    public final void m0() {
        super.m0();
        ViewGroup viewGroup = this.nn;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    @Override // com.thinkup.basead.ui.BaseSdkSplashTUView, com.thinkup.basead.ui.BaseSplashTUView
    public final void mm() {
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final boolean noo() {
        return false;
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final float o(com.thinkup.basead.ui.m mVar, boolean z) {
        return 1.0f;
    }

    @Override // com.thinkup.basead.ui.AsseblemSplashTUView, com.thinkup.basead.ui.BaseSdkSplashTUView
    public final void o0() {
    }

    @Override // com.thinkup.basead.ui.BaseSdkSplashTUView, com.thinkup.basead.ui.BaseSplashTUView, com.thinkup.basead.ui.BaseTUView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        o0n.m().o(new Runnable() { // from class: com.thinkup.basead.ui.thirdparty.ThirdPartySplashTUView.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                BaseAd baseAd = ThirdPartySplashTUView.this.oo;
                if (baseAd != null) {
                    baseAd.destroy();
                    ThirdPartySplashTUView.this.oo = null;
                }
            }
        }, 1000L);
    }

    @Override // com.thinkup.core.common.mn.oo.o.om
    public void registerNativeAdContainer(View view) {
        FrameLayout.LayoutParams layoutParamsO = com.thinkup.basead.mixad.om.o.o(this.mo0.om, 0, 0);
        if (this.oo != null) {
            o0 o0Var = new o0();
            com.thinkup.basead.ui.om.o oVar = this.omm;
            if (oVar != null) {
                oVar.o(this.oo, o0Var, true);
            }
            o0Var.o(((AsseblemSplashTUView) this).o);
            View view2 = this.mnn;
            if (view2 instanceof CTAButtonLayout) {
                o0Var.oo(((CTAButtonLayout) view2).getMajorCTAButtonView());
            } else {
                o0Var.oo(view2);
            }
            o0Var.o0(((AsseblemSplashTUView) this).m);
            o0Var.m(getIconView());
            if (this.mo0.nn.m0m() == 0) {
                this.mn0.add(this);
                this.oo.registerListener(view, this.mn0, layoutParamsO, o0Var);
                return;
            }
            if (this.mo0.nn.m0m() == 2) {
                n(this.om);
                ArrayList arrayList = new ArrayList();
                View view3 = ((AsseblemSplashTUView) this).o0;
                if (view3 != null) {
                    arrayList.add(view3);
                }
                this.oo.registerListener(view, arrayList, layoutParamsO, o0Var);
                return;
            }
            oom oomVar = this.mo0;
            if (oomVar != null && oomVar.om == 59) {
                n.n(this.oo.getAdIconView());
            }
            n(this.om);
            ArrayList arrayList2 = new ArrayList();
            View view4 = this.mnn;
            if (view4 instanceof CTAButtonLayout) {
                arrayList2.add(((CTAButtonLayout) view4).getMajorCTAButtonView());
            } else {
                arrayList2.add(view4);
            }
            this.oo.registerListener(view, arrayList2, layoutParamsO, o0Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ThirdPartySplashTUView(Context context, oom oomVar, ooo oooVar, com.thinkup.basead.on.o oVar, String str, BaseAd baseAd, com.thinkup.core.common.mn.o oVar2) {
        BaseAd baseAd2;
        BaseAd baseAd3;
        BaseAd baseAd4;
        super(context, oomVar, oooVar, oVar);
        this.oo = baseAd;
        FrameLayout frameLayout = (FrameLayout) findViewById(o0o.o(getContext(), "myoffer_splash_ad_lable_area", "id"));
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
            this.mn0.add(frameLayout);
        }
        FrameLayout frameLayout2 = (FrameLayout) findViewById(o0o.o(getContext(), "myoffer_splash_ad_content_image_area", "id"));
        if (frameLayout2 != null && (baseAd4 = this.oo) != null && baseAd4.getAdMediaView(new Object[0]) != null) {
            View adMediaView = this.oo.getAdMediaView(new Object[0]);
            this.om = adMediaView;
            if (adMediaView.getParent() != null) {
                ((ViewGroup) this.om.getParent()).removeView(this.om);
            }
            frameLayout2.addView(this.om, new FrameLayout.LayoutParams(-1, -1));
        }
        RoundImageView roundImageView = (RoundImageView) findViewById(o0o.o(getContext(), "myoffer_splash_icon", "id"));
        if (roundImageView != null && (baseAd3 = this.oo) != null && baseAd3.getAdIconView() != null && roundImageView.getParent() != null && (roundImageView.getParent() instanceof ViewGroup)) {
            TextView textView = (TextView) findViewById(o0o.o(getContext(), "myoffer_splash_ad_title", "id"));
            if (textView != null) {
                textView.setGravity(3);
            }
            TextView textView2 = (TextView) findViewById(o0o.o(getContext(), "myoffer_splash_desc", "id"));
            if (textView2 != null) {
                textView2.setGravity(3);
            }
            roundImageView.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = roundImageView.getLayoutParams();
            layoutParams.width = layoutParams.height;
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                if (this.mo0.nn.omn() == 2) {
                    ((RelativeLayout.LayoutParams) layoutParams).rightMargin = o0o.o(getContext(), 18.0f);
                } else {
                    ((RelativeLayout.LayoutParams) layoutParams).rightMargin = o0o.o(getContext(), 12.0f);
                }
            }
            roundImageView.setLayoutParams(layoutParams);
            ((ViewGroup) roundImageView.getParent()).addView(this.oo.getAdIconView(), roundImageView.getLayoutParams());
        }
        if (((BaseSdkSplashTUView) this).on != null && (baseAd2 = this.oo) != null && baseAd2.getAdLogoView() != null && ((BaseSdkSplashTUView) this).on.getParent() != null && (((BaseSdkSplashTUView) this).on.getParent() instanceof ViewGroup)) {
            ((BaseSdkSplashTUView) this).on.setVisibility(4);
            ((ViewGroup) ((BaseSdkSplashTUView) this).on.getParent()).addView(this.oo.getAdLogoView(), ((BaseSdkSplashTUView) this).on.getLayoutParams());
        }
        if (oVar2 instanceof View) {
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.addRule(13);
            addView((View) oVar2, layoutParams2);
        }
    }

    @Override // com.thinkup.basead.ui.BaseSplashTUView
    public final void o(boolean z, int i) {
        nm();
        if (z && !this.o0m) {
            this.o0m = true;
            this.omo = i;
            a_(115);
            com.thinkup.basead.on.o oVar = this.o0n;
            if (oVar != null) {
                oVar.onAdClosed();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void o(com.thinkup.core.common.mn.o oVar) {
        if (oVar instanceof View) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            addView((View) oVar, layoutParams);
        }
    }
}
