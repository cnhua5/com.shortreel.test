package com.thinkup.basead.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.thinkup.basead.ui.component.CTAButtonLayout;
import com.thinkup.basead.ui.om.m;
import com.thinkup.basead.ui.om.o0;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.m0;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.res.m;
import com.thinkup.core.common.res.oo;
import com.thinkup.core.common.ui.component.RoundImageView;

/* loaded from: classes7.dex */
public class AsseblemSplashTUView extends BaseSdkSplashTUView {
    protected TextView m;
    protected RoundImageView n;
    protected TextView o;
    protected View o0;

    /* renamed from: com.thinkup.basead.ui.AsseblemSplashTUView$1 */
    public class AnonymousClass1 implements com.thinkup.basead.ui.o0.o {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.basead.ui.o0.o
        public final void o(int i, int i2) {
            AsseblemSplashTUView.this.o(i, i2);
        }
    }

    /* renamed from: com.thinkup.basead.ui.AsseblemSplashTUView$2 */
    public class AnonymousClass2 implements m.o {
        public AnonymousClass2() {
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onFail(String str, String str2) {
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onSuccess(String str, Bitmap bitmap) {
            if (TextUtils.equals(str, AsseblemSplashTUView.this.moo.omm())) {
                AsseblemSplashTUView.this.n.setImageBitmap(bitmap);
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.AsseblemSplashTUView$3 */
    public class AnonymousClass3 implements m.o {
        public AnonymousClass3() {
        }

        @Override // com.thinkup.basead.ui.om.m.o
        public final void o(int i, int i2) {
            AsseblemSplashTUView.this.o(i, i2);
        }
    }

    /* renamed from: com.thinkup.basead.ui.AsseblemSplashTUView$4 */
    public class AnonymousClass4 implements m.o {
        final /* synthetic */ WrapRoundImageView m;
        final /* synthetic */ RoundImageView n;
        final /* synthetic */ FrameLayout o;

        /* renamed from: com.thinkup.basead.ui.AsseblemSplashTUView$4$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ Bitmap o;

            public AnonymousClass1(Bitmap bitmap) {
                bitmap = bitmap;
            }

            @Override // java.lang.Runnable
            public final void run() {
                AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                wrapRoundImageView.setBitmapAndResize(bitmap, frameLayout.getWidth(), frameLayout.getHeight());
                wrapRoundImageView.setVisibility(0);
            }
        }

        /* renamed from: com.thinkup.basead.ui.AsseblemSplashTUView$4$2 */
        public class AnonymousClass2 implements m0.o {
            public AnonymousClass2() {
            }

            @Override // com.thinkup.core.common.ooo.m0.o
            public final void o() {
            }

            @Override // com.thinkup.core.common.ooo.m0.o
            public final void o(Bitmap bitmap) {
                roundImageView.setImageBitmap(bitmap);
            }
        }

        public AnonymousClass4(FrameLayout frameLayout, WrapRoundImageView wrapRoundImageView, RoundImageView roundImageView) {
            frameLayout = frameLayout;
            wrapRoundImageView = wrapRoundImageView;
            roundImageView = roundImageView;
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onFail(String str, String str2) {
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onSuccess(String str, Bitmap bitmap) {
            if (TextUtils.equals(str, AsseblemSplashTUView.this.moo.on0())) {
                frameLayout.post(new Runnable() { // from class: com.thinkup.basead.ui.AsseblemSplashTUView.4.1
                    final /* synthetic */ Bitmap o;

                    public AnonymousClass1(Bitmap bitmap2) {
                        bitmap = bitmap2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                        wrapRoundImageView.setBitmapAndResize(bitmap, frameLayout.getWidth(), frameLayout.getHeight());
                        wrapRoundImageView.setVisibility(0);
                    }
                });
                m0.o(AsseblemSplashTUView.this.getContext(), bitmap2, new m0.o() { // from class: com.thinkup.basead.ui.AsseblemSplashTUView.4.2
                    public AnonymousClass2() {
                    }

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
    }

    /* renamed from: com.thinkup.basead.ui.AsseblemSplashTUView$5 */
    public class AnonymousClass5 implements Runnable {
        public AnonymousClass5() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            AsseblemSplashTUView asseblemSplashTUView = AsseblemSplashTUView.this;
            if (asseblemSplashTUView.o0n == null) {
                return;
            }
            asseblemSplashTUView.n0m();
        }
    }

    public AsseblemSplashTUView(Context context) {
        super(context);
    }

    @Override // com.thinkup.basead.ui.BaseSdkSplashTUView, com.thinkup.basead.ui.BaseSplashTUView
    public void beforeSplashEndCardShow() {
        super.beforeSplashEndCardShow();
        TextView textView = (TextView) findViewById(o0o.o(getContext(), "myoffer_splash_ad_title", "id"));
        View viewFindViewById = findViewById(o0o.o(getContext(), "myoffer_splash_ad_cta_layout", "id"));
        TextView textView2 = (TextView) findViewById(o0o.o(getContext(), "myoffer_splash_desc", "id"));
        RoundImageView roundImageView = (RoundImageView) findViewById(o0o.o(getContext(), "myoffer_splash_icon", "id"));
        if (textView != null) {
            textView.setVisibility(8);
        }
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        if (roundImageView != null) {
            roundImageView.setVisibility(8);
        }
    }

    @Override // com.thinkup.basead.ui.BaseSdkSplashTUView
    public final void m() {
        this.o0 = findViewById(o0o.o(getContext(), "myoffer_splash_ad_bottom_container", "id"));
        this.o = (TextView) findViewById(o0o.o(getContext(), "myoffer_splash_ad_title", "id"));
        this.m = (TextView) findViewById(o0o.o(getContext(), "myoffer_splash_desc", "id"));
        this.n = (RoundImageView) findViewById(o0o.o(getContext(), "myoffer_splash_icon", "id"));
        this.mnn = findViewById(o0o.o(getContext(), "myoffer_splash_ad_cta_layout", "id"));
        if (TextUtils.isEmpty(this.moo.omm())) {
            com.thinkup.basead.ui.om.m.o((View) this.n, false);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.n.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.rightMargin = 0;
                this.n.setLayoutParams(layoutParams);
            }
            if (this.mo0.nn.omn() != 2) {
                TextView textView = this.o;
                if (textView != null) {
                    textView.setGravity(17);
                }
                TextView textView2 = this.m;
                if (textView2 != null) {
                    textView2.setGravity(17);
                }
            }
        } else {
            this.n.setVisibility(0);
            this.n.setNeedRadiu(true);
            this.n.setRadiusInDip(12);
            int i = this.n.getLayoutParams().width;
            com.thinkup.core.common.res.m.o(getContext()).o(new oo(1, this.moo.omm()), i, i, new m.o() { // from class: com.thinkup.basead.ui.AsseblemSplashTUView.2
                public AnonymousClass2() {
                }

                @Override // com.thinkup.core.common.res.m.o
                public final void onFail(String str, String str2) {
                }

                @Override // com.thinkup.core.common.res.m.o
                public final void onSuccess(String str, Bitmap bitmap) {
                    if (TextUtils.equals(str, AsseblemSplashTUView.this.moo.omm())) {
                        AsseblemSplashTUView.this.n.setImageBitmap(bitmap);
                    }
                }
            });
        }
        if (this.mo0.nn.m0m() != 1) {
            this.mn0.add(this.n);
        }
        if (TextUtils.isEmpty(this.moo.om0())) {
            this.o.setVisibility(4);
        } else {
            this.o.setText(this.moo.om0());
            this.o.setVisibility(0);
        }
        if (this.mo0.nn.m0m() != 1) {
            this.mn0.add(this.o);
        }
        View view = this.mnn;
        if (view != null) {
            if (view instanceof CTAButtonLayout) {
                ((CTAButtonLayout) view).initSetting(this.moo, this.mo0, false, new m.o() { // from class: com.thinkup.basead.ui.AsseblemSplashTUView.3
                    public AnonymousClass3() {
                    }

                    @Override // com.thinkup.basead.ui.om.m.o
                    public final void o(int i2, int i22) {
                        AsseblemSplashTUView.this.o(i2, i22);
                    }
                });
                ((CTAButtonLayout) this.mnn).changeMinorButtonStyle();
            }
            this.mn0.add(this.mnn);
        }
        if (this.m != null) {
            if (TextUtils.isEmpty(this.moo.omo())) {
                this.m.setVisibility(8);
            } else {
                this.m.setText(this.moo.omo());
            }
            if (this.mo0.nn.m0m() != 1) {
                this.mn0.add(this.m);
            }
        }
    }

    @Override // com.thinkup.basead.ui.BaseSdkSplashTUView
    public final void n() {
        super.n();
        FrameLayout frameLayout = (FrameLayout) findViewById(o0o.o(getContext(), "myoffer_splash_ad_content_image_area", "id"));
        RoundImageView roundImageView = (RoundImageView) findViewById(o0o.o(getContext(), "myoffer_splash_bg", "id"));
        frameLayout.removeAllViews();
        WrapRoundImageView wrapRoundImageView = new WrapRoundImageView(getContext());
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
        com.thinkup.core.common.res.m.o(getContext()).o(new oo(1, this.moo.on0()), getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels, new m.o() { // from class: com.thinkup.basead.ui.AsseblemSplashTUView.4
            final /* synthetic */ WrapRoundImageView m;
            final /* synthetic */ RoundImageView n;
            final /* synthetic */ FrameLayout o;

            /* renamed from: com.thinkup.basead.ui.AsseblemSplashTUView$4$1 */
            public class AnonymousClass1 implements Runnable {
                final /* synthetic */ Bitmap o;

                public AnonymousClass1(Bitmap bitmap2) {
                    bitmap = bitmap2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                    wrapRoundImageView.setBitmapAndResize(bitmap, frameLayout.getWidth(), frameLayout.getHeight());
                    wrapRoundImageView.setVisibility(0);
                }
            }

            /* renamed from: com.thinkup.basead.ui.AsseblemSplashTUView$4$2 */
            public class AnonymousClass2 implements m0.o {
                public AnonymousClass2() {
                }

                @Override // com.thinkup.core.common.ooo.m0.o
                public final void o() {
                }

                @Override // com.thinkup.core.common.ooo.m0.o
                public final void o(Bitmap bitmap2) {
                    roundImageView.setImageBitmap(bitmap2);
                }
            }

            public AnonymousClass4(FrameLayout frameLayout2, WrapRoundImageView wrapRoundImageView2, RoundImageView roundImageView2) {
                frameLayout = frameLayout2;
                wrapRoundImageView = wrapRoundImageView2;
                roundImageView = roundImageView2;
            }

            @Override // com.thinkup.core.common.res.m.o
            public final void onFail(String str, String str2) {
            }

            @Override // com.thinkup.core.common.res.m.o
            public final void onSuccess(String str, Bitmap bitmap2) {
                if (TextUtils.equals(str, AsseblemSplashTUView.this.moo.on0())) {
                    frameLayout.post(new Runnable() { // from class: com.thinkup.basead.ui.AsseblemSplashTUView.4.1
                        final /* synthetic */ Bitmap o;

                        public AnonymousClass1(Bitmap bitmap22) {
                            bitmap = bitmap22;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                            wrapRoundImageView.setBitmapAndResize(bitmap, frameLayout.getWidth(), frameLayout.getHeight());
                            wrapRoundImageView.setVisibility(0);
                        }
                    });
                    m0.o(AsseblemSplashTUView.this.getContext(), bitmap22, new m0.o() { // from class: com.thinkup.basead.ui.AsseblemSplashTUView.4.2
                        public AnonymousClass2() {
                        }

                        @Override // com.thinkup.core.common.ooo.m0.o
                        public final void o() {
                        }

                        @Override // com.thinkup.core.common.ooo.m0.o
                        public final void o(Bitmap bitmap22) {
                            roundImageView.setImageBitmap(bitmap22);
                        }
                    });
                }
            }
        });
        if (this.mo0.nn.m0m() != 1) {
            this.mn0.add(wrapRoundImageView2);
        }
    }

    @Override // com.thinkup.basead.ui.BaseSdkSplashTUView
    public void o0() {
        super.o(this.mo0.nn.no0() < 0 ? 100 : this.mo0.nn.no0(), new Runnable() { // from class: com.thinkup.basead.ui.AsseblemSplashTUView.5
            public AnonymousClass5() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                AsseblemSplashTUView asseblemSplashTUView = AsseblemSplashTUView.this;
                if (asseblemSplashTUView.o0n == null) {
                    return;
                }
                asseblemSplashTUView.n0m();
            }
        });
    }

    public AsseblemSplashTUView(Context context, oom oomVar, ooo oooVar, com.thinkup.basead.on.o oVar) {
        super(context, oomVar, oooVar, oVar);
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final void o() {
        View viewInflate = this.mo0.nn.omn() == 2 ? LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_splash_ad_layout_asseblem_vertical_land", "layout"), this) : LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_splash_ad_layout_asseblem_vertical_port", "layout"), this);
        m0();
        o0 o0Var = this.om0;
        if (o0Var != null) {
            o0Var.o(-102).o(new com.thinkup.basead.ui.o0.o() { // from class: com.thinkup.basead.ui.AsseblemSplashTUView.1
                public AnonymousClass1() {
                }

                @Override // com.thinkup.basead.ui.o0.o
                public final void o(int i, int i2) {
                    AsseblemSplashTUView.this.o(i, i2);
                }
            }).o(getContext(), viewInflate);
        }
    }
}
