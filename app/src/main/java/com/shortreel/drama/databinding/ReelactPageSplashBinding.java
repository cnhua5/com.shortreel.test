package com.shortreel.drama.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.shortreel.drama.R$id;
import com.shortreel.drama.R$layout;

/* loaded from: classes6.dex */
public final class ReelactPageSplashBinding implements ViewBinding {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final TextView f14374oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final FrameLayout f14375oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final ConstraintLayout f14376oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final ProgressBar f14377oOooooOooo;

    public ReelactPageSplashBinding(ConstraintLayout constraintLayout, ProgressBar progressBar, FrameLayout frameLayout, TextView textView) {
        this.f14376oOooOoOooO = constraintLayout;
        this.f14377oOooooOooo = progressBar;
        this.f14375oOoOoOoO = frameLayout;
        this.f14374oOOoooOOoo = textView;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static ReelactPageSplashBinding m12530oOOoooOOoo(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.reelact_page_splash, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return m12532oOooOoOooO(viewInflate);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static ReelactPageSplashBinding m12531oOoOoOoO(LayoutInflater layoutInflater) {
        return m12530oOOoooOOoo(layoutInflater, null, false);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static ReelactPageSplashBinding m12532oOooOoOooO(View view) {
        int i = R$id.progress;
        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i);
        if (progressBar != null) {
            i = R$id.splash_container;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
            if (frameLayout != null) {
                i = R$id.tv_loading;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    return new ReelactPageSplashBinding((ConstraintLayout) view, progressBar, frameLayout, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f14376oOooOoOooO;
    }
}
