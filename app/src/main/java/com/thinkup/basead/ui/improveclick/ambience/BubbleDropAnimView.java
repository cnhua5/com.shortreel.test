package com.thinkup.basead.ui.improveclick.ambience;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.animation.LinearInterpolator;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.thinkup.basead.ui.improveclick.ambience.BubbleDropChildView;
import com.thinkup.basead.ui.improveclick.m;
import com.thinkup.core.common.o.m;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.ooo.on;

/* loaded from: classes7.dex */
public class BubbleDropAnimView extends BaseAmbienceView {
    boolean m;
    private int m0;
    private boolean mo;
    boolean n;
    private final int o0;
    private ObjectAnimator om;
    private Bitmap on;
    private BubbleDropChildView oo;

    public BubbleDropAnimView(Context context) {
        super(context);
        this.o0 = 4000;
        this.m = false;
        this.n = false;
        this.mo = false;
    }

    @Override // com.thinkup.basead.ui.improveclick.ambience.BaseAmbienceView
    public void initSetting(oom oomVar, m.o oVar) {
        this.o = oVar;
    }

    @Override // com.thinkup.basead.ui.improveclick.ambience.BaseAmbienceView
    public void initView() {
        RelativeLayout.LayoutParams layoutParams;
        BubbleDropChildView bubbleDropChildView = new BubbleDropChildView(getContext());
        this.oo = bubbleDropChildView;
        bubbleDropChildView.initSetting(new BubbleDropChildView.o() { // from class: com.thinkup.basead.ui.improveclick.ambience.BubbleDropAnimView.1
            @Override // com.thinkup.basead.ui.improveclick.ambience.BubbleDropChildView.o
            public final void o() {
                m.o oVar = BubbleDropAnimView.this.o;
                if (oVar != null) {
                    oVar.o(17, 49);
                }
            }
        });
        Bitmap bitmapN = on.o().n(m.o0.m);
        this.on = bitmapN;
        if (bitmapN == null || bitmapN.isRecycled()) {
            release();
            return;
        }
        if (o0o.n(getContext())) {
            layoutParams = new RelativeLayout.LayoutParams(getContext().getResources().getDisplayMetrics().heightPixels, -1);
            layoutParams.addRule(13);
        } else {
            layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        }
        addView(this.oo, layoutParams);
        this.oo.post(new Runnable() { // from class: com.thinkup.basead.ui.improveclick.ambience.BubbleDropAnimView.2
            @Override // java.lang.Runnable
            public final void run() {
                BubbleDropAnimView bubbleDropAnimView = BubbleDropAnimView.this;
                bubbleDropAnimView.m0 = bubbleDropAnimView.oo.getMeasuredHeight();
                BubbleDropAnimView.this.m();
            }
        });
    }

    @Override // com.thinkup.basead.ui.improveclick.ambience.BaseAmbienceView
    public void onPause() {
        ObjectAnimator objectAnimator = this.om;
        if (objectAnimator != null) {
            objectAnimator.pause();
        }
    }

    @Override // com.thinkup.basead.ui.improveclick.ambience.BaseAmbienceView
    public void onResume() {
        ObjectAnimator objectAnimator = this.om;
        if (objectAnimator != null) {
            if (objectAnimator.isPaused()) {
                this.om.resume();
            } else {
                m();
            }
        }
    }

    @Override // com.thinkup.basead.ui.improveclick.ambience.BaseAmbienceView
    public void release() {
        if (this.mo) {
            return;
        }
        BubbleDropChildView bubbleDropChildView = this.oo;
        if (bubbleDropChildView != null) {
            bubbleDropChildView.release();
        }
        o();
        this.mo = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        BubbleDropChildView bubbleDropChildView = this.oo;
        if (bubbleDropChildView == null) {
            return;
        }
        if (this.om == null && !this.n) {
            bubbleDropChildView.setVisibility(0);
            this.oo.initRedPacketList(this.on);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.oo, "translationY", -r1, this.m0);
            this.om = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setRepeatCount(0);
            this.om.setDuration(4000L);
            this.om.setInterpolator(new LinearInterpolator());
            this.om.addListener(new Animator.AnimatorListener() { // from class: com.thinkup.basead.ui.improveclick.ambience.BubbleDropAnimView.3
                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(@NonNull Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(@NonNull Animator animator) {
                    BubbleDropAnimView.this.n = true;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(@NonNull Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(@NonNull Animator animator) {
                }
            });
        }
        ObjectAnimator objectAnimator = this.om;
        if (objectAnimator != null && !objectAnimator.isStarted() && !this.n) {
            this.oo.setTranslationY(-this.m0);
            this.om.start();
        }
        this.m = true;
        this.mo = false;
    }

    private void o() {
        BubbleDropChildView bubbleDropChildView = this.oo;
        if (bubbleDropChildView != null) {
            bubbleDropChildView.setTranslationY(-this.m0);
        }
        ObjectAnimator objectAnimator = this.om;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            this.om.cancel();
            this.om = null;
        }
        this.m = false;
    }

    public BubbleDropAnimView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o0 = 4000;
        this.m = false;
        this.n = false;
        this.mo = false;
    }

    public BubbleDropAnimView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o0 = 4000;
        this.m = false;
        this.n = false;
        this.mo = false;
    }
}
