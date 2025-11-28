package com.shortreel.drama.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.shortreel.base.util.view.BubbleLayout;
import com.shortreel.base.util.view.SuperTextView.SuperTextView;
import com.shortreel.base.util.view.shap.MultiShapeLinear;
import com.shortreel.base.util.view.shap.MultiShapeText;
import com.shortreel.drama.R$id;
import com.shortreel.drama.R$layout;
import com.shortreel.drama.work.circleview.JishiqiView;

/* loaded from: classes6.dex */
public final class ReelactGoldTitleViewBinding implements ViewBinding {

    /* renamed from: O000oŠO000o͗Š */
    public final ImageView f14308O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final ImageView f14309O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final ImageView f14310O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final JishiqiView f14311O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final MultiShapeLinear f14312O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public final ConstraintLayout f14313O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public final MultiShapeText f14314O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public final SuperTextView f14315O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů */
    public final SuperTextView f14316O0o0oO0o0o;

    /* renamed from: oOOooşoOOooವş */
    public final LottieAnimationView f14317oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final Group f14318oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final View f14319oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final BubbleLayout f14320oOooooOooo;

    public ReelactGoldTitleViewBinding(View view, BubbleLayout bubbleLayout, Group group, LottieAnimationView lottieAnimationView, ImageView imageView, ImageView imageView2, ImageView imageView3, JishiqiView jishiqiView, MultiShapeLinear multiShapeLinear, ConstraintLayout constraintLayout, MultiShapeText multiShapeText, SuperTextView superTextView, SuperTextView superTextView2) {
        this.f14319oOooOoOooO = view;
        this.f14320oOooooOooo = bubbleLayout;
        this.f14318oOoOoOoO = group;
        this.f14317oOOoooOOoo = lottieAnimationView;
        this.f14308O000oO000o = imageView;
        this.f14309O00ooO00oo = imageView2;
        this.f14310O0O0oO0O0o = imageView3;
        this.f14311O0OOoO0OOo = jishiqiView;
        this.f14312O0Oo0O0Oo0 = multiShapeLinear;
        this.f14313O0OooO0Ooo = constraintLayout;
        this.f14314O0o00O0o00 = multiShapeText;
        this.f14315O0o0OO0o0O = superTextView;
        this.f14316O0o0oO0o0o = superTextView2;
    }

    /* renamed from: oOooOęoOooOၑę */
    public static ReelactGoldTitleViewBinding m12498oOooOoOooO(View view) {
        int i = R$id.bl_tips_content;
        BubbleLayout bubbleLayout = (BubbleLayout) ViewBindings.findChildViewById(view, i);
        if (bubbleLayout != null) {
            i = R$id.group_gold;
            Group group = (Group) ViewBindings.findChildViewById(view, i);
            if (group != null) {
                i = R$id.img_finger;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                if (lottieAnimationView != null) {
                    i = R$id.img_gold;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView != null) {
                        i = R$id.img_gold_toast;
                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView2 != null) {
                            i = R$id.img_toast_light;
                            ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView3 != null) {
                                i = R$id.jishiqi;
                                JishiqiView jishiqiView = (JishiqiView) ViewBindings.findChildViewById(view, i);
                                if (jishiqiView != null) {
                                    i = R$id.ll_gold;
                                    MultiShapeLinear multiShapeLinear = (MultiShapeLinear) ViewBindings.findChildViewById(view, i);
                                    if (multiShapeLinear != null) {
                                        i = R$id.ll_toast;
                                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                        if (constraintLayout != null) {
                                            i = R$id.tv_gold3;
                                            MultiShapeText multiShapeText = (MultiShapeText) ViewBindings.findChildViewById(view, i);
                                            if (multiShapeText != null) {
                                                i = R$id.tv_tips;
                                                SuperTextView superTextView = (SuperTextView) ViewBindings.findChildViewById(view, i);
                                                if (superTextView != null) {
                                                    i = R$id.tv_toast_gold;
                                                    SuperTextView superTextView2 = (SuperTextView) ViewBindings.findChildViewById(view, i);
                                                    if (superTextView2 != null) {
                                                        return new ReelactGoldTitleViewBinding(view, bubbleLayout, group, lottieAnimationView, imageView, imageView2, imageView3, jishiqiView, multiShapeLinear, constraintLayout, multiShapeText, superTextView, superTextView2);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static ReelactGoldTitleViewBinding m12499oOooooOooo(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R$layout.reelact_gold_title_view, viewGroup);
        return m12498oOooOoOooO(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.f14319oOooOoOooO;
    }
}
