package com.shortreel.drama.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.shortreel.base.util.view.SuperTextView.SuperTextView;
import com.shortreel.base.util.view.shap.MultiShapeLinear;
import com.shortreel.base.util.view.shap.MultiShapeText;
import com.shortreel.drama.R$id;

/* loaded from: classes6.dex */
public final class ReelactDialogUnlockBinding implements ViewBinding {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final SuperTextView f14242O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final MultiShapeText f14243O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final MultiShapeText f14244O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final MultiShapeText f14245O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final MultiShapeLinear f14246oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final ImageView f14247oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final ConstraintLayout f14248oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final ConstraintLayout f14249oOooooOooo;

    public ReelactDialogUnlockBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, MultiShapeLinear multiShapeLinear, SuperTextView superTextView, MultiShapeText multiShapeText, MultiShapeText multiShapeText2, MultiShapeText multiShapeText3) {
        this.f14248oOooOoOooO = constraintLayout;
        this.f14249oOooooOooo = constraintLayout2;
        this.f14247oOoOoOoO = imageView;
        this.f14246oOOoooOOoo = multiShapeLinear;
        this.f14242O000oO000o = superTextView;
        this.f14243O00ooO00oo = multiShapeText;
        this.f14244O0O0oO0O0o = multiShapeText2;
        this.f14245O0OOoO0OOo = multiShapeText3;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static ReelactDialogUnlockBinding m12479oOooOoOooO(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R$id.img_close;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R$id.ll_content;
            MultiShapeLinear multiShapeLinear = (MultiShapeLinear) ViewBindings.findChildViewById(view, i);
            if (multiShapeLinear != null) {
                i = R$id.tv_bt;
                SuperTextView superTextView = (SuperTextView) ViewBindings.findChildViewById(view, i);
                if (superTextView != null) {
                    i = R$id.tv_cancel;
                    MultiShapeText multiShapeText = (MultiShapeText) ViewBindings.findChildViewById(view, i);
                    if (multiShapeText != null) {
                        i = R$id.tv_money;
                        MultiShapeText multiShapeText2 = (MultiShapeText) ViewBindings.findChildViewById(view, i);
                        if (multiShapeText2 != null) {
                            i = R$id.tv_title;
                            MultiShapeText multiShapeText3 = (MultiShapeText) ViewBindings.findChildViewById(view, i);
                            if (multiShapeText3 != null) {
                                return new ReelactDialogUnlockBinding(constraintLayout, constraintLayout, imageView, multiShapeLinear, superTextView, multiShapeText, multiShapeText2, multiShapeText3);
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
        return this.f14248oOooOoOooO;
    }
}
