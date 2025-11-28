package com.shortreel.drama.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.shortreel.drama.R$id;
import com.shortreel.drama.R$layout;

/* loaded from: classes6.dex */
public final class ReelactActivityPlaybackHistoryBinding implements ViewBinding {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final View f14178O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final TextView f14179oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final RecyclerView f14180oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final ConstraintLayout f14181oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final ImageView f14182oOooooOooo;

    public ReelactActivityPlaybackHistoryBinding(ConstraintLayout constraintLayout, ImageView imageView, RecyclerView recyclerView, TextView textView, View view) {
        this.f14181oOooOoOooO = constraintLayout;
        this.f14182oOooooOooo = imageView;
        this.f14180oOoOoOoO = recyclerView;
        this.f14179oOOoooOOoo = textView;
        this.f14178O000oO000o = view;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static ReelactActivityPlaybackHistoryBinding m12461oOOoooOOoo(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.reelact_activity_playback_history, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return m12463oOooOoOooO(viewInflate);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static ReelactActivityPlaybackHistoryBinding m12462oOoOoOoO(LayoutInflater layoutInflater) {
        return m12461oOOoooOOoo(layoutInflater, null, false);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static ReelactActivityPlaybackHistoryBinding m12463oOooOoOooO(View view) {
        View viewFindChildViewById;
        int i = R$id.img_back;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R$id.rcv_history;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
            if (recyclerView != null) {
                i = R$id.tv_title;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R$id.view_status_bar))) != null) {
                    return new ReelactActivityPlaybackHistoryBinding((ConstraintLayout) view, imageView, recyclerView, textView, viewFindChildViewById);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f14181oOooOoOooO;
    }
}
