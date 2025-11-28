package com.shortreel.drama.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.shortreel.base.util.view.SuperTextView.SuperTextView;
import com.shortreel.base.util.view.shap.MultiShapeLinear;
import com.shortreel.base.util.view.shap.MultiShapeText;
import com.shortreel.drama.R$id;

/* loaded from: classes6.dex */
public final class ReelactDialogRewardDoubleBinding implements ViewBinding {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final ImageView f14194O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final MultiShapeLinear f14195O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final MultiShapeText f14196O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final MultiShapeText f14197O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final SuperTextView f14198O0Oo0O0Oo0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final ImageView f14199oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Guideline f14200oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final ConstraintLayout f14201oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final ConstraintLayout f14202oOooooOooo;

    public ReelactDialogRewardDoubleBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, Guideline guideline, ImageView imageView, ImageView imageView2, MultiShapeLinear multiShapeLinear, MultiShapeText multiShapeText, MultiShapeText multiShapeText2, SuperTextView superTextView) {
        this.f14201oOooOoOooO = constraintLayout;
        this.f14202oOooooOooo = constraintLayout2;
        this.f14200oOoOoOoO = guideline;
        this.f14199oOOoooOOoo = imageView;
        this.f14194O000oO000o = imageView2;
        this.f14195O00ooO00oo = multiShapeLinear;
        this.f14196O0O0oO0O0o = multiShapeText;
        this.f14197O0OOoO0OOo = multiShapeText2;
        this.f14198O0Oo0O0Oo0 = superTextView;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static ReelactDialogRewardDoubleBinding m12469oOooOoOooO(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R$id.guideline;
        Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
        if (guideline != null) {
            i = R$id.img_gold;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R$id.img_light;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView2 != null) {
                    i = R$id.ll_bt;
                    MultiShapeLinear multiShapeLinear = (MultiShapeLinear) ViewBindings.findChildViewById(view, i);
                    if (multiShapeLinear != null) {
                        i = R$id.tv_bt;
                        MultiShapeText multiShapeText = (MultiShapeText) ViewBindings.findChildViewById(view, i);
                        if (multiShapeText != null) {
                            i = R$id.tv_cancel;
                            MultiShapeText multiShapeText2 = (MultiShapeText) ViewBindings.findChildViewById(view, i);
                            if (multiShapeText2 != null) {
                                i = R$id.tv_money;
                                SuperTextView superTextView = (SuperTextView) ViewBindings.findChildViewById(view, i);
                                if (superTextView != null) {
                                    return new ReelactDialogRewardDoubleBinding(constraintLayout, constraintLayout, guideline, imageView, imageView2, multiShapeLinear, multiShapeText, multiShapeText2, superTextView);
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
        return this.f14201oOooOoOooO;
    }
}
