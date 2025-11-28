package com.shortreel.drama.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.shortreel.base.util.view.shap.MultiShapeText;
import com.shortreel.drama.R$id;

/* loaded from: classes6.dex */
public final class ReelactDialogTixianWayBinding implements ViewBinding {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final MultiShapeText f14227O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final MultiShapeText f14228oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final RecyclerView f14229oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final LinearLayout f14230oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final ImageView f14231oOooooOooo;

    public ReelactDialogTixianWayBinding(LinearLayout linearLayout, ImageView imageView, RecyclerView recyclerView, MultiShapeText multiShapeText, MultiShapeText multiShapeText2) {
        this.f14230oOooOoOooO = linearLayout;
        this.f14231oOooooOooo = imageView;
        this.f14229oOoOoOoO = recyclerView;
        this.f14228oOOoooOOoo = multiShapeText;
        this.f14227O000oO000o = multiShapeText2;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static ReelactDialogTixianWayBinding m12475oOooOoOooO(View view) {
        int i = R$id.img_close;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R$id.rcv;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
            if (recyclerView != null) {
                i = R$id.tv_bt;
                MultiShapeText multiShapeText = (MultiShapeText) ViewBindings.findChildViewById(view, i);
                if (multiShapeText != null) {
                    i = R$id.tv_title;
                    MultiShapeText multiShapeText2 = (MultiShapeText) ViewBindings.findChildViewById(view, i);
                    if (multiShapeText2 != null) {
                        return new ReelactDialogTixianWayBinding((LinearLayout) view, imageView, recyclerView, multiShapeText, multiShapeText2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f14230oOooOoOooO;
    }
}
