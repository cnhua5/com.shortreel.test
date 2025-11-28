package com.bytedance.bdtracker;

import androidx.viewpager.widget.ViewPager;
import kotlin.jvm.functions.Function3;

/* loaded from: classes3.dex */
public final class y0 implements ViewPager.OnPageChangeListener {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f8351O000oO000o = -1;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final int f8352O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final Function3 f8353O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f8354oOOoooOOoo;

    public y0(int i, Function3 function3) {
        this.f8352O00ooO00oo = i;
        this.f8353O0O0oO0O0o = function3;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
        if (i == 0 && Math.abs(this.f8354oOOoooOOoo) >= this.f8352O00ooO00oo) {
            this.f8353O0O0oO0O0o.invoke(Float.valueOf(this.f8354oOOoooOOoo), Float.valueOf(0.0f), Integer.valueOf(this.f8354oOOoooOOoo > this.f8351O000oO000o ? 4 : 3));
            this.f8354oOOoooOOoo = 0;
            this.f8351O000oO000o = -1;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
        if (Math.abs(i2) > this.f8352O00ooO00oo || Math.abs(0) > this.f8352O00ooO00oo) {
            int i3 = this.f8354oOOoooOOoo;
            this.f8354oOOoooOOoo = i2 > 0 ? Math.max(i3, i2) : Math.min(i3, i2);
        }
        if (this.f8351O000oO000o == -1) {
            this.f8351O000oO000o = this.f8354oOOoooOOoo;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
    }
}
