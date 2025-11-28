package p018O0OOO0OO;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import com.zhpan.indicator.R$styleable;
import com.zhpan.indicator.option.IndicatorOptions;
import com.zhpan.indicator.utils.IndicatorUtils;

/* renamed from: O0OOͿO0OOŉͿ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes8.dex */
public abstract class oOooOoOooO {
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m133oOooOoOooO(Context context, AttributeSet attributeSet, IndicatorOptions indicatorOptions) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.IndicatorView);
            int i = typedArrayObtainStyledAttributes.getInt(R$styleable.IndicatorView_vpi_slide_mode, 0);
            int i2 = typedArrayObtainStyledAttributes.getInt(R$styleable.IndicatorView_vpi_style, 0);
            int color = typedArrayObtainStyledAttributes.getColor(R$styleable.IndicatorView_vpi_slider_checked_color, Color.parseColor("#6C6D72"));
            int color2 = typedArrayObtainStyledAttributes.getColor(R$styleable.IndicatorView_vpi_slider_normal_color, Color.parseColor("#8C18171C"));
            int i3 = typedArrayObtainStyledAttributes.getInt(R$styleable.IndicatorView_vpi_orientation, 0);
            float dimension = typedArrayObtainStyledAttributes.getDimension(R$styleable.IndicatorView_vpi_slider_radius, IndicatorUtils.m13690oOooOoOooO(8.0f));
            indicatorOptions.m13671O0oO0O0oO0(color);
            indicatorOptions.m13675O0oooO0ooo(color2);
            indicatorOptions.m13678OOo0OOo0(i3);
            indicatorOptions.m13676O0ooO0oo(i2);
            indicatorOptions.m13680Oo00oOo00o(i);
            float f = dimension * 2.0f;
            indicatorOptions.m13685OoO0OoO0(f, f);
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
