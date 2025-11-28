package com.shortreel.drama.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.shortreel.base.util.view.shap.MultiShapeEdit;
import com.shortreel.base.util.view.shap.MultiShapeText;
import com.shortreel.drama.R$id;

/* loaded from: classes6.dex */
public final class ReelactDialogTixianOneBinding implements ViewBinding {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final MultiShapeText f14203O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final MultiShapeText f14204O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final MultiShapeEdit f14205O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final MultiShapeText f14206O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final MultiShapeText f14207O0Oo0O0Oo0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final ImageView f14208oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final ImageView f14209oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final LinearLayout f14210oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final ImageView f14211oOooooOooo;

    public ReelactDialogTixianOneBinding(LinearLayout linearLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, MultiShapeText multiShapeText, MultiShapeText multiShapeText2, MultiShapeEdit multiShapeEdit, MultiShapeText multiShapeText3, MultiShapeText multiShapeText4) {
        this.f14210oOooOoOooO = linearLayout;
        this.f14211oOooooOooo = imageView;
        this.f14209oOoOoOoO = imageView2;
        this.f14208oOOoooOOoo = imageView3;
        this.f14203O000oO000o = multiShapeText;
        this.f14204O00ooO00oo = multiShapeText2;
        this.f14205O0O0oO0O0o = multiShapeEdit;
        this.f14206O0OOoO0OOo = multiShapeText3;
        this.f14207O0Oo0O0Oo0 = multiShapeText4;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static ReelactDialogTixianOneBinding m12471oOooOoOooO(View view) {
        int i = R$id.img_back;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R$id.img_close;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView2 != null) {
                i = R$id.img_paypal;
                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView3 != null) {
                    i = R$id.tv_bt;
                    MultiShapeText multiShapeText = (MultiShapeText) ViewBindings.findChildViewById(view, i);
                    if (multiShapeText != null) {
                        i = R$id.tv_desc;
                        MultiShapeText multiShapeText2 = (MultiShapeText) ViewBindings.findChildViewById(view, i);
                        if (multiShapeText2 != null) {
                            i = R$id.tv_input;
                            MultiShapeEdit multiShapeEdit = (MultiShapeEdit) ViewBindings.findChildViewById(view, i);
                            if (multiShapeEdit != null) {
                                i = R$id.tv_input_bg;
                                MultiShapeText multiShapeText3 = (MultiShapeText) ViewBindings.findChildViewById(view, i);
                                if (multiShapeText3 != null) {
                                    i = R$id.tv_title;
                                    MultiShapeText multiShapeText4 = (MultiShapeText) ViewBindings.findChildViewById(view, i);
                                    if (multiShapeText4 != null) {
                                        return new ReelactDialogTixianOneBinding((LinearLayout) view, imageView, imageView2, imageView3, multiShapeText, multiShapeText2, multiShapeEdit, multiShapeText3, multiShapeText4);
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
    public LinearLayout getRoot() {
        return this.f14210oOooOoOooO;
    }
}
