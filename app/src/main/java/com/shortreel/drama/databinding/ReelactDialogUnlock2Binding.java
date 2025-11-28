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
public final class ReelactDialogUnlock2Binding implements ViewBinding {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final ImageView f14232O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final ImageView f14233O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final MultiShapeLinear f14234O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final MultiShapeText f14235O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final MultiShapeText f14236O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final SuperTextView f14237O0OooO0Ooo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final ImageView f14238oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Guideline f14239oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final ConstraintLayout f14240oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final ConstraintLayout f14241oOooooOooo;

    public ReelactDialogUnlock2Binding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, Guideline guideline, ImageView imageView, ImageView imageView2, ImageView imageView3, MultiShapeLinear multiShapeLinear, MultiShapeText multiShapeText, MultiShapeText multiShapeText2, SuperTextView superTextView) {
        this.f14240oOooOoOooO = constraintLayout;
        this.f14241oOooooOooo = constraintLayout2;
        this.f14239oOoOoOoO = guideline;
        this.f14238oOOoooOOoo = imageView;
        this.f14232O000oO000o = imageView2;
        this.f14233O00ooO00oo = imageView3;
        this.f14234O0O0oO0O0o = multiShapeLinear;
        this.f14235O0OOoO0OOo = multiShapeText;
        this.f14236O0Oo0O0Oo0 = multiShapeText2;
        this.f14237O0OooO0Ooo = superTextView;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static ReelactDialogUnlock2Binding m12477oOooOoOooO(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R$id.guideline;
        Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
        if (guideline != null) {
            i = R$id.img_close;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R$id.img_gold;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView2 != null) {
                    i = R$id.img_light;
                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView3 != null) {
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
                                        return new ReelactDialogUnlock2Binding(constraintLayout, constraintLayout, guideline, imageView, imageView2, imageView3, multiShapeLinear, multiShapeText, multiShapeText2, superTextView);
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
        return this.f14240oOooOoOooO;
    }
}
