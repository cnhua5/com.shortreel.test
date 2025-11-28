package com.shortreel.drama.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.shortreel.base.util.view.shap.MultiShapeConstraint;
import com.shortreel.base.util.view.shap.MultiShapeText;
import com.shortreel.drama.R$id;

/* loaded from: classes6.dex */
public final class ReelactVideoPlayProgressBinding implements ViewBinding {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final ImageView f14408O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final ImageView f14409O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final RecyclerView f14410O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final RecyclerView f14411O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final TextView f14412O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final TextView f14413O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final TextView f14414O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final MultiShapeText f14415O0o0OO0o0O;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final ImageView f14416oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final MultiShapeConstraint f14417oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final MultiShapeConstraint f14418oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final CardView f14419oOooooOooo;

    public ReelactVideoPlayProgressBinding(MultiShapeConstraint multiShapeConstraint, CardView cardView, MultiShapeConstraint multiShapeConstraint2, ImageView imageView, ImageView imageView2, ImageView imageView3, RecyclerView recyclerView, RecyclerView recyclerView2, TextView textView, TextView textView2, TextView textView3, MultiShapeText multiShapeText) {
        this.f14418oOooOoOooO = multiShapeConstraint;
        this.f14419oOooooOooo = cardView;
        this.f14417oOoOoOoO = multiShapeConstraint2;
        this.f14416oOOoooOOoo = imageView;
        this.f14408O000oO000o = imageView2;
        this.f14409O00ooO00oo = imageView3;
        this.f14410O0O0oO0O0o = recyclerView;
        this.f14411O0OOoO0OOo = recyclerView2;
        this.f14412O0Oo0O0Oo0 = textView;
        this.f14413O0OooO0Ooo = textView2;
        this.f14414O0o00O0o00 = textView3;
        this.f14415O0o0OO0o0O = multiShapeText;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static ReelactVideoPlayProgressBinding m12545oOooOoOooO(View view) {
        int i = R$id.car_cover;
        CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
        if (cardView != null) {
            MultiShapeConstraint multiShapeConstraint = (MultiShapeConstraint) view;
            i = R$id.img_cover;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R$id.img_down;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView2 != null) {
                    i = R$id.img_favorite;
                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView3 != null) {
                        i = R$id.rcv_position;
                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                        if (recyclerView != null) {
                            i = R$id.rcv_tag;
                            RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(view, i);
                            if (recyclerView2 != null) {
                                i = R$id.tv_all_count;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView != null) {
                                    i = R$id.tv_desc;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView2 != null) {
                                        i = R$id.tv_title;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView3 != null) {
                                            i = R$id.view_top;
                                            MultiShapeText multiShapeText = (MultiShapeText) ViewBindings.findChildViewById(view, i);
                                            if (multiShapeText != null) {
                                                return new ReelactVideoPlayProgressBinding(multiShapeConstraint, cardView, multiShapeConstraint, imageView, imageView2, imageView3, recyclerView, recyclerView2, textView, textView2, textView3, multiShapeText);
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
    public MultiShapeConstraint getRoot() {
        return this.f14418oOooOoOooO;
    }
}
