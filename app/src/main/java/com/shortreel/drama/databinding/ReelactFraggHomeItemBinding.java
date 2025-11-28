package com.shortreel.drama.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.shortreel.drama.R$layout;

/* loaded from: classes6.dex */
public final class ReelactFraggHomeItemBinding implements ViewBinding {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final RecyclerView f14293oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final RecyclerView f14294oOooooOooo;

    public ReelactFraggHomeItemBinding(RecyclerView recyclerView, RecyclerView recyclerView2) {
        this.f14293oOooOoOooO = recyclerView;
        this.f14294oOooooOooo = recyclerView2;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static ReelactFraggHomeItemBinding m12490oOoOoOoO(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.reelact_fragg_home_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return m12491oOooOoOooO(viewInflate);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static ReelactFraggHomeItemBinding m12491oOooOoOooO(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        RecyclerView recyclerView = (RecyclerView) view;
        return new ReelactFraggHomeItemBinding(recyclerView, recyclerView);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public RecyclerView getRoot() {
        return this.f14293oOooOoOooO;
    }
}
