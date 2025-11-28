package com.zhpan.indicator.drawer;

import android.graphics.Canvas;
import com.zhpan.indicator.drawer.BaseDrawer;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/zhpan/indicator/drawer/IDrawer;", "", "", "widthMeasureSpec", "heightMeasureSpec", "Lcom/zhpan/indicator/drawer/BaseDrawer$MeasureResult;", "Lcom/zhpan/indicator/drawer/BaseDrawer;", "onMeasure", "(II)Lcom/zhpan/indicator/drawer/BaseDrawer$MeasureResult;", "Landroid/graphics/Canvas;", "canvas", "", "oOooOęoOooOၑę", "(Landroid/graphics/Canvas;)V", "indicator_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public interface IDrawer {
    /* renamed from: oOooOęoOooOၑę */
    void mo13648oOooOoOooO(Canvas canvas);

    BaseDrawer.MeasureResult onMeasure(int widthMeasureSpec, int heightMeasureSpec);
}
