package com.shortreel.drama.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.shortreel.base.util.view.SuperTextView.SuperTextView;
import com.shortreel.base.util.view.shap.MultiShapeText;
import com.shortreel.drama.R$id;
import com.shortreel.drama.R$layout;

/* loaded from: classes6.dex */
public final class ReelactActivityTixianBinding implements ViewBinding {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final RecyclerView f14183O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final SuperTextView f14184O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final MultiShapeText f14185O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final MultiShapeText f14186O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final MultiShapeText f14187O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final MultiShapeText f14188O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final View f14189O0o00O0o00;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final ImageView f14190oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final ImageView f14191oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final ConstraintLayout f14192oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final ImageView f14193oOooooOooo;

    public ReelactActivityTixianBinding(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, RecyclerView recyclerView, SuperTextView superTextView, MultiShapeText multiShapeText, MultiShapeText multiShapeText2, MultiShapeText multiShapeText3, MultiShapeText multiShapeText4, View view) {
        this.f14192oOooOoOooO = constraintLayout;
        this.f14193oOooooOooo = imageView;
        this.f14191oOoOoOoO = imageView2;
        this.f14190oOOoooOOoo = imageView3;
        this.f14183O000oO000o = recyclerView;
        this.f14184O00ooO00oo = superTextView;
        this.f14185O0O0oO0O0o = multiShapeText;
        this.f14186O0OOoO0OOo = multiShapeText2;
        this.f14187O0Oo0O0Oo0 = multiShapeText3;
        this.f14188O0OooO0Ooo = multiShapeText4;
        this.f14189O0o00O0o00 = view;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static ReelactActivityTixianBinding m12465oOOoooOOoo(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.reelact_activity_tixian, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return m12467oOooOoOooO(viewInflate);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static ReelactActivityTixianBinding m12466oOoOoOoO(LayoutInflater layoutInflater) {
        return m12465oOOoooOOoo(layoutInflater, null, false);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static ReelactActivityTixianBinding m12467oOooOoOooO(View view) {
        View viewFindChildViewById;
        int i = R$id.img_back;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R$id.img_gold_3;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView2 != null) {
                i = R$id.img_tips;
                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView3 != null) {
                    i = R$id.rcv;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                    if (recyclerView != null) {
                        i = R$id.tv_money;
                        SuperTextView superTextView = (SuperTextView) ViewBindings.findChildViewById(view, i);
                        if (superTextView != null) {
                            i = R$id.tv_qianbao;
                            MultiShapeText multiShapeText = (MultiShapeText) ViewBindings.findChildViewById(view, i);
                            if (multiShapeText != null) {
                                i = R$id.tv_tips;
                                MultiShapeText multiShapeText2 = (MultiShapeText) ViewBindings.findChildViewById(view, i);
                                if (multiShapeText2 != null) {
                                    i = R$id.tv_title;
                                    MultiShapeText multiShapeText3 = (MultiShapeText) ViewBindings.findChildViewById(view, i);
                                    if (multiShapeText3 != null) {
                                        i = R$id.tv_title_2;
                                        MultiShapeText multiShapeText4 = (MultiShapeText) ViewBindings.findChildViewById(view, i);
                                        if (multiShapeText4 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R$id.view_status_bar))) != null) {
                                            return new ReelactActivityTixianBinding((ConstraintLayout) view, imageView, imageView2, imageView3, recyclerView, superTextView, multiShapeText, multiShapeText2, multiShapeText3, multiShapeText4, viewFindChildViewById);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f14192oOooOoOooO;
    }
}
