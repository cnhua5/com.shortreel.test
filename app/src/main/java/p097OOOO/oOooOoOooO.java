package p097OOOO;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import com.zhpan.bannerview.R$styleable;

/* renamed from: OOͷOOོͷ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes8.dex */
public class oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOoOoOoO f2697oOooOoOooO;

    public oOooOoOooO(oOoOoOoO oooooooo) {
        this.f2697oOooOoOooO = oooooooo;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m2123oOoOoOoO(TypedArray typedArray) {
        int color = typedArray.getColor(R$styleable.BannerViewPager_bvp_indicator_checked_color, Color.parseColor("#8C18171C"));
        int color2 = typedArray.getColor(R$styleable.BannerViewPager_bvp_indicator_normal_color, Color.parseColor("#8C6C6D72"));
        int dimension = (int) typedArray.getDimension(R$styleable.BannerViewPager_bvp_indicator_radius, p090OOoOOOoO.oOooOoOooO.m1887oOooOoOooO(8.0f));
        int i = typedArray.getInt(R$styleable.BannerViewPager_bvp_indicator_gravity, 0);
        int i2 = typedArray.getInt(R$styleable.BannerViewPager_bvp_indicator_style, 0);
        int i3 = typedArray.getInt(R$styleable.BannerViewPager_bvp_indicator_slide_mode, 0);
        int i4 = typedArray.getInt(R$styleable.BannerViewPager_bvp_indicator_visibility, 0);
        this.f2697oOooOoOooO.m2107OoO0oOoO0o(color2, color);
        this.f2697oOooOoOooO.m2106OoO0OOoO0O(dimension, dimension);
        this.f2697oOooOoOooO.m2104Oo0o0Oo0o0(i);
        this.f2697oOooOoOooO.m2109OoOO0OoOO0(i2);
        this.f2697oOooOoOooO.m2108OoO0OoO0(i3);
        this.f2697oOooOoOooO.m2112OoOoOoOo(i4);
        this.f2697oOooOoOooO.m2103Oo0OoOo0Oo(dimension);
        this.f2697oOooOoOooO.m2105Oo0oOOo0oO(dimension / 2);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m2124oOooOoOooO(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BannerViewPager);
            m2125oOooooOooo(typedArrayObtainStyledAttributes);
            m2123oOoOoOoO(typedArrayObtainStyledAttributes);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m2125oOooooOooo(TypedArray typedArray) {
        int integer = typedArray.getInteger(R$styleable.BannerViewPager_bvp_interval, 3000);
        boolean z = typedArray.getBoolean(R$styleable.BannerViewPager_bvp_auto_play, true);
        boolean z2 = typedArray.getBoolean(R$styleable.BannerViewPager_bvp_can_loop, true);
        int dimension = (int) typedArray.getDimension(R$styleable.BannerViewPager_bvp_page_margin, 0.0f);
        int dimension2 = (int) typedArray.getDimension(R$styleable.BannerViewPager_bvp_round_corner, 0.0f);
        int dimension3 = (int) typedArray.getDimension(R$styleable.BannerViewPager_bvp_reveal_width, -1000.0f);
        int i = typedArray.getInt(R$styleable.BannerViewPager_bvp_page_style, 0);
        int i2 = typedArray.getInt(R$styleable.BannerViewPager_bvp_scroll_duration, 0);
        this.f2697oOooOoOooO.m2110OoOoOOoOoO(integer);
        this.f2697oOooOoOooO.m2101Oo00oOo00o(z);
        this.f2697oOooOoOooO.m2102Oo0OOOo0OO(z2);
        this.f2697oOooOoOooO.m2113Ooo00Ooo00(dimension);
        this.f2697oOooOoOooO.m2117Oooo0Oooo0(dimension2);
        this.f2697oOooOoOooO.m2116OooOoOooOo(dimension3);
        this.f2697oOooOoOooO.m2111OoOooOoOoo(dimension3);
        this.f2697oOooOoOooO.m2115Ooo0oOoo0o(i);
        this.f2697oOooOoOooO.m2118OoooOooo(i2);
    }
}
