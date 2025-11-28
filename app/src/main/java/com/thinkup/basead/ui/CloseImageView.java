package com.thinkup.basead.ui;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import com.thinkup.core.common.ooo.mon;

/* loaded from: classes7.dex */
public class CloseImageView extends ImageView implements m {
    private float m;
    private Rect n;
    private final String o;
    private float o0;

    public CloseImageView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o = getClass().getSimpleName();
        this.m = 1.0f;
    }

    @Override // android.view.View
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
            post(new Runnable() { // from class: com.thinkup.basead.ui.CloseImageView.1
                @Override // java.lang.Runnable
                public final void run() {
                    CloseImageView.this.n = new Rect();
                    CloseImageView closeImageView = CloseImageView.this;
                    closeImageView.getHitRect(closeImageView.n);
                    int iWidth = ((int) (CloseImageView.this.n.width() * (CloseImageView.this.m - 1.0f))) / 2;
                    int iHeight = ((int) (CloseImageView.this.n.height() * (CloseImageView.this.m - 1.0f))) / 2;
                    CloseImageView.this.n.top -= iHeight;
                    CloseImageView.this.n.bottom += iHeight;
                    CloseImageView.this.n.left -= iWidth;
                    CloseImageView.this.n.right += iWidth;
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
