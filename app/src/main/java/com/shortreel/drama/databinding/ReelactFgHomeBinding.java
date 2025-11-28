package com.shortreel.drama.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.shortreel.drama.R$id;
import com.shortreel.drama.R$layout;
import com.shortreel.drama.work.circleview.JinbiTitleView;
import net.lucode.hackware.magicindicator.MagicIndicator;

/* loaded from: classes6.dex */
public final class ReelactFgHomeBinding implements ViewBinding {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final View f14250O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final ViewPager2 f14251O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final MagicIndicator f14252oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final JinbiTitleView f14253oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final ConstraintLayout f14254oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final ImageView f14255oOooooOooo;

    public ReelactFgHomeBinding(ConstraintLayout constraintLayout, ImageView imageView, JinbiTitleView jinbiTitleView, MagicIndicator magicIndicator, View view, ViewPager2 viewPager2) {
        this.f14254oOooOoOooO = constraintLayout;
        this.f14255oOooooOooo = imageView;
        this.f14253oOoOoOoO = jinbiTitleView;
        this.f14252oOOoooOOoo = magicIndicator;
        this.f14250O000oO000o = view;
        this.f14251O00ooO00oo = viewPager2;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static ReelactFgHomeBinding m12481oOoOoOoO(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.reelact_fg_home, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return m12482oOooOoOooO(viewInflate);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static ReelactFgHomeBinding m12482oOooOoOooO(View view) {
        View viewFindChildViewById;
        int i = R$id.img_search;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R$id.ll_gold;
            JinbiTitleView jinbiTitleView = (JinbiTitleView) ViewBindings.findChildViewById(view, i);
            if (jinbiTitleView != null) {
                i = R$id.types;
                MagicIndicator magicIndicator = (MagicIndicator) ViewBindings.findChildViewById(view, i);
                if (magicIndicator != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R$id.view_status_bar))) != null) {
                    i = R$id.viewpager;
                    ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, i);
                    if (viewPager2 != null) {
                        return new ReelactFgHomeBinding((ConstraintLayout) view, imageView, jinbiTitleView, magicIndicator, viewFindChildViewById, viewPager2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f14254oOooOoOooO;
    }
}
