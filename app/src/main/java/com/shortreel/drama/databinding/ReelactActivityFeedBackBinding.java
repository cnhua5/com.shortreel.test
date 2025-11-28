package com.shortreel.drama.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.shortreel.base.util.view.shap.MultiShapeFrame;
import com.shortreel.base.util.view.shap.MultiShapeText;
import com.shortreel.drama.R$id;
import com.shortreel.drama.R$layout;

/* loaded from: classes6.dex */
public final class ReelactActivityFeedBackBinding implements ViewBinding {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final MultiShapeFrame f14169O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final MultiShapeFrame f14170O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final MultiShapeText f14171O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final TextView f14172O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final View f14173O0Oo0O0Oo0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final EditText f14174oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final EditText f14175oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final ConstraintLayout f14176oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final ImageView f14177oOooooOooo;

    public ReelactActivityFeedBackBinding(ConstraintLayout constraintLayout, ImageView imageView, EditText editText, EditText editText2, MultiShapeFrame multiShapeFrame, MultiShapeFrame multiShapeFrame2, MultiShapeText multiShapeText, TextView textView, View view) {
        this.f14176oOooOoOooO = constraintLayout;
        this.f14177oOooooOooo = imageView;
        this.f14175oOoOoOoO = editText;
        this.f14174oOOoooOOoo = editText2;
        this.f14169O000oO000o = multiShapeFrame;
        this.f14170O00ooO00oo = multiShapeFrame2;
        this.f14171O0O0oO0O0o = multiShapeText;
        this.f14172O0OOoO0OOo = textView;
        this.f14173O0Oo0O0Oo0 = view;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static ReelactActivityFeedBackBinding m12457oOOoooOOoo(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.reelact_activity_feed_back, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return m12459oOooOoOooO(viewInflate);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static ReelactActivityFeedBackBinding m12458oOoOoOoO(LayoutInflater layoutInflater) {
        return m12457oOOoooOOoo(layoutInflater, null, false);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static ReelactActivityFeedBackBinding m12459oOooOoOooO(View view) {
        View viewFindChildViewById;
        int i = R$id.back;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R$id.et_email;
            EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
            if (editText != null) {
                i = R$id.et_feed_back;
                EditText editText2 = (EditText) ViewBindings.findChildViewById(view, i);
                if (editText2 != null) {
                    i = R$id.fl_content;
                    MultiShapeFrame multiShapeFrame = (MultiShapeFrame) ViewBindings.findChildViewById(view, i);
                    if (multiShapeFrame != null) {
                        i = R$id.fl_content_email;
                        MultiShapeFrame multiShapeFrame2 = (MultiShapeFrame) ViewBindings.findChildViewById(view, i);
                        if (multiShapeFrame2 != null) {
                            i = R$id.tv_sure;
                            MultiShapeText multiShapeText = (MultiShapeText) ViewBindings.findChildViewById(view, i);
                            if (multiShapeText != null) {
                                i = R$id.tv_title;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R$id.view_status))) != null) {
                                    return new ReelactActivityFeedBackBinding((ConstraintLayout) view, imageView, editText, editText2, multiShapeFrame, multiShapeFrame2, multiShapeText, textView, viewFindChildViewById);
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
        return this.f14176oOooOoOooO;
    }
}
