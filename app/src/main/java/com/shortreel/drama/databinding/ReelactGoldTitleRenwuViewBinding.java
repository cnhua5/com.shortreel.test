package com.shortreel.drama.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.shortreel.base.util.view.SuperTextView.SuperTextView;
import com.shortreel.base.util.view.shap.MultiShapeText;
import com.shortreel.drama.R$id;
import com.shortreel.drama.R$layout;

/* loaded from: classes6.dex */
public final class ReelactGoldTitleRenwuViewBinding implements ViewBinding {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final ConstraintLayout f14300O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final SuperTextView f14301O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final MultiShapeText f14302O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final SuperTextView f14303O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final ImageView f14304oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final ImageView f14305oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final View f14306oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final ImageView f14307oOooooOooo;

    public ReelactGoldTitleRenwuViewBinding(View view, ImageView imageView, ImageView imageView2, ImageView imageView3, ConstraintLayout constraintLayout, SuperTextView superTextView, MultiShapeText multiShapeText, SuperTextView superTextView2) {
        this.f14306oOooOoOooO = view;
        this.f14307oOooooOooo = imageView;
        this.f14305oOoOoOoO = imageView2;
        this.f14304oOOoooOOoo = imageView3;
        this.f14300O000oO000o = constraintLayout;
        this.f14301O00ooO00oo = superTextView;
        this.f14302O0O0oO0O0o = multiShapeText;
        this.f14303O0OOoO0OOo = superTextView2;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static ReelactGoldTitleRenwuViewBinding m12496oOooOoOooO(View view) {
        int i = R$id.img_gold;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R$id.img_gold_toast;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView2 != null) {
                i = R$id.img_toast_light;
                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView3 != null) {
                    i = R$id.ll_toast;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                    if (constraintLayout != null) {
                        i = R$id.tv_money;
                        SuperTextView superTextView = (SuperTextView) ViewBindings.findChildViewById(view, i);
                        if (superTextView != null) {
                            i = R$id.tv_qianbao;
                            MultiShapeText multiShapeText = (MultiShapeText) ViewBindings.findChildViewById(view, i);
                            if (multiShapeText != null) {
                                i = R$id.tv_toast_gold;
                                SuperTextView superTextView2 = (SuperTextView) ViewBindings.findChildViewById(view, i);
                                if (superTextView2 != null) {
                                    return new ReelactGoldTitleRenwuViewBinding(view, imageView, imageView2, imageView3, constraintLayout, superTextView, multiShapeText, superTextView2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static ReelactGoldTitleRenwuViewBinding m12497oOooooOooo(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R$layout.reelact_gold_title_renwu_view, viewGroup);
        return m12496oOooOoOooO(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.f14306oOooOoOooO;
    }
}
