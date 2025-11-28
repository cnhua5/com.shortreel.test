package com.shortreel.drama.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.shortreel.drama.R$id;
import com.shortreel.drama.R$layout;

/* loaded from: classes6.dex */
public final class ReelactPageLanguageBinding implements ViewBinding {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final View f14341O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final View f14342O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final TextView f14343oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final RecyclerView f14344oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final ConstraintLayout f14345oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final ImageView f14346oOooooOooo;

    public ReelactPageLanguageBinding(ConstraintLayout constraintLayout, ImageView imageView, RecyclerView recyclerView, TextView textView, View view, View view2) {
        this.f14345oOooOoOooO = constraintLayout;
        this.f14346oOooooOooo = imageView;
        this.f14344oOoOoOoO = recyclerView;
        this.f14343oOOoooOOoo = textView;
        this.f14341O000oO000o = view;
        this.f14342O00ooO00oo = view2;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static ReelactPageLanguageBinding m12518oOOoooOOoo(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.reelact_page_language, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return m12520oOooOoOooO(viewInflate);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static ReelactPageLanguageBinding m12519oOoOoOoO(LayoutInflater layoutInflater) {
        return m12518oOOoooOOoo(layoutInflater, null, false);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static ReelactPageLanguageBinding m12520oOooOoOooO(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R$id.img_back;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R$id.rcv;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
            if (recyclerView != null) {
                i = R$id.tv_title;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R$id.view_line))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R$id.view_status_bar))) != null) {
                    return new ReelactPageLanguageBinding((ConstraintLayout) view, imageView, recyclerView, textView, viewFindChildViewById, viewFindChildViewById2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f14345oOooOoOooO;
    }
}
