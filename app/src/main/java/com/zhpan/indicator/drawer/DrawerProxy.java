package com.zhpan.indicator.drawer;

import android.graphics.Canvas;
import com.zhpan.indicator.drawer.BaseDrawer;
import com.zhpan.indicator.option.IndicatorOptions;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0014\u001a\u00060\u0012R\u00020\u00132\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001b\u0010\u0005R\u0016\u0010\u001d\u001a\u00020\u00018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/zhpan/indicator/drawer/DrawerProxy;", "Lcom/zhpan/indicator/drawer/IDrawer;", "Lcom/zhpan/indicator/option/IndicatorOptions;", "indicatorOptions", "<init>", "(Lcom/zhpan/indicator/option/IndicatorOptions;)V", "", "changed", "", "left", "top", "right", "bottom", "", "oOoOŞoOoO๓Ş", "(ZIIII)V", "widthMeasureSpec", "heightMeasureSpec", "Lcom/zhpan/indicator/drawer/BaseDrawer$MeasureResult;", "Lcom/zhpan/indicator/drawer/BaseDrawer;", "onMeasure", "(II)Lcom/zhpan/indicator/drawer/BaseDrawer$MeasureResult;", "Landroid/graphics/Canvas;", "canvas", "oOooOęoOooOၑę", "(Landroid/graphics/Canvas;)V", "oOOooşoOOooವş", "oOoooĚoOoooюĚ", "Lcom/zhpan/indicator/drawer/IDrawer;", "mIDrawer", "indicator_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class DrawerProxy implements IDrawer {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public IDrawer mIDrawer;

    public DrawerProxy(IndicatorOptions indicatorOptions) {
        m13653oOooooOooo(indicatorOptions);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void m13651oOOoooOOoo(IndicatorOptions indicatorOptions) {
        m13653oOooooOooo(indicatorOptions);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m13652oOoOoOoO(boolean changed, int left, int top2, int right, int bottom) {
    }

    @Override // com.zhpan.indicator.drawer.IDrawer
    /* renamed from: oOooOęoOooOၑę */
    public void mo13648oOooOoOooO(Canvas canvas) {
        IDrawer iDrawer = this.mIDrawer;
        if (iDrawer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIDrawer");
        }
        iDrawer.mo13648oOooOoOooO(canvas);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m13653oOooooOooo(IndicatorOptions indicatorOptions) {
        this.mIDrawer = DrawerFactory.f15385oOooOoOooO.m13650oOooOoOooO(indicatorOptions);
    }

    @Override // com.zhpan.indicator.drawer.IDrawer
    public BaseDrawer.MeasureResult onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        IDrawer iDrawer = this.mIDrawer;
        if (iDrawer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIDrawer");
        }
        return iDrawer.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }
}
