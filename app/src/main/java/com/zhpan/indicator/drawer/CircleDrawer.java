package com.zhpan.indicator.drawer;

import android.animation.ArgbEvaluator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.zhpan.indicator.option.IndicatorOptions;
import com.zhpan.indicator.utils.IndicatorUtils;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\rJ\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\rJ\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\rJ/\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/zhpan/indicator/drawer/CircleDrawer;", "Lcom/zhpan/indicator/drawer/BaseDrawer;", "Lcom/zhpan/indicator/option/IndicatorOptions;", "indicatorOptions", "<init>", "(Lcom/zhpan/indicator/option/IndicatorOptions;)V", "", "O0OOoŨO0OOoચŨ", "()I", "Landroid/graphics/Canvas;", "canvas", "", "oOooOęoOooOၑę", "(Landroid/graphics/Canvas;)V", "O0oO0űO0oO0ƙű", "O0oOoųO0oOoৈų", "O0o0oůO0o0oͻů", "O0oOOŲO0oOOࢲŲ", "O0o0OŮO0o0OࢎŮ", "O0oo0ŴO0oo0ဉŴ", "", "coordinateX", "coordinateY", "radius", "O0o00ŬO0o00̹Ŭ", "(Landroid/graphics/Canvas;FFF)V", "Landroid/graphics/RectF;", "O0O0oŦO0O0oࢼŦ", "Landroid/graphics/RectF;", "rectF", "indicator_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class CircleDrawer extends BaseDrawer {

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters and from kotlin metadata */
    public final RectF rectF;

    public CircleDrawer(IndicatorOptions indicatorOptions) {
        super(indicatorOptions);
        this.rectF = new RectF();
    }

    @Override // com.zhpan.indicator.drawer.BaseDrawer
    /* renamed from: O0OOoŨO0OOoચŨ */
    public int mo13632O0OOoO0OOo() {
        return ((int) getMaxWidth()) + 6;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final void m13641O0o00O0o00(Canvas canvas, float coordinateX, float coordinateY, float radius) {
        float f = 3;
        canvas.drawCircle(coordinateX + f, coordinateY + f, radius, getMPaint());
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final void m13642O0o0OO0o0O(Canvas canvas) {
        int currentPosition = getMIndicatorOptions().getCurrentPosition();
        IndicatorUtils indicatorUtils = IndicatorUtils.f15403oOooOoOooO;
        float fM13692oOooooOooo = indicatorUtils.m13692oOooooOooo(getMIndicatorOptions(), getMaxWidth(), currentPosition);
        m13641O0o00O0o00(canvas, fM13692oOooooOooo + ((indicatorUtils.m13692oOooooOooo(getMIndicatorOptions(), getMaxWidth(), (currentPosition + 1) % getMIndicatorOptions().getPageSize()) - fM13692oOooooOooo) * getMIndicatorOptions().getSlideProgress()), indicatorUtils.m13691oOoOoOoO(getMaxWidth()), getMIndicatorOptions().getCheckedSliderWidth() / 2);
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final void m13643O0o0oO0o0o(Canvas canvas) {
        float normalSliderWidth;
        if (getArgbEvaluator() == null) {
            m13634O0OooO0Ooo(new ArgbEvaluator());
        }
        int currentPosition = getMIndicatorOptions().getCurrentPosition();
        float slideProgress = getMIndicatorOptions().getSlideProgress();
        IndicatorUtils indicatorUtils = IndicatorUtils.f15403oOooOoOooO;
        float fM13692oOooooOooo = indicatorUtils.m13692oOooooOooo(getMIndicatorOptions(), getMaxWidth(), currentPosition);
        float fM13691oOoOoOoO = indicatorUtils.m13691oOoOoOoO(getMaxWidth());
        ArgbEvaluator argbEvaluator = getArgbEvaluator();
        if (argbEvaluator != null) {
            Object objEvaluate = argbEvaluator.evaluate(slideProgress, Integer.valueOf(getMIndicatorOptions().getCheckedSliderColor()), Integer.valueOf(getMIndicatorOptions().getNormalSliderColor()));
            Paint mPaint = getMPaint();
            if (objEvaluate == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
            mPaint.setColor(((Integer) objEvaluate).intValue());
        }
        float f = 2;
        m13641O0o00O0o00(canvas, fM13692oOooooOooo, fM13691oOoOoOoO, getMIndicatorOptions().getNormalSliderWidth() / f);
        ArgbEvaluator argbEvaluator2 = getArgbEvaluator();
        if (argbEvaluator2 != null) {
            Object objEvaluate2 = argbEvaluator2.evaluate(1 - slideProgress, Integer.valueOf(getMIndicatorOptions().getCheckedSliderColor()), Integer.valueOf(getMIndicatorOptions().getNormalSliderColor()));
            Paint mPaint2 = getMPaint();
            if (objEvaluate2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
            mPaint2.setColor(((Integer) objEvaluate2).intValue());
        }
        if (currentPosition == getMIndicatorOptions().getPageSize() - 1) {
            normalSliderWidth = indicatorUtils.m13692oOooooOooo(getMIndicatorOptions(), getMaxWidth(), 0);
        } else {
            normalSliderWidth = getMIndicatorOptions().getNormalSliderWidth() + fM13692oOooooOooo + getMIndicatorOptions().getSliderGap();
        }
        m13641O0o00O0o00(canvas, normalSliderWidth, fM13691oOoOoOoO, getMIndicatorOptions().getCheckedSliderWidth() / f);
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final void m13644O0oO0O0oO0(Canvas canvas) {
        float normalSliderWidth = getMIndicatorOptions().getNormalSliderWidth();
        getMPaint().setColor(getMIndicatorOptions().getNormalSliderColor());
        int pageSize = getMIndicatorOptions().getPageSize();
        for (int i = 0; i < pageSize; i++) {
            IndicatorUtils indicatorUtils = IndicatorUtils.f15403oOooOoOooO;
            m13641O0o00O0o00(canvas, indicatorUtils.m13692oOooooOooo(getMIndicatorOptions(), getMaxWidth(), i), indicatorUtils.m13691oOoOoOoO(getMaxWidth()), normalSliderWidth / 2);
        }
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final void m13645O0oOOO0oOO(Canvas canvas) {
        Object objEvaluate;
        int currentPosition = getMIndicatorOptions().getCurrentPosition();
        float slideProgress = getMIndicatorOptions().getSlideProgress();
        IndicatorUtils indicatorUtils = IndicatorUtils.f15403oOooOoOooO;
        float fM13692oOooooOooo = indicatorUtils.m13692oOooooOooo(getMIndicatorOptions(), getMaxWidth(), currentPosition);
        float fM13691oOoOoOoO = indicatorUtils.m13691oOoOoOoO(getMaxWidth());
        if (getArgbEvaluator() == null) {
            m13634O0OooO0Ooo(new ArgbEvaluator());
        }
        if (slideProgress < 1) {
            ArgbEvaluator argbEvaluator = getArgbEvaluator();
            if (argbEvaluator != null) {
                Object objEvaluate2 = argbEvaluator.evaluate(slideProgress, Integer.valueOf(getMIndicatorOptions().getCheckedSliderColor()), Integer.valueOf(getMIndicatorOptions().getNormalSliderColor()));
                Paint mPaint = getMPaint();
                if (objEvaluate2 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                }
                mPaint.setColor(((Integer) objEvaluate2).intValue());
            }
            float f = 2;
            m13641O0o00O0o00(canvas, fM13692oOooooOooo, fM13691oOoOoOoO, (getMIndicatorOptions().getCheckedSliderWidth() / f) - (((getMIndicatorOptions().getCheckedSliderWidth() / f) - (getMIndicatorOptions().getNormalSliderWidth() / f)) * slideProgress));
        }
        if (currentPosition == getMIndicatorOptions().getPageSize() - 1) {
            ArgbEvaluator argbEvaluator2 = getArgbEvaluator();
            objEvaluate = argbEvaluator2 != null ? argbEvaluator2.evaluate(slideProgress, Integer.valueOf(getMIndicatorOptions().getNormalSliderColor()), Integer.valueOf(getMIndicatorOptions().getCheckedSliderColor())) : null;
            Paint mPaint2 = getMPaint();
            if (objEvaluate == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
            mPaint2.setColor(((Integer) objEvaluate).intValue());
            float f2 = 2;
            m13641O0o00O0o00(canvas, getMaxWidth() / f2, fM13691oOoOoOoO, (getMinWidth() / f2) + (((getMaxWidth() / f2) - (getMinWidth() / f2)) * slideProgress));
            return;
        }
        if (slideProgress > 0) {
            ArgbEvaluator argbEvaluator3 = getArgbEvaluator();
            objEvaluate = argbEvaluator3 != null ? argbEvaluator3.evaluate(slideProgress, Integer.valueOf(getMIndicatorOptions().getNormalSliderColor()), Integer.valueOf(getMIndicatorOptions().getCheckedSliderColor())) : null;
            Paint mPaint3 = getMPaint();
            if (objEvaluate == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
            mPaint3.setColor(((Integer) objEvaluate).intValue());
            float f3 = 2;
            m13641O0o00O0o00(canvas, fM13692oOooooOooo + getMIndicatorOptions().getSliderGap() + getMIndicatorOptions().getNormalSliderWidth(), fM13691oOoOoOoO, (getMIndicatorOptions().getNormalSliderWidth() / f3) + (((getMIndicatorOptions().getCheckedSliderWidth() / f3) - (getMIndicatorOptions().getNormalSliderWidth() / f3)) * slideProgress));
        }
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final void m13646O0oOoO0oOo(Canvas canvas) {
        getMPaint().setColor(getMIndicatorOptions().getCheckedSliderColor());
        int slideMode = getMIndicatorOptions().getSlideMode();
        if (slideMode == 0 || slideMode == 2) {
            m13642O0o0OO0o0O(canvas);
            return;
        }
        if (slideMode == 3) {
            m13647O0oo0O0oo0(canvas);
        } else if (slideMode == 4) {
            m13645O0oOOO0oOO(canvas);
        } else {
            if (slideMode != 5) {
                return;
            }
            m13643O0o0oO0o0o(canvas);
        }
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final void m13647O0oo0O0oo0(Canvas canvas) {
        float normalSliderWidth = getMIndicatorOptions().getNormalSliderWidth();
        float slideProgress = getMIndicatorOptions().getSlideProgress();
        int currentPosition = getMIndicatorOptions().getCurrentPosition();
        float sliderGap = getMIndicatorOptions().getSliderGap() + getMIndicatorOptions().getNormalSliderWidth();
        float fM13692oOooooOooo = IndicatorUtils.f15403oOooOoOooO.m13692oOooooOooo(getMIndicatorOptions(), getMaxWidth(), currentPosition);
        float f = 2;
        float fCoerceAtLeast = (RangesKt.coerceAtLeast(((slideProgress - 0.5f) * sliderGap) * 2.0f, 0.0f) + fM13692oOooooOooo) - (getMIndicatorOptions().getNormalSliderWidth() / f);
        float f2 = 3;
        this.rectF.set(fCoerceAtLeast + f2, f2, fM13692oOooooOooo + RangesKt.coerceAtMost(slideProgress * sliderGap * 2.0f, sliderGap) + (getMIndicatorOptions().getNormalSliderWidth() / f) + f2, normalSliderWidth + f2);
        canvas.drawRoundRect(this.rectF, normalSliderWidth, normalSliderWidth, getMPaint());
    }

    @Override // com.zhpan.indicator.drawer.IDrawer
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void mo13648oOooOoOooO(Canvas canvas) {
        int pageSize = getMIndicatorOptions().getPageSize();
        if (pageSize > 1 || (getMIndicatorOptions().getShowIndicatorOneItem() && pageSize == 1)) {
            m13644O0oO0O0oO0(canvas);
            m13646O0oOoO0oOo(canvas);
        }
    }
}
