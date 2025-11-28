package com.shortreel.drama.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.shortreel.base.util.view.SuperTextView.SuperTextView;
import com.shortreel.drama.R$id;
import com.shortreel.drama.R$layout;

/* loaded from: classes6.dex */
public final class ReelactMoveableViewTimerBinding implements ViewBinding {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final SuperTextView f14337oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final LottieAnimationView f14338oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final View f14339oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final LottieAnimationView f14340oOooooOooo;

    public ReelactMoveableViewTimerBinding(View view, LottieAnimationView lottieAnimationView, LottieAnimationView lottieAnimationView2, SuperTextView superTextView) {
        this.f14339oOooOoOooO = view;
        this.f14340oOooooOooo = lottieAnimationView;
        this.f14338oOoOoOoO = lottieAnimationView2;
        this.f14337oOOoooOOoo = superTextView;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static ReelactMoveableViewTimerBinding m12516oOooOoOooO(View view) {
        int i = R$id.image_loading;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
        if (lottieAnimationView != null) {
            i = R$id.img_gold;
            LottieAnimationView lottieAnimationView2 = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
            if (lottieAnimationView2 != null) {
                i = R$id.textView;
                SuperTextView superTextView = (SuperTextView) ViewBindings.findChildViewById(view, i);
                if (superTextView != null) {
                    return new ReelactMoveableViewTimerBinding(view, lottieAnimationView, lottieAnimationView2, superTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static ReelactMoveableViewTimerBinding m12517oOooooOooo(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R$layout.reelact_moveable_view_timer, viewGroup);
        return m12516oOooOoOooO(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.f14339oOooOoOooO;
    }
}
