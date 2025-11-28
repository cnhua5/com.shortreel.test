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
import com.shortreel.drama.work.circleview.GoldTitleRenwuView;

/* loaded from: classes6.dex */
public final class ReelactFragmentRenwuBinding implements ViewBinding {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final GoldTitleRenwuView f14295O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final View f14296oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final RecyclerView f14297oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final ConstraintLayout f14298oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final ImageView f14299oOooooOooo;

    public ReelactFragmentRenwuBinding(ConstraintLayout constraintLayout, ImageView imageView, RecyclerView recyclerView, View view, GoldTitleRenwuView goldTitleRenwuView) {
        this.f14298oOooOoOooO = constraintLayout;
        this.f14299oOooooOooo = imageView;
        this.f14297oOoOoOoO = recyclerView;
        this.f14296oOOoooOOoo = view;
        this.f14295O000oO000o = goldTitleRenwuView;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static ReelactFragmentRenwuBinding m12493oOoOoOoO(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.reelact_fragment_renwu, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return m12494oOooOoOooO(viewInflate);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static ReelactFragmentRenwuBinding m12494oOooOoOooO(View view) {
        View viewFindChildViewById;
        int i = R$id.img_top;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R$id.rv_task;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
            if (recyclerView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R$id.view_status_bar))) != null) {
                i = R$id.view_title;
                GoldTitleRenwuView goldTitleRenwuView = (GoldTitleRenwuView) ViewBindings.findChildViewById(view, i);
                if (goldTitleRenwuView != null) {
                    return new ReelactFragmentRenwuBinding((ConstraintLayout) view, imageView, recyclerView, viewFindChildViewById, goldTitleRenwuView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f14298oOooOoOooO;
    }
}
