package com.bytedance.sdk.shortplay.api.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.bytedance.sdk.shortplay.a.a.h;

/* loaded from: classes4.dex */
public class PSFrameLayout extends FrameLayout {

    @Nullable
    private h a;

    @Nullable
    private ViewPager2 b;
    private float c;
    private boolean d;

    @Nullable
    private RecyclerView.Adapter e;

    public PSFrameLayout(@NonNull Context context) {
        super(context);
    }

    public void attach(h hVar, ViewPager2 viewPager2) {
        this.a = hVar;
        this.b = viewPager2;
        this.e = viewPager2.getAdapter();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.a != null && this.b != null && this.e != null) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.c = motionEvent.getY();
            } else if (action == 1) {
                this.d = false;
            } else if (action == 2) {
                float y = motionEvent.getY() - this.c;
                if (!this.d && y > 0.0f && this.b.getCurrentItem() == 0) {
                    this.d = true;
                    this.a.onOverScroll(1);
                } else if (!this.d && y < 0.0f && this.b.getCurrentItem() == this.e.getItemCount() - 1) {
                    this.d = true;
                    this.a.onOverScroll(2);
                }
            }
        }
        return false;
    }

    public PSFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PSFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
