package com.thinkup.basead.ui;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.thinkup.basead.m.oo;
import com.thinkup.basead.o0.on;
import com.thinkup.basead.ui.BaseShakeView;
import com.thinkup.basead.ui.om.o0;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.m0;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.res.m;
import com.thinkup.core.common.ui.component.RoundImageView;
import com.thinkup.expressad.foundation.m0.mn;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class SinglePictureBottomSlideSplashTUView extends BaseNewStyleSDKSplashTUView {
    ImageView m;
    final long m00;
    ValueAnimator m0m;
    ObjectAnimator m0o;
    SplashBottomShakeTextHintView n;
    private List<Integer> nmo;
    View o;
    TextView o0;
    TextView onn;

    /* renamed from: com.thinkup.basead.ui.SinglePictureBottomSlideSplashTUView$3, reason: invalid class name */
    public class AnonymousClass3 implements ValueAnimator.AnimatorUpdateListener {
        public AnonymousClass3() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            SinglePictureBottomSlideSplashTUView singlePictureBottomSlideSplashTUView = SinglePictureBottomSlideSplashTUView.this;
            if (singlePictureBottomSlideSplashTUView.m == null || iIntValue >= singlePictureBottomSlideSplashTUView.nmo.size()) {
                return;
            }
            SinglePictureBottomSlideSplashTUView singlePictureBottomSlideSplashTUView2 = SinglePictureBottomSlideSplashTUView.this;
            singlePictureBottomSlideSplashTUView2.m.setImageResource(((Integer) singlePictureBottomSlideSplashTUView2.nmo.get(iIntValue)).intValue());
        }
    }

    public SinglePictureBottomSlideSplashTUView(Context context) {
        super(context);
        this.m00 = 500L;
    }

    private void o0m() {
        View view = this.o;
        if (view != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 1.1f);
            this.m0o = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.m0o.setRepeatCount(-1);
            this.m0o.setRepeatMode(2);
        }
        if (this.m != null) {
            ArrayList arrayList = new ArrayList();
            this.nmo = arrayList;
            arrayList.add(Integer.valueOf(o0o.o(getContext(), "myoffer_slide_up_arrow_1", mn.n)));
            this.nmo.add(Integer.valueOf(o0o.o(getContext(), "myoffer_slide_up_arrow_2", mn.n)));
            this.nmo.add(Integer.valueOf(o0o.o(getContext(), "myoffer_slide_up_arrow_3", mn.n)));
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, this.nmo.size());
            this.m0m = valueAnimatorOfInt;
            valueAnimatorOfInt.setDuration(700L);
            this.m0m.setRepeatCount(-1);
            this.m0m.addUpdateListener(new AnonymousClass3());
        }
    }

    private void o0n() {
        ObjectAnimator objectAnimator = this.m0o;
        if (objectAnimator != null) {
            objectAnimator.start();
        }
        ValueAnimator valueAnimator = this.m0m;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }

    private void oo0() {
        ObjectAnimator objectAnimator = this.m0o;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ValueAnimator valueAnimator = this.m0m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    private void ooo() {
        ObjectAnimator objectAnimator = this.m0o;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            this.m0o.cancel();
        }
        ValueAnimator valueAnimator = this.m0m;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.m0m.cancel();
        }
    }

    @Override // com.thinkup.basead.ui.BaseSdkSplashTUView, com.thinkup.basead.ui.BaseSplashTUView, com.thinkup.basead.ui.BaseTUView
    public final void a_(int i) {
        super.a_(i);
        if (i != 110) {
            if (i == 111) {
                ObjectAnimator objectAnimator = this.m0o;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                }
                ValueAnimator valueAnimator = this.m0m;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    return;
                }
                return;
            }
            if (i != 114) {
                if (i != 115) {
                    return;
                }
                ObjectAnimator objectAnimator2 = this.m0o;
                if (objectAnimator2 != null) {
                    objectAnimator2.removeAllListeners();
                    this.m0o.cancel();
                }
                ValueAnimator valueAnimator2 = this.m0m;
                if (valueAnimator2 != null) {
                    valueAnimator2.removeAllListeners();
                    this.m0m.cancel();
                    return;
                }
                return;
            }
        }
        ObjectAnimator objectAnimator3 = this.m0o;
        if (objectAnimator3 != null) {
            objectAnimator3.start();
        }
        ValueAnimator valueAnimator3 = this.m0m;
        if (valueAnimator3 != null) {
            valueAnimator3.start();
        }
    }

    @Override // com.thinkup.basead.ui.BaseSdkSplashTUView
    public final void m() {
        View viewFindViewById = findViewById(o0o.o(getContext(), "myoffer_splash_ad_bottom_container", "id"));
        this.mnn = viewFindViewById;
        this.mn0.add(viewFindViewById);
        this.o = findViewById(o0o.o(getContext(), "myoffer_splash_ad_bottom_bg", "id"));
        this.m = (ImageView) findViewById(o0o.o(getContext(), "myoffer_splash_ad_bottom_slide_icon", "id"));
        this.n = (SplashBottomShakeTextHintView) findViewById(o0o.o(getContext(), "myoffer_splash_cta_shake", "id"));
        this.o0 = (TextView) findViewById(o0o.o(getContext(), "myoffer_splash_ad_bottom_slide_hint", "id"));
        this.onn = (TextView) findViewById(o0o.o(getContext(), "myoffer_splash_ad_bottom_slide_title", "id"));
        if (noo()) {
            if (this.n != null) {
                this.m.setVisibility(8);
                this.o0.setVisibility(8);
                this.onn.setText(oo.o(getContext(), this.moo.moo()));
                this.n.setVisibility(0);
                this.n.setShakeSetting(this.mo0.nn, this.moo.moo());
                this.n.setOnShakeListener(new BaseShakeView.o() { // from class: com.thinkup.basead.ui.SinglePictureBottomSlideSplashTUView.2
                    @Override // com.thinkup.basead.ui.BaseShakeView.o
                    public final boolean o() {
                        if (!SinglePictureBottomSlideSplashTUView.this.o0o()) {
                            return false;
                        }
                        SinglePictureBottomSlideSplashTUView.this.o(4, 5);
                        return true;
                    }
                }, this.mo0.nn);
                return;
            }
            return;
        }
        View view = this.o;
        if (view != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 1.1f);
            this.m0o = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.m0o.setRepeatCount(-1);
            this.m0o.setRepeatMode(2);
        }
        if (this.m != null) {
            ArrayList arrayList = new ArrayList();
            this.nmo = arrayList;
            arrayList.add(Integer.valueOf(o0o.o(getContext(), "myoffer_slide_up_arrow_1", mn.n)));
            this.nmo.add(Integer.valueOf(o0o.o(getContext(), "myoffer_slide_up_arrow_2", mn.n)));
            this.nmo.add(Integer.valueOf(o0o.o(getContext(), "myoffer_slide_up_arrow_3", mn.n)));
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, this.nmo.size());
            this.m0m = valueAnimatorOfInt;
            valueAnimatorOfInt.setDuration(700L);
            this.m0m.setRepeatCount(-1);
            this.m0m.addUpdateListener(new AnonymousClass3());
        }
    }

    @Override // com.thinkup.basead.ui.BaseSdkSplashTUView
    public final void n() {
        super.n();
        com.thinkup.core.common.res.m.o(getContext()).o(new com.thinkup.core.common.res.oo(1, this.moo.on0()), getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels, new m.o() { // from class: com.thinkup.basead.ui.SinglePictureBottomSlideSplashTUView.4
            @Override // com.thinkup.core.common.res.m.o
            public final void onFail(String str, String str2) {
            }

            @Override // com.thinkup.core.common.res.m.o
            public final void onSuccess(String str, final Bitmap bitmap) {
                if (TextUtils.equals(str, SinglePictureBottomSlideSplashTUView.this.moo.on0())) {
                    SinglePictureBottomSlideSplashTUView singlePictureBottomSlideSplashTUView = SinglePictureBottomSlideSplashTUView.this;
                    final WrapRoundImageView wrapRoundImageView = (WrapRoundImageView) singlePictureBottomSlideSplashTUView.findViewById(o0o.o(singlePictureBottomSlideSplashTUView.getContext(), "myoffer_splash_ad_content_image_area", "id"));
                    SinglePictureBottomSlideSplashTUView singlePictureBottomSlideSplashTUView2 = SinglePictureBottomSlideSplashTUView.this;
                    final RoundImageView roundImageView = (RoundImageView) singlePictureBottomSlideSplashTUView2.findViewById(o0o.o(singlePictureBottomSlideSplashTUView2.getContext(), "myoffer_splash_bg", "id"));
                    wrapRoundImageView.setVisibility(0);
                    if (SinglePictureBottomSlideSplashTUView.this.mo0.nn.oo0() == 2) {
                        wrapRoundImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                        wrapRoundImageView.setImageBitmap(bitmap);
                    } else {
                        wrapRoundImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        wrapRoundImageView.post(new Runnable() { // from class: com.thinkup.basead.ui.SinglePictureBottomSlideSplashTUView.4.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                wrapRoundImageView.setBitmapAndResize(bitmap, SinglePictureBottomSlideSplashTUView.this.getWidth(), SinglePictureBottomSlideSplashTUView.this.getHeight());
                            }
                        });
                    }
                    if (roundImageView != null) {
                        m0.o(SinglePictureBottomSlideSplashTUView.this.getContext(), bitmap, new m0.o() { // from class: com.thinkup.basead.ui.SinglePictureBottomSlideSplashTUView.4.2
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
        });
    }

    @Override // com.thinkup.basead.ui.BaseSdkSplashTUView
    public final void o0() {
        o(this.mo0.nn.no0() < 0 ? 100 : this.mo0.nn.no0(), new Runnable() { // from class: com.thinkup.basead.ui.SinglePictureBottomSlideSplashTUView.5
            @Override // java.lang.Runnable
            public final void run() {
                SinglePictureBottomSlideSplashTUView singlePictureBottomSlideSplashTUView = SinglePictureBottomSlideSplashTUView.this;
                if (singlePictureBottomSlideSplashTUView.o0n == null) {
                    return;
                }
                int width = singlePictureBottomSlideSplashTUView.getWidth();
                int height = SinglePictureBottomSlideSplashTUView.this.getHeight();
                int i = (int) (SinglePictureBottomSlideSplashTUView.this.getResources().getDisplayMetrics().heightPixels * 0.5d);
                if (width < ((int) (SinglePictureBottomSlideSplashTUView.this.getResources().getDisplayMetrics().widthPixels * 0.5d))) {
                    SinglePictureBottomSlideSplashTUView.this.o(on.o(on.mn, "Splash display width is less than 50% of screen width!"));
                    Log.e(mo.o0n, "Splash display width is less than 50% of screen width!");
                } else if (height >= i) {
                    SinglePictureBottomSlideSplashTUView.this.n0m();
                } else {
                    SinglePictureBottomSlideSplashTUView.this.o(on.o(on.mn, "Splash display height is less than 50% of screen height!"));
                    Log.e(mo.o0n, "Splash display height is less than 50% of screen height!");
                }
            }
        });
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final void o() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_splash_ad_layout_single_bottom_slide", "layout"), this);
        m0();
        o0 o0Var = this.om0;
        if (o0Var != null) {
            o0Var.o(-102).o(new com.thinkup.basead.ui.o0.o() { // from class: com.thinkup.basead.ui.SinglePictureBottomSlideSplashTUView.1
                @Override // com.thinkup.basead.ui.o0.o
                public final void o(int i, int i2) {
                    SinglePictureBottomSlideSplashTUView.this.o(i, i2);
                }
            }).o(getContext(), viewInflate);
        }
    }

    public SinglePictureBottomSlideSplashTUView(Context context, oom oomVar, ooo oooVar, com.thinkup.basead.on.o oVar) {
        super(context, oomVar, oooVar, oVar);
        this.m00 = 500L;
    }
}
