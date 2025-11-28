package com.shortreel.drama.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.shortreel.base.util.view.shap.MultiShapeLinear;
import com.shortreel.drama.R$id;
import com.youth.banner.Banner;

/* loaded from: classes6.dex */
public final class ReelactRecommendVideoBinding implements ViewBinding {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final TextView f14402O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final MultiShapeLinear f14403oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final ImageView f14404oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final ConstraintLayout f14405oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Banner f14406oOooooOooo;

    public ReelactRecommendVideoBinding(ConstraintLayout constraintLayout, Banner banner, ImageView imageView, MultiShapeLinear multiShapeLinear, TextView textView) {
        this.f14405oOooOoOooO = constraintLayout;
        this.f14406oOooooOooo = banner;
        this.f14404oOoOoOoO = imageView;
        this.f14403oOOoooOOoo = multiShapeLinear;
        this.f14402O000oO000o = textView;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static ReelactRecommendVideoBinding m12542oOooOoOooO(View view) {
        int i = R$id.banner;
        Banner banner = (Banner) ViewBindings.findChildViewById(view, i);
        if (banner != null) {
            i = R$id.img_back;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R$id.ll_play;
                MultiShapeLinear multiShapeLinear = (MultiShapeLinear) ViewBindings.findChildViewById(view, i);
                if (multiShapeLinear != null) {
                    i = R$id.tv_title;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        return new ReelactRecommendVideoBinding((ConstraintLayout) view, banner, imageView, multiShapeLinear, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f14405oOooOoOooO;
    }
}
