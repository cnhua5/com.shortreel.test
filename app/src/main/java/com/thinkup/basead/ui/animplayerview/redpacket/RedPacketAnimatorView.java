package com.thinkup.basead.ui.animplayerview.redpacket;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.thinkup.basead.ui.animplayerview.m;
import java.util.List;

/* loaded from: classes7.dex */
public class RedPacketAnimatorView extends FrameLayout implements Handler.Callback, m {
    private final int m;
    private int m0;
    private Handler mo;
    private RedPacketView n;
    private final int o;
    private ObjectAnimator o0;
    private boolean om;
    private boolean on;
    private Bitmap oo;

    public RedPacketAnimatorView(Context context) {
        this(context, null);
    }

    private void m() {
        RedPacketView redPacketView = this.n;
        if (redPacketView == null) {
            return;
        }
        redPacketView.setTranslationY(-this.m0);
        if (this.o0 == null) {
            this.n.setVisibility(0);
            this.n.initRedPacketList(this.oo);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.n, "translationY", -r3, this.m0);
            this.o0 = objectAnimatorOfFloat;
            objectAnimatorOfFloat.addListener(new com.thinkup.basead.ui.animplayerview.o() { // from class: com.thinkup.basead.ui.animplayerview.redpacket.RedPacketAnimatorView.1
                @Override // com.thinkup.basead.ui.animplayerview.o, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    if (RedPacketAnimatorView.this.mo != null) {
                        RedPacketAnimatorView.this.mo.removeMessages(100);
                        RedPacketAnimatorView.this.mo.sendEmptyMessageDelayed(100, 500L);
                    }
                }
            });
            this.o0.setRepeatCount(0);
            this.o0.setDuration(4000L);
            this.o0.setInterpolator(new LinearInterpolator());
        }
        ObjectAnimator objectAnimator = this.o0;
        if (objectAnimator != null && !objectAnimator.isStarted()) {
            this.o0.start();
        }
        this.om = true;
        this.on = false;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 100) {
            return false;
        }
        m();
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.m0 = getMeasuredHeight();
    }

    @Override // com.thinkup.basead.ui.animplayerview.m
    public void pause() {
        Handler handler = this.mo;
        if (handler != null) {
            handler.removeMessages(100);
        }
        ObjectAnimator objectAnimator = this.o0;
        if (objectAnimator != null) {
            objectAnimator.pause();
        }
    }

    public void release() {
        if (this.on) {
            return;
        }
        stop();
        RedPacketView redPacketView = this.n;
        if (redPacketView != null) {
            redPacketView.release();
        }
        this.on = true;
    }

    @Override // com.thinkup.basead.ui.animplayerview.m
    public void resume() {
        ObjectAnimator objectAnimator = this.o0;
        if (objectAnimator != null) {
            if (objectAnimator.isPaused()) {
                this.o0.resume();
            } else {
                m();
            }
        }
    }

    @Override // com.thinkup.basead.ui.animplayerview.m
    public void setBitmapResources(List<Bitmap> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.oo = list.get(0);
    }

    @Override // com.thinkup.basead.ui.animplayerview.m
    public void start() {
        if (this.om) {
            resume();
            return;
        }
        Handler handler = this.mo;
        if (handler != null) {
            handler.sendEmptyMessageDelayed(100, 500L);
        }
    }

    @Override // com.thinkup.basead.ui.animplayerview.m
    public void stop() {
        RedPacketView redPacketView = this.n;
        if (redPacketView != null) {
            redPacketView.setTranslationY(-this.m0);
        }
        ObjectAnimator objectAnimator = this.o0;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            this.o0.cancel();
            this.o0 = null;
        }
        Handler handler = this.mo;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.om = false;
    }

    public RedPacketAnimatorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private static ViewGroup.LayoutParams o() {
        return new ViewGroup.LayoutParams(-1, -1);
    }

    public RedPacketAnimatorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o = 4000;
        this.m = 100;
        this.om = false;
        this.on = false;
        this.mo = new Handler(Looper.getMainLooper(), this);
        setClipChildren(false);
        RedPacketView redPacketView = new RedPacketView(getContext());
        this.n = redPacketView;
        addView(redPacketView, new ViewGroup.LayoutParams(-1, -1));
        this.n.setVisibility(4);
    }
}
