package com.shortreel.drama.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.shortreel.drama.R$id;
import com.shortreel.drama.R$layout;
import com.shortreel.drama.work.circleview.JinbiTitleView;

/* loaded from: classes6.dex */
public final class ReelactFgRecommendBinding implements ViewBinding {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final View f14288O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final RecyclerView f14289oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final JinbiTitleView f14290oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final ConstraintLayout f14291oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final ImageView f14292oOooooOooo;

    public ReelactFgRecommendBinding(ConstraintLayout constraintLayout, ImageView imageView, JinbiTitleView jinbiTitleView, RecyclerView recyclerView, View view) {
        this.f14291oOooOoOooO = constraintLayout;
        this.f14292oOooooOooo = imageView;
        this.f14290oOoOoOoO = jinbiTitleView;
        this.f14289oOOoooOOoo = recyclerView;
        this.f14288O000oO000o = view;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static ReelactFgRecommendBinding m12487oOoOoOoO(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.reelact_fg_recommend, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return m12488oOooOoOooO(viewInflate);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static ReelactFgRecommendBinding m12488oOooOoOooO(View view) {
        View viewFindChildViewById;
        int i = R$id.img_search;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R$id.ll_gold;
            JinbiTitleView jinbiTitleView = (JinbiTitleView) ViewBindings.findChildViewById(view, i);
            if (jinbiTitleView != null) {
                i = R$id.rv_recommend;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                if (recyclerView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R$id.view_status_bar))) != null) {
                    return new ReelactFgRecommendBinding((ConstraintLayout) view, imageView, jinbiTitleView, recyclerView, viewFindChildViewById);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f14291oOooOoOooO;
    }
}
