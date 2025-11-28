package com.zhpan.bannerview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.zhpan.bannerview.BannerViewPager;
import com.zhpan.bannerview.BaseBannerAdapter;
import com.zhpan.indicator.IndicatorView;
import com.zhpan.indicator.base.IIndicator;
import com.zhpan.indicator.option.IndicatorOptions;
import java.util.Collections;
import java.util.List;
import p097OOOO.C1142oOooooOooo;
import p097OOOO.oOoOoOoO;

@SuppressLint({"NotifyDataSetChanged"})
/* loaded from: classes8.dex */
public class BannerViewPager<T> extends RelativeLayout implements LifecycleObserver {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public boolean f15327O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public boolean f15328O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public IIndicator f15329O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public RelativeLayout f15330O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public ViewPager2 f15331O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public C1142oOooooOooo f15332O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final Handler f15333O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public BaseBannerAdapter f15334O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public ViewPager2.OnPageChangeCallback f15335O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final Runnable f15336O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public RectF f15337O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public Path f15338O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public int f15339O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public Lifecycle f15340O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public int f15341O0ooO0oo;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public final ViewPager2.OnPageChangeCallback f15342OOOoOOOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f15343oOOoooOOoo;

    /* renamed from: com.zhpan.bannerview.BannerViewPager$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO extends ViewPager2.OnPageChangeCallback {
        public oOooOoOooO() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrollStateChanged(int i) {
            super.onPageScrollStateChanged(i);
            BannerViewPager.this.m13595OOoOOOoO(i);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrolled(int i, float f, int i2) {
            super.onPageScrolled(i, f, i2);
            BannerViewPager.this.m13596Oo00oOo00o(i, f, i2);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int i) {
            super.onPageSelected(i);
            BannerViewPager.this.m13597Oo0OOOo0OO(i);
        }
    }

    /* renamed from: com.zhpan.bannerview.BannerViewPager$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public interface InterfaceC5860oOooooOooo {
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        void mo13612oOooOoOooO(View view, int i);
    }

    public BannerViewPager(Context context) {
        this(context, null);
    }

    private int getInterval() {
        return this.f15332O0OooO0Ooo.m2133oOooooOooo().m2083O000oO000o();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static /* synthetic */ void m13578oOooooOooo(BannerViewPager bannerViewPager, InterfaceC5860oOooooOooo interfaceC5860oOooooOooo, boolean z, View view, int i, int i2) {
        bannerViewPager.getClass();
        interfaceC5860oOooooOooo.mo13612oOooOoOooO(view, i);
        if (z) {
            bannerViewPager.f15331O0Oo0O0Oo0.setCurrentItem(i2);
        }
    }

    private void setIndicatorValues(List<? extends T> list) {
        oOoOoOoO ooooooooM2133oOooooOooo = this.f15332O0OooO0Ooo.m2133oOooooOooo();
        this.f15330O0OOoO0OOo.setVisibility(ooooooooM2133oOooooOooo.m2119oOOoooOOoo());
        ooooooooM2133oOooooOooo.m2100OOoOOOoO();
        if (this.f15327O000oO000o) {
            this.f15330O0OOoO0OOo.removeAllViews();
        } else if (this.f15329O0O0oO0O0o == null) {
            this.f15329O0O0oO0O0o = new IndicatorView(getContext());
        }
        m13583O0OooO0Ooo(ooooooooM2133oOooooOooo.m2120oOoOoOoO(), list);
    }

    private void setupViewPager(List<T> list) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (this.f15334O0o0OO0o0O == null) {
            throw new NullPointerException("You must set adapter for BannerViewPager");
        }
        oOoOoOoO ooooooooM2133oOooooOooo = this.f15332O0OooO0Ooo.m2133oOooooOooo();
        if (ooooooooM2133oOooooOooo.m2093O0oOOO0oOO() != 0) {
            p065OO0OO0.oOooOoOooO.m1330oOooOoOooO(this.f15331O0Oo0O0Oo0, ooooooooM2133oOooooOooo.m2093O0oOOO0oOO());
        }
        this.f15343oOOoooOOoo = 0;
        this.f15334O0o0OO0o0O.m13618O0Oo0O0Oo0(ooooooooM2133oOooooOooo.m2097O0ooO0oo());
        this.f15331O0Oo0O0Oo0.setAdapter(this.f15334O0o0OO0o0O);
        if (m13592O0ooO0oo()) {
            this.f15331O0Oo0O0Oo0.setCurrentItem(p090OOoOOOoO.oOooOoOooO.m1888oOooooOooo(list.size()), false);
        }
        this.f15331O0Oo0O0Oo0.unregisterOnPageChangeCallback(this.f15342OOOoOOOo);
        this.f15331O0Oo0O0Oo0.registerOnPageChangeCallback(this.f15342OOOoOOOo);
        this.f15331O0Oo0O0Oo0.setOrientation(ooooooooM2133oOooooOooo.m2086O0OOoO0OOo());
        this.f15331O0Oo0O0Oo0.setOffscreenPageLimit(ooooooooM2133oOooooOooo.m2085O0O0oO0O0o());
        m13587O0oO0O0oO0(ooooooooM2133oOooooOooo);
        m13586O0o0oO0o0o(ooooooooM2133oOooooOooo.m2089O0o00O0o00());
        m13610Ooo0oOoo0o();
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void m13579O00ooO00oo(List list) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        BaseBannerAdapter baseBannerAdapter = this.f15334O0o0OO0o0O;
        if (baseBannerAdapter == null) {
            throw new NullPointerException("You must set adapter for BannerViewPager");
        }
        baseBannerAdapter.setData(list);
        m13582O0Oo0O0Oo0();
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final void m13580O0O0oO0O0o() {
        BaseBannerAdapter baseBannerAdapter = this.f15334O0o0OO0o0O;
        if (baseBannerAdapter == null || baseBannerAdapter.m13614O000oO000o() <= 1 || !m13590O0oo0O0oo0()) {
            return;
        }
        ViewPager2 viewPager2 = this.f15331O0Oo0O0Oo0;
        viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1, this.f15332O0OooO0Ooo.m2133oOooooOooo().m2095O0oo0O0oo0());
        this.f15333O0o00O0o00.postDelayed(this.f15336O0oO0O0oO0, getInterval());
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final void m13581O0OOoO0OOo(Context context, AttributeSet attributeSet) {
        C1142oOooooOooo c1142oOooooOooo = new C1142oOooooOooo();
        this.f15332O0OooO0Ooo = c1142oOooooOooo;
        c1142oOooooOooo.m2130oOOoooOOoo(context, attributeSet);
        m13589O0oOoO0oOo();
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final void m13582O0Oo0O0Oo0() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        List data = this.f15334O0o0OO0o0O.getData();
        if (data != null) {
            setIndicatorValues(data);
            setupViewPager(data);
            m13588O0oOOO0oOO();
        }
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final void m13583O0OooO0Ooo(IndicatorOptions indicatorOptions, List list) {
        if (((View) this.f15329O0O0oO0O0o).getParent() == null) {
            this.f15330O0OOoO0OOo.removeAllViews();
            this.f15330O0OOoO0OOo.addView((View) this.f15329O0O0oO0O0o);
            m13585O0o0OO0o0O();
            m13584O0o00O0o00();
        }
        this.f15329O0O0oO0O0o.setIndicatorOptions(indicatorOptions);
        indicatorOptions.m13679OOoOOOoO(list.size());
        this.f15329O0O0oO0O0o.mo13625oOooOoOooO();
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final void m13584O0o00O0o00() {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ((View) this.f15329O0O0oO0O0o).getLayoutParams();
        int iM2121oOooOoOooO = this.f15332O0OooO0Ooo.m2133oOooooOooo().m2121oOooOoOooO();
        if (iM2121oOooOoOooO == 0) {
            layoutParams.addRule(14);
        } else if (iM2121oOooOoOooO == 2) {
            layoutParams.addRule(9);
        } else {
            if (iM2121oOooOoOooO != 4) {
                return;
            }
            layoutParams.addRule(11);
        }
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final void m13585O0o0OO0o0O() {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ((View) this.f15329O0O0oO0O0o).getLayoutParams();
        this.f15332O0OooO0Ooo.m2133oOooooOooo().m2122oOooooOooo();
        int iM1887oOooOoOooO = p090OOoOOOoO.oOooOoOooO.m1887oOooOoOooO(10.0f);
        marginLayoutParams.setMargins(iM1887oOooOoOooO, iM1887oOooOoOooO, iM1887oOooOoOooO, iM1887oOooOoOooO);
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final void m13586O0o0oO0o0o(int i) {
        float fM2088O0OooO0Ooo = this.f15332O0OooO0Ooo.m2133oOooooOooo().m2088O0OooO0Ooo();
        if (i == 4) {
            this.f15332O0OooO0Ooo.m2128O0O0oO0O0o(true, fM2088O0OooO0Ooo);
        } else if (i == 8) {
            this.f15332O0OooO0Ooo.m2128O0O0oO0O0o(false, fM2088O0OooO0Ooo);
        }
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final void m13587O0oO0O0oO0(oOoOoOoO oooooooo) {
        int iM2090O0o0OO0o0O = oooooooo.m2090O0o0OO0o0O();
        int iM2084O00ooO00oo = oooooooo.m2084O00ooO00oo();
        if (iM2084O00ooO00oo != -1000 || iM2090O0o0OO0o0O != -1000) {
            RecyclerView recyclerView = (RecyclerView) this.f15331O0Oo0O0Oo0.getChildAt(0);
            int iM2086O0OOoO0OOo = oooooooo.m2086O0OOoO0OOo();
            int iM2087O0Oo0O0Oo0 = oooooooo.m2087O0Oo0O0Oo0() + iM2090O0o0OO0o0O;
            int iM2087O0Oo0O0Oo02 = oooooooo.m2087O0Oo0O0Oo0() + iM2084O00ooO00oo;
            if (iM2087O0Oo0O0Oo02 < 0) {
                iM2087O0Oo0O0Oo02 = 0;
            }
            if (iM2087O0Oo0O0Oo0 < 0) {
                iM2087O0Oo0O0Oo0 = 0;
            }
            if (iM2086O0OOoO0OOo == 0) {
                recyclerView.setPadding(iM2087O0Oo0O0Oo02, 0, iM2087O0Oo0O0Oo0, 0);
            } else if (iM2086O0OOoO0OOo == 1) {
                recyclerView.setPadding(0, iM2087O0Oo0O0Oo02, 0, iM2087O0Oo0O0Oo0);
            }
            recyclerView.setClipToPadding(false);
        }
        this.f15332O0OooO0Ooo.m2132oOooOoOooO();
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final void m13588O0oOOO0oOO() {
        int iM2091O0o0oO0o0o = this.f15332O0OooO0Ooo.m2133oOooooOooo().m2091O0o0oO0o0o();
        if (iM2091O0o0oO0o0o > 0) {
            p065OO0OO0.oOoOoOoO.m1329oOooOoOooO(this, iM2091O0o0oO0o0o);
        }
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final void m13589O0oOoO0oOo() {
        View.inflate(getContext(), R$layout.bvp_layout, this);
        this.f15331O0Oo0O0Oo0 = (ViewPager2) findViewById(R$id.vp_main);
        this.f15330O0OOoO0OOo = (RelativeLayout) findViewById(R$id.bvp_layout_indicator);
        this.f15331O0Oo0O0Oo0.setPageTransformer(this.f15332O0OooO0Ooo.m2131oOoOoOoO());
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final boolean m13590O0oo0O0oo0() {
        return this.f15332O0OooO0Ooo.m2133oOooooOooo().m2094O0oOoO0oOo();
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public final boolean m13591O0oooO0ooo() {
        return this.f15332O0OooO0Ooo.m2133oOooooOooo().m2099OOo0OOo0();
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final boolean m13592O0ooO0oo() {
        BaseBannerAdapter baseBannerAdapter;
        C1142oOooooOooo c1142oOooooOooo = this.f15332O0OooO0Ooo;
        return (c1142oOooooOooo == null || c1142oOooooOooo.m2133oOooooOooo() == null || !this.f15332O0OooO0Ooo.m2133oOooooOooo().m2097O0ooO0oo() || (baseBannerAdapter = this.f15334O0o0OO0o0O) == null || baseBannerAdapter.m13614O000oO000o() <= 1) ? false : true;
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public final void m13593OOOoOOOo(int i, int i2, int i3) {
        if (i2 <= i3) {
            if (i3 > i2) {
                m13599Oo0o0Oo0o0(false);
            }
        } else {
            if (this.f15332O0OooO0Ooo.m2133oOooooOooo().m2097O0ooO0oo()) {
                m13599Oo0o0Oo0o0(true);
                return;
            }
            int i4 = this.f15343oOOoooOOoo;
            if (i4 != 0 || i - this.f15339O0oo0O0oo0 <= 0) {
                m13599Oo0o0Oo0o0(i4 != getData().size() - 1 || i - this.f15339O0oo0O0oo0 >= 0);
            } else {
                m13599Oo0o0Oo0o0(false);
            }
        }
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public final void m13594OOo0OOo0(int i, int i2, int i3) {
        if (i3 <= i2) {
            if (i2 > i3) {
                m13599Oo0o0Oo0o0(false);
            }
        } else {
            if (this.f15332O0OooO0Ooo.m2133oOooooOooo().m2097O0ooO0oo()) {
                m13599Oo0o0Oo0o0(true);
                return;
            }
            int i4 = this.f15343oOOoooOOoo;
            if (i4 != 0 || i - this.f15341O0ooO0oo <= 0) {
                m13599Oo0o0Oo0o0(i4 != getData().size() - 1 || i - this.f15341O0ooO0oo >= 0);
            } else {
                m13599Oo0o0Oo0o0(false);
            }
        }
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public final void m13595OOoOOOoO(int i) {
        IIndicator iIndicator = this.f15329O0O0oO0O0o;
        if (iIndicator != null) {
            iIndicator.onPageScrollStateChanged(i);
        }
        ViewPager2.OnPageChangeCallback onPageChangeCallback = this.f15335O0o0oO0o0o;
        if (onPageChangeCallback != null) {
            onPageChangeCallback.onPageScrollStateChanged(i);
        }
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public final void m13596Oo00oOo00o(int i, float f, int i2) {
        int iM13614O000oO000o = this.f15334O0o0OO0o0O.m13614O000oO000o();
        this.f15332O0OooO0Ooo.m2133oOooooOooo().m2097O0ooO0oo();
        int iM1886oOoOoOoO = p090OOoOOOoO.oOooOoOooO.m1886oOoOoOoO(i, iM13614O000oO000o);
        if (iM13614O000oO000o > 0) {
            ViewPager2.OnPageChangeCallback onPageChangeCallback = this.f15335O0o0oO0o0o;
            if (onPageChangeCallback != null) {
                onPageChangeCallback.onPageScrolled(iM1886oOoOoOoO, f, i2);
            }
            IIndicator iIndicator = this.f15329O0O0oO0O0o;
            if (iIndicator != null) {
                iIndicator.onPageScrolled(iM1886oOoOoOoO, f, i2);
            }
        }
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public final void m13597Oo0OOOo0OO(int i) {
        int iM13614O000oO000o = this.f15334O0o0OO0o0O.m13614O000oO000o();
        boolean zM2097O0ooO0oo = this.f15332O0OooO0Ooo.m2133oOooooOooo().m2097O0ooO0oo();
        int iM1886oOoOoOoO = p090OOoOOOoO.oOooOoOooO.m1886oOoOoOoO(i, iM13614O000oO000o);
        this.f15343oOOoooOOoo = iM1886oOoOoOoO;
        if (iM13614O000oO000o > 0 && zM2097O0ooO0oo && (i == 0 || i == 999)) {
            m13600Oo0oOOo0oO(iM1886oOoOoOoO);
        }
        ViewPager2.OnPageChangeCallback onPageChangeCallback = this.f15335O0o0oO0o0o;
        if (onPageChangeCallback != null) {
            onPageChangeCallback.onPageSelected(this.f15343oOOoooOOoo);
        }
        IIndicator iIndicator = this.f15329O0O0oO0O0o;
        if (iIndicator != null) {
            iIndicator.onPageSelected(this.f15343oOOoooOOoo);
        }
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public BannerViewPager m13598Oo0OoOo0Oo(ViewPager2.OnPageChangeCallback onPageChangeCallback) {
        this.f15335O0o0oO0o0o = onPageChangeCallback;
        return this;
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public final void m13599Oo0o0Oo0o0(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public final void m13600Oo0oOOo0oO(int i) {
        if (m13592O0ooO0oo()) {
            this.f15331O0Oo0O0Oo0.setCurrentItem(p090OOoOOOoO.oOooOoOooO.m1888oOooooOooo(this.f15334O0o0OO0o0O.m13614O000oO000o()) + i, false);
        } else {
            this.f15331O0Oo0O0Oo0.setCurrentItem(i, false);
        }
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public BannerViewPager m13601OoO0OOoO0O(InterfaceC5860oOooooOooo interfaceC5860oOooooOooo) {
        m13604OoOO0OoOO0(interfaceC5860oOooooOooo, false);
        return this;
    }

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public void m13602OoO0oOoO0o(int i, boolean z) {
        if (!m13592O0ooO0oo()) {
            this.f15331O0Oo0O0Oo0.setCurrentItem(i, z);
            return;
        }
        m13611OooOoOooOo();
        int currentItem = this.f15331O0Oo0O0Oo0.getCurrentItem();
        this.f15331O0Oo0O0Oo0.setCurrentItem(currentItem + (i - p090OOoOOOoO.oOooOoOooO.m1886oOoOoOoO(currentItem, this.f15334O0o0OO0o0O.m13614O000oO000o())), z);
        m13610Ooo0oOoo0o();
    }

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public BannerViewPager m13603OoO0OoO0(BaseBannerAdapter baseBannerAdapter) {
        this.f15334O0o0OO0o0O = baseBannerAdapter;
        return this;
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public BannerViewPager m13604OoOO0OoOO0(final InterfaceC5860oOooooOooo interfaceC5860oOooooOooo, final boolean z) {
        BaseBannerAdapter baseBannerAdapter = this.f15334O0o0OO0o0O;
        if (baseBannerAdapter != null) {
            baseBannerAdapter.m13619O0OooO0Ooo(new BaseBannerAdapter.oOooOoOooO() { // from class: O0oooͶO0oooֽͶ.oOoooĚoOoooюĚ
                @Override // com.zhpan.bannerview.BaseBannerAdapter.oOooOoOooO
                /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
                public final void mo918oOooOoOooO(View view, int i, int i2) {
                    BannerViewPager.m13578oOooooOooo(this.f1123oOooOoOooO, interfaceC5860oOooooOooo, z, view, i, i2);
                }
            });
        }
        return this;
    }

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public BannerViewPager m13605OoOoOOoOoO(int i) {
        return m13606OoOooOoOoo(i, 0.85f);
    }

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public BannerViewPager m13606OoOooOoOoo(int i, float f) {
        this.f15332O0OooO0Ooo.m2133oOooooOooo().m2115Ooo0oOoo0o(i);
        this.f15332O0OooO0Ooo.m2133oOooooOooo().m2114Ooo0OOoo0O(f);
        return this;
    }

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public BannerViewPager m13607OoOoOoOo(int i) {
        this.f15332O0OooO0Ooo.m2129O0OOoO0OOo(i);
        return this;
    }

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public BannerViewPager m13608Ooo00Ooo00(int i) {
        m13609Ooo0OOoo0O(i, i);
        return this;
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public BannerViewPager m13609Ooo0OOoo0O(int i, int i2) {
        this.f15332O0OooO0Ooo.m2133oOooooOooo().m2116OooOoOooOo(i2);
        this.f15332O0OooO0Ooo.m2133oOooooOooo().m2111OoOooOoOoo(i);
        return this;
    }

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public void m13610Ooo0oOoo0o() {
        BaseBannerAdapter baseBannerAdapter;
        if (this.f15328O00ooO00oo || !m13590O0oo0O0oo0() || (baseBannerAdapter = this.f15334O0o0OO0o0O) == null || baseBannerAdapter.m13614O000oO000o() <= 1 || !isAttachedToWindow()) {
            return;
        }
        Lifecycle lifecycle = this.f15340O0oooO0ooo;
        if (lifecycle == null || lifecycle.getCurrentState() == Lifecycle.State.RESUMED || this.f15340O0oooO0ooo.getCurrentState() == Lifecycle.State.CREATED) {
            this.f15333O0o00O0o00.postDelayed(this.f15336O0oO0O0oO0, getInterval());
            this.f15328O00ooO00oo = true;
        }
    }

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public void m13611OooOoOooOo() {
        if (this.f15328O00ooO00oo) {
            this.f15333O0o00O0o00.removeCallbacks(this.f15336O0oO0O0oO0);
            this.f15328O00ooO00oo = false;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        float[] fArrM2092O0oO0O0oO0 = this.f15332O0OooO0Ooo.m2133oOooooOooo().m2092O0oO0O0oO0();
        RectF rectF = this.f15337O0oOOO0oOO;
        if (rectF != null && this.f15338O0oOoO0oOo != null && fArrM2092O0oO0O0oO0 != null) {
            rectF.right = getWidth();
            this.f15337O0oOOO0oOO.bottom = getHeight();
            this.f15338O0oOoO0oOo.addRoundRect(this.f15337O0oOOO0oOO, fArrM2092O0oO0O0oO0, Path.Direction.CW);
            canvas.clipPath(this.f15338O0oOoO0oOo);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f15328O00ooO00oo = true;
            m13611OooOoOooOo();
        } else if (action == 1 || action == 3 || action == 4) {
            this.f15328O00ooO00oo = false;
            m13610Ooo0oOoo0o();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public BaseBannerAdapter<T> getAdapter() {
        return this.f15334O0o0OO0o0O;
    }

    public int getCurrentItem() {
        return this.f15343oOOoooOOoo;
    }

    public List<T> getData() {
        BaseBannerAdapter baseBannerAdapter = this.f15334O0o0OO0o0O;
        return baseBannerAdapter != null ? baseBannerAdapter.getData() : Collections.EMPTY_LIST;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f15332O0OooO0Ooo == null || !m13591O0oooO0ooo()) {
            return;
        }
        m13610Ooo0oOoo0o();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        m13611OooOoOooOo();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        if (this.f15332O0OooO0Ooo != null && m13591O0oooO0ooo()) {
            m13611OooOoOooOo();
        }
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            androidx.viewpager2.widget.ViewPager2 r0 = r6.f15331O0Oo0O0Oo0
            boolean r0 = r0.isUserInputEnabled()
            if (r0 == 0) goto L7d
            com.zhpan.bannerview.BaseBannerAdapter r0 = r6.f15334O0o0OO0o0O
            r1 = 1
            if (r0 == 0) goto L18
            java.util.List r0 = r0.getData()
            int r0 = r0.size()
            if (r0 > r1) goto L18
            goto L7d
        L18:
            int r0 = r7.getAction()
            if (r0 == 0) goto L5c
            if (r0 == r1) goto L57
            r2 = 2
            if (r0 == r2) goto L27
            r1 = 3
            if (r0 == r1) goto L57
            goto L78
        L27:
            float r0 = r7.getX()
            int r0 = (int) r0
            float r2 = r7.getY()
            int r2 = (int) r2
            int r3 = r6.f15339O0oo0O0oo0
            int r3 = r0 - r3
            int r3 = java.lang.Math.abs(r3)
            int r4 = r6.f15341O0ooO0oo
            int r4 = r2 - r4
            int r4 = java.lang.Math.abs(r4)
            OOͷOOོͷ.oOoooĚoOoooюĚ r5 = r6.f15332O0OooO0Ooo
            OOͷOOོͷ.oOoOŞoOoO๓Ş r5 = r5.m2133oOooooOooo()
            int r5 = r5.m2086O0OOoO0OOo()
            if (r5 != r1) goto L51
            r6.m13594OOo0OOo0(r2, r3, r4)
            goto L78
        L51:
            if (r5 != 0) goto L78
            r6.m13593OOOoOOOo(r0, r3, r4)
            goto L78
        L57:
            r0 = 0
            r6.m13599Oo0o0Oo0o0(r0)
            goto L78
        L5c:
            float r0 = r7.getX()
            int r0 = (int) r0
            r6.f15339O0oo0O0oo0 = r0
            float r0 = r7.getY()
            int r0 = (int) r0
            r6.f15341O0ooO0oo = r0
            OOͷOOོͷ.oOoooĚoOoooюĚ r0 = r6.f15332O0OooO0Ooo
            OOͷOOོͷ.oOoOŞoOoO๓Ş r0 = r0.m2133oOooooOooo()
            boolean r0 = r0.m2096O0oooO0ooo()
            r0 = r0 ^ r1
            r6.m13599Oo0o0Oo0o0(r0)
        L78:
            boolean r7 = super.onInterceptTouchEvent(r7)
            return r7
        L7d:
            boolean r7 = super.onInterceptTouchEvent(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zhpan.bannerview.BannerViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        m13611OooOoOooOo();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Bundle bundle = (Bundle) parcelable;
        super.onRestoreInstanceState(bundle.getParcelable("SUPER_STATE"));
        this.f15343oOOoooOOoo = bundle.getInt("CURRENT_POSITION");
        this.f15327O000oO000o = bundle.getBoolean("IS_CUSTOM_INDICATOR");
        m13602OoO0oOoO0o(this.f15343oOOoooOOoo, false);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        m13610Ooo0oOoo0o();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable("SUPER_STATE", parcelableOnSaveInstanceState);
        bundle.putInt("CURRENT_POSITION", this.f15343oOOoooOOoo);
        bundle.putBoolean("IS_CUSTOM_INDICATOR", this.f15327O000oO000o);
        return bundle;
    }

    public void setCurrentItem(int i) {
        m13602OoO0oOoO0o(i, true);
    }

    public BannerViewPager(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BannerViewPager(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f15333O0o00O0o00 = new Handler(Looper.getMainLooper());
        this.f15336O0oO0O0oO0 = new Runnable() { // from class: O0oooͶO0oooֽͶ.oOooOęoOooOၑę
            @Override // java.lang.Runnable
            public final void run() {
                this.f1121oOOoooOOoo.m13580O0O0oO0O0o();
            }
        };
        this.f15342OOOoOOOo = new oOooOoOooO();
        m13581O0OOoO0OOo(context, attributeSet);
    }
}
