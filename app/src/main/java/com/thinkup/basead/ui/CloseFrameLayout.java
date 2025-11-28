package com.thinkup.basead.ui;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import com.thinkup.core.common.ooo.mon;

/* loaded from: classes7.dex */
public class CloseFrameLayout extends FrameLayout implements m {
    private static final String o = "CloseFrameLayout";
    private float m;
    private Rect n;
    private float o0;

    public CloseFrameLayout(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m = 1.0f;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float f = this.m;
        if (f > 1.0f) {
            mon.o(this, f);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action;
        Rect rect;
        if (this.m >= 1.0f || (!((action = motionEvent.getAction()) == 0 || action == 5) || (rect = this.n) == null || rect.contains(getLeft() + ((int) motionEvent.getX()), getTop() + ((int) motionEvent.getY())))) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // com.thinkup.basead.ui.m
    public void setClickAreaScaleFactor(float f) {
        this.m = f;
        if (f <= 0.0f) {
            this.m = 1.0f;
        }
        float f2 = this.m;
        if (f2 < 1.0f) {
            post(new Runnable() { // from class: com.thinkup.basead.ui.CloseFrameLayout.1
                @Override // java.lang.Runnable
                public final void run() {
                    CloseFrameLayout.this.n = new Rect();
                    CloseFrameLayout closeFrameLayout = CloseFrameLayout.this;
                    closeFrameLayout.getHitRect(closeFrameLayout.n);
                    int iWidth = ((int) (CloseFrameLayout.this.n.width() * (CloseFrameLayout.this.m - 1.0f))) / 2;
                    int iHeight = ((int) (CloseFrameLayout.this.n.height() * (CloseFrameLayout.this.m - 1.0f))) / 2;
                    CloseFrameLayout.this.n.top -= iHeight;
                    CloseFrameLayout.this.n.bottom += iHeight;
                    CloseFrameLayout.this.n.left -= iWidth;
                    CloseFrameLayout.this.n.right += iWidth;
                }
            });
        } else if (f2 > 1.0f) {
            mon.o(this, f2);
        }
    }

    @Override // com.thinkup.basead.ui.m
    public void setClickViewAlpha(double d) {
        if (this.o0 < 1.0f && d >= AudioStats.AUDIO_AMPLITUDE_NONE && d <= 1.0d) {
            float f = (float) d;
            try {
                this.o0 = f;
                setAlpha(f);
            } catch (Throwable unused) {
            }
        }
    }
}
