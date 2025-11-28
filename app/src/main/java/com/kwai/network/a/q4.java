package com.kwai.network.a;

import android.view.MotionEvent;
import com.kwai.network.feature.reward.kwai.KwaiRewardFragment;
import com.kwai.network.feature.reward.kwai.view.AdGestureLayout;
import com.kwai.network.feature.reward.model.UserAdDataCenter;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes6.dex */
public final class q4 extends d5 {
    public final /* synthetic */ KwaiRewardFragment a;

    public q4(KwaiRewardFragment kwaiRewardFragment) {
        this.a = kwaiRewardFragment;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(@Nullable MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(@Nullable MotionEvent motionEvent) {
        Number scale;
        Number scale2 = -1;
        AdGestureLayout adGestureLayout = this.a.f13224O0O0oO0O0o;
        if (adGestureLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGestureLayout");
        }
        if (adGestureLayout != null && motionEvent != null) {
            int width = adGestureLayout.getWidth();
            int height = adGestureLayout.getHeight();
            if (width > 0 && height > 0) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float f = 0;
                if (x >= f && y >= f && x <= width && y <= height) {
                    try {
                        scale = BigDecimal.valueOf(((int) x) / width).setScale(3, RoundingMode.HALF_UP);
                    } catch (Throwable unused) {
                        scale = scale2;
                    }
                    try {
                        scale2 = BigDecimal.valueOf(((int) y) / height).setScale(3, RoundingMode.HALF_UP);
                    } catch (Throwable unused2) {
                    }
                    double[] dArr = {scale.doubleValue(), scale2.doubleValue()};
                    UserAdDataCenter.ClickInfo clickInfo = new UserAdDataCenter.ClickInfo();
                    clickInfo.setClickDurationMS(motionEvent.getEventTime() - motionEvent.getDownTime());
                    clickInfo.setPressure(motionEvent.getPressure());
                    clickInfo.setSize(motionEvent.getSize());
                    clickInfo.setClickPositionRatio(dArr);
                    UserAdDataCenter.m11882oOoOoOoO(clickInfo);
                }
            }
        }
        return super.onSingleTapUp(motionEvent);
    }
}
