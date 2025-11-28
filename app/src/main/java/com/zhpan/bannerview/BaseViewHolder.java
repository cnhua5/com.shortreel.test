package com.zhpan.bannerview;

import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes8.dex */
public class BaseViewHolder<T> extends RecyclerView.ViewHolder {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final SparseArray f15348O000oO000o;

    public BaseViewHolder(View view) {
        super(view);
        this.f15348O000oO000o = new SparseArray();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public View m13621oOooOoOooO(int i) {
        View view = (View) this.f15348O000oO000o.get(i);
        if (view != null) {
            return view;
        }
        View viewFindViewById = this.itemView.findViewById(i);
        this.f15348O000oO000o.put(i, viewFindViewById);
        return viewFindViewById;
    }
}
