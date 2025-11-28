package com.zhpan.indicator.drawer;

import android.graphics.Canvas;
import com.zhpan.indicator.option.IndicatorOptions;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/zhpan/indicator/drawer/DashDrawer;", "Lcom/zhpan/indicator/drawer/RectDrawer;", "Lcom/zhpan/indicator/option/IndicatorOptions;", "indicatorOptions", "<init>", "(Lcom/zhpan/indicator/option/IndicatorOptions;)V", "Landroid/graphics/Canvas;", "canvas", "", "rx", "ry", "", "O0oO0űO0oO0ƙű", "(Landroid/graphics/Canvas;FF)V", "indicator_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class DashDrawer extends RectDrawer {
    public DashDrawer(IndicatorOptions indicatorOptions) {
        super(indicatorOptions);
    }

    @Override // com.zhpan.indicator.drawer.RectDrawer
    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public void mo13649O0oO0O0oO0(Canvas canvas, float rx, float ry) {
        canvas.drawRect(getMRectF(), getMPaint());
    }
}
