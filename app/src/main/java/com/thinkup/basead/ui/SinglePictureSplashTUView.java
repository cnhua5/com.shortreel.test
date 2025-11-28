package com.thinkup.basead.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.thinkup.basead.m.oo;
import com.thinkup.basead.o0.on;
import com.thinkup.basead.ui.component.CTAButtonLayout;
import com.thinkup.basead.ui.om.o0;
import com.thinkup.core.api.TUSDKGlobalSetting;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.m0;
import com.thinkup.core.common.ooo.mon;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.res.m;
import com.thinkup.core.common.ui.component.RoundImageView;

/* loaded from: classes7.dex */
public class SinglePictureSplashTUView extends BaseSdkSplashTUView {

    /* renamed from: com.thinkup.basead.ui.SinglePictureSplashTUView$1 */
    public class AnonymousClass1 implements com.thinkup.basead.ui.o0.o {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.basead.ui.o0.o
        public final void o(int i, int i2) {
            SinglePictureSplashTUView.this.o(i, i2);
        }
    }

    /* renamed from: com.thinkup.basead.ui.SinglePictureSplashTUView$2 */
    public class AnonymousClass2 implements m.o {

        /* renamed from: com.thinkup.basead.ui.SinglePictureSplashTUView$2$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ Bitmap m;
            final /* synthetic */ WrapRoundImageView o;

            public AnonymousClass1(WrapRoundImageView wrapRoundImageView, Bitmap bitmap) {
                wrapRoundImageView = wrapRoundImageView;
                bitmap = bitmap;
            }

            @Override // java.lang.Runnable
            public final void run() {
                wrapRoundImageView.setBitmapAndResize(bitmap, SinglePictureSplashTUView.this.getWidth(), SinglePictureSplashTUView.this.getHeight());
            }
        }

        /* renamed from: com.thinkup.basead.ui.SinglePictureSplashTUView$2$2 */
        public class C05042 implements m0.o {
            final /* synthetic */ RoundImageView o;

            public C05042(RoundImageView roundImageView) {
                roundImageView = roundImageView;
            }

            @Override // com.thinkup.core.common.ooo.m0.o
            public final void o() {
            }

            @Override // com.thinkup.core.common.ooo.m0.o
            public final void o(Bitmap bitmap) {
                roundImageView.setVisibility(0);
                roundImageView.setImageBitmap(bitmap);
            }
        }

        public AnonymousClass2() {
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onFail(String str, String str2) {
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onSuccess(String str, Bitmap bitmap) {
            if (TextUtils.equals(str, SinglePictureSplashTUView.this.moo.on0())) {
                SinglePictureSplashTUView singlePictureSplashTUView = SinglePictureSplashTUView.this;
                WrapRoundImageView wrapRoundImageView = (WrapRoundImageView) singlePictureSplashTUView.findViewById(o0o.o(singlePictureSplashTUView.getContext(), "myoffer_splash_ad_content_image_area", "id"));
                SinglePictureSplashTUView singlePictureSplashTUView2 = SinglePictureSplashTUView.this;
                RoundImageView roundImageView = (RoundImageView) singlePictureSplashTUView2.findViewById(o0o.o(singlePictureSplashTUView2.getContext(), "myoffer_splash_bg", "id"));
                wrapRoundImageView.setVisibility(0);
                if (SinglePictureSplashTUView.this.mo0.nn.oo0() == 2) {
                    wrapRoundImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    wrapRoundImageView.setImageBitmap(bitmap);
                } else {
                    wrapRoundImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    wrapRoundImageView.post(new Runnable() { // from class: com.thinkup.basead.ui.SinglePictureSplashTUView.2.1
                        final /* synthetic */ Bitmap m;
                        final /* synthetic */ WrapRoundImageView o;

                        public AnonymousClass1(WrapRoundImageView wrapRoundImageView2, Bitmap bitmap2) {
                            wrapRoundImageView = wrapRoundImageView2;
                            bitmap = bitmap2;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            wrapRoundImageView.setBitmapAndResize(bitmap, SinglePictureSplashTUView.this.getWidth(), SinglePictureSplashTUView.this.getHeight());
                        }
                    });
                }
                if (roundImageView != null) {
                    m0.o(SinglePictureSplashTUView.this.getContext(), bitmap2, new m0.o() { // from class: com.thinkup.basead.ui.SinglePictureSplashTUView.2.2
                        final /* synthetic */ RoundImageView o;

                        public C05042(RoundImageView roundImageView2) {
                            roundImageView = roundImageView2;
                        }

                        @Override // com.thinkup.core.common.ooo.m0.o
                        public final void o() {
                        }

                        @Override // com.thinkup.core.common.ooo.m0.o
                        public final void o(Bitmap bitmap2) {
                            roundImageView.setVisibility(0);
                            roundImageView.setImageBitmap(bitmap2);
                        }
                    });
                }
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.SinglePictureSplashTUView$3 */
    public class AnonymousClass3 implements Runnable {
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            SinglePictureSplashTUView singlePictureSplashTUView = SinglePictureSplashTUView.this;
            if (singlePictureSplashTUView.o0n == null) {
                return;
            }
            int width = singlePictureSplashTUView.getWidth();
            int height = SinglePictureSplashTUView.this.getHeight();
            int i = (int) (SinglePictureSplashTUView.this.getResources().getDisplayMetrics().heightPixels * 0.5d);
            if (width < ((int) (SinglePictureSplashTUView.this.getResources().getDisplayMetrics().widthPixels * 0.5d))) {
                SinglePictureSplashTUView.this.o(on.o(on.mn, "Splash display width is less than 50% of screen width!"));
                Log.e(mo.o0n, "Splash display width is less than 50% of screen width!");
            } else if (height >= i) {
                SinglePictureSplashTUView.super.n0m();
            } else {
                SinglePictureSplashTUView.this.o(on.o(on.mn, "Splash display height is less than 50% of screen height!"));
                Log.e(mo.o0n, "Splash display height is less than 50% of screen height!");
            }
        }
    }

    public SinglePictureSplashTUView(Context context) {
        super(context);
    }

    @Override // com.thinkup.basead.ui.BaseSdkSplashTUView
    public final void m() {
        View view;
        this.mnn = findViewById(o0o.o(getContext(), "myoffer_splash_ad_cta_layout", "id"));
        if (this.moo.m() == 4) {
            try {
                View directlySplashCTAButton = TUSDKGlobalSetting.getDirectlySplashCTAButton();
                if (directlySplashCTAButton != null) {
                    try {
                        int iIndexOfChild = indexOfChild(this.mnn);
                        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mnn.getLayoutParams();
                        this.mnn.setVisibility(8);
                        this.mnn = directlySplashCTAButton;
                        if (directlySplashCTAButton.getLayoutParams() != null && (directlySplashCTAButton.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
                            layoutParams = (RelativeLayout.LayoutParams) directlySplashCTAButton.getLayoutParams();
                        }
                        mon.o(directlySplashCTAButton);
                        addView(directlySplashCTAButton, iIndexOfChild, layoutParams);
                        if (o0n.m().m00()) {
                            Log.d(this.m0n, "DIRECTLY Splash View replace cta success");
                        }
                    } catch (Throwable unused) {
                        Log.w(this.m0n, "DIRECTLY Splash View replace cta fail");
                        this.mnn = findViewById(o0o.o(getContext(), "myoffer_splash_ad_cta_layout", "id"));
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        oom oomVar = this.mo0;
        if (oomVar.nn == null || (view = this.mnn) == null) {
            return;
        }
        if (view instanceof CTAButtonLayout) {
            ((CTAButtonLayout) view).initSetting(this.moo, oomVar, false, null);
        } else if (view instanceof TextView) {
            if (TextUtils.isEmpty(this.moo.onm())) {
                ((TextView) this.mnn).setText(oo.o(getContext(), this.moo));
            } else {
                ((TextView) this.mnn).setText(this.moo.onm());
            }
        }
        if (this.mo0.nn.m0m() == 0 || noo()) {
            this.mnn.setVisibility(8);
        } else {
            this.mn0.add(this.mnn);
        }
    }

    @Override // com.thinkup.basead.ui.BaseSdkSplashTUView
    public final void n() {
        super.n();
        com.thinkup.core.common.res.m.o(getContext()).o(new com.thinkup.core.common.res.oo(1, this.moo.on0()), getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels, new m.o() { // from class: com.thinkup.basead.ui.SinglePictureSplashTUView.2

            /* renamed from: com.thinkup.basead.ui.SinglePictureSplashTUView$2$1 */
            public class AnonymousClass1 implements Runnable {
                final /* synthetic */ Bitmap m;
                final /* synthetic */ WrapRoundImageView o;

                public AnonymousClass1(WrapRoundImageView wrapRoundImageView2, Bitmap bitmap2) {
                    wrapRoundImageView = wrapRoundImageView2;
                    bitmap = bitmap2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    wrapRoundImageView.setBitmapAndResize(bitmap, SinglePictureSplashTUView.this.getWidth(), SinglePictureSplashTUView.this.getHeight());
                }
            }

            /* renamed from: com.thinkup.basead.ui.SinglePictureSplashTUView$2$2 */
            public class C05042 implements m0.o {
                final /* synthetic */ RoundImageView o;

                public C05042(RoundImageView roundImageView2) {
                    roundImageView = roundImageView2;
                }

                @Override // com.thinkup.core.common.ooo.m0.o
                public final void o() {
                }

                @Override // com.thinkup.core.common.ooo.m0.o
                public final void o(Bitmap bitmap2) {
                    roundImageView.setVisibility(0);
                    roundImageView.setImageBitmap(bitmap2);
                }
            }

            public AnonymousClass2() {
            }

            @Override // com.thinkup.core.common.res.m.o
            public final void onFail(String str, String str2) {
            }

            @Override // com.thinkup.core.common.res.m.o
            public final void onSuccess(String str, Bitmap bitmap2) {
                if (TextUtils.equals(str, SinglePictureSplashTUView.this.moo.on0())) {
                    SinglePictureSplashTUView singlePictureSplashTUView = SinglePictureSplashTUView.this;
                    WrapRoundImageView wrapRoundImageView2 = (WrapRoundImageView) singlePictureSplashTUView.findViewById(o0o.o(singlePictureSplashTUView.getContext(), "myoffer_splash_ad_content_image_area", "id"));
                    SinglePictureSplashTUView singlePictureSplashTUView2 = SinglePictureSplashTUView.this;
                    RoundImageView roundImageView2 = (RoundImageView) singlePictureSplashTUView2.findViewById(o0o.o(singlePictureSplashTUView2.getContext(), "myoffer_splash_bg", "id"));
                    wrapRoundImageView2.setVisibility(0);
                    if (SinglePictureSplashTUView.this.mo0.nn.oo0() == 2) {
                        wrapRoundImageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
                        wrapRoundImageView2.setImageBitmap(bitmap2);
                    } else {
                        wrapRoundImageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        wrapRoundImageView2.post(new Runnable() { // from class: com.thinkup.basead.ui.SinglePictureSplashTUView.2.1
                            final /* synthetic */ Bitmap m;
                            final /* synthetic */ WrapRoundImageView o;

                            public AnonymousClass1(WrapRoundImageView wrapRoundImageView22, Bitmap bitmap22) {
                                wrapRoundImageView = wrapRoundImageView22;
                                bitmap = bitmap22;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                wrapRoundImageView.setBitmapAndResize(bitmap, SinglePictureSplashTUView.this.getWidth(), SinglePictureSplashTUView.this.getHeight());
                            }
                        });
                    }
                    if (roundImageView2 != null) {
                        m0.o(SinglePictureSplashTUView.this.getContext(), bitmap22, new m0.o() { // from class: com.thinkup.basead.ui.SinglePictureSplashTUView.2.2
                            final /* synthetic */ RoundImageView o;

                            public C05042(RoundImageView roundImageView22) {
                                roundImageView = roundImageView22;
                            }

                            @Override // com.thinkup.core.common.ooo.m0.o
                            public final void o() {
                            }

                            @Override // com.thinkup.core.common.ooo.m0.o
                            public final void o(Bitmap bitmap22) {
                                roundImageView.setVisibility(0);
                                roundImageView.setImageBitmap(bitmap22);
                            }
                        });
                    }
                }
            }
        });
    }

    @Override // com.thinkup.basead.ui.BaseSdkSplashTUView
    public final void o0() {
        super.o(this.mo0.nn.no0() < 0 ? 100 : this.mo0.nn.no0(), new Runnable() { // from class: com.thinkup.basead.ui.SinglePictureSplashTUView.3
            public AnonymousClass3() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                SinglePictureSplashTUView singlePictureSplashTUView = SinglePictureSplashTUView.this;
                if (singlePictureSplashTUView.o0n == null) {
                    return;
                }
                int width = singlePictureSplashTUView.getWidth();
                int height = SinglePictureSplashTUView.this.getHeight();
                int i = (int) (SinglePictureSplashTUView.this.getResources().getDisplayMetrics().heightPixels * 0.5d);
                if (width < ((int) (SinglePictureSplashTUView.this.getResources().getDisplayMetrics().widthPixels * 0.5d))) {
                    SinglePictureSplashTUView.this.o(on.o(on.mn, "Splash display width is less than 50% of screen width!"));
                    Log.e(mo.o0n, "Splash display width is less than 50% of screen width!");
                } else if (height >= i) {
                    SinglePictureSplashTUView.super.n0m();
                } else {
                    SinglePictureSplashTUView.this.o(on.o(on.mn, "Splash display height is less than 50% of screen height!"));
                    Log.e(mo.o0n, "Splash display height is less than 50% of screen height!");
                }
            }
        });
    }

    public SinglePictureSplashTUView(Context context, oom oomVar, ooo oooVar, com.thinkup.basead.on.o oVar) {
        super(context, oomVar, oooVar, oVar);
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final void o() {
        View viewInflate;
        if (this.mo0.nn.omn() == 2) {
            viewInflate = LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_splash_ad_layout_single_land", "layout"), this);
        } else {
            viewInflate = LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_splash_ad_layout_single_port", "layout"), this);
        }
        m0();
        o0 o0Var = this.om0;
        if (o0Var != null) {
            o0Var.o(-102).o(new com.thinkup.basead.ui.o0.o() { // from class: com.thinkup.basead.ui.SinglePictureSplashTUView.1
                public AnonymousClass1() {
                }

                @Override // com.thinkup.basead.ui.o0.o
                public final void o(int i, int i2) {
                    SinglePictureSplashTUView.this.o(i, i2);
                }
            }).o(getContext(), viewInflate);
        }
    }
}
