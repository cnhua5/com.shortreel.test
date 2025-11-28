package com.thinkup.basead.ui.animplayerview.scale;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.thinkup.basead.ui.WrapRoundImageView;
import com.thinkup.basead.ui.animplayerview.m;
import com.thinkup.basead.ui.animplayerview.o;
import com.thinkup.core.common.ooo.m0;
import com.thinkup.core.common.ui.component.RoundImageView;
import java.util.List;

/* loaded from: classes7.dex */
public class AlbumScaleMainView extends FrameLayout implements Handler.Callback, m {
    public static final int MAIN_VIEW_INIT_HEIGHT = 42;
    public static final int MAIN_VIEW_INIT_WIDTH = 90;
    private final int m;
    private Handler m0;
    private long mo;
    private RoundImageView n;
    private final int o;
    private WrapRoundImageView o0;
    private AnimatorSet om;
    private AnimatorSet on;
    private AlbumScaleMainView oo;

    /* renamed from: com.thinkup.basead.ui.animplayerview.scale.AlbumScaleMainView$3, reason: invalid class name */
    public class AnonymousClass3 extends o {
        public AnonymousClass3() {
        }

        @Override // com.thinkup.basead.ui.animplayerview.o, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            AlbumScaleMainView.this.m0.sendEmptyMessageDelayed(100, 500L);
        }
    }

    /* renamed from: com.thinkup.basead.ui.animplayerview.scale.AlbumScaleMainView$4, reason: invalid class name */
    public class AnonymousClass4 extends o {
        public AnonymousClass4() {
        }

        @Override // com.thinkup.basead.ui.animplayerview.o, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (AlbumScaleMainView.this.m0 != null) {
                AlbumScaleMainView.this.m0.sendEmptyMessageDelayed(100, 500L);
            }
        }
    }

    public AlbumScaleMainView(Context context) {
        this(context, null);
    }

    public float getMainViewScale() {
        if (getLayoutParams() == null) {
            return 1.0f;
        }
        return Math.min(getContext().getResources().getDisplayMetrics().widthPixels, getContext().getResources().getDisplayMetrics().heightPixels) / Math.min(r0.width, r0.height);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        AlbumScaleMainView albumScaleMainView;
        if (message.what == 100 && (albumScaleMainView = this.oo) != null) {
            if (albumScaleMainView.getVisibility() != 0) {
                this.oo.setVisibility(0);
            }
            if (this.on == null) {
                this.on = new AnimatorSet();
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.oo, "scaleX", 1.0f, 1.3f);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.oo, "scaleY", 1.0f, 1.3f);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.oo, "alpha", 0.4f, 0.0f);
                this.on.setDuration(500L);
                this.on.setInterpolator(new LinearInterpolator());
                this.on.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
                this.on.addListener(new AnonymousClass4());
            }
            AnimatorSet animatorSet = this.on;
            if (animatorSet != null && !animatorSet.isStarted()) {
                this.on.start();
            }
        }
        return false;
    }

    public void initView(final Bitmap bitmap, boolean z) {
        m0.o(getContext(), bitmap, new m0.o() { // from class: com.thinkup.basead.ui.animplayerview.scale.AlbumScaleMainView.1
            @Override // com.thinkup.core.common.ooo.m0.o
            public final void o() {
            }

            @Override // com.thinkup.core.common.ooo.m0.o
            public final void o(Bitmap bitmap2) {
                AlbumScaleMainView.this.n.setImageBitmap(bitmap2);
            }
        });
        this.o0.post(new Runnable() { // from class: com.thinkup.basead.ui.animplayerview.scale.AlbumScaleMainView.2
            @Override // java.lang.Runnable
            public final void run() {
                AlbumScaleMainView.this.o0.setBitmapAndResize(bitmap, AlbumScaleMainView.this.getWidth(), AlbumScaleMainView.this.getHeight());
            }
        });
        if (z) {
            AlbumScaleMainView albumScaleMainView = new AlbumScaleMainView(getContext());
            this.oo = albumScaleMainView;
            albumScaleMainView.initView(bitmap, false);
            this.oo.setVisibility(4);
            addView(this.oo, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // com.thinkup.basead.ui.animplayerview.m
    public void pause() {
        AnimatorSet animatorSet = this.om;
        if (animatorSet != null) {
            animatorSet.pause();
        }
    }

    public void release() {
        stop();
        removeAllViews();
    }

    @Override // com.thinkup.basead.ui.animplayerview.m
    public void resume() {
        AnimatorSet animatorSet = this.om;
        if (animatorSet != null) {
            animatorSet.resume();
        }
    }

    @Override // com.thinkup.basead.ui.animplayerview.m
    public void setBitmapResources(List<Bitmap> list) {
    }

    public void setStartDelay(long j) {
        this.mo = j;
    }

    @Override // com.thinkup.basead.ui.animplayerview.m
    public void start() {
        float mainViewScale = getMainViewScale();
        if (mainViewScale != 1.0f) {
            if (this.om == null) {
                this.om = new AnimatorSet();
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "scaleX", 1.0f, mainViewScale);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "scaleY", 1.0f, mainViewScale);
                long j = this.mo;
                if (j > 0) {
                    this.om.setStartDelay(j);
                }
                this.om.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                this.om.setDuration(4000L);
                this.om.setInterpolator(new AccelerateDecelerateInterpolator());
                this.om.addListener(new AnonymousClass3());
            }
            this.om.start();
        }
    }

    @Override // com.thinkup.basead.ui.animplayerview.m
    public void stop() {
        AnimatorSet animatorSet = this.om;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.om.cancel();
            this.om = null;
        }
        AnimatorSet animatorSet2 = this.on;
        if (animatorSet2 != null) {
            animatorSet2.removeAllListeners();
            this.on.cancel();
            this.on = null;
        }
        Handler handler = this.m0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public AlbumScaleMainView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void m() {
        AlbumScaleMainView albumScaleMainView = this.oo;
        if (albumScaleMainView == null) {
            return;
        }
        if (albumScaleMainView.getVisibility() != 0) {
            this.oo.setVisibility(0);
        }
        if (this.on == null) {
            this.on = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.oo, "scaleX", 1.0f, 1.3f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.oo, "scaleY", 1.0f, 1.3f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.oo, "alpha", 0.4f, 0.0f);
            this.on.setDuration(500L);
            this.on.setInterpolator(new LinearInterpolator());
            this.on.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
            this.on.addListener(new AnonymousClass4());
        }
        AnimatorSet animatorSet = this.on;
        if (animatorSet == null || animatorSet.isStarted()) {
            return;
        }
        this.on.start();
    }

    private void o() {
        float mainViewScale = getMainViewScale();
        if (mainViewScale == 1.0f) {
            return;
        }
        if (this.om == null) {
            this.om = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "scaleX", 1.0f, mainViewScale);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "scaleY", 1.0f, mainViewScale);
            long j = this.mo;
            if (j > 0) {
                this.om.setStartDelay(j);
            }
            this.om.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            this.om.setDuration(4000L);
            this.om.setInterpolator(new AccelerateDecelerateInterpolator());
            this.om.addListener(new AnonymousClass3());
        }
        this.om.start();
    }

    public AlbumScaleMainView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o = 100;
        this.m = 500;
        this.n = new RoundImageView(context);
        this.o0 = new WrapRoundImageView(context);
        RoundImageView roundImageView = this.n;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
        roundImageView.setScaleType(scaleType);
        this.o0.setScaleType(scaleType);
        ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        addView(this.n, layoutParams);
        addView(this.o0, layoutParams2);
        this.m0 = new Handler(Looper.getMainLooper(), this);
    }
}
