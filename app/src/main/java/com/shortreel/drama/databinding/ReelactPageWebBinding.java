package com.shortreel.drama.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.shortreel.drama.R$id;
import com.shortreel.drama.R$layout;

/* loaded from: classes6.dex */
public final class ReelactPageWebBinding implements ViewBinding {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final WebView f14397O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final View f14398oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final TextView f14399oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final ConstraintLayout f14400oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final ImageView f14401oOooooOooo;

    public ReelactPageWebBinding(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, View view, WebView webView) {
        this.f14400oOooOoOooO = constraintLayout;
        this.f14401oOooooOooo = imageView;
        this.f14399oOoOoOoO = textView;
        this.f14398oOOoooOOoo = view;
        this.f14397O000oO000o = webView;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static ReelactPageWebBinding m12538oOOoooOOoo(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.reelact_page_web, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return m12540oOooOoOooO(viewInflate);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static ReelactPageWebBinding m12539oOoOoOoO(LayoutInflater layoutInflater) {
        return m12538oOOoooOOoo(layoutInflater, null, false);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static ReelactPageWebBinding m12540oOooOoOooO(View view) {
        View viewFindChildViewById;
        int i = R$id.img_back;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R$id.tv_title;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R$id.view_status_bar))) != null) {
                i = R$id.webView;
                WebView webView = (WebView) ViewBindings.findChildViewById(view, i);
                if (webView != null) {
                    return new ReelactPageWebBinding((ConstraintLayout) view, imageView, textView, viewFindChildViewById, webView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f14400oOooOoOooO;
    }
}
