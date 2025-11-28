package com.zhpan.bannerview;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.zhpan.bannerview.BaseBannerAdapter;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public abstract class BaseBannerAdapter<T> extends RecyclerView.Adapter<BaseViewHolder<T>> {

    /* renamed from: O000oŠO000o͗Š */
    public boolean f15345O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public oOooOoOooO f15346O00ooO00oo;

    /* renamed from: oOOooşoOOooವş */
    public List f15347oOOoooOOoo = new ArrayList();

    /* renamed from: com.zhpan.bannerview.BaseBannerAdapter$oOooOęoOooOၑę */
    public interface oOooOoOooO {
        /* renamed from: oOooOęoOooOၑę */
        void mo918oOooOoOooO(View view, int i, int i2);
    }

    /* renamed from: oOooOęoOooOၑę */
    public static /* synthetic */ void m13613oOooOoOooO(BaseBannerAdapter baseBannerAdapter, BaseViewHolder baseViewHolder, View view) {
        baseBannerAdapter.getClass();
        int adapterPosition = baseViewHolder.getAdapterPosition();
        if (baseBannerAdapter.f15346O00ooO00oo == null || adapterPosition == -1) {
            return;
        }
        baseBannerAdapter.f15346O00ooO00oo.mo918oOooOoOooO(view, p090OOoOOOoO.oOooOoOooO.m1886oOoOoOoO(adapterPosition, baseBannerAdapter.m13614O000oO000o()), adapterPosition);
    }

    /* renamed from: O000oŠO000o͗Š */
    public int m13614O000oO000o() {
        return this.f15347oOOoooOOoo.size();
    }

    /* renamed from: O00ooťO00ooӂť */
    public int m13615O00ooO00oo(int i) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final void onBindViewHolder(BaseViewHolder baseViewHolder, int i) {
        int iM1886oOoOoOoO = p090OOoOOOoO.oOooOoOooO.m1886oOoOoOoO(i, m13614O000oO000o());
        mo12786oOooooOooo(baseViewHolder, this.f15347oOOoooOOoo.get(iM1886oOoOoOoO), iM1886oOoOoOoO, m13614O000oO000o());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: O0OOoŨO0OOoચŨ */
    public final BaseViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(mo12785oOOoooOOoo(i), viewGroup, false);
        final BaseViewHolder baseViewHolderM13620oOoOoOoO = m13620oOoOoOoO(viewGroup, viewInflate, i);
        viewInflate.setOnClickListener(new View.OnClickListener() { // from class: O0oooͶO0oooֽͶ.oOoOŞoOoO๓Ş
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BaseBannerAdapter.m13613oOooOoOooO(this.f1120oOOoooOOoo, baseViewHolderM13620oOoOoOoO, view);
            }
        });
        return baseViewHolderM13620oOoOoOoO;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void m13618O0Oo0O0Oo0(boolean z) {
        this.f15345O000oO000o = z;
    }

    /* renamed from: O0OooūO0Oooېū */
    public void m13619O0OooO0Ooo(oOooOoOooO oooooooooo) {
        this.f15346O00ooO00oo = oooooooooo;
    }

    public List getData() {
        return this.f15347oOOoooOOoo;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (!this.f15345O000oO000o || m13614O000oO000o() <= 1) {
            return m13614O000oO000o();
        }
        return 1000;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return m13615O00ooO00oo(p090OOoOOOoO.oOooOoOooO.m1886oOoOoOoO(i, m13614O000oO000o()));
    }

    /* renamed from: oOOooşoOOooವş */
    public abstract int mo12785oOOoooOOoo(int i);

    /* renamed from: oOoOŞoOoO๓Ş */
    public BaseViewHolder m13620oOoOoOoO(ViewGroup viewGroup, View view, int i) {
        return new BaseViewHolder(view);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public abstract void mo12786oOooooOooo(BaseViewHolder baseViewHolder, Object obj, int i, int i2);

    public void setData(List list) {
        if (list != null) {
            this.f15347oOOoooOOoo.clear();
            this.f15347oOOoooOOoo.addAll(list);
        }
    }
}
