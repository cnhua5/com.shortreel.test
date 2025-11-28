package com.zhpan.indicator.drawer;

import android.animation.ArgbEvaluator;
import android.graphics.Paint;
import com.zhpan.indicator.option.IndicatorOptions;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\b&\u0018\u0000 22\u00020\u0001:\u000223B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00060\tR\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\rR\u0018\u0010\u0011\u001a\u00060\tR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\"\u0010\u0019\u001a\u00020\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001d\u001a\u00020\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\"\u0010$\u001a\u00020\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!\"\u0004\b\"\u0010#R$\u0010*\u001a\u0004\u0018\u00010%8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010&\u001a\u0004\b\u0013\u0010'\"\u0004\b(\u0010)R\"\u0010\u0003\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010+\u001a\u0004\b\u001a\u0010,\"\u0004\b-\u0010\u0005R\u0014\u00101\u001a\u00020.8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00064"}, d2 = {"Lcom/zhpan/indicator/drawer/BaseDrawer;", "Lcom/zhpan/indicator/drawer/IDrawer;", "Lcom/zhpan/indicator/option/IndicatorOptions;", "mIndicatorOptions", "<init>", "(Lcom/zhpan/indicator/option/IndicatorOptions;)V", "", "widthMeasureSpec", "heightMeasureSpec", "Lcom/zhpan/indicator/drawer/BaseDrawer$MeasureResult;", "onMeasure", "(II)Lcom/zhpan/indicator/drawer/BaseDrawer$MeasureResult;", "O0OOoŨO0OOoચŨ", "()I", "O0Oo0ũO0Oo0ಒũ", "oOooOęoOooOၑę", "Lcom/zhpan/indicator/drawer/BaseDrawer$MeasureResult;", "mMeasureResult", "", "oOoooĚoOoooюĚ", "F", "O000oŠO000o͗Š", "()F", "setMaxWidth$indicator_release", "(F)V", "maxWidth", "oOoOŞoOoO๓Ş", "O00ooťO00ooӂť", "setMinWidth$indicator_release", "minWidth", "Landroid/graphics/Paint;", "oOOooşoOOooವş", "Landroid/graphics/Paint;", "()Landroid/graphics/Paint;", "setMPaint$indicator_release", "(Landroid/graphics/Paint;)V", "mPaint", "Landroid/animation/ArgbEvaluator;", "Landroid/animation/ArgbEvaluator;", "()Landroid/animation/ArgbEvaluator;", "O0OooūO0Oooېū", "(Landroid/animation/ArgbEvaluator;)V", "argbEvaluator", "Lcom/zhpan/indicator/option/IndicatorOptions;", "()Lcom/zhpan/indicator/option/IndicatorOptions;", "setMIndicatorOptions$indicator_release", "", "O0O0oŦO0O0oࢼŦ", "()Z", "isWidthEquals", "Companion", "MeasureResult", "indicator_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public abstract class BaseDrawer implements IDrawer {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from kotlin metadata */
    public ArgbEvaluator argbEvaluator;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and from kotlin metadata */
    public IndicatorOptions mIndicatorOptions;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from kotlin metadata */
    public Paint mPaint;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from kotlin metadata */
    public float minWidth;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final MeasureResult mMeasureResult;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public float maxWidth;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\tR*\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00048\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R*\u0010\u0006\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00048\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\f\u001a\u0004\b\u000b\u0010\u000e\"\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/zhpan/indicator/drawer/BaseDrawer$MeasureResult;", "", "<init>", "(Lcom/zhpan/indicator/drawer/BaseDrawer;)V", "", "measureWidth", "measureHeight", "", "oOoOŞoOoO๓Ş", "(II)V", "<set-?>", "oOooOęoOooOၑę", "I", "oOoooĚoOoooюĚ", "()I", "setMeasureWidth$indicator_release", "(I)V", "setMeasureHeight$indicator_release", "indicator_release"}, k = 1, mv = {1, 4, 0})
    public final class MeasureResult {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
        public int measureWidth;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
        public int measureHeight;

        public MeasureResult() {
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final void m13638oOoOoOoO(int measureWidth, int measureHeight) {
            this.measureWidth = measureWidth;
            this.measureHeight = measureHeight;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from getter */
        public final int getMeasureHeight() {
            return this.measureHeight;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from getter */
        public final int getMeasureWidth() {
            return this.measureWidth;
        }
    }

    public BaseDrawer(IndicatorOptions indicatorOptions) {
        this.mIndicatorOptions = indicatorOptions;
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        this.mMeasureResult = new MeasureResult();
        if (this.mIndicatorOptions.getSlideMode() == 4 || this.mIndicatorOptions.getSlideMode() == 5) {
            this.argbEvaluator = new ArgbEvaluator();
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from getter */
    public final float getMaxWidth() {
        return this.maxWidth;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and from getter */
    public final float getMinWidth() {
        return this.minWidth;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final boolean m13631O0O0oO0O0o() {
        return this.mIndicatorOptions.getNormalSliderWidth() == this.mIndicatorOptions.getCheckedSliderWidth();
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int mo13632O0OOoO0OOo() {
        return ((int) this.mIndicatorOptions.m13670O0o0oO0o0o()) + 3;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final int m13633O0Oo0O0Oo0() {
        float pageSize = this.mIndicatorOptions.getPageSize() - 1;
        return ((int) ((this.mIndicatorOptions.getSliderGap() * pageSize) + this.maxWidth + (pageSize * this.minWidth))) + 6;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final void m13634O0OooO0Ooo(ArgbEvaluator argbEvaluator) {
        this.argbEvaluator = argbEvaluator;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from getter */
    public final Paint getMPaint() {
        return this.mPaint;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from getter */
    public final IndicatorOptions getMIndicatorOptions() {
        return this.mIndicatorOptions;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from getter */
    public final ArgbEvaluator getArgbEvaluator() {
        return this.argbEvaluator;
    }

    @Override // com.zhpan.indicator.drawer.IDrawer
    public MeasureResult onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        this.maxWidth = RangesKt.coerceAtLeast(this.mIndicatorOptions.getNormalSliderWidth(), this.mIndicatorOptions.getCheckedSliderWidth());
        this.minWidth = RangesKt.coerceAtMost(this.mIndicatorOptions.getNormalSliderWidth(), this.mIndicatorOptions.getCheckedSliderWidth());
        if (this.mIndicatorOptions.getOrientation() == 1) {
            this.mMeasureResult.m13638oOoOoOoO(mo13632O0OOoO0OOo(), m13633O0Oo0O0Oo0());
        } else {
            this.mMeasureResult.m13638oOoOoOoO(m13633O0Oo0O0Oo0(), mo13632O0OOoO0OOo());
        }
        return this.mMeasureResult;
    }
}
