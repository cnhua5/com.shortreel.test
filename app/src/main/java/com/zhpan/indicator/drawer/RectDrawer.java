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

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ'\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\nJ\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\nJ\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\nR\"\u0010\"\u001a\u00020\u001b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/zhpan/indicator/drawer/RectDrawer;", "Lcom/zhpan/indicator/drawer/BaseDrawer;", "Lcom/zhpan/indicator/option/IndicatorOptions;", "indicatorOptions", "<init>", "(Lcom/zhpan/indicator/option/IndicatorOptions;)V", "Landroid/graphics/Canvas;", "canvas", "", "O0ooŵO0ooॷŵ", "(Landroid/graphics/Canvas;)V", "oOooOęoOooOၑę", "", "rx", "ry", "O0oO0űO0oO0ƙű", "(Landroid/graphics/Canvas;FF)V", "", "i", "O0oOOŲO0oOOࢲŲ", "(Landroid/graphics/Canvas;I)V", "pageSize", "O0oo0ŴO0oo0ဉŴ", "O0o0oůO0o0oͻů", "O0o00ŬO0o00̹Ŭ", "O0o0OŮO0o0OࢎŮ", "O0oOoųO0oOoৈų", "Landroid/graphics/RectF;", "O0O0oŦO0O0oࢼŦ", "Landroid/graphics/RectF;", "O0oooŷO0oooـŷ", "()Landroid/graphics/RectF;", "setMRectF$indicator_release", "(Landroid/graphics/RectF;)V", "mRectF", "indicator_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public abstract class RectDrawer extends BaseDrawer {

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters and from kotlin metadata */
    public RectF mRectF;

    public RectDrawer(IndicatorOptions indicatorOptions) {
        super(indicatorOptions);
        this.mRectF = new RectF();
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    private final void m13654O0ooO0oo(Canvas canvas) {
        float fM13670O0o0oO0o0o = getMIndicatorOptions().m13670O0o0oO0o0o();
        float slideProgress = getMIndicatorOptions().getSlideProgress();
        int currentPosition = getMIndicatorOptions().getCurrentPosition();
        float sliderGap = getMIndicatorOptions().getSliderGap() + getMIndicatorOptions().getNormalSliderWidth();
        float fM13692oOooooOooo = IndicatorUtils.f15403oOooOoOooO.m13692oOooooOooo(getMIndicatorOptions(), getMaxWidth(), currentPosition);
        float f = 2;
        this.mRectF.set((RangesKt.coerceAtLeast(((slideProgress - 0.5f) * sliderGap) * 2.0f, 0.0f) + fM13692oOooooOooo) - (getMIndicatorOptions().getNormalSliderWidth() / f), 0.0f, fM13692oOooooOooo + RangesKt.coerceAtMost(slideProgress * sliderGap * 2.0f, sliderGap) + (getMIndicatorOptions().getNormalSliderWidth() / f), fM13670O0o0oO0o0o);
        mo13649O0oO0O0oO0(canvas, fM13670O0o0oO0o0o, fM13670O0o0oO0o0o);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final void m13655O0o00O0o00(Canvas canvas) {
        getMPaint().setColor(getMIndicatorOptions().getCheckedSliderColor());
        int slideMode = getMIndicatorOptions().getSlideMode();
        if (slideMode == 2) {
            m13659O0oOoO0oOo(canvas);
        } else if (slideMode == 3) {
            m13654O0ooO0oo(canvas);
        } else {
            if (slideMode != 5) {
                return;
            }
            m13656O0o0OO0o0O(canvas);
        }
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final void m13656O0o0OO0o0O(Canvas canvas) {
        int currentPosition = getMIndicatorOptions().getCurrentPosition();
        float slideProgress = getMIndicatorOptions().getSlideProgress();
        float f = currentPosition;
        float minWidth = (getMinWidth() * f) + (f * getMIndicatorOptions().getSliderGap());
        if (getArgbEvaluator() == null) {
            m13634O0OooO0Ooo(new ArgbEvaluator());
        }
        if (slideProgress < 0.99d) {
            ArgbEvaluator argbEvaluator = getArgbEvaluator();
            if (argbEvaluator != null) {
                Object objEvaluate = argbEvaluator.evaluate(slideProgress, Integer.valueOf(getMIndicatorOptions().getCheckedSliderColor()), Integer.valueOf(getMIndicatorOptions().getNormalSliderColor()));
                Paint mPaint = getMPaint();
                if (objEvaluate == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                }
                mPaint.setColor(((Integer) objEvaluate).intValue());
            }
            this.mRectF.set(minWidth, 0.0f, getMinWidth() + minWidth, getMIndicatorOptions().m13670O0o0oO0o0o());
            mo13649O0oO0O0oO0(canvas, getMIndicatorOptions().m13670O0o0oO0o0o(), getMIndicatorOptions().m13670O0o0oO0o0o());
        }
        float sliderGap = minWidth + getMIndicatorOptions().getSliderGap() + getMIndicatorOptions().getNormalSliderWidth();
        if (currentPosition == getMIndicatorOptions().getPageSize() - 1) {
            sliderGap = 0.0f;
        }
        ArgbEvaluator argbEvaluator2 = getArgbEvaluator();
        if (argbEvaluator2 != null) {
            Object objEvaluate2 = argbEvaluator2.evaluate(1 - slideProgress, Integer.valueOf(getMIndicatorOptions().getCheckedSliderColor()), Integer.valueOf(getMIndicatorOptions().getNormalSliderColor()));
            Paint mPaint2 = getMPaint();
            if (objEvaluate2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
            mPaint2.setColor(((Integer) objEvaluate2).intValue());
        }
        this.mRectF.set(sliderGap, 0.0f, getMinWidth() + sliderGap, getMIndicatorOptions().m13670O0o0oO0o0o());
        mo13649O0oO0O0oO0(canvas, getMIndicatorOptions().m13670O0o0oO0o0o(), getMIndicatorOptions().m13670O0o0oO0o0o());
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final void m13657O0o0oO0o0o(Canvas canvas, int pageSize) {
        int i = 0;
        float sliderGap = 0.0f;
        while (i < pageSize) {
            float maxWidth = i == getMIndicatorOptions().getCurrentPosition() ? getMaxWidth() : getMinWidth();
            getMPaint().setColor(i == getMIndicatorOptions().getCurrentPosition() ? getMIndicatorOptions().getCheckedSliderColor() : getMIndicatorOptions().getNormalSliderColor());
            this.mRectF.set(sliderGap, 0.0f, sliderGap + maxWidth, getMIndicatorOptions().m13670O0o0oO0o0o());
            mo13649O0oO0O0oO0(canvas, getMIndicatorOptions().m13670O0o0oO0o0o(), getMIndicatorOptions().m13670O0o0oO0o0o());
            sliderGap += maxWidth + getMIndicatorOptions().getSliderGap();
            i++;
        }
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public abstract void mo13649O0oO0O0oO0(Canvas canvas, float rx, float ry);

    /* JADX WARN: Removed duplicated region for block: B:38:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0197  */
    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m13658O0oOOO0oOO(android.graphics.Canvas r19, int r20) {
        /*
            Method dump skipped, instructions count: 548
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zhpan.indicator.drawer.RectDrawer.m13658O0oOOO0oOO(android.graphics.Canvas, int):void");
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final void m13659O0oOoO0oOo(Canvas canvas) {
        int currentPosition = getMIndicatorOptions().getCurrentPosition();
        float sliderGap = getMIndicatorOptions().getSliderGap();
        float fM13670O0o0oO0o0o = getMIndicatorOptions().m13670O0o0oO0o0o();
        float f = currentPosition;
        float maxWidth = (getMaxWidth() * f) + (f * sliderGap) + ((getMaxWidth() + sliderGap) * getMIndicatorOptions().getSlideProgress());
        this.mRectF.set(maxWidth, 0.0f, getMaxWidth() + maxWidth, fM13670O0o0oO0o0o);
        mo13649O0oO0O0oO0(canvas, fM13670O0o0oO0o0o, fM13670O0o0oO0o0o);
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final void m13660O0oo0O0oo0(Canvas canvas, int pageSize) {
        for (int i = 0; i < pageSize; i++) {
            getMPaint().setColor(getMIndicatorOptions().getNormalSliderColor());
            float f = i;
            float maxWidth = (getMaxWidth() * f) + (f * getMIndicatorOptions().getSliderGap()) + (getMaxWidth() - getMinWidth());
            this.mRectF.set(maxWidth, 0.0f, getMinWidth() + maxWidth, getMIndicatorOptions().m13670O0o0oO0o0o());
            mo13649O0oO0O0oO0(canvas, getMIndicatorOptions().m13670O0o0oO0o0o(), getMIndicatorOptions().m13670O0o0oO0o0o());
        }
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters and from getter */
    public final RectF getMRectF() {
        return this.mRectF;
    }

    @Override // com.zhpan.indicator.drawer.IDrawer
    /* renamed from: oOooOęoOooOၑę */
    public void mo13648oOooOoOooO(Canvas canvas) {
        int pageSize = getMIndicatorOptions().getPageSize();
        if (pageSize > 1 || (getMIndicatorOptions().getShowIndicatorOneItem() && pageSize == 1)) {
            if (m13631O0O0oO0O0o() && getMIndicatorOptions().getSlideMode() != 0) {
                m13660O0oo0O0oo0(canvas, pageSize);
                m13655O0o00O0o00(canvas);
            } else {
                if (getMIndicatorOptions().getSlideMode() != 4) {
                    m13657O0o0oO0o0o(canvas, pageSize);
                    return;
                }
                for (int i = 0; i < pageSize; i++) {
                    m13658O0oOOO0oOO(canvas, i);
                }
            }
        }
    }
}
