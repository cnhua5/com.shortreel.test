package com.thinkup.basead.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.thinkup.basead.ui.BaseShakeView;
import com.thinkup.basead.ui.om.o0;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.o.m;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.m0;
import com.thinkup.core.common.ooo.mon;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.ooo.on;
import com.thinkup.core.common.res.m;
import com.thinkup.core.common.res.oo;
import com.thinkup.core.common.ui.component.RoundImageView;

/* loaded from: classes7.dex */
public class AsseblemCardSplashTUView extends BaseNewStyleSDKSplashTUView {
    protected TextView m;
    private ImageView m00;
    protected TextView n;
    protected TextView o;
    protected RoundImageView o0;
    private SplashShakeTextHintView onn;

    public AsseblemCardSplashTUView(Context context) {
        super(context);
    }

    @Override // com.thinkup.basead.ui.BaseSdkSplashTUView
    public final void m() {
        this.o = (TextView) findViewById(o0o.o(getContext(), "myoffer_splash_ad_title", "id"));
        this.m = (TextView) findViewById(o0o.o(getContext(), "myoffer_splash_desc", "id"));
        this.n = (TextView) findViewById(o0o.o(getContext(), "myoffer_splash_cta_text", "id"));
        this.o0 = (RoundImageView) findViewById(o0o.o(getContext(), "myoffer_splash_icon", "id"));
        this.mnn = findViewById(o0o.o(getContext(), "myoffer_splash_ad_cta_layout", "id"));
        this.onn = (SplashShakeTextHintView) findViewById(o0o.o(getContext(), "myoffer_splash_cta_shake", "id"));
        this.m00 = (ImageView) findViewById(o0o.o(getContext(), "myoffer_splash_ambience_bg", "id"));
        if (TextUtils.isEmpty(this.moo.omm())) {
            mon.o(this.o0, 0, 0);
        } else {
            this.o0.setVisibility(0);
            this.o0.setNeedRadiu(true);
            this.o0.setRadiusInDip(12);
            int i = this.o0.getLayoutParams().width;
            com.thinkup.core.common.res.m.o(getContext()).o(new oo(1, this.moo.omm()), i, i, new m.o() { // from class: com.thinkup.basead.ui.AsseblemCardSplashTUView.2
                @Override // com.thinkup.core.common.res.m.o
                public final void onFail(String str, String str2) {
                }

                @Override // com.thinkup.core.common.res.m.o
                public final void onSuccess(String str, Bitmap bitmap) {
                    if (TextUtils.equals(str, AsseblemCardSplashTUView.this.moo.omm())) {
                        AsseblemCardSplashTUView.this.o0.setImageBitmap(bitmap);
                    }
                }
            });
        }
        if (TextUtils.isEmpty(this.moo.om0())) {
            mon.o(this.o, 0, 0);
        } else {
            this.o.setText(this.moo.om0());
            this.o.setVisibility(0);
        }
        if (this.m != null) {
            if (TextUtils.isEmpty(this.moo.omo())) {
                this.m.setVisibility(8);
            } else {
                this.m.setText(this.moo.omo());
            }
        }
        View view = this.mnn;
        if (view != null) {
            this.mn0.add(view);
        }
        if (noo()) {
            TextView textView = this.n;
            if (textView != null) {
                textView.setVisibility(8);
            }
            SplashShakeTextHintView splashShakeTextHintView = this.onn;
            if (splashShakeTextHintView != null) {
                if (((BaseNewStyleSDKSplashTUView) this).oo > ((BaseNewStyleSDKSplashTUView) this).om) {
                    splashShakeTextHintView.setTextSize(17);
                }
                this.onn.setVisibility(0);
                this.onn.setShakeSetting(this.mo0.nn, this.moo.moo());
                this.onn.setOnShakeListener(new BaseShakeView.o() { // from class: com.thinkup.basead.ui.AsseblemCardSplashTUView.3
                    @Override // com.thinkup.basead.ui.BaseShakeView.o
                    public final boolean o() {
                        if (!AsseblemCardSplashTUView.this.o0o()) {
                            return false;
                        }
                        AsseblemCardSplashTUView.this.o(4, 5);
                        return true;
                    }
                }, this.mo0.nn);
            }
        } else {
            if (this.n != null && ((BaseNewStyleSDKSplashTUView) this).oo > ((BaseNewStyleSDKSplashTUView) this).om) {
                if (TextUtils.isEmpty(this.moo.onm())) {
                    this.n.setText(com.thinkup.basead.m.oo.o(getContext(), this.moo));
                } else {
                    this.n.setText(this.moo.onm());
                }
            }
            SplashShakeTextHintView splashShakeTextHintView2 = this.onn;
            if (splashShakeTextHintView2 != null) {
                splashShakeTextHintView2.setVisibility(8);
            }
        }
        if (this.m00 != null) {
            String strO = on.o().o(m.o0.mm);
            if (TextUtils.isEmpty(strO)) {
                return;
            }
            com.thinkup.core.common.res.m.o(o0n.m().on()).o(new oo(3, strO), new m.o() { // from class: com.thinkup.basead.ui.AsseblemCardSplashTUView.4
                @Override // com.thinkup.core.common.res.m.o
                public final void onFail(String str, String str2) {
                }

                @Override // com.thinkup.core.common.res.m.o
                public final void onSuccess(String str, Bitmap bitmap) {
                    if (AsseblemCardSplashTUView.this.m00 != null) {
                        AsseblemCardSplashTUView.this.m00.setImageBitmap(bitmap);
                    }
                }
            });
        }
    }

    @Override // com.thinkup.basead.ui.BaseSdkSplashTUView
    public final void n() {
        super.n();
        final FrameLayout frameLayout = (FrameLayout) findViewById(o0o.o(getContext(), "myoffer_splash_ad_content_image_area", "id"));
        final RoundImageView roundImageView = (RoundImageView) findViewById(o0o.o(getContext(), "myoffer_splash_bg", "id"));
        frameLayout.removeAllViews();
        final WrapRoundImageView wrapRoundImageView = new WrapRoundImageView(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        wrapRoundImageView.setLayoutParams(layoutParams);
        wrapRoundImageView.setNeedRadiu(false);
        wrapRoundImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        wrapRoundImageView.setVisibility(4);
        frameLayout.addView(wrapRoundImageView, layoutParams);
        frameLayout.setVisibility(0);
        roundImageView.setNeedRadiu(false);
        roundImageView.setVisibility(0);
        if (TextUtils.isEmpty(this.moo.on0())) {
            roundImageView.setBackgroundColor(Color.parseColor("#EFEFEF"));
            return;
        }
        com.thinkup.core.common.res.m.o(getContext()).o(new oo(1, this.moo.on0()), getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels, new m.o() { // from class: com.thinkup.basead.ui.AsseblemCardSplashTUView.5
            @Override // com.thinkup.core.common.res.m.o
            public final void onFail(String str, String str2) {
            }

            @Override // com.thinkup.core.common.res.m.o
            public final void onSuccess(String str, final Bitmap bitmap) {
                if (TextUtils.equals(str, AsseblemCardSplashTUView.this.moo.on0())) {
                    frameLayout.post(new Runnable() { // from class: com.thinkup.basead.ui.AsseblemCardSplashTUView.5.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                            wrapRoundImageView.setBitmapAndResize(bitmap, frameLayout.getWidth(), frameLayout.getHeight());
                            wrapRoundImageView.setVisibility(0);
                        }
                    });
                    m0.o(AsseblemCardSplashTUView.this.getContext(), bitmap, new m0.o() { // from class: com.thinkup.basead.ui.AsseblemCardSplashTUView.5.2
                        @Override // com.thinkup.core.common.ooo.m0.o
                        public final void o() {
                        }

                        @Override // com.thinkup.core.common.ooo.m0.o
                        public final void o(Bitmap bitmap2) {
                            roundImageView.setImageBitmap(bitmap2);
                        }
                    });
                }
            }
        });
        if (this.mo0.nn.m0m() != 1) {
            this.mn0.add(wrapRoundImageView);
        }
    }

    @Override // com.thinkup.basead.ui.BaseSdkSplashTUView
    public final void o0() {
        super.o(this.mo0.nn.no0() < 0 ? 100 : this.mo0.nn.no0(), new Runnable() { // from class: com.thinkup.basead.ui.AsseblemCardSplashTUView.6
            @Override // java.lang.Runnable
            public final void run() {
                AsseblemCardSplashTUView asseblemCardSplashTUView = AsseblemCardSplashTUView.this;
                if (asseblemCardSplashTUView.o0n == null) {
                    return;
                }
                asseblemCardSplashTUView.n0m();
            }
        });
    }

    public AsseblemCardSplashTUView(Context context, oom oomVar, ooo oooVar, com.thinkup.basead.on.o oVar) {
        super(context, oomVar, oooVar, oVar);
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final void o() {
        View viewInflate;
        if (((BaseNewStyleSDKSplashTUView) this).oo > ((BaseNewStyleSDKSplashTUView) this).om) {
            viewInflate = LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_splash_ad_layout_asseblem_card_horizontal", "layout"), this);
        } else {
            viewInflate = LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_splash_ad_layout_asseblem_card_vertical", "layout"), this);
        }
        m0();
        o0 o0Var = this.om0;
        if (o0Var != null) {
            o0Var.o(-102).o(new com.thinkup.basead.ui.o0.o() { // from class: com.thinkup.basead.ui.AsseblemCardSplashTUView.1
                @Override // com.thinkup.basead.ui.o0.o
                public final void o(int i, int i2) {
                    AsseblemCardSplashTUView.this.o(i, i2);
                }
            }).o(getContext(), viewInflate);
        }
    }
}
