package com.zhpan.indicator.utils;

import android.content.res.Resources;
import com.zhpan.indicator.option.IndicatorOptions;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/zhpan/indicator/utils/IndicatorUtils;", "", "<init>", "()V", "", "dpValue", "", "oOooOęoOooOၑę", "(F)I", "Lcom/zhpan/indicator/option/IndicatorOptions;", "indicatorOptions", "maxDiameter", "index", "oOoooĚoOoooюĚ", "(Lcom/zhpan/indicator/option/IndicatorOptions;FI)F", "oOoOŞoOoO๓Ş", "(F)F", "indicator_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class IndicatorUtils {

    /* renamed from: oOooOęoOooOၑę */
    public static final IndicatorUtils f15403oOooOoOooO = new IndicatorUtils();

    private IndicatorUtils() {
    }

    /* renamed from: oOooOęoOooOၑę */
    public static final int m13690oOooOoOooO(float dpValue) {
        Resources system = Resources.getSystem();
        Intrinsics.checkExpressionValueIsNotNull(system, "Resources.getSystem()");
        return (int) ((dpValue * system.getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public final float m13691oOoOoOoO(float maxDiameter) {
        return maxDiameter / 2;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public final float m13692oOooooOooo(IndicatorOptions indicatorOptions, float maxDiameter, int index) {
        return (maxDiameter / 2) + ((indicatorOptions.getNormalSliderWidth() + indicatorOptions.getSliderGap()) * index);
    }
}
