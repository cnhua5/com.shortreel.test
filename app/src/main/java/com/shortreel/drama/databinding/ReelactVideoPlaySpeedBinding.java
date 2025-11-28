package com.shortreel.drama.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.shortreel.base.util.view.shap.MultiShapeConstraint;
import com.shortreel.base.util.view.shap.MultiShapeText;
import com.shortreel.drama.R$id;

/* loaded from: classes6.dex */
public final class ReelactVideoPlaySpeedBinding implements ViewBinding {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final MultiShapeText f14420O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final TextView f14421oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final RecyclerView f14422oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final MultiShapeConstraint f14423oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final MultiShapeConstraint f14424oOooooOooo;

    public ReelactVideoPlaySpeedBinding(MultiShapeConstraint multiShapeConstraint, MultiShapeConstraint multiShapeConstraint2, RecyclerView recyclerView, TextView textView, MultiShapeText multiShapeText) {
        this.f14423oOooOoOooO = multiShapeConstraint;
        this.f14424oOooooOooo = multiShapeConstraint2;
        this.f14422oOoOoOoO = recyclerView;
        this.f14421oOOoooOOoo = textView;
        this.f14420O000oO000o = multiShapeText;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static ReelactVideoPlaySpeedBinding m12547oOooOoOooO(View view) {
        MultiShapeConstraint multiShapeConstraint = (MultiShapeConstraint) view;
        int i = R$id.rcv_position;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
        if (recyclerView != null) {
            i = R$id.tv_title;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R$id.view_top;
                MultiShapeText multiShapeText = (MultiShapeText) ViewBindings.findChildViewById(view, i);
                if (multiShapeText != null) {
                    return new ReelactVideoPlaySpeedBinding(multiShapeConstraint, multiShapeConstraint, recyclerView, textView, multiShapeText);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public MultiShapeConstraint getRoot() {
        return this.f14423oOooOoOooO;
    }
}
