package com.shortreel.drama.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.shortreel.base.util.view.shap.MultiShapeText;
import com.shortreel.drama.R$id;
import com.shortreel.drama.R$layout;

/* loaded from: classes6.dex */
public final class ReelactPageMainBinding implements ViewBinding {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final ImageView f14347O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final ImageView f14348O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final LinearLayout f14349O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final MultiShapeText f14350O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final MultiShapeText f14351O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final MultiShapeText f14352O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final MultiShapeText f14353O0o00O0o00;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final FrameLayout f14354oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final FrameLayout f14355oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final ConstraintLayout f14356oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final CardView f14357oOooooOooo;

    public ReelactPageMainBinding(ConstraintLayout constraintLayout, CardView cardView, FrameLayout frameLayout, FrameLayout frameLayout2, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, MultiShapeText multiShapeText, MultiShapeText multiShapeText2, MultiShapeText multiShapeText3, MultiShapeText multiShapeText4) {
        this.f14356oOooOoOooO = constraintLayout;
        this.f14357oOooooOooo = cardView;
        this.f14355oOoOoOoO = frameLayout;
        this.f14354oOOoooOOoo = frameLayout2;
        this.f14347O000oO000o = imageView;
        this.f14348O00ooO00oo = imageView2;
        this.f14349O0O0oO0O0o = linearLayout;
        this.f14350O0OOoO0OOo = multiShapeText;
        this.f14351O0Oo0O0Oo0 = multiShapeText2;
        this.f14352O0OooO0Ooo = multiShapeText3;
        this.f14353O0o00O0o00 = multiShapeText4;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static ReelactPageMainBinding m12522oOOoooOOoo(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.reelact_page_main, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return m12524oOooOoOooO(viewInflate);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static ReelactPageMainBinding m12523oOoOoOoO(LayoutInflater layoutInflater) {
        return m12522oOOoooOOoo(layoutInflater, null, false);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static ReelactPageMainBinding m12524oOooOoOooO(View view) {
        int i = R$id.cd_play_history;
        CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
        if (cardView != null) {
            i = R$id.fl_content;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
            if (frameLayout != null) {
                i = R$id.fl_top_content;
                FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                if (frameLayout2 != null) {
                    i = R$id.img_close_con;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView != null) {
                        i = R$id.img_his_cover;
                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView2 != null) {
                            i = R$id.ll_tab_content;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout != null) {
                                i = R$id.main_bottom_divider;
                                MultiShapeText multiShapeText = (MultiShapeText) ViewBindings.findChildViewById(view, i);
                                if (multiShapeText != null) {
                                    i = R$id.tv_continue_play;
                                    MultiShapeText multiShapeText2 = (MultiShapeText) ViewBindings.findChildViewById(view, i);
                                    if (multiShapeText2 != null) {
                                        i = R$id.tv_his_title;
                                        MultiShapeText multiShapeText3 = (MultiShapeText) ViewBindings.findChildViewById(view, i);
                                        if (multiShapeText3 != null) {
                                            i = R$id.tv_play_position;
                                            MultiShapeText multiShapeText4 = (MultiShapeText) ViewBindings.findChildViewById(view, i);
                                            if (multiShapeText4 != null) {
                                                return new ReelactPageMainBinding((ConstraintLayout) view, cardView, frameLayout, frameLayout2, imageView, imageView2, linearLayout, multiShapeText, multiShapeText2, multiShapeText3, multiShapeText4);
                                            }
                                        }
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
        return this.f14356oOooOoOooO;
    }
}
